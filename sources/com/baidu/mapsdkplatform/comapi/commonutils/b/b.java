package com.baidu.mapsdkplatform.comapi.commonutils.b;

import com.baidu.mapsdkplatform.comapi.commonutils.b.c;
import java.io.File;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* compiled from: FileDownloadThread.java */
/* loaded from: classes.dex */
public class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private String f904a;
    private File b;
    private a c;
    private c.AbstractC0028c d;
    private volatile boolean e = false;

    /* compiled from: FileDownloadThread.java */
    /* loaded from: classes.dex */
    public static class a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public b(String str, File file, a aVar, c.AbstractC0028c cVar) {
        this.f904a = str;
        this.b = file;
        this.c = aVar;
        this.d = cVar;
    }

    public boolean a() {
        return this.e;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:58:0x0090 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x00a5 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:52:0x0067 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.RandomAccessFile, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // java.lang.Runnable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r6 = this;
            java.lang.String r0 = "bytes="
            r1 = 0
            r2 = 0
            java.net.URL r3 = new java.net.URL     // Catch: Exception -> 0x00a4, all -> 0x00a1
            java.lang.String r4 = r6.f904a     // Catch: Exception -> 0x00a4, all -> 0x00a1
            r3.<init>(r4)     // Catch: Exception -> 0x00a4, all -> 0x00a1
            boolean r4 = com.baidu.mapapi.http.HttpClient.isHttpsEnable     // Catch: Exception -> 0x00a4, all -> 0x00a1
            if (r4 == 0) goto L_0x001e
            java.net.URLConnection r3 = r3.openConnection()     // Catch: Exception -> 0x00a4, all -> 0x00a1
            javax.net.ssl.HttpsURLConnection r3 = (javax.net.ssl.HttpsURLConnection) r3     // Catch: Exception -> 0x00a4, all -> 0x00a1
            com.baidu.mapsdkplatform.comapi.commonutils.b.b$a r4 = new com.baidu.mapsdkplatform.comapi.commonutils.b.b$a     // Catch: Exception -> 0x00a4, all -> 0x00a1
            r4.<init>()     // Catch: Exception -> 0x00a4, all -> 0x00a1
            r3.setHostnameVerifier(r4)     // Catch: Exception -> 0x00a4, all -> 0x00a1
            goto L_0x0024
        L_0x001e:
            java.net.URLConnection r3 = r3.openConnection()     // Catch: Exception -> 0x00a4, all -> 0x00a1
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch: Exception -> 0x00a4, all -> 0x00a1
        L_0x0024:
            java.lang.String r4 = "GET"
            r3.setRequestMethod(r4)     // Catch: Exception -> 0x00a4, all -> 0x00a1
            r4 = 10000(0x2710, float:1.4013E-41)
            r3.setConnectTimeout(r4)     // Catch: Exception -> 0x00a4, all -> 0x00a1
            r3.setReadTimeout(r4)     // Catch: Exception -> 0x00a4, all -> 0x00a1
            java.lang.String r4 = "Range"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: Exception -> 0x00a4, all -> 0x00a1
            r5.<init>(r0)     // Catch: Exception -> 0x00a4, all -> 0x00a1
            com.baidu.mapsdkplatform.comapi.commonutils.b.a r0 = r6.c     // Catch: Exception -> 0x00a4, all -> 0x00a1
            int r0 = r0.b()     // Catch: Exception -> 0x00a4, all -> 0x00a1
            r5.append(r0)     // Catch: Exception -> 0x00a4, all -> 0x00a1
            java.lang.String r0 = "-"
            r5.append(r0)     // Catch: Exception -> 0x00a4, all -> 0x00a1
            com.baidu.mapsdkplatform.comapi.commonutils.b.a r0 = r6.c     // Catch: Exception -> 0x00a4, all -> 0x00a1
            int r0 = r0.a()     // Catch: Exception -> 0x00a4, all -> 0x00a1
            r5.append(r0)     // Catch: Exception -> 0x00a4, all -> 0x00a1
            java.lang.String r0 = r5.toString()     // Catch: Exception -> 0x00a4, all -> 0x00a1
            r3.setRequestProperty(r4, r0)     // Catch: Exception -> 0x00a4, all -> 0x00a1
            java.lang.String r0 = "Connection"
            java.lang.String r4 = "Keep-Alive"
            r3.setRequestProperty(r0, r4)     // Catch: Exception -> 0x00a4, all -> 0x00a1
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile     // Catch: Exception -> 0x00a4, all -> 0x00a1
            java.io.File r4 = r6.b     // Catch: Exception -> 0x00a4, all -> 0x00a1
            java.lang.String r5 = "rw"
            r0.<init>(r4, r5)     // Catch: Exception -> 0x00a4, all -> 0x00a1
            com.baidu.mapsdkplatform.comapi.commonutils.b.a r4 = r6.c     // Catch: Exception -> 0x00a5, all -> 0x00c3
            int r4 = r4.b()     // Catch: Exception -> 0x00a5, all -> 0x00c3
            long r4 = (long) r4     // Catch: Exception -> 0x00a5, all -> 0x00c3
            r0.seek(r4)     // Catch: Exception -> 0x00a5, all -> 0x00c3
            int r4 = r3.getResponseCode()     // Catch: Exception -> 0x00a5, all -> 0x00c3
            r5 = 200(0xc8, float:2.8E-43)
            if (r4 == r5) goto L_0x007d
            r5 = 206(0xce, float:2.89E-43)
            if (r4 != r5) goto L_0x0090
        L_0x007d:
            r4 = 1048576(0x100000, float:1.469368E-39)
            byte[] r4 = new byte[r4]     // Catch: Exception -> 0x00a5, all -> 0x00c3
            java.io.InputStream r2 = r3.getInputStream()     // Catch: Exception -> 0x00a5, all -> 0x00c3
        L_0x0085:
            int r3 = r2.read(r4)     // Catch: Exception -> 0x00a5, all -> 0x00c3
            r5 = -1
            if (r3 == r5) goto L_0x0090
            r0.write(r4, r1, r3)     // Catch: Exception -> 0x00a5, all -> 0x00c3
            goto L_0x0085
        L_0x0090:
            r3 = 1
            r6.e = r3     // Catch: Exception -> 0x00a5, all -> 0x00c3
            if (r2 == 0) goto L_0x0098
            r2.close()     // Catch: IOException -> 0x009c
        L_0x0098:
            r0.close()     // Catch: IOException -> 0x009c
            goto L_0x00bd
        L_0x009c:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x00bd
        L_0x00a1:
            r6 = move-exception
            r0 = r2
            goto L_0x00c4
        L_0x00a4:
            r0 = r2
        L_0x00a5:
            r6.e = r1     // Catch: all -> 0x00c3
            com.baidu.mapsdkplatform.comapi.commonutils.b.c$c r1 = r6.d     // Catch: all -> 0x00c3
            r1.b(r6)     // Catch: all -> 0x00c3
            if (r2 == 0) goto L_0x00b4
            r2.close()     // Catch: IOException -> 0x00b2
            goto L_0x00b4
        L_0x00b2:
            r0 = move-exception
            goto L_0x00ba
        L_0x00b4:
            if (r0 == 0) goto L_0x00bd
            r0.close()     // Catch: IOException -> 0x00b2
            goto L_0x00bd
        L_0x00ba:
            r0.printStackTrace()
        L_0x00bd:
            com.baidu.mapsdkplatform.comapi.commonutils.b.c$c r0 = r6.d
            r0.a(r6)
            return
        L_0x00c3:
            r6 = move-exception
        L_0x00c4:
            if (r2 == 0) goto L_0x00cc
            r2.close()     // Catch: IOException -> 0x00ca
            goto L_0x00cc
        L_0x00ca:
            r0 = move-exception
            goto L_0x00d2
        L_0x00cc:
            if (r0 == 0) goto L_0x00d5
            r0.close()     // Catch: IOException -> 0x00ca
            goto L_0x00d5
        L_0x00d2:
            r0.printStackTrace()
        L_0x00d5:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapsdkplatform.comapi.commonutils.b.b.run():void");
    }
}
