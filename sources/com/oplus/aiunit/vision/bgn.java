package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.ColorSpace;
import androidx.graphics.surface.SurfaceControlCompat;
import com.oplus.aiunit.vision.seb;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoHdrMode.kt */
/* loaded from: classes10.dex */
public final class bgn implements jna {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f2362a = LazyKt.lazy(b.INSTANCE);
    public final boolean b = bq4.e("feature_is_support_edit_video_hdr_brighten", false, 6);
    public boolean c;

    /* compiled from: VideoHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ eri $renderArgs;
        final /* synthetic */ bgn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bgn bgn, eri eri) {
            super(0);
            this.this$0 = bgn;
            this.$renderArgs = eri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (((Boolean) this.this$0.f2362a.getValue()).booleanValue() && this.this$0.b) {
                eri eri = this.$renderArgs;
                seb.a aVar = seb.d;
                pkd pkd = pkd.e;
                ColorSpace colorSpace = (ColorSpace) eri.b(aVar.a(pkd, "colorspace"));
                if ((colorSpace != null && yk4.l(colorSpace)) && ((Number) this.$renderArgs.m(aVar.a(pkd, "mixRatio"))).floatValue() <= 0.5f) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: VideoHdrMode.kt */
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

    @Override // com.oplus.aiunit.vision.jna
    public final boolean a(eri eri) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        return ((Boolean) qi8.b("VideoMode.checkHandle", new a(this, eri))).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void b() {
        this.c = false;
    }

    @Override // com.oplus.aiunit.vision.jna
    @SuppressLint({"NewApi"})
    public final void c(eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        qi8.b("VideoMode.unrender", new dgn(this, surfaceControlCompat, transaction, eri));
    }

    @Override // com.oplus.aiunit.vision.tba
    @SuppressLint({"NewApi"})
    public final void e(eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        qi8.b("VideoMode.render", new cgn(this, surfaceControlCompat, transaction, eri));
    }

    public final String toString() {
        return "VideoMode";
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void f() {
    }

    @Override // com.oplus.aiunit.vision.jna
    public final void d(boolean z) {
    }
}
