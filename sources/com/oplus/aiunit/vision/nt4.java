package com.oplus.aiunit.vision;

/* compiled from: ContentRendererFactory.kt */
/* loaded from: classes8.dex */
public final class nt4 {
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0031, code lost:
        if (r2.equals("image/png") == false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0047, code lost:
        if (r2.equals("image/bmp") == false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0050, code lost:
        if (r2.equals("image/x-adobe-dng") == false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0059, code lost:
        if (r2.equals("image/webp") == false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0062, code lost:
        if (r2.equals("image/tiff") == false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006b, code lost:
        if (r2.equals("image/jpeg") == false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0074, code lost:
        if (r2.equals("image/heif") == false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x007d, code lost:
        if (r2.equals("image/heic") == false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0089, code lost:
        if (r2.equals("image/avif") == false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        return com.oplus.aiunit.vision.tt4.l.f10512a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:?, code lost:
        return com.oplus.aiunit.vision.tt4.g.f10507a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001d, code lost:
        if (r2.equals("image/x-ms-bmp") == false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r2.equals("image/x-icon") == false) goto L_0x008f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.tt4 a(java.lang.String r2) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "image/"
            r1 = 1
            boolean r0 = kotlin.text.StringsKt.startsWith(r2, r0, r1)
            if (r0 == 0) goto L_0x0092
            int r0 = r2.hashCode()
            switch(r0) {
                case -1487656890: goto L_0x0083;
                case -1487464693: goto L_0x0077;
                case -1487464690: goto L_0x006e;
                case -1487394660: goto L_0x0065;
                case -1487103447: goto L_0x005c;
                case -1487018032: goto L_0x0053;
                case -1423313290: goto L_0x004a;
                case -879272239: goto L_0x0041;
                case -879267568: goto L_0x0034;
                case -879258763: goto L_0x002b;
                case 1176892386: goto L_0x0021;
                case 1544502791: goto L_0x0017;
                default: goto L_0x0015;
            }
        L_0x0015:
            goto L_0x008f
        L_0x0017:
            java.lang.String r0 = "image/x-ms-bmp"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x008c
            goto L_0x008f
        L_0x0021:
            java.lang.String r0 = "image/x-icon"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x008c
            goto L_0x008f
        L_0x002b:
            java.lang.String r0 = "image/png"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0080
            goto L_0x008f
        L_0x0034:
            java.lang.String r0 = "image/gif"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x003d
            goto L_0x008f
        L_0x003d:
            com.oplus.aiunit.vision.tt4$a r2 = com.oplus.aiunit.vision.tt4.a.f10501a
            goto L_0x009f
        L_0x0041:
            java.lang.String r0 = "image/bmp"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x008c
            goto L_0x008f
        L_0x004a:
            java.lang.String r0 = "image/x-adobe-dng"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x008c
            goto L_0x008f
        L_0x0053:
            java.lang.String r0 = "image/webp"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0080
            goto L_0x008f
        L_0x005c:
            java.lang.String r0 = "image/tiff"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x008c
            goto L_0x008f
        L_0x0065:
            java.lang.String r0 = "image/jpeg"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0080
            goto L_0x008f
        L_0x006e:
            java.lang.String r0 = "image/heif"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0080
            goto L_0x008f
        L_0x0077:
            java.lang.String r0 = "image/heic"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0080
            goto L_0x008f
        L_0x0080:
            com.oplus.aiunit.vision.tt4$l r2 = com.oplus.aiunit.vision.tt4.l.f10512a
            goto L_0x009f
        L_0x0083:
            java.lang.String r0 = "image/avif"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x008c
            goto L_0x008f
        L_0x008c:
            com.oplus.aiunit.vision.tt4$g r2 = com.oplus.aiunit.vision.tt4.g.f10507a
            goto L_0x009f
        L_0x008f:
            com.oplus.aiunit.vision.tt4$g r2 = com.oplus.aiunit.vision.tt4.g.f10507a
            goto L_0x009f
        L_0x0092:
            java.lang.String r0 = "video/"
            boolean r2 = kotlin.text.StringsKt.startsWith(r2, r0, r1)
            if (r2 == 0) goto L_0x009e
            com.oplus.aiunit.vision.tt4$m r2 = com.oplus.aiunit.vision.tt4.m.f10513a
            goto L_0x009f
        L_0x009e:
            r2 = 0
        L_0x009f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nt4.a(java.lang.String):com.oplus.aiunit.vision.tt4");
    }
}
