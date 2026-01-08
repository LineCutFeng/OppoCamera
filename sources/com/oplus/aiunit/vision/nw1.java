package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.wp4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseSuperTextSheet.kt */
/* loaded from: classes10.dex */
public abstract class nw1 extends ljk {
    public com.oplus.gallery.business_lib.supertext.a r;

    /* compiled from: BaseSuperTextSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a implements na1.b<Void> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Runnable f7798a;

        public a(Runnable runnable) {
            this.f7798a = runnable;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean a() {
            return true;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.na1.b
        public final Void b(na1.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "jc");
            this.f7798a.run();
            return null;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean onRelease() {
            return true;
        }
    }

    public static Bitmap d0(Bitmap bitmap) {
        return w52.F(bitmap, wp4.d.a(), wp4.d.a());
    }

    public final pil a0() {
        vn6.g gVar;
        vn6 vn6 = this.c;
        if (vn6 == null || (gVar = vn6.b) == null) {
            return null;
        }
        sua sua = gVar.f11340a;
        if (sua instanceof pil) {
            return (pil) sua;
        }
        return null;
    }

    public final void b0(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        rtl rtl = this.f;
        rtl.c.f7693a.a(new a(runnable), null);
    }

    public final void c0() {
        yyl yyl = this.d.q;
        if (yyl != null) {
            yyl.i();
        }
    }
}
