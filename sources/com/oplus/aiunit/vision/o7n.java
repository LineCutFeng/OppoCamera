package com.oplus.aiunit.vision;

import java.io.InputStream;

/* compiled from: UriStream.kt */
/* loaded from: classes8.dex */
public final class o7n extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    public final InputStream f7928a;

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0033, code lost:
        if (r0.equals("content") != false) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007a, code lost:
        if (r0.equals(com.oplus.dmp.sdk.BusinessConstants.AI_RECALL_RESOURCE_FILE) != false) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0081, code lost:
        if (r0.equals("") != false) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0083, code lost:
        r6 = r6.getContentResolver().openInputStream(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008b, code lost:
        if (r6 == null) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00a8, code lost:
        throw new java.lang.IllegalArgumentException("The provider('" + r7 + "') is crashed recently");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public o7n(android.content.Context r6, android.net.Uri r7) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.<init>()
            java.lang.String r0 = r7.getScheme()
            java.lang.String r1 = "'"
            if (r0 == 0) goto L_0x00a9
            int r2 = r0.hashCode()
            java.lang.String r3 = ""
            if (r2 == 0) goto L_0x007d
            r4 = 3143036(0x2ff57c, float:4.404332E-39)
            if (r2 == r4) goto L_0x0074
            r4 = 93121264(0x58ceaf0, float:1.3251839E-35)
            if (r2 == r4) goto L_0x0036
            r3 = 951530617(0x38b73479, float:8.735894E-5)
            if (r2 != r3) goto L_0x00a9
            java.lang.String r2 = "content"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x00a9
            goto L_0x0083
        L_0x0036:
            java.lang.String r2 = "asset"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x00a9
            java.lang.String r0 = r7.getPath()
            if (r0 == 0) goto L_0x005d
            java.lang.String r0 = kotlin.text.StringsKt.C(r0, r2, r3)
            if (r0 == 0) goto L_0x005d
            java.lang.String r2 = "/"
            java.lang.String r0 = kotlin.text.StringsKt.removePrefix(r0, r2)
            if (r0 == 0) goto L_0x005d
            android.content.res.AssetManager r6 = r6.getAssets()
            java.io.InputStream r6 = r6.open(r0)
            if (r6 == 0) goto L_0x005d
            goto L_0x008d
        L_0x005d:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Unsupported path from uri: '"
            r6.<init>(r0)
            r6.append(r7)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L_0x0074:
            java.lang.String r2 = "file"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x00a9
            goto L_0x0083
        L_0x007d:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x00a9
        L_0x0083:
            android.content.ContentResolver r6 = r6.getContentResolver()
            java.io.InputStream r6 = r6.openInputStream(r7)
            if (r6 == 0) goto L_0x0090
        L_0x008d:
            r5.f7928a = r6
            return
        L_0x0090:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "The provider('"
            r6.<init>(r0)
            r6.append(r7)
            java.lang.String r7 = "') is crashed recently"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L_0x00a9:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r7.getScheme()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported scheme '"
            r0.<init>(r2)
            r0.append(r6)
            java.lang.String r6 = "' from uri: '"
            r0.append(r6)
            r0.append(r7)
            r0.append(r1)
            java.lang.String r6 = r0.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o7n.<init>(android.content.Context, android.net.Uri):void");
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        this.f7928a.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        return this.f7928a.read();
    }
}
