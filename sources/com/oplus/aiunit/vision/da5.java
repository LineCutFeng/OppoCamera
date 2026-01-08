package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.io.Closeable;
import java.net.HttpURLConnection;

/* compiled from: DefaultEffectiveFetchResult.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes7.dex */
public final class da5 implements Closeable {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final HttpURLConnection f3173a;

    public da5(@NonNull HttpURLConnection httpURLConnection) {
        this.f3173a = httpURLConnection;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0012 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0010 A[RETURN, SYNTHETIC] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a() {
        /*
            r3 = this;
            java.net.HttpURLConnection r3 = r3.f3173a
            int r0 = r3.getResponseCode()     // Catch: IOException -> 0x000d
            int r0 = r0 / 100
            r1 = 2
            if (r0 != r1) goto L_0x000d
            r0 = 1
            goto L_0x000e
        L_0x000d:
            r0 = 0
        L_0x000e:
            if (r0 == 0) goto L_0x0012
            r3 = 0
            goto L_0x0064
        L_0x0012:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: IOException -> 0x006a
            r0.<init>()     // Catch: IOException -> 0x006a
            java.lang.String r1 = "Unable to fetch "
            r0.append(r1)     // Catch: IOException -> 0x006a
            java.net.URL r1 = r3.getURL()     // Catch: IOException -> 0x006a
            r0.append(r1)     // Catch: IOException -> 0x006a
            java.lang.String r1 = ". Failed with "
            r0.append(r1)     // Catch: IOException -> 0x006a
            int r1 = r3.getResponseCode()     // Catch: IOException -> 0x006a
            r0.append(r1)     // Catch: IOException -> 0x006a
            java.lang.String r1 = "\n"
            r0.append(r1)     // Catch: IOException -> 0x006a
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: IOException -> 0x006a
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: IOException -> 0x006a
            java.io.InputStream r3 = r3.getErrorStream()     // Catch: IOException -> 0x006a
            r2.<init>(r3)     // Catch: IOException -> 0x006a
            r1.<init>(r2)     // Catch: IOException -> 0x006a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: IOException -> 0x006a
            r3.<init>()     // Catch: IOException -> 0x006a
        L_0x0047:
            java.lang.String r2 = r1.readLine()     // Catch: all -> 0x0065
            if (r2 == 0) goto L_0x0056
            r3.append(r2)     // Catch: all -> 0x0065
            r2 = 10
            r3.append(r2)     // Catch: all -> 0x0065
            goto L_0x0047
        L_0x0056:
            r1.close()     // Catch: Exception -> 0x0059
        L_0x0059:
            java.lang.String r3 = r3.toString()     // Catch: IOException -> 0x006a
            r0.append(r3)     // Catch: IOException -> 0x006a
            java.lang.String r3 = r0.toString()     // Catch: IOException -> 0x006a
        L_0x0064:
            return r3
        L_0x0065:
            r3 = move-exception
            r1.close()     // Catch: Exception -> 0x0069
        L_0x0069:
            throw r3     // Catch: IOException -> 0x006a
        L_0x006a:
            r3 = move-exception
            java.lang.String r0 = "get error failed "
            com.oplus.aiunit.vision.l0c.c(r0, r3)
            java.lang.String r3 = r3.getMessage()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.da5.a():java.lang.String");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3173a.disconnect();
    }
}
