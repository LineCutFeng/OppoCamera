package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.ColorSpace;
import android.opengl.GLES20;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UhdrTransformRender.kt */
@SourceDebugExtension({"SMAP\nUhdrTransformRender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UhdrTransformRender.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/renderer/UhdrTransformRender\n+ 2 ShaderProgram.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/program/ShaderProgramKt\n*L\n1#1,169:1\n166#2,7:170\n*S KotlinDebug\n*F\n+ 1 UhdrTransformRender.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/renderer/UhdrTransformRender\n*L\n127#1:170,7\n*E\n"})
/* loaded from: classes9.dex */
public final class t3n {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f10204a;
    public boolean d;
    public float q;
    public float r;
    public final oe8 b = new oe8();
    public final cf8 c = new cf8();
    public final Lazy e = LazyKt.lazy(new a(this));
    public final Lazy f = LazyKt.lazy(new e(this));
    public final Lazy g = LazyKt.lazy(new k(this));
    public final Lazy h = LazyKt.lazy(new j(this));
    public final Lazy i = LazyKt.lazy(new d(this));
    public final Lazy j = LazyKt.lazy(new c(this));
    public final Lazy k = LazyKt.lazy(new b(this));
    public final Lazy l = LazyKt.lazy(new g(this));
    public final Lazy m = LazyKt.lazy(new i(this));
    public final Lazy n = LazyKt.lazy(new h(this));
    public final Lazy o = LazyKt.lazy(new m(this));
    public final Lazy p = LazyKt.lazy(new f(this));

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ t3n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t3n t3n) {
            super(0);
            this.this$0 = t3n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uBase"));
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ t3n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(t3n t3n) {
            super(0);
            this.this$0 = t3n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uEpsilonHdr"));
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ t3n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(t3n t3n) {
            super(0);
            this.this$0 = t3n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uEpsilonSdr"));
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ t3n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(t3n t3n) {
            super(0);
            this.this$0 = t3n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uGainmapGamma"));
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ t3n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(t3n t3n) {
            super(0);
            this.this$0 = t3n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uGainmap"));
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ t3n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(t3n t3n) {
            super(0);
            this.this$0 = t3n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uGamutTransform"));
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        final /* synthetic */ t3n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(t3n t3n) {
            super(0);
            this.this$0 = t3n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uLogDeviceHdrSdrRatio"));
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Integer> {
        final /* synthetic */ t3n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(t3n t3n) {
            super(0);
            this.this$0 = t3n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uLogDisplayHdrRatio"));
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Integer> {
        final /* synthetic */ t3n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(t3n t3n) {
            super(0);
            this.this$0 = t3n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uLogDisplaySdrRatio"));
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<Integer> {
        final /* synthetic */ t3n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(t3n t3n) {
            super(0);
            this.this$0 = t3n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uLogRatioMax"));
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<Integer> {
        final /* synthetic */ t3n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(t3n t3n) {
            super(0);
            this.this$0 = t3n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uLogRatioMin"));
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFrame.ColorFormat $gainmapFrameColorFormat;
        final /* synthetic */ boolean $isSingleChannel;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(BaseFrame.ColorFormat colorFormat, boolean z) {
            super(0);
            this.$gainmapFrameColorFormat = colorFormat;
            this.$isSingleChannel = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shaderInit], gainmapGpuFrame.colorFormat = " + this.$gainmapFrameColorFormat.name() + ", isSingleChannel = " + this.$isSingleChannel;
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<Integer> {
        final /* synthetic */ t3n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(t3n t3n) {
            super(0);
            this.this$0 = t3n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uSingleChannel"));
        }
    }

    /* compiled from: UhdrTransformRender.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<w4k> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final w4k invoke() {
            return new w4k(this.$context, "pipeline/uhdr/vs_uhdr.glsl", "pipeline/uhdr/fs_uhdr.glsl");
        }
    }

    public t3n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10204a = LazyKt.lazy(new n(context));
    }

    public final w4k a() {
        return (w4k) this.f10204a.getValue();
    }

    public final void b(w4k w4k, BaseFrame.ColorFormat colorFormat, ColorSpace colorSpace, ColorSpace colorSpace2, UltraHdrInfo ultraHdrInfo) {
        boolean z;
        GLES20.glUniform1i(((Number) this.e.getValue()).intValue(), 0);
        GLES20.glUniform1i(((Number) this.f.getValue()).intValue(), 1);
        float[] gamma = ultraHdrInfo.getGamma();
        float[] ratioMin = ultraHdrInfo.getRatioMin();
        float[] ratioMax = ultraHdrInfo.getRatioMax();
        float[] epsilonSdr = ultraHdrInfo.getEpsilonSdr();
        float[] epsilonHdr = ultraHdrInfo.getEpsilonHdr();
        if (colorFormat == BaseFrame.ColorFormat.ALPHA_8) {
            z = true;
        } else {
            z = false;
        }
        kg8.c("UhdrTransformRender", 3, new l(colorFormat, z));
        ColorSpace adapt = ColorSpace.adapt(colorSpace, ColorSpace.ILLUMINANT_D65);
        Intrinsics.checkNotNull(adapt, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
        ColorSpace adapt2 = ColorSpace.adapt(colorSpace2, ColorSpace.ILLUMINANT_D65);
        Intrinsics.checkNotNull(adapt2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
        float[] inverseTransform = ((ColorSpace.Rgb) adapt2).getInverseTransform();
        Intrinsics.checkNotNullExpressionValue(inverseTransform, "getInverseTransform(...)");
        float[] transform = ((ColorSpace.Rgb) adapt).getTransform();
        Intrinsics.checkNotNullExpressionValue(transform, "getTransform(...)");
        float[] a2 = t61.a(inverseTransform, transform);
        int intValue = ((Number) this.o.getValue()).intValue();
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        GLES20.glUniform1i(intValue, i2);
        int intValue2 = ((Number) this.p.getValue()).intValue();
        Intrinsics.checkNotNullParameter(a2, "value");
        GLES20.glUniformMatrix3fv(intValue2, 1, false, a2, 0);
        w4k.d(((Number) this.i.getValue()).intValue(), gamma);
        w4k.c(((Number) this.g.getValue()).intValue(), ratioMin);
        w4k.c(((Number) this.h.getValue()).intValue(), ratioMax);
        w4k.d(((Number) this.j.getValue()).intValue(), epsilonSdr);
        w4k.d(((Number) this.k.getValue()).intValue(), epsilonHdr);
    }
}
