package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveContentDrawableHelper.kt */
/* loaded from: classes9.dex */
public final class ood {

    /* renamed from: a  reason: collision with root package name */
    public static final ood f8140a = new ood();

    /* compiled from: OLiveContentDrawableHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSubVideoValid] height or width error";
        }
    }

    public static hod a(fqa fqa, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        return (hod) qi8.b("OLiveContentDrawableHelper.createOliveContentDrawable." + qlc.z(), new iod(fqa, qlc));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x0097 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:67:0x0115 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x013d, code lost:
        if (r15 == null) goto L_0x0142;
     */
    /* JADX WARNING: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0145  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(com.oplus.aiunit.vision.qlc r20, android.net.Uri r21, java.lang.Long r22, java.lang.Long r23) {
        /*
        // Method dump skipped, instructions count: 400
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ood.b(com.oplus.aiunit.vision.qlc, android.net.Uri, java.lang.Long, java.lang.Long):boolean");
    }
}
