"""Set Android version and generate launcher resources from Vydin artwork."""
import re
import shutil
import sys
from pathlib import Path
from PIL import Image

version = sys.argv[1]
if not re.fullmatch(r'(0|[1-9][0-9]{0,3})\.(0|[1-9][0-9]?)\.(0|[1-9][0-9]?)', version):
    raise SystemExit('Expected X.Y.Z with minor and patch less than 100')
major, minor, patch = map(int, version.split('.'))
code = major * 10000 + minor * 100 + patch
if code == 0:
    raise SystemExit('Android versionCode must be positive')


def replace(file, pattern, value):
    text, count = re.subn(pattern, value, file.read_text(encoding='utf8'))
    if count != 1:
        raise SystemExit(f'Unexpected template in {file}: {count} matches')
    file.write_text(text, encoding='utf8')


app = Path('android/app')
# Capacitor recreates android/ on each build.
main = app / 'src/main'
src = main / 'java/com/vydin/app'
shutil.copyfile(Path(__file__).with_name('VydinUpdater.java'), src / 'VydinUpdater.java')
replace(src / 'MainActivity.java', r'extends BridgeActivity\s*\{', '''extends BridgeActivity {
    @Override public void onCreate(android.os.Bundle savedInstanceState) {
        registerPlugin(VydinUpdater.class);
        super.onCreate(savedInstanceState);
    }
''')
replace(main / 'AndroidManifest.xml', '</manifest>',
        '    <uses-permission android:name="android.permission.REQUEST_INSTALL_PACKAGES" />\\n</manifest>')
gradle = app / 'build.gradle'
replace(gradle, r'\bversionCode\s+\d+', f'versionCode {code}')
replace(gradle, r'\bversionName\s+"[^"]+"', f'versionName "{version}"')
replace(gradle, r'\bdebug\s*\{', 'debug {\n            applicationIdSuffix ".preview"') if re.search(r'\bdebug\s*\{', gradle.read_text()) else replace(gradle, r'\bbuildTypes\s*\{', 'buildTypes {\n        debug { applicationIdSuffix ".preview" }')
replace(Path('www/index.html'), r"const VYDIN_APP_VERSION = '[^']+';", f"const VYDIN_APP_VERSION = 'vydin {version}';")
res = app / 'src/main/res'
icon = Image.open('www/icon-512.png').convert('RGBA')
logo = Image.open('www/icon-logo.png').convert('RGBA')
for density, size in zip(['mdpi','hdpi','xhdpi','xxhdpi','xxxhdpi'], [48,72,96,144,192]):
    folder = res / ('mipmap-' + density)
    folder.mkdir(exist_ok=True, parents=True)
    for name in ['ic_launcher', 'ic_launcher_round']:
        icon.resize((size,size), Image.Resampling.LANCZOS).save(folder / (name+'.png'))
    side = size * 108 // 48
    foreground = Image.new('RGBA', (side,side))
    logo_size = round(size * 1.2)  # 57.6 dp, including the artwork's transparent padding
    offset = (side - logo_size) // 2
    foreground.alpha_composite(logo.resize((logo_size, logo_size), Image.Resampling.LANCZOS), (offset,offset))
    foreground.save(folder / 'ic_launcher_foreground.png')
adaptive = res / 'mipmap-anydpi-v26'
adaptive.mkdir(exist_ok=True)
for name in ['ic_launcher','ic_launcher_round']:
    (adaptive / (name+'.xml')).write_text('''<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@color/vydin_background"/>
    <foreground android:drawable="@mipmap/ic_launcher_foreground"/>
</adaptive-icon>''')
(res / 'values/vydin.xml').write_text('<resources><color name="vydin_background">#F4F4F5</color></resources>')
for splash in res.glob('drawable*/splash.png'):
    with Image.open(splash) as im:
        width, height = im.size
    canvas = Image.new('RGBA', (width,height), '#F4F4F5')
    size = min(width,height)//4
    canvas.alpha_composite(logo.resize((size,size), Image.Resampling.LANCZOS), ((width-size)//2,(height-size)//2))
    canvas.save(splash)
print(f'Vydin {version} ({code})')
