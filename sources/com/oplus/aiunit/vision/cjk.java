package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.g5a;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedThumbnailBitmapRequester.kt */
@SourceDebugExtension({"SMAP\nSharedThumbnailBitmapRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedThumbnailBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/SharedThumbnailBitmapRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
/* loaded from: classes9.dex */
public final class cjk implements p4a {

    /* renamed from: a  reason: collision with root package name */
    public final fjk f2822a;
    public final rxi b;
    public final z1a c;

    public cjk(fjk fjk, rxi rxi, z1a z1a) {
        Intrinsics.checkNotNullParameter(fjk, "resourceKey");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.f2822a = fjk;
        this.b = rxi;
        this.c = z1a;
    }

    @Override // com.oplus.aiunit.vision.bka
    public final pxa<Bitmap> request() {
        boolean z;
        g5a g5a;
        pxa<Bitmap> pxa;
        Bitmap a2;
        fjk fjk = this.f2822a;
        if (fjk.f4170a.V.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (g5a = (g5a) this.c.c(g5a.class)) == null) {
            return null;
        }
        try {
            g5a.e n8 = g5a.n8();
            if (n8 == null || (a2 = n8.a(mu2.d(fjk.f4170a.V), new zu2(this.b.f9686a, null, null, 0, 0.0f, 30))) == null) {
                pxa = null;
            } else {
                pxa = new pxa<>(a2, false);
            }
            AutoCloseableKt.closeFinally(g5a, null);
            return pxa;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(g5a, th);
                throw th2;
            }
        }
    }
}
