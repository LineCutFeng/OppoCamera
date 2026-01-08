package com.baidu.mapsdkplatform.comapi.a.a;

import android.content.Context;
import android.os.Build;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comapi.util.e;
import com.baidu.mapsdkplatform.comapi.util.f;
import com.baidu.mapsdkplatform.comjni.util.JNIHandler;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.zm7;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.zip.GZIPOutputStream;

/* compiled from: NativeCrashUtil.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static String f878a = "";
    private static String b = "";
    private static String c = "";
    private Context d;

    /* compiled from: NativeCrashUtil.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            File[] listFiles;
            if (e.b().a() != null) {
                File file = new File(b.f878a);
                if (!(!file.exists() || (listFiles = file.listFiles()) == null || listFiles.length == 0)) {
                    try {
                        Arrays.sort(listFiles, new c());
                    } catch (Exception unused) {
                    }
                    int length = listFiles.length;
                    if (length > 10) {
                        length = 10;
                    }
                    for (int i = 0; i < length; i++) {
                        File file2 = listFiles[i];
                        if (!file2.isDirectory() && file2.exists() && file2.isFile() && file2.getName().contains(b.b)) {
                            if (file2.getName().endsWith(".txt")) {
                                b.this.b(file2);
                            } else if (file2.getName().endsWith(".zip") && file2.exists()) {
                                b.this.b(file2);
                            }
                        }
                    }
                    if (listFiles.length > 10) {
                        b.this.a(listFiles);
                    }
                }
            }
        }
    }

    /* compiled from: NativeCrashUtil.java */
    /* renamed from: com.baidu.mapsdkplatform.comapi.a.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0025b {

        /* renamed from: a  reason: collision with root package name */
        private static final b f880a = new b();
    }

    public static b c() {
        return C0025b.f880a;
    }

    private void d() {
        File filesDir;
        Context context = this.d;
        if (context != null && (filesDir = context.getFilesDir()) != null) {
            String path = filesDir.getPath();
            if (!path.isEmpty()) {
                String a2 = vdo.a(wdo.a(path), File.separator, "crash");
                File file = new File(a2);
                if (file.exists()) {
                    f878a = a2;
                } else if (file.mkdir()) {
                    f878a = a2;
                } else {
                    f878a = path;
                }
            }
        }
    }

    private HttpURLConnection e() {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://api.map.baidu.com/lbs_sdkcc/report").openConnection();
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, "keep-alive");
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "multipart/form-data; boundary=bd_map_sdk_cc");
            httpURLConnection.setRequestProperty(HttpHeaders.CACHE_CONTROL, "no-cache");
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
            httpURLConnection.setConnectTimeout(10000);
            return httpURLConnection;
        } catch (Exception unused) {
            return null;
        }
    }

    private void f() {
        String str;
        String str2 = f878a;
        if (str2 != null && !str2.isEmpty() && (str = b) != null && !str.isEmpty()) {
            String str3 = f878a + File.separator + b;
            a.a().a(str3);
            JNIHandler.registerNativeHandler(str3);
        }
    }

    private void g() {
        if (NetworkUtil.isNetworkAvailable(this.d)) {
            new Thread(new a()).start();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean b(java.io.File r10) {
        /*
        // Method dump skipped, instructions count: 296
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapsdkplatform.comapi.a.a.b.b(java.io.File):boolean");
    }

    public void a(Context context) {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            c = strArr[0];
        }
        this.d = context;
        String g = f.g();
        if (!g.isEmpty()) {
            if (g.contains("_")) {
                g = g.replaceAll("_", "");
            }
            StringBuilder b2 = zm7.b(g, "_");
            b2.append(f.o());
            b2.append("_");
            b = b2.toString();
            d();
            f();
            g();
        }
    }

    public void a(String str, String str2) {
        JNIHandler.addLog(str, str2);
    }

    /* access modifiers changed from: private */
    public void a(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length - 10; i++) {
            int i2 = i + 10;
            File file = fileArr[i2];
            if (file != null && file.exists()) {
                fileArr[i2].delete();
            }
        }
    }

    private StringBuilder a(File file) {
        String[] split = file.getName().substring(0, file.getName().length() - 4).split("_");
        StringBuilder a2 = wdo.a("--bd_map_sdk_cc\r\nContent-Disposition: form-data; name=\"phoneinfo\"\r\n\r\n");
        a2.append(URLDecoder.decode(SyncSysInfo.getPhoneInfo() + "&abi=" + c));
        a2.append("\r\n--bd_map_sdk_cc\r\n");
        String str = split[0];
        if (str != null && !str.isEmpty()) {
            a2.append("Content-Disposition: form-data; name=\"packname\"\r\n\r\n");
            a2.append(split[0]);
            a2.append("\r\n--bd_map_sdk_cc\r\n");
        }
        String str2 = split[1];
        if (str2 != null && !str2.isEmpty()) {
            a2.append("Content-Disposition: form-data; name=\"version\"\r\n\r\n");
            a2.append(split[1]);
            a2.append("\r\n--bd_map_sdk_cc\r\n");
        }
        String str3 = split[2];
        if (str3 != null && !str3.isEmpty()) {
            a2.append("Content-Disposition: form-data; name=\"timestamp\"\r\n\r\n");
            a2.append(split[2]);
            a2.append("\r\n--bd_map_sdk_cc\r\n");
        }
        a2.append("Content-Disposition: form-data; name=\"os\"\r\n\r\nandroid\r\n--bd_map_sdk_cc\r\n");
        return a2;
    }

    private byte[] a(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        a(byteArrayInputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.flush();
        byteArrayOutputStream.close();
        byteArrayInputStream.close();
        return byteArray;
    }

    private void a(InputStream inputStream, OutputStream outputStream) {
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, 1024);
            if (read != -1) {
                gZIPOutputStream.write(bArr, 0, read);
            } else {
                gZIPOutputStream.flush();
                gZIPOutputStream.close();
                try {
                    outputStream.close();
                    inputStream.close();
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }
}
