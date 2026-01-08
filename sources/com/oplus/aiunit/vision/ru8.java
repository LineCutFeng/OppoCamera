package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.ColorSpace;
import android.opengl.GLES20;
import androidx.graphics.opengl.QuadTextureRenderer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GamutRenderer.kt */
@SourceDebugExtension({"SMAP\nGamutRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GamutRenderer.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/renderer/GamutRenderer\n+ 2 ShaderProgram.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/program/ShaderProgramKt\n*L\n1#1,167:1\n166#2,7:168\n*S KotlinDebug\n*F\n+ 1 GamutRenderer.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/renderer/GamutRenderer\n*L\n100#1:168,7\n*E\n"})
/* loaded from: classes9.dex */
public final class ru8 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f9629a;
    public boolean d;
    public final oe8 b = new oe8();
    public final cf8 c = new cf8();
    public final Lazy e = LazyKt.lazy(new a(this));
    public final Lazy f = LazyKt.lazy(new e(this));
    public final Lazy g = LazyKt.lazy(new g(this));
    public final Lazy h = LazyKt.lazy(new c(this));
    public final Lazy i = LazyKt.lazy(new f(this));
    public final Lazy j = LazyKt.lazy(new b(this));

    /* compiled from: GamutRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ ru8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ru8 ru8) {
            super(0);
            this.this$0 = ru8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b(QuadTextureRenderer.uTexture));
        }
    }

    /* compiled from: GamutRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ ru8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ru8 ru8) {
            super(0);
            this.this$0 = ru8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uDestClamp"));
        }
    }

    /* compiled from: GamutRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ ru8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ru8 ru8) {
            super(0);
            this.this$0 = ru8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uDestMode"));
        }
    }

    /* compiled from: GamutRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<w4k> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final w4k invoke() {
            return new w4k(this.$context, "pipeline/gamut/vs_gamut.glsl", "pipeline/gamut/fs_gamut.glsl");
        }
    }

    /* compiled from: GamutRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ ru8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ru8 ru8) {
            super(0);
            this.this$0 = ru8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uGamutTransform"));
        }
    }

    /* compiled from: GamutRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ ru8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ru8 ru8) {
            super(0);
            this.this$0 = ru8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uSrcClamp"));
        }
    }

    /* compiled from: GamutRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        final /* synthetic */ ru8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ru8 ru8) {
            super(0);
            this.this$0 = ru8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.a().b("uSrcMode"));
        }
    }

    /* compiled from: GamutRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class h {
        public static int a(ColorSpace colorSpace) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
            boolean z3 = true;
            if (Intrinsics.areEqual(colorSpace, yk4.e())) {
                z = true;
            } else {
                z = Intrinsics.areEqual(colorSpace, yk4.a());
            }
            if (z) {
                return 1;
            }
            if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) yk4.s.getValue())) {
                z2 = true;
            } else {
                z2 = Intrinsics.areEqual(colorSpace, yk4.b());
            }
            if (z2) {
                return 2;
            }
            if (Intrinsics.areEqual(colorSpace, (ColorSpace) yk4.g.getValue())) {
                return 4;
            }
            if (!Intrinsics.areEqual(colorSpace, yk4.g())) {
                z3 = Intrinsics.areEqual(colorSpace, yk4.i());
            }
            if (z3) {
                return 5;
            }
            if (Intrinsics.areEqual(colorSpace, yk4.j())) {
                return 3;
            }
            return 0;
        }
    }

    public ru8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9629a = LazyKt.lazy(new d(context));
    }

    public final w4k a() {
        return (w4k) this.f9629a.getValue();
    }

    public final void b(w4k w4k, com.oplus.gallery.framework.editingability.pipeline.frame.d dVar, com.oplus.gallery.framework.editingability.pipeline.frame.d dVar2, ColorSpace colorSpace, ColorSpace colorSpace2) {
        GLES20.glUniform1i(((Number) this.e.getValue()).intValue(), 0);
        dVar.getClass();
        ColorSpace adapt = ColorSpace.adapt(colorSpace, ColorSpace.ILLUMINANT_D65);
        Intrinsics.checkNotNull(adapt, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
        ColorSpace adapt2 = ColorSpace.adapt(colorSpace2, ColorSpace.ILLUMINANT_D65);
        Intrinsics.checkNotNull(adapt2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
        float[] inverseTransform = ((ColorSpace.Rgb) adapt2).getInverseTransform();
        Intrinsics.checkNotNullExpressionValue(inverseTransform, "getInverseTransform(...)");
        float[] transform = ((ColorSpace.Rgb) adapt).getTransform();
        Intrinsics.checkNotNullExpressionValue(transform, "getTransform(...)");
        float[] a2 = t61.a(inverseTransform, transform);
        int a3 = h.a(colorSpace);
        int a4 = h.a(colorSpace2);
        float f2 = dVar.o;
        float f3 = dVar2.o;
        int intValue = ((Number) this.f.getValue()).intValue();
        Intrinsics.checkNotNullParameter(a2, "value");
        GLES20.glUniformMatrix3fv(intValue, 1, false, a2, 0);
        GLES20.glUniform1i(((Number) this.g.getValue()).intValue(), a3);
        GLES20.glUniform1i(((Number) this.h.getValue()).intValue(), a4);
        GLES20.glUniform1f(((Number) this.i.getValue()).intValue(), f2);
        GLES20.glUniform1f(((Number) this.j.getValue()).intValue(), f3);
    }
}
