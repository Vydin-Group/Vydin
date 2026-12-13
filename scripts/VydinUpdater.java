package com.vydin.app;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.widget.ProgressBar;
import androidx.activity.result.ActivityResult;
import androidx.core.content.FileProvider;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.ActivityCallback;
import com.getcapacitor.annotation.CapacitorPlugin;
import java.io.*;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.net.ssl.HttpsURLConnection;

@CapacitorPlugin(name = "VydinUpdater")
public class VydinUpdater extends Plugin {
    private volatile boolean cancelled;
    private volatile boolean destroyed;
    private AlertDialog dialog;
    private ProgressBar bar;
    private boolean zh;
    private boolean busy;
    private File apk;

    private String t(String cn, String en) { return zh ? cn : en; }

    @PluginMethod
    public void download(PluginCall call) {
        String version = call.getString("version", "");
        if (!version.matches("[0-9]{1,4}\\.[0-9]{1,2}\\.[0-9]{1,2}")) {
            call.reject("Invalid version");
            return;
        }
        getActivity().runOnUiThread(() -> {
            if (busy || destroyed) { call.reject("Busy"); return; }
            busy = true;
            cancelled = false;
            zh = call.getBoolean("zh", false);
            bar = new ProgressBar(getActivity(), null, android.R.attr.progressBarStyleHorizontal);
            bar.setIndeterminate(true);
            int pad = (int)(24 * getContext().getResources().getDisplayMetrics().density);
            android.widget.FrameLayout box = new android.widget.FrameLayout(getActivity());
            box.setPadding(pad, 0, pad, 0);
            box.addView(bar);
            dialog = new AlertDialog.Builder(getActivity())
                .setTitle("Vydin " + version)
                .setMessage(t("正在连接…", "Connecting…"))
                .setView(box)
                .setNegativeButton(t("取消", "Cancel"), (d, w) -> cancelled = true)
                .setOnCancelListener(d -> cancelled = true)
                .show();
            new Thread(() -> fetch(call, version), "VydinUpdater").start();
        });
    }

    private void progress(int percent, String message) {
        getActivity().runOnUiThread(() -> {
            if (destroyed || cancelled || dialog == null) return;
            dialog.setMessage(message);
            bar.setIndeterminate(percent < 0);
            if (percent >= 0) bar.setProgress(percent);
        });
    }

    private void transfer(String url, OutputStream out, int limit, MessageDigest digest) throws Exception {
        HttpsURLConnection http = (HttpsURLConnection)new URL(url).openConnection();
        try {
            http.setConnectTimeout(15000);
            http.setReadTimeout(20000);
            http.setUseCaches(false);
            http.setRequestProperty("Accept-Encoding", "identity");
            if (http.getResponseCode() != 200) throw new IOException();
            int total = http.getContentLength();
            if (total > limit) throw new IOException();
            try (InputStream in = http.getInputStream()) {
                byte[] buf = new byte[32768];
                int n, done = 0, last = -2;
                while ((n = in.read(buf)) != -1) {
                    done += n;
                    if (cancelled || destroyed || done > limit) throw new IOException();
                    out.write(buf, 0, n);
                    if (digest == null) continue;
                    digest.update(buf, 0, n);
                    int p = total > 0 ? (int)(100L * done / total) : -1;
                    if (p != last) {
                        progress(p, t("正在下载", "Downloading") + (p < 0 ? "…" : " " + p + "%"));
                        last = p;
                    }
                }
                if (done == 0 || (total >= 0 && done != total)) throw new IOException();
            }
        } finally { http.disconnect(); }
    }

    @SuppressWarnings("deprecation")
    private void fetch(PluginCall call, String version) {
        String name = "Vydin-v" + version + ".apk";
        String url = "https://github.com/Vydin-Group/Vydin/releases/download/v" + version + "/" + name;
        File dir = new File(getContext().getCacheDir(), "vydin-updates");
        File file = new File(dir, name);
        String error = t("下载失败，请检查网络后重试", "Download failed. Check your connection and retry.");
        try {
            if (!dir.isDirectory() && !dir.mkdirs()) throw new IOException();
            File[] old = dir.listFiles();
            if (old != null) for (File f : old) if (f.getName().endsWith(".apk")) f.delete();
            ByteArrayOutputStream checksum = new ByteArrayOutputStream();
            transfer(url + ".sha256", checksum, 1024, null);
            if (cancelled || destroyed) throw new IOException();
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            try (OutputStream out = new FileOutputStream(file)) {
                transfer(url, out, 128 * 1024 * 1024, digest);
            }
            progress(100, t("正在校验安装包…", "Verifying update…"));
            error = t("安装包校验失败，已停止安装", "Update verification failed. Installation stopped.");
            StringBuilder hex = new StringBuilder();
            for (byte b : digest.digest()) hex.append(String.format(java.util.Locale.ROOT, "%02x", b & 255));
            if (!checksum.toString("UTF-8").trim().equalsIgnoreCase(hex + "  " + name)) throw new IOException();
            PackageManager pm = getContext().getPackageManager();
            PackageInfo next = pm.getPackageArchiveInfo(file.getPath(), PackageManager.GET_SIGNATURES);
            PackageInfo self = pm.getPackageInfo(getContext().getPackageName(), PackageManager.GET_SIGNATURES);
            if (next == null || !self.packageName.equals(next.packageName) || !version.equals(next.versionName)
                || next.versionCode <= self.versionCode || next.signatures == null || next.signatures.length == 0
                || !Arrays.equals(self.signatures, next.signatures)) throw new IOException();
            error = null;
        } catch (Exception ignored) { file.delete(); }
        final String failure = error;
        if (destroyed) return;
        getActivity().runOnUiThread(() -> {
            if (destroyed) return;
            dialog.dismiss();
            dialog = null;
            if (cancelled || failure != null) {
                file.delete();
                busy = false;
                if (cancelled) call.resolve(); else call.reject(failure);
                return;
            }
            apk = file;
            try {
                if (!allowed()) {
                    Intent settings = new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                        Uri.parse("package:" + getContext().getPackageName()));
                    startActivityForResult(call, settings, "permissionResult");
                } else install(call);
            } catch (Exception e) {
                busy = false;
                call.reject(t("请在系统设置中允许 Vydin 安装应用", "Allow Vydin to install apps in system settings."));
            }
        });
    }

    private boolean allowed() {
        return Build.VERSION.SDK_INT < 26 || getContext().getPackageManager().canRequestPackageInstalls();
    }

    @ActivityCallback
    private void permissionResult(PluginCall call, ActivityResult result) {
        if (call == null) { busy = false; return; }
        if (!allowed()) {
            busy = false;
            call.reject(t("未授权安装，已取消更新", "Update cancelled. Installation permission was not granted."));
            return;
        }
        install(call);
    }

    private void install(PluginCall call) {
        try {
            Uri uri = FileProvider.getUriForFile(getContext(), getContext().getPackageName() + ".fileprovider", apk);
            Intent intent = new Intent(Intent.ACTION_VIEW)
                .setDataAndType(uri, "application/vnd.android.package-archive")
                .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            getActivity().startActivity(intent);
            call.resolve();
        } catch (Exception e) {
            call.reject(t("无法打开系统安装程序，请重试", "Could not open the system installer. Please retry."));
        } finally { busy = false; }
    }

    @Override protected void handleOnDestroy() {
        destroyed = true;
        if (dialog != null) dialog.dismiss();
        super.handleOnDestroy();
    }
}
