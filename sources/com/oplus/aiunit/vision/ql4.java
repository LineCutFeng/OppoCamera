package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.ColorSpace;
import androidx.graphics.surface.SurfaceControlCompat;
import com.oplus.aiunit.vision.seb;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CombineImageHdrMode.kt */
/* loaded from: classes10.dex */
public final class ql4 implements jna {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f9041a = LazyKt.lazy(b.INSTANCE);
    public final Lazy b = LazyKt.lazy(c.INSTANCE);

    /* compiled from: CombineImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ eri $renderArgs;
        final /* synthetic */ ql4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ql4 ql4, eri eri) {
            super(0);
            this.this$0 = ql4;
            this.$renderArgs = eri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            IHdrMetadataPack x;
            boolean z = false;
            if (((Boolean) this.this$0.f9041a.getValue()).booleanValue() && ((Boolean) this.this$0.b.getValue()).booleanValue()) {
                eri eri = this.$renderArgs;
                seb.a aVar = seb.d;
                pkd pkd = pkd.e;
                ColorSpace colorSpace = (ColorSpace) eri.b(aVar.a(pkd, "colorspace"));
                if (colorSpace != null && yk4.l(colorSpace)) {
                    cba cba = (cba) this.$renderArgs.b(aVar.a(pkd, "gainmapTexture"));
                    if (((cba == null || (x = cba.x()) == null) ? null : x.getHdrType()) == HdrImageType.UHDR && !Intrinsics.areEqual(this.$renderArgs.b(aVar.a(pkd, "unUseCombineUhdr")), Boolean.TRUE) && ((Number) this.$renderArgs.m(aVar.a(pkd, "mixRatio"))).floatValue() > 0.5f) {
                        z = true;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: CombineImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.d("local_hdr_switch_read", false, false));
        }
    }

    /* compiled from: CombineImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_uhdr_edit", false, 6));
        }
    }

    @Override // com.oplus.aiunit.vision.jna
    public final boolean a(eri eri) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        return ((Boolean) qi8.b("CombineImageHdrMode.checkHandle", new a(this, eri))).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.jna
    @SuppressLint({"NewApi"})
    public final void c(eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        qi8.b("CombineImageHdrMode.unrender", new sl4(eri, transaction, surfaceControlCompat));
    }

    @Override // com.oplus.aiunit.vision.tba
    @SuppressLint({"NewApi"})
    public final void e(eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        qi8.b("CombineImageHdrMode.render", new rl4(eri, transaction, surfaceControlCompat));
    }

    public final String toString() {
        return "CombineImageHdrMode";
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void b() {
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void f() {
    }

    @Override // com.oplus.aiunit.vision.jna
    public final void d(boolean z) {
    }
}
