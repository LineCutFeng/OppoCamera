package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UriLargeImageRequest.kt */
/* loaded from: classes8.dex */
public final class p7n extends c7n implements ecb<qja> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p7n(Context context, iwh iwh, fue fue, Uri uri, rxi rxi, String str, cy1 cy1) {
        super(context, iwh, uri, rxi, str, cy1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iwh, "session");
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(str, "contentType");
        Intrinsics.checkNotNullParameter(cy1, "uriItem");
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final dsa b(fcb fcb, int i) {
        Intrinsics.checkNotNullParameter(fcb, "jc");
        return null;
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final int i() {
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.qja e(com.oplus.aiunit.vision.fcb r6) {
        /*
            r5 = this;
            com.oplus.aiunit.vision.cy1 r0 = r5.e
            java.lang.String r1 = "jc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            boolean r6 = r5.g(r6)
            r1 = 0
            if (r6 != 0) goto L_0x000f
            return r1
        L_0x000f:
            com.oplus.aiunit.vision.ad2 r6 = new com.oplus.aiunit.vision.ad2     // Catch: all -> 0x0050
            java.lang.String r2 = r0.w()     // Catch: all -> 0x0050
            long r3 = r0.m     // Catch: all -> 0x0050
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: all -> 0x0050
            r6.<init>(r2, r3)     // Catch: all -> 0x0050
            boolean r2 = r5.d()     // Catch: all -> 0x0050
            if (r2 == 0) goto L_0x0033
            android.os.ParcelFileDescriptor r2 = r5.i     // Catch: all -> 0x0050
            if (r2 == 0) goto L_0x0042
            java.io.FileDescriptor r2 = r2.getFileDescriptor()     // Catch: all -> 0x0050
            if (r2 == 0) goto L_0x0042
            com.oplus.aiunit.vision.g52 r2 = com.oplus.aiunit.vision.c95.e(r2)     // Catch: all -> 0x0050
            goto L_0x0043
        L_0x0033:
            android.os.ParcelFileDescriptor r2 = r5.i     // Catch: all -> 0x0050
            if (r2 == 0) goto L_0x0042
            java.io.FileDescriptor r2 = r2.getFileDescriptor()     // Catch: all -> 0x0050
            if (r2 == 0) goto L_0x0042
            com.oplus.aiunit.vision.g52 r2 = com.oplus.aiunit.vision.c95.e(r2)     // Catch: all -> 0x0050
            goto L_0x0043
        L_0x0042:
            r2 = r1
        L_0x0043:
            if (r2 == 0) goto L_0x0059
            java.lang.String r3 = "tombstone"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)     // Catch: all -> 0x004e
            r2.d = r6     // Catch: all -> 0x004e
            goto L_0x0059
        L_0x004e:
            r6 = move-exception
            goto L_0x0052
        L_0x0050:
            r6 = move-exception
            r2 = r1
        L_0x0052:
            java.lang.String r3 = "UriLargeImageRequest"
            java.lang.String r4 = "RegionDecoderJob"
            com.oplus.aiunit.vision.kg8.o(r3, r4, r6)
        L_0x0059:
            r5.a()
            if (r2 == 0) goto L_0x006b
            int r5 = r2.getWidth()
            r0.x = r5
            int r5 = r2.getHeight()
            r0.y = r5
            r1 = r2
        L_0x006b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p7n.e(com.oplus.aiunit.vision.fcb):com.oplus.aiunit.vision.qja");
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final void h() {
    }
}
