package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* compiled from: DefaultLottieFetchResult.java */
/* loaded from: classes.dex */
public final class eb5 implements Closeable {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final HttpURLConnection f3613a;

    public eb5(@NonNull HttpURLConnection httpURLConnection) {
        this.f3613a = httpURLConnection;
    }

    public static String c(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb.append(readLine);
                        sb.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0014 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0012 A[RETURN, SYNTHETIC] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a() {
        /*
            r3 = this;
            java.net.HttpURLConnection r3 = r3.f3613a
            java.lang.String r0 = "Unable to fetch "
            int r1 = r3.getResponseCode()     // Catch: IOException -> 0x000f
            int r1 = r1 / 100
            r2 = 2
            if (r1 != r2) goto L_0x000f
            r1 = 1
            goto L_0x0010
        L_0x000f:
            r1 = 0
        L_0x0010:
            if (r1 == 0) goto L_0x0014
            r3 = 0
            goto L_0x003c
        L_0x0014:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: IOException -> 0x003d
            r1.<init>(r0)     // Catch: IOException -> 0x003d
            java.net.URL r0 = r3.getURL()     // Catch: IOException -> 0x003d
            r1.append(r0)     // Catch: IOException -> 0x003d
            java.lang.String r0 = ". Failed with "
            r1.append(r0)     // Catch: IOException -> 0x003d
            int r0 = r3.getResponseCode()     // Catch: IOException -> 0x003d
            r1.append(r0)     // Catch: IOException -> 0x003d
            java.lang.String r0 = "\n"
            r1.append(r0)     // Catch: IOException -> 0x003d
            java.lang.String r3 = c(r3)     // Catch: IOException -> 0x003d
            r1.append(r3)     // Catch: IOException -> 0x003d
            java.lang.String r3 = r1.toString()     // Catch: IOException -> 0x003d
        L_0x003c:
            return r3
        L_0x003d:
            r3 = move-exception
            java.lang.String r0 = "get error failed "
            com.oplus.aiunit.vision.p0c.c(r0, r3)
            java.lang.String r3 = r3.getMessage()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.eb5.a():java.lang.String");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3613a.disconnect();
    }
}
