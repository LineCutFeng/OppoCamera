package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumAVPlayerRequester.kt */
/* loaded from: classes9.dex */
public final class mbk implements bka {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7109a;
    public final qik b;
    public final vh1 c;
    public final k5a d;

    public mbk(Context context, qik qik, vh1 vh1, cy2 cy2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qik, "resourceKey");
        Intrinsics.checkNotNullParameter(vh1, "options");
        this.f7109a = context;
        this.b = qik;
        this.c = vh1;
        this.d = cy2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000a, code lost:
        if (r1.isCancelled() == true) goto L_0x000e;
     */
    @Override // com.oplus.aiunit.vision.bka
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object request() {
        /*
            r4 = this;
            r0 = 0
            com.oplus.aiunit.vision.k5a r1 = r4.d
            if (r1 == 0) goto L_0x000d
            boolean r1 = r1.isCancelled()
            r2 = 1
            if (r1 != r2) goto L_0x000d
            goto L_0x000e
        L_0x000d:
            r2 = r0
        L_0x000e:
            r1 = 0
            if (r2 == 0) goto L_0x0012
            goto L_0x003f
        L_0x0012:
            com.oplus.aiunit.vision.qik r2 = r4.b
            com.oplus.aiunit.vision.nik r2 = r2.f9008a
            boolean r3 = r2 instanceof com.oplus.aiunit.vision.nik
            if (r3 == 0) goto L_0x001b
            r1 = r2
        L_0x001b:
            if (r1 == 0) goto L_0x0023
            com.oplus.aiunit.vision.lxb r1 = r1.g0()
            if (r1 != 0) goto L_0x002e
        L_0x0023:
            com.oplus.aiunit.vision.fue r1 = com.oplus.aiunit.vision.t1l.N1
            com.oplus.aiunit.vision.fue r0 = r1.c(r0)
            com.oplus.aiunit.vision.lbk r1 = new com.oplus.aiunit.vision.lbk
            r1.<init>(r4, r0)
        L_0x002e:
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$a r0 = new com.oplus.gallery.standard_lib.codec.player.AVPlayer$a
            com.oplus.aiunit.vision.vh1 r2 = r4.c
            boolean r2 = r2.t
            r3 = 27
            r0.<init>(r2, r3)
            android.content.Context r4 = r4.f7109a
            com.oplus.gallery.standard_lib.codec.player.AVPlayer r1 = com.oplus.aiunit.vision.fmc.a(r4, r1, r0)
        L_0x003f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mbk.request():java.lang.Object");
    }
}
