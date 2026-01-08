package com.baidu.mapsdkplatform.comapi.commonutils.b;

import android.text.TextUtils;
import com.baidu.mapapi.http.HttpClient;
import com.google.common.net.HttpHeaders;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* compiled from: FileDownloadUtil.java */
/* loaded from: classes.dex */
public class c {
    private d d;
    private int b = 1;
    private List<b> c = new LinkedList();

    /* renamed from: a  reason: collision with root package name */
    private ExecutorService f905a = Executors.newCachedThreadPool();

    /* compiled from: FileDownloadUtil.java */
    /* loaded from: classes.dex */
    public class b implements AbstractC0028c {

        /* renamed from: a  reason: collision with root package name */
        private File f906a;

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.b.c.AbstractC0028c
        public void a(b bVar) {
            if (c.this.c != null && c.this.c.size() != 0 && bVar != null && bVar.a() && c.this.c != null) {
                c.this.c.remove(bVar);
                if (c.this.c.size() == 0) {
                    c.this.d.a(this.f906a);
                }
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.b.c.AbstractC0028c
        public void b(b bVar) {
            if (c.this.c != null && c.this.c.size() != 0 && bVar != null) {
                c.this.c.clear();
                if (c.this.d != null) {
                    c.this.d.a();
                }
            }
        }

        private b(File file) {
            this.f906a = file;
        }
    }

    /* compiled from: FileDownloadUtil.java */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0028c {
        void a(b bVar);

        void b(b bVar);
    }

    /* compiled from: FileDownloadUtil.java */
    /* loaded from: classes.dex */
    public interface d {
        void a();

        void a(File file);
    }

    /* compiled from: FileDownloadUtil.java */
    /* loaded from: classes.dex */
    public static class e implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public void a(String str, String str2, String str3, int i, d dVar) {
        if (i > 0 && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            this.b = i;
            this.d = dVar;
            a(str, str2, str3);
        }
    }

    private void a(String str, String str2, String str3) {
        String headerField;
        File file = new File(str2);
        if (file.exists() || file.mkdirs()) {
            HttpURLConnection a2 = a(str);
            if (a2 != null) {
                try {
                    if (a2.getResponseCode() == 200) {
                        int contentLength = a2.getContentLength();
                        if (contentLength <= 0) {
                            throw new RuntimeException("unKnow file length");
                        } else if (str3 != null || ((headerField = a2.getHeaderField(HttpHeaders.CONTENT_DISPOSITION)) != null && headerField.length() != 0 && (str3 = URLDecoder.decode(headerField.substring(headerField.indexOf("filename=") + 9), "UTF-8")) != null && str3.length() != 0)) {
                            File file2 = new File(file, str3);
                            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                            randomAccessFile.setLength((long) contentLength);
                            randomAccessFile.close();
                            a2.disconnect();
                            int i = this.b;
                            int i2 = contentLength % i;
                            int i3 = contentLength / i;
                            if (i2 != 0) {
                                i3++;
                            }
                            a(str, file2, i3, contentLength);
                            return;
                        } else {
                            return;
                        }
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            throw new RuntimeException("server no response.");
        }
    }

    private void a(String str, File file, int i, int i2) {
        if (!TextUtils.isEmpty(str) && file != null && i > 0 && i2 > 0) {
            int i3 = 0;
            while (i3 < this.b) {
                int i4 = i3 + 1;
                a aVar = new a(i3, i3 * i, (i4 * i) - 1);
                if (i3 == this.b - 1) {
                    aVar.a(i2);
                }
                b bVar = new b(str, file, aVar, new b(file));
                List<b> list = this.c;
                if (list != null) {
                    list.add(bVar);
                }
                ExecutorService executorService = this.f905a;
                if (executorService != null && !executorService.isShutdown()) {
                    this.f905a.submit(bVar);
                }
                i3 = i4;
            }
        }
    }

    private HttpURLConnection a(String str) {
        HttpsURLConnection httpsURLConnection;
        try {
            URL url = new URL(str);
            if (HttpClient.isHttpsEnable) {
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
                httpsURLConnection2.setHostnameVerifier(new e());
                httpsURLConnection = httpsURLConnection2;
            } else {
                httpsURLConnection = (HttpURLConnection) url.openConnection();
            }
            httpsURLConnection.setConnectTimeout(5000);
            httpsURLConnection.setRequestMethod("GET");
            httpsURLConnection.connect();
            return httpsURLConnection;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
