package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;

/* compiled from: ThumbnailJob.kt */
/* loaded from: classes8.dex */
public final class k5m extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l5m f6162a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k5m(l5m l5m, Looper looper) {
        super(looper);
        this.f6162a = l5m;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0071, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6, r4) != false) goto L_0x0075;
     */
    @Override // android.os.Handler
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void handleMessage(android.os.Message r7) {
        /*
            r6 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.content.Context r0 = com.oplus.dmp.sdk.GlobalContext.getContext()
            if (r0 != 0) goto L_0x000c
            return
        L_0x000c:
            int r0 = r7.what
            r1 = 1
            java.lang.String r2 = "null cannot be cast to non-null type com.oplus.support.dmp.aiask.work.ThumbnailJob.UpdateImgMsgEntry"
            com.oplus.aiunit.vision.l5m r6 = r6.f6162a
            r3 = 0
            if (r0 == r1) goto L_0x0041
            r1 = 2
            if (r0 == r1) goto L_0x0028
            java.lang.String r6 = "empty msg what:"
            java.lang.String r6 = com.oplus.aiunit.vision.bic.a(r6, r0)
            java.lang.Object[] r7 = new java.lang.Object[r3]
            java.lang.String r0 = "ThumbnailLoader"
            com.oplus.dmp.sdk.common.log.Logger.d(r0, r6, r7)
            goto L_0x008b
        L_0x0028:
            r6.getClass()
            java.lang.Object r6 = r7.obj
            boolean r7 = r6 instanceof com.oplus.aiunit.vision.l5m.d
            if (r7 == 0) goto L_0x008b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r2)
            com.oplus.aiunit.vision.l5m$d r6 = (com.oplus.aiunit.vision.l5m.d) r6
            android.widget.ImageView r7 = r6.f6633a
            android.graphics.drawable.Drawable r6 = r6.b
            r7.setImageDrawable(r6)
            r7.setForceDarkAllowed(r3)
            goto L_0x008b
        L_0x0041:
            r6.getClass()
            java.lang.Object r0 = r7.obj
            boolean r0 = r0 instanceof com.oplus.aiunit.vision.l5m.d
            if (r0 == 0) goto L_0x008b
            java.lang.ref.WeakReference<android.widget.ImageView> r0 = r6.f6629a
            java.lang.Object r0 = r0.get()
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r1 = 0
            if (r0 == 0) goto L_0x0074
            java.lang.Object r4 = r0.getTag()
            boolean r5 = r4 instanceof com.oplus.aiunit.vision.l5m.a
            if (r5 == 0) goto L_0x0060
            com.oplus.aiunit.vision.l5m$a r4 = (com.oplus.aiunit.vision.l5m.a) r4
            goto L_0x0061
        L_0x0060:
            r4 = r1
        L_0x0061:
            if (r4 == 0) goto L_0x006c
            java.lang.ref.WeakReference<com.oplus.aiunit.vision.l5m> r4 = r4.f6630a
            java.lang.Object r4 = r4.get()
            com.oplus.aiunit.vision.l5m r4 = (com.oplus.aiunit.vision.l5m) r4
            goto L_0x006d
        L_0x006c:
            r4 = r1
        L_0x006d:
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)
            if (r6 == 0) goto L_0x0074
            goto L_0x0075
        L_0x0074:
            r0 = r1
        L_0x0075:
            if (r0 == 0) goto L_0x008b
            java.lang.Object r6 = r7.obj
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r2)
            com.oplus.aiunit.vision.l5m$d r6 = (com.oplus.aiunit.vision.l5m.d) r6
            android.widget.ImageView r7 = r6.f6633a
            android.graphics.drawable.Drawable r6 = r6.b
            r7.setImageDrawable(r6)
            r7.setForceDarkAllowed(r3)
            r7.setTag(r1)
        L_0x008b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k5m.handleMessage(android.os.Message):void");
    }
}
