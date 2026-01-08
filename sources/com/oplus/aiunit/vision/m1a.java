package com.oplus.aiunit.vision;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.oplus.aiunit.vision.x35;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* compiled from: HttpUrlFetcher.java */
/* loaded from: classes5.dex */
public final class m1a implements x35<InputStream> {

    /* renamed from: a  reason: collision with root package name */
    public final b79 f7002a;
    public final int b;
    public HttpURLConnection c;
    public InputStream d;
    public volatile boolean e;

    /* compiled from: HttpUrlFetcher.java */
    /* loaded from: classes5.dex */
    public static class a {
    }

    static {
        new a();
    }

    public m1a(b79 b79, int i) {
        this.f7002a = b79;
        this.b = i;
    }

    public static int c(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    @Override // com.oplus.aiunit.vision.x35
    @NonNull
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.oplus.aiunit.vision.x35
    public final void b() {
        InputStream inputStream = this.d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.c = null;
    }

    @Override // com.oplus.aiunit.vision.x35
    public final void cancel() {
        this.e = true;
    }

    public final InputStream d(URL url, int i, URL url2, Map<String, String> map) {
        boolean z;
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new HttpException("In re-direct loop", -1);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            boolean z2 = false;
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                }
                int i2 = this.b;
                httpURLConnection.setConnectTimeout(i2);
                httpURLConnection.setReadTimeout(i2);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setInstanceFollowRedirects(false);
                this.c = httpURLConnection;
                try {
                    httpURLConnection.connect();
                    this.d = this.c.getInputStream();
                    if (this.e) {
                        return null;
                    }
                    int c = c(this.c);
                    int i3 = c / 100;
                    if (i3 == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        HttpURLConnection httpURLConnection2 = this.c;
                        try {
                            if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                                this.d = new ps4(httpURLConnection2.getInputStream(), (long) httpURLConnection2.getContentLength());
                            } else {
                                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                                }
                                this.d = httpURLConnection2.getInputStream();
                            }
                            return this.d;
                        } catch (IOException e) {
                            throw new HttpException("Failed to obtain InputStream", c(httpURLConnection2), e);
                        }
                    } else {
                        if (i3 == 3) {
                            z2 = true;
                        }
                        if (z2) {
                            String headerField = this.c.getHeaderField("Location");
                            if (!TextUtils.isEmpty(headerField)) {
                                try {
                                    URL url3 = new URL(url, headerField);
                                    b();
                                    return d(url3, i + 1, url, map);
                                } catch (MalformedURLException e2) {
                                    throw new HttpException(lda.b("Bad redirect url: ", headerField), c, e2);
                                }
                            } else {
                                throw new HttpException("Received empty or null redirect url", c);
                            }
                        } else if (c == -1) {
                            throw new HttpException(c);
                        } else {
                            try {
                                throw new HttpException(this.c.getResponseMessage(), c);
                            } catch (IOException e3) {
                                throw new HttpException("Failed to get a response message", c, e3);
                            }
                        }
                    }
                } catch (IOException e4) {
                    throw new HttpException("Failed to connect or obtain data", c(this.c), e4);
                }
            } catch (IOException e5) {
                throw new HttpException("URL.openConnection threw", 0, e5);
            }
        } else {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
    }

    @Override // com.oplus.aiunit.vision.x35
    public final void e(@NonNull Priority priority, @NonNull x35.a<? super InputStream> aVar) {
        long elapsedRealtimeNanos;
        StringBuilder sb;
        try {
            b79 b79 = this.f7002a;
            int i = wzb.b;
            elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            try {
                aVar.c(d(b79.d(), 0, null, b79.b.a()));
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                aVar.d(e);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    sb = new StringBuilder("Finished http url fetcher fetch in ");
                } else {
                    return;
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder("Finished http url fetcher fetch in ");
                sb.append(wzb.a(elapsedRealtimeNanos));
                Log.v("HttpUrlFetcher", sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + wzb.a(elapsedRealtimeNanos));
            }
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.x35
    @NonNull
    public final DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
