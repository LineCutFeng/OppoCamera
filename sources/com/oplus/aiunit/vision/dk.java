package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AVPlayerRequester.kt */
/* loaded from: classes9.dex */
public final class dk implements bka {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3309a;
    public final swb b;
    public final vh1 c;
    public final k5a d;

    public dk(Context context, swb swb, vh1 vh1, cy2 cy2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(swb, "resourceKey");
        Intrinsics.checkNotNullParameter(vh1, "options");
        this.f3309a = context;
        this.b = swb;
        this.c = vh1;
        this.d = cy2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        if (r0.isCancelled() == true) goto L_0x000d;
     */
    @Override // com.oplus.aiunit.vision.bka
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object request() {
        /*
            r9 = this;
            com.oplus.aiunit.vision.k5a r0 = r9.d
            if (r0 == 0) goto L_0x000c
            boolean r0 = r0.isCancelled()
            r1 = 1
            if (r0 != r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            r0 = 0
            if (r1 == 0) goto L_0x0011
            goto L_0x0045
        L_0x0011:
            com.oplus.aiunit.vision.swb r1 = r9.b
            com.oplus.aiunit.vision.qwb r1 = r1.f10117a
            boolean r2 = r1 instanceof com.oplus.aiunit.vision.uvb
            if (r2 == 0) goto L_0x0020
            boolean r2 = com.oplus.aiunit.vision.vlc.r(r1)
            if (r2 == 0) goto L_0x0020
            goto L_0x0024
        L_0x0020:
            boolean r2 = r1 instanceof com.oplus.aiunit.vision.lxb
            if (r2 == 0) goto L_0x003d
        L_0x0024:
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$a r0 = new com.oplus.gallery.standard_lib.codec.player.AVPlayer$a
            com.oplus.aiunit.vision.vh1 r2 = r9.c
            android.graphics.ColorSpace r4 = r2.r
            java.util.List<java.lang.String> r5 = r2.s
            boolean r6 = r2.t
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$VideoPlayType r7 = r2.u
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$d r8 = r2.v
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            android.content.Context r9 = r9.f3309a
            com.oplus.gallery.standard_lib.codec.player.AVPlayer r0 = com.oplus.aiunit.vision.fmc.a(r9, r1, r0)
            goto L_0x0045
        L_0x003d:
            com.oplus.aiunit.vision.ck r9 = com.oplus.aiunit.vision.ck.INSTANCE
            r1 = 2
            java.lang.String r2 = "AVPlayerRequester"
            com.oplus.aiunit.vision.kg8.u(r2, r0, r9, r1)
        L_0x0045:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dk.request():java.lang.Object");
    }
}
