package com.baidu.mapauto.auth.net;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;

/* loaded from: classes.dex */
public final class a implements com.baidu.mapauto.auth.net.base.a {
    public static final String b = "a";
    public static final /* synthetic */ boolean c = true;

    /* renamed from: a  reason: collision with root package name */
    public c f797a;

    public a() {
    }

    public a(c cVar) {
        this.f797a = cVar;
    }

    public static String a(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[8192];
            while (true) {
                int read = bufferedReader.read(cArr);
                if (read >= 0) {
                    stringWriter.write(cArr, 0, read);
                } else {
                    String stringWriter2 = stringWriter.toString();
                    bufferedReader.close();
                    return stringWriter2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0027, code lost:
        r3 = r11.b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002d, code lost:
        r8 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0033, code lost:
        if (android.text.TextUtils.isEmpty(r3) == false) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003a, code lost:
        if (r3.startsWith(androidx.webkit.ProxyConfig.MATCH_HTTPS) != false) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0040, code lost:
        if (r3.startsWith("HTTPS") == false) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0043, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0045, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0046, code lost:
        if (r3 == false) goto L_0x01b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0048, code lost:
        r12 = r11.b + r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005d, code lost:
        if ("POST".equals("GET") == false) goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0063, code lost:
        if (r13.isEmpty() != false) goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0065, code lost:
        r12 = com.oplus.tblplayer.Constants.STRING_VALUE_UNSET + r1.a(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0075, code lost:
        r0 = new java.net.URL(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x007e, code lost:
        if (r12.startsWith(androidx.webkit.ProxyConfig.MATCH_HTTPS) != false) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0084, code lost:
        if (r12.startsWith("HTTPS") == false) goto L_0x0087;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0086, code lost:
        r8 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0087, code lost:
        if (r8 == false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0089, code lost:
        r0 = (javax.net.ssl.HttpsURLConnection) r0.openConnection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008f, code lost:
        r2 = r11.d;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0091, code lost:
        if (r2 == null) goto L_0x00a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0093, code lost:
        r0.setHostnameVerifier(r2);
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0097, code lost:
        r11 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0098, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x009b, code lost:
        r0 = (java.net.HttpURLConnection) r0.openConnection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a1, code lost:
        r0.setRequestMethod("POST");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00a9, code lost:
        if ("POST".equals("POST") == false) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00ab, code lost:
        r0.setDoInput(true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00ae, code lost:
        r0.setDoOutput(true);
        r0.setReadTimeout(r11.f799a);
        r0.setConnectTimeout(5000);
        r11 = r11.c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00bd, code lost:
        if (r11 == null) goto L_0x00e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00bf, code lost:
        r0 = r11.keySet().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00cb, code lost:
        if (r0.hasNext() == false) goto L_0x00e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00cd, code lost:
        r3 = r0.next();
        r4 = r11.get(r3);
        java.util.Objects.requireNonNull(r4);
        r0.setRequestProperty(r3, r4.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00e6, code lost:
        if ("POST".equals("POST") == false) goto L_0x0100;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00ea, code lost:
        r0.setRequestProperty("content-type", "multipart/form-data; boundary=" + com.baidu.mapauto.auth.net.format.a.f801a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0100, code lost:
        r0 = com.baidu.mapauto.auth.util.LogUtil.getInstance();
        r3 = com.baidu.mapauto.auth.net.a.b;
        r0.i(r3, "请求地址: " + r12);
        com.baidu.mapauto.auth.util.LogUtil.getInstance().i(r3, "请求方式: POST");
        com.baidu.mapauto.auth.util.LogUtil.getInstance().i(r3, "请求头: " + r11);
        com.baidu.mapauto.auth.util.LogUtil.getInstance().i(r3, "请求参数: " + r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x016a, code lost:
        if ("POST".equals("POST") == false) goto L_0x018d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x016c, code lost:
        r11 = r0.getOutputStream();
        r12 = r1.a(r13);
        r13 = new java.io.DataOutputStream(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0179, code lost:
        r13.writeBytes(r12);
        r13.flush();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x017f, code lost:
        r13.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x018d, code lost:
        r0.connect();
        r11 = new com.baidu.mapauto.auth.net.b();
        r12 = r0.getResponseCode();
        r11.f798a = java.lang.Integer.valueOf(r12);
        r11.b = r0.getResponseMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x01a7, code lost:
        if (r12 != 200) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x01a9, code lost:
        r11.c = a(r0.getInputStream());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01b3, code lost:
        r0.disconnect();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01b6, code lost:
        return r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x01be, code lost:
        throw new java.lang.IllegalArgumentException("net config 检验失败");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01c8, code lost:
        if (r2 != null) goto L_0x01ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01ca, code lost:
        r2.disconnect();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01cd, code lost:
        throw r11;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.baidu.mapauto.auth.net.b a(java.lang.String r12, java.util.HashMap r13) {
        /*
        // Method dump skipped, instructions count: 462
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapauto.auth.net.a.a(java.lang.String, java.util.HashMap):com.baidu.mapauto.auth.net.b");
    }
}
