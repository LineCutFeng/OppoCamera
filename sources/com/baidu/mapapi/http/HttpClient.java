package com.baidu.mapapi.http;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.common.Logger;
import com.baidu.mapapi.http.wrapper.FileWrapper;
import com.baidu.mapsdkplatform.comapi.util.f;
import com.google.common.net.HttpHeaders;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* loaded from: classes.dex */
public class HttpClient {
    public static final String BOUNDRYSTR = "bd_map_sdk_cc";
    public static final String ENDFLAG = "--";
    public static final String FILE_TEMPLATE = "Content-Disposition: form-data; name=\"%s\"; filename=\"%s\"";
    public static final String NEWLINE = "\r\n";
    public static final String PARAM_TEMPLATE = "Content-Disposition: form-data; name=\"%s\"";
    public static boolean isHttpsEnable = true;
    private HttpURLConnection c;
    private final String f;
    private ProtoResultCallback g;
    private HttpHeader h;

    /* renamed from: a  reason: collision with root package name */
    private String f596a = null;
    private String b = null;
    private int d = 10000;
    private int e = 10000;

    /* loaded from: classes.dex */
    public static class HttpHeader {

        /* renamed from: a  reason: collision with root package name */
        private String f597a;
        private String b;
        private String c;
        private String d;
        private Map<String, Object> e;

        public HttpHeader() {
        }

        public String getAccept() {
            return this.d;
        }

        public String getCharset() {
            return this.b;
        }

        public String getConnection() {
            return this.f597a;
        }

        public String getContentType() {
            return this.c;
        }

        public Map<String, Object> getCustom() {
            return this.e;
        }

        public HttpHeader setAccept(String str) {
            this.d = str;
            return this;
        }

        public HttpHeader setCharset(String str) {
            this.b = str;
            return this;
        }

        public HttpHeader setConnection(String str) {
            this.f597a = str;
            return this;
        }

        public HttpHeader setContentType(String str) {
            this.c = str;
            return this;
        }

        public HttpHeader setCustom(Map<String, Object> map) {
            this.e = map;
            return this;
        }

        public HttpHeader(String str, String str2, String str3, String str4) {
            this.f597a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
        }
    }

    /* loaded from: classes.dex */
    public enum HttpStateError {
        NO_ERROR,
        NETWORK_ERROR,
        INNER_ERROR,
        REQUEST_ERROR,
        SERVER_ERROR
    }

    /* loaded from: classes.dex */
    public static abstract class ProtoResultCallback {
        public abstract void onFailed(HttpStateError httpStateError);

        public abstract void onSuccess(String str);
    }

    /* loaded from: classes.dex */
    public static class b implements HostnameVerifier {
        private b() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public HttpClient(String str) {
        this.f = str;
    }

    private HttpURLConnection a() {
        HttpsURLConnection httpsURLConnection;
        try {
            URL url = new URL(this.f596a);
            if (isHttpsEnable) {
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
                httpsURLConnection2.setHostnameVerifier(new b());
                httpsURLConnection = httpsURLConnection2;
            } else {
                httpsURLConnection = (HttpURLConnection) url.openConnection();
            }
            httpsURLConnection.setRequestMethod(this.f);
            httpsURLConnection.setDoOutput(!"GET".equalsIgnoreCase(this.f));
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setConnectTimeout(this.d);
            httpsURLConnection.setReadTimeout(this.e);
            a(httpsURLConnection);
            return httpsURLConnection;
        } catch (Exception e) {
            Log.e("HttpClient", "url connect failed");
            if (Logger.debugEnable()) {
                e.printStackTrace();
            } else {
                Logger.logW("HttpClient", e.getMessage());
            }
            return null;
        }
    }

    public static String getAuthToken() {
        return f.F;
    }

    public static String getPhoneInfo() {
        return f.h();
    }

    public static Map<String, String> getPhoneInfoRaw() {
        return f.j();
    }

    public boolean checkNetwork() {
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) JNIInitializer.getCachedContext().getSystemService("connectivity");
            if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
                return false;
            }
            if (networkCapabilities.hasCapability(12)) {
                return true;
            }
            return false;
        } catch (Exception e) {
            if (Logger.debugEnable()) {
                e.printStackTrace();
            } else {
                Logger.logW("HttpClient", e.getMessage());
            }
            e.printStackTrace();
            return false;
        }
    }

    public void request(String str) {
        request(str, null, null, null);
    }

    public void setHeader(HttpHeader httpHeader) {
        this.h = httpHeader;
    }

    public void setMaxTimeOut(int i) {
        this.d = i;
    }

    public void setReadTimeOut(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v13, resolved type: java.lang.StringBuilder */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: java.lang.StringBuilder */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x018f A[Catch: Exception -> 0x0193, TryCatch #5 {Exception -> 0x0193, blocks: (B:28:0x006f, B:40:0x00af, B:41:0x00b5, B:43:0x00b9, B:69:0x012b, B:71:0x012f, B:90:0x016f, B:91:0x0175, B:93:0x0179, B:99:0x0185, B:100:0x018b, B:102:0x018f, B:103:0x0192), top: B:117:0x006f }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x014b A[Catch: all -> 0x017d, TryCatch #4 {all -> 0x017d, blocks: (B:34:0x0096, B:35:0x009b, B:37:0x00a2, B:38:0x00a7, B:80:0x0145, B:82:0x014b, B:83:0x014f, B:84:0x0156, B:86:0x015f, B:87:0x0164), top: B:114:0x0096 }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x014f A[Catch: all -> 0x017d, TryCatch #4 {all -> 0x017d, blocks: (B:34:0x0096, B:35:0x009b, B:37:0x00a2, B:38:0x00a7, B:80:0x0145, B:82:0x014b, B:83:0x014f, B:84:0x0156, B:86:0x015f, B:87:0x0164), top: B:114:0x0096 }] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x015f A[Catch: all -> 0x017d, TryCatch #4 {all -> 0x017d, blocks: (B:34:0x0096, B:35:0x009b, B:37:0x00a2, B:38:0x00a7, B:80:0x0145, B:82:0x014b, B:83:0x014f, B:84:0x0156, B:86:0x015f, B:87:0x0164), top: B:114:0x0096 }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0179 A[Catch: Exception -> 0x0193, TryCatch #5 {Exception -> 0x0193, blocks: (B:28:0x006f, B:40:0x00af, B:41:0x00b5, B:43:0x00b9, B:69:0x012b, B:71:0x012f, B:90:0x016f, B:91:0x0175, B:93:0x0179, B:99:0x0185, B:100:0x018b, B:102:0x018f, B:103:0x0192), top: B:117:0x006f }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.baidu.mapapi.http.HttpClient.HttpResponse request(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.util.Map<java.lang.String, java.util.List<com.baidu.mapapi.http.wrapper.FileWrapper>> r9) {
        /*
        // Method dump skipped, instructions count: 443
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapapi.http.HttpClient.request(java.lang.String, java.lang.String, java.lang.String, java.util.Map):com.baidu.mapapi.http.HttpClient$HttpResponse");
    }

    /* loaded from: classes.dex */
    public static class HttpResponse {

        /* renamed from: a  reason: collision with root package name */
        private String f598a;
        private HttpStateError b;

        public HttpResponse(String str) {
            this.f598a = str;
            this.b = HttpStateError.NO_ERROR;
        }

        public String getData() {
            return this.f598a;
        }

        public HttpStateError getError() {
            return this.b;
        }

        public void setData(String str) {
            this.f598a = str;
        }

        public void setError(HttpStateError httpStateError) {
            this.b = httpStateError;
        }

        public HttpResponse(HttpStateError httpStateError) {
            this.b = httpStateError;
        }
    }

    public HttpClient(String str, ProtoResultCallback protoResultCallback) {
        this.f = str;
        this.g = protoResultCallback;
    }

    private void a(HttpURLConnection httpURLConnection) {
        HttpHeader httpHeader = this.h;
        if (!(httpHeader == null || httpURLConnection == null)) {
            if (httpHeader.getConnection() != null && !this.h.getConnection().isEmpty()) {
                httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, this.h.getConnection());
            }
            if (this.h.getCharset() != null && !this.h.getCharset().isEmpty()) {
                httpURLConnection.setRequestProperty("Charset", this.h.getCharset());
            }
            if (this.h.getContentType() != null && !this.h.getContentType().isEmpty()) {
                httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, this.h.getContentType());
            }
            if (this.h.getAccept() != null && !this.h.getAccept().isEmpty()) {
                httpURLConnection.setRequestProperty("accept", this.h.getAccept());
            }
            Map<String, Object> custom = this.h.getCustom();
            if (!(custom == null || custom.isEmpty())) {
                for (Map.Entry<String, Object> entry : custom.entrySet()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        }
    }

    private void a(HttpURLConnection httpURLConnection, String str, Map<String, List<FileWrapper>> map) {
        if (!"GET".equalsIgnoreCase(this.f)) {
            try {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                a(str, outputStream);
                a(map, outputStream);
                if (TextUtils.equals(this.h.getContentType(), "multipart/form-data;boundary=bd_map_sdk_cc")) {
                    outputStream.write("--bd_map_sdk_cc--\r\n".getBytes());
                }
                outputStream.flush();
                outputStream.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void a(String str, OutputStream outputStream) {
        if (str != null && !str.isEmpty()) {
            outputStream.write(str.getBytes());
        }
    }

    private void a(Map<String, List<FileWrapper>> map, OutputStream outputStream) {
        if (!(map == null || map.isEmpty())) {
            for (Map.Entry<String, List<FileWrapper>> entry : map.entrySet()) {
                for (FileWrapper fileWrapper : entry.getValue()) {
                    if (fileWrapper.getRawFile() != null) {
                        File rawFile = fileWrapper.getRawFile();
                        outputStream.write(("--bd_map_sdk_cc\r\n" + String.format(FILE_TEMPLATE, entry.getKey(), rawFile.getName()) + NEWLINE + String.format("Content-Type: %s", URLConnection.getFileNameMap().getContentTypeFor(rawFile.getName())) + "\r\n\r\n").getBytes());
                        a(rawFile, outputStream);
                        outputStream.write(NEWLINE.getBytes());
                    } else {
                        byte[] file = fileWrapper.getFile();
                        String mimeType = fileWrapper.getMimeType();
                        String name = fileWrapper.getName();
                        if (file != null && file.length > 0 && !TextUtils.isEmpty(mimeType) && !TextUtils.isEmpty(name)) {
                            outputStream.write(("--bd_map_sdk_cc\r\n" + String.format(FILE_TEMPLATE, entry.getKey(), name) + NEWLINE + String.format("Content-Type: %s", mimeType) + "\r\n\r\n").getBytes());
                            outputStream.write(file);
                            outputStream.write(NEWLINE.getBytes());
                        }
                    }
                }
            }
        }
    }

    private void a(File file, OutputStream outputStream) {
        int read;
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[1024];
        do {
            read = fileInputStream.read(bArr);
            if (read > 0) {
                outputStream.write(bArr, 0, read);
                continue;
            }
        } while (read > 0);
        fileInputStream.close();
    }
}
