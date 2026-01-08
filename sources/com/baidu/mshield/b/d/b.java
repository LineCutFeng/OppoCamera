package com.baidu.mshield.b.d;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.baidu.mshield.ac.F;
import com.baidu.mshield.b.a.c;
import com.baidu.mshield.b.a.d;
import com.baidu.mshield.b.a.g;
import com.baidu.mshield.b.f.e;
import com.google.common.net.HttpHeaders;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.oplus.aiunit.vision.k73;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: HttpUtil.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, SSLSocketFactory> f962a = new HashMap();
    public Context b;
    public HttpURLConnection d;
    public String e;
    public String f;
    public String g;
    public byte[] c = new byte[1024];
    public int h = CloudConfigCtrl.MIN_UPDATE_INTERVAL;
    public int i = CloudConfigCtrl.MIN_UPDATE_INTERVAL;
    public boolean j = false;
    public boolean k = false;
    public String l = "";

    /* compiled from: HttpUtil.java */
    /* loaded from: classes.dex */
    public class a implements HostnameVerifier {
        public a(b bVar) {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            if ("mshield.baidu.com".equals(str)) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: HttpUtil.java */
    /* renamed from: com.baidu.mshield.b.d.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0036b implements X509TrustManager {

        /* renamed from: a  reason: collision with root package name */
        public X509TrustManager f963a;
        public X509TrustManagerExtensions b = null;
        public String c;

        public C0036b(b bVar, X509TrustManager x509TrustManager, String str) {
            this.f963a = x509TrustManager;
            this.c = str;
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            this.f963a.checkClientTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            com.baidu.mshield.b.c.a.b("... checkServerTrusted ...");
            try {
                com.baidu.mshield.b.c.a.b("checkServerTrusted host=" + this.c);
                if (this.b == null) {
                    this.b = new X509TrustManagerExtensions(this.f963a);
                }
                this.b.checkServerTrusted(x509CertificateArr, str, this.c);
            } catch (Throwable th) {
                com.baidu.mshield.b.c.a.b("... checkServerTrusted .error ...");
                com.baidu.mshield.b.c.a.a(th);
                for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
                    if ((th2 instanceof CertificateExpiredException) || (th2 instanceof CertificateNotYetValidException)) {
                        return;
                    }
                }
                if (th instanceof CertificateException) {
                    com.baidu.mshield.b.c.a.b("  throw e;");
                    throw th;
                } else {
                    com.baidu.mshield.b.c.a.b("  throw new CertificateException();...");
                    throw new CertificateException();
                }
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return this.f963a.getAcceptedIssuers();
        }
    }

    public b(Context context, Handler handler) {
        this.b = context.getApplicationContext();
    }

    public final void a(String str, String str2) {
        this.e = str;
        this.f = str2;
        try {
            this.l = new URL(str2).getHost();
        } catch (MalformedURLException e) {
            com.baidu.mshield.b.c.a.a(e);
        }
    }

    public final String b() {
        try {
            Method declaredMethod = F.class.getDeclaredMethod("getInstance", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            Method declaredMethod2 = F.class.getDeclaredMethod("gzd", Context.class);
            declaredMethod2.setAccessible(true);
            return (String) declaredMethod2.invoke(invoke, this.b);
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return "";
        }
    }

    public final InputStream c(String str, String str2) {
        if (d.b(this.b)) {
            HttpURLConnection a2 = a((Map<String, String>) null, str2);
            this.d = a2;
            if (a2 == null || a2.getResponseCode() != 200) {
                return null;
            }
            if (str == null) {
                if ("gzip".equalsIgnoreCase(this.d.getContentEncoding())) {
                    this.j = true;
                } else {
                    this.j = false;
                }
                return this.d.getInputStream();
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.d.getOutputStream());
            bufferedOutputStream.write(c.a(str.getBytes()));
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            if ("gzip".equalsIgnoreCase(this.d.getContentEncoding())) {
                this.j = true;
            } else {
                this.j = false;
            }
            return this.d.getInputStream();
        }
        throw new NetworkErrorException("requestFromServerStream no network");
    }

    public final void a(HttpsURLConnection httpsURLConnection, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.l = str;
            }
            Map<String, SSLSocketFactory> map = f962a;
            SSLSocketFactory sSLSocketFactory = map.get(this.l);
            if (sSLSocketFactory != null) {
                httpsURLConnection.setHostnameVerifier(org.apache.http.conn.ssl.SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
                return;
            }
            SSLContext instance = SSLContext.getInstance("TLS");
            TrustManagerFactory instance2 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance2.init((KeyStore) null);
            TrustManager[] trustManagers = instance2.getTrustManagers();
            if (trustManagers.length >= 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    instance.init(null, new TrustManager[]{new C0036b(this, (X509TrustManager) trustManager, this.l)}, new SecureRandom());
                    SSLSocketFactory socketFactory = instance.getSocketFactory();
                    if (!TextUtils.isEmpty(this.l)) {
                        map.put(this.l, socketFactory);
                        httpsURLConnection.setHostnameVerifier(new a(this));
                    } else {
                        httpsURLConnection.setHostnameVerifier(org.apache.http.conn.ssl.SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                    }
                    httpsURLConnection.setSSLSocketFactory(socketFactory);
                    return;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
        }
    }

    public final String b(InputStream inputStream) {
        byte[] a2;
        if (inputStream == null || (a2 = a(inputStream)) == null) {
            return null;
        }
        if (this.j) {
            a2 = c.b(a2);
        }
        if (a2 == null) {
            return null;
        }
        return new String(a2);
    }

    public String b(String str, String str2) {
        Throwable th;
        InputStream inputStream;
        try {
            d.b();
            try {
                a("GET", str);
                inputStream = c(null, str2);
                if (inputStream == null) {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    HttpURLConnection httpURLConnection = this.d;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        this.d = null;
                    }
                    d.a();
                    return null;
                }
                try {
                    String b = b(inputStream);
                    inputStream.close();
                    HttpURLConnection httpURLConnection2 = this.d;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                        this.d = null;
                    }
                    d.a();
                    return b;
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    HttpURLConnection httpURLConnection3 = this.d;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                        this.d = null;
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
        }
    }

    public final HttpURLConnection a(Map<String, String> map, String str) {
        int i;
        HttpURLConnection httpURLConnection = null;
        String str2 = null;
        httpURLConnection = null;
        if (this.k) {
            return null;
        }
        if (!TextUtils.isEmpty(this.e) && !TextUtils.isEmpty(this.f)) {
            if (!this.e.equals("POST") && !this.e.equals("GET")) {
                this.e = "POST";
            }
            URL url = new URL(this.f);
            if (!d.c(this.b)) {
                str2 = System.getProperties().getProperty("http.proxyHost");
                String property = System.getProperties().getProperty("http.proxyPort");
                if (!TextUtils.isEmpty(property)) {
                    try {
                        i = Integer.parseInt(property);
                    } catch (Throwable unused) {
                        i = -1;
                    }
                }
                i = -1;
            } else {
                i = 80;
            }
            if (str2 == null || i <= 0) {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(str2, i)));
            }
            if (ProxyConfig.MATCH_HTTPS.equals(url.getProtocol())) {
                a((HttpsURLConnection) httpURLConnection, str);
            }
            httpURLConnection.setRequestMethod(this.e);
            httpURLConnection.setDoInput(true);
            if ("POST".equals(this.e)) {
                httpURLConnection.setDoOutput(true);
            }
            this.g = e.a(b());
            com.baidu.mshield.b.c.a.a("sdkhttputilcuid====" + this.g);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setConnectTimeout(this.h);
            httpURLConnection.setReadTimeout(this.i);
            httpURLConnection.setRequestProperty("x-device-id", this.g);
            String str3 = com.baidu.mshield.b.a.a.f957a;
            String a2 = d.a(this.b);
            if (!TextUtils.isEmpty(str)) {
                httpURLConnection.setRequestProperty(HttpHeaders.HOST, str);
            }
            String b = k73.b("mshield/", str3, "/", a2, "/4.2.6");
            com.baidu.mshield.b.c.a.a("useragent==" + b);
            httpURLConnection.setRequestProperty(HttpHeaders.USER_AGENT, b);
            httpURLConnection.setRequestProperty(HttpHeaders.PRAGMA, "no-cache");
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, "*/*");
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, "gzip");
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, Locale.getDefault().getLanguage());
            httpURLConnection.setRequestProperty("x-sdk-ver", "mshield/4.2.6");
            httpURLConnection.setRequestProperty("x-plu-ver", "x0/4.2.6");
            httpURLConnection.setRequestProperty("x-app-ver", this.b.getPackageName() + "/" + a2);
            StringBuilder sb = new StringBuilder("android/");
            sb.append(g.b());
            httpURLConnection.setRequestProperty("x-sys-ver", sb.toString());
            httpURLConnection.setRequestProperty("x-sys-dev", g.a(this.b) + "/" + g.a());
            httpURLConnection.setRequestProperty("x-api-ver", String.valueOf(Build.VERSION.SDK_INT));
            if (map != null) {
                for (String str4 : map.keySet()) {
                    httpURLConnection.setRequestProperty(str4, map.get(str4));
                }
            }
        }
        return httpURLConnection;
    }

    public String a(String str) {
        return b(str, "");
    }

    public String a(String str, byte[] bArr) {
        return a(str, "", bArr);
    }

    public String a(String str, String str2, byte[] bArr) {
        Throwable th;
        InputStream inputStream;
        d.b();
        try {
            a("POST", str);
            try {
                inputStream = a(bArr, str2);
                if (inputStream == null) {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    HttpURLConnection httpURLConnection = this.d;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        this.d = null;
                    }
                    return null;
                }
                try {
                    String b = b(inputStream);
                    inputStream.close();
                    HttpURLConnection httpURLConnection2 = this.d;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                        this.d = null;
                    }
                    return b;
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    HttpURLConnection httpURLConnection3 = this.d;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                        this.d = null;
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
        } finally {
            d.a();
        }
    }

    public final InputStream a(byte[] bArr, String str) {
        if (d.b(this.b)) {
            HttpURLConnection a2 = a((Map<String, String>) null, str);
            this.d = a2;
            if (a2 == null) {
                return null;
            }
            if (bArr == null) {
                if ("gzip".equalsIgnoreCase(a2.getContentEncoding())) {
                    this.j = true;
                } else {
                    this.j = false;
                }
                return this.d.getInputStream();
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.d.getOutputStream());
            bufferedOutputStream.write(bArr);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            int responseCode = this.d.getResponseCode();
            try {
                com.baidu.mshield.b.c.a.b("httpcode:" + responseCode);
                com.baidu.mshield.b.c.a.b("httpcontent:" + this.d.getContent());
                com.baidu.mshield.b.c.a.b("httpresponse:" + this.d.getResponseMessage());
            } catch (Throwable th) {
                com.baidu.mshield.b.c.a.a(th);
            }
            if ("gzip".equalsIgnoreCase(this.d.getContentEncoding())) {
                this.j = true;
            } else {
                this.j = false;
            }
            if (responseCode == 200) {
                return this.d.getInputStream();
            }
            throw new c(responseCode);
        }
        throw new NetworkErrorException("requestFromServerStreamByte no network");
    }

    public final byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = inputStream.read(this.c);
            if (read != -1) {
                byteArrayOutputStream.write(this.c, 0, read);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
        }
    }

    public String a() {
        return this.g;
    }
}
