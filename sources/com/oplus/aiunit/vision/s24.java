package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.llb;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import kotlin.UInt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: CoBoxLayoutManager.kt */
/* loaded from: classes8.dex */
public final class s24 extends b16 implements LayoutManager {
    public k38 c;
    public k38 d;
    public final String b = "layout";
    public final llb e = new llb();

    /* compiled from: CoBoxLayoutManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[generatePercentCoordinate] layout scene size is not specified, cannot generate percent coordinates";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s24(ly3 ly3) {
        super(ly3.b());
        Intrinsics.checkNotNullParameter(ly3, "context");
        k38 k38 = k38.c;
        k38 k382 = k38.c;
        this.c = k382;
        this.d = k382;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager
    public final void H0(boolean z, clb clb) {
        int i;
        Intrinsics.checkNotNullParameter(clb, "layout");
        llb llb = this.e;
        if (z) {
            i = UInt.m194constructorimpl(llb.b.a(clb.b));
        } else {
            i = UInt.m194constructorimpl(llb.f6825a.a(clb.b));
        }
        clb.b = i;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager
    public final void I(k38 k38) {
        Intrinsics.checkNotNullParameter(k38, "<set-?>");
        this.c = k38;
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager
    public final k38 k0() {
        return this.c;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager
    public final void l0(clb clb) {
        boolean z;
        Intrinsics.checkNotNullParameter(clb, "layout");
        boolean z2 = true;
        if (this.c.b() == Float.NaN) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (this.c.a() != Float.NaN) {
                z2 = false;
            }
            if (!z2) {
                clb.g = clb.c / this.c.b();
                clb.h = clb.d / this.c.a();
                clb.i = clb.e / this.c.b();
                clb.j = clb.f / this.c.a();
                return;
            }
        }
        cj.d("CoBoxLayoutManager", null, a.INSTANCE, 2);
        clb.g = 0.0f;
        clb.h = 0.0f;
        clb.i = 0.0f;
        clb.j = 0.0f;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager
    public final void m0(clb clb) {
        Intrinsics.checkNotNullParameter(clb, "layout");
        llb.a aVar = this.e.c;
        KProperty<Object>[] kPropertyArr = clb.u;
        KProperty<Object> kProperty = kPropertyArr[0];
        ao4 ao4 = clb.k;
        ao4.b(kPropertyArr[0], UInt.m188boximpl(UInt.m194constructorimpl(aVar.a(((UInt) ao4.a(kProperty)).m246unboximpl()))));
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x014d  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0153  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0159  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x017c  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01c7 A[ADDED_TO_REGION] */
    @Override // com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean o(com.oplus.aiunit.vision.clb r19, com.oplus.aiunit.vision.dlb r20, com.oplus.aiunit.vision.jcc r21, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Boolean, kotlin.Unit> r22) {
        /*
        // Method dump skipped, instructions count: 523
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s24.o(com.oplus.aiunit.vision.clb, com.oplus.aiunit.vision.dlb, com.oplus.aiunit.vision.jcc, kotlin.jvm.functions.Function2):boolean");
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager
    public final void reset() {
        k38 k38 = k38.c;
        I(k38.c);
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager
    public final k38 x() {
        return this.d;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager
    public final void z(k38 k38) {
        Intrinsics.checkNotNullParameter(k38, "<set-?>");
        this.d = k38;
    }

    @Override // com.oplus.aiunit.vision.b16, com.oplus.aiunit.vision.wol
    public final void release() {
    }
}
