package com.heytap.usercenter.accountsdk.http;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.mz4;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import com.platform.usercenter.tools.log.UCLogUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* compiled from: UCHttpHelper.java */
/* loaded from: classes6.dex */
public class b {
    private static void a(String str) {
        UCLogUtil.i("UCHttpHelper " + str);
    }

    public static byte[] b(String str, String str2, Map<String, String> map) {
        HttpURLConnection a2;
        if (TextUtils.isEmpty(str) || (a2 = a("POST", str, map)) == null) {
            return null;
        }
        a(str2, a2);
        return a(a2);
    }

    public static byte[] a(String str, Map<String, String> map) {
        HttpURLConnection a2;
        if (!TextUtils.isEmpty(str) && (a2 = a("GET", str, map)) != null) {
            return a(a2);
        }
        return null;
    }

    private static final byte[] a(HttpURLConnection httpURLConnection) {
        httpURLConnection.connect();
        if (httpURLConnection.getResponseCode() != 200) {
            a("HTTP code: " + httpURLConnection.getResponseCode() + ", url = " + httpURLConnection.getURL());
            return null;
        }
        InputStream b = b(httpURLConnection);
        try {
            return a(b);
        } finally {
            if (b != null) {
                try {
                    b.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    private static InputStream b(HttpURLConnection httpURLConnection) {
        String contentEncoding = httpURLConnection.getContentEncoding();
        if (contentEncoding == null || !contentEncoding.contains("gzip")) {
            return httpURLConnection.getInputStream();
        }
        return new GZIPInputStream(httpURLConnection.getInputStream());
    }

    private static final byte[] a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr, 0, 4096);
            if (read <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    private static void a(String str, HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            PrintWriter printWriter = new PrintWriter(httpURLConnection.getOutputStream());
            if (!TextUtils.isEmpty(str)) {
                printWriter.print(str);
            }
            printWriter.flush();
            printWriter.close();
        }
    }

    private static final HttpURLConnection a(String str, String str2, Map<String, String> map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            a("request url: " + str2);
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, "*/*");
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, "zh-cn");
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, UCHeaderHelperV2.UTF_8);
            httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, HttpHeaders.KEEP_ALIVE);
            if (map != null) {
                for (String str3 : map.keySet()) {
                    httpURLConnection.setRequestProperty(str3, map.get(str3));
                }
            }
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setRequestMethod(str);
            return httpURLConnection;
        } catch (MalformedURLException e) {
            a("error: " + e.getMessage());
            return null;
        } catch (IOException e2) {
            a("error: " + e2.getMessage());
            return null;
        } catch (Exception e3) {
            a(mz4.b(e3, new StringBuilder("error: ")));
            return null;
        }
    }
}
