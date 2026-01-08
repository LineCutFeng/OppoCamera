package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.util.Size;
import android.util.SizeF;
import com.oplus.aiunit.vision.jca;
import com.oplus.aiunit.vision.zw0;
import com.oplus.gallery.foundation.opengl.transform.AABBBox;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Vector;
import java.util.ArrayList;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AnimationControl.kt */
@SourceDebugExtension({"SMAP\nAnimationControl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationControl.kt\ncom/oplus/gallery/foundation/ui/animationcontrol/AnimationControl\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,1111:1\n257#2,6:1112\n*S KotlinDebug\n*F\n+ 1 AnimationControl.kt\ncom/oplus/gallery/foundation/ui/animationcontrol/AnimationControl\n*L\n412#1:1112,6\n*E\n"})
/* loaded from: classes9.dex */
public final class mx0 {

    /* renamed from: a  reason: collision with root package name */
    public final oc3 f7361a;
    public final is4 b;
    public RectF c;
    public final v d;
    public final eni e;
    public final fq0 f;
    public final ax0 g = new ax0(new a(this), new b(this), new c(this));
    public wx0 h = new ma5();
    public final AABBBox i = new AABBBox();
    public final RectF j = new RectF();
    public final ArrayList<qpm> k = new ArrayList<>();
    public final ArrayList<qpm> l = new ArrayList<>();
    public final ArrayList<gs4> m = new ArrayList<>();
    public final ArrayList<pc3> n = new ArrayList<>();
    public final ArrayList<ege> o = new ArrayList<>();
    public final ArrayList<fni> p = new ArrayList<>();
    public final ArrayList<hq0> q = new ArrayList<>();
    public final Matrix r = new Matrix();
    public final Matrix s = new Matrix();
    public zw0 t = zw0.g.h;
    public final RectF u = new RectF();
    public final RectF v = new RectF();
    public Size w = new Size(0, 0);
    public Size x = new Size(0, 0);
    public final RectF y = new RectF();

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ mx0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mx0 mx0) {
            super(0);
            this.this$0 = mx0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            mx0 mx0 = this.this$0;
            is4 is4 = mx0.b;
            float max = Math.max(is4.g.getScaleX(), is4.g.getScaleY());
            RectF f = mx0.f();
            RectF rectF = mx0.j;
            return Boolean.valueOf(max <= 24.0f && new RectF(rectF.left - 0.1f, rectF.top - 0.1f, rectF.right + 0.1f, rectF.bottom + 0.1f).contains(f));
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class a0 extends Lambda implements Function1<hpm<?>, Unit> {
        public static final a0 INSTANCE = new a0();

        public a0() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(hpm<?> hpm) {
            invoke(hpm);
            return Unit.INSTANCE;
        }

        public final void invoke(hpm<?> hpm) {
            Intrinsics.checkNotNullParameter(hpm, "$this$applyAnimatorChange");
            hpm.c();
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ mx0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(mx0 mx0) {
            super(0);
            this.this$0 = mx0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.b.g.getScale() <= 0.1f);
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<zw0, Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<ege, Unit> {
            final /* synthetic */ zw0 $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(zw0 zw0) {
                super(1);
                this.$it = zw0;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ege ege) {
                invoke(ege);
                return Unit.INSTANCE;
            }

            public final void invoke(ege ege) {
                Intrinsics.checkNotNullParameter(ege, "$this$fireEventSafe");
                ege.a(this.$it);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(mx0 mx0) {
            super(1);
            this.this$0 = mx0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zw0 zw0) {
            invoke(zw0);
            return Unit.INSTANCE;
        }

        public final void invoke(zw0 zw0) {
            Intrinsics.checkNotNullParameter(zw0, "it");
            mx0 mx0 = this.this$0;
            mx0.t = zw0;
            jca a2 = mx0.h.a(zw0);
            mx0.a(new qx0(!Intrinsics.areEqual(a2, jca.b.f5835a)));
            if (a2 instanceof jca.a) {
                mx0.a(new rx0(a2));
                mx0.a(new sx0(a2));
            }
            zx0.b(this.this$0.o, new a(zw0));
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function1<RectF, Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<pc3, Unit> {
            final /* synthetic */ RectF $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(RectF rectF) {
                super(1);
                this.$it = rectF;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(pc3 pc3) {
                invoke(pc3);
                return Unit.INSTANCE;
            }

            public final void invoke(pc3 pc3) {
                Intrinsics.checkNotNullParameter(pc3, "$this$fireEventSafe");
                pc3.a(this.$it);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(mx0 mx0) {
            super(1);
            this.this$0 = mx0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RectF rectF) {
            invoke(rectF);
            return Unit.INSTANCE;
        }

        public final void invoke(RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "it");
            zx0.b(this.this$0.n, new a(rectF));
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.b("AnimationControl", 5, "[clipRectAnimator] onAnimationStart");
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ mx0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(mx0 mx0) {
            super(0);
            this.this$0 = mx0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.b("AnimationControl", 5, "[clipRectAnimator] onAnimationEnd");
            mx0.c(this.this$0, 14);
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ mx0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(mx0 mx0) {
            super(0);
            this.this$0 = mx0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.b("AnimationControl", 5, "[clipRectAnimator] onNoNeedAnimate");
            mx0.c(this.this$0, 14);
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class h implements vpm {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ mx0 f7362a;

        public h(mx0 mx0) {
            this.f7362a = mx0;
        }

        @Override // com.oplus.aiunit.vision.vpm
        public final RectF a() {
            return this.f7362a.c;
        }

        @Override // com.oplus.aiunit.vision.vpm
        public final RectF b() {
            return this.f7362a.u;
        }

        @Override // com.oplus.aiunit.vision.vpm
        public final Size getContentSize() {
            return this.f7362a.w;
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<gs4, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(gs4 gs4) {
                invoke(gs4);
                return Unit.INSTANCE;
            }

            public final void invoke(gs4 gs4) {
                Intrinsics.checkNotNullParameter(gs4, "$this$fireEventSafe");
                gs4.a();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(mx0 mx0) {
            super(0);
            this.this$0 = mx0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.b("AnimationControl", 5, "[contentAnimator] onAnimationStart");
            zx0.b(this.this$0.m, a.INSTANCE);
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function1<CompoundMatrixProxy, Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<gs4, Unit> {
            final /* synthetic */ CompoundMatrixProxy $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(CompoundMatrixProxy compoundMatrixProxy) {
                super(1);
                this.$it = compoundMatrixProxy;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(gs4 gs4) {
                invoke(gs4);
                return Unit.INSTANCE;
            }

            public final void invoke(gs4 gs4) {
                Intrinsics.checkNotNullParameter(gs4, "$this$fireEventSafe");
                gs4.c(this.$it.getFinalMatrix());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(mx0 mx0) {
            super(1);
            this.this$0 = mx0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CompoundMatrixProxy compoundMatrixProxy) {
            invoke(compoundMatrixProxy);
            return Unit.INSTANCE;
        }

        public final void invoke(CompoundMatrixProxy compoundMatrixProxy) {
            Intrinsics.checkNotNullParameter(compoundMatrixProxy, "it");
            zx0.b(this.this$0.m, new a(compoundMatrixProxy));
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<gs4, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(gs4 gs4) {
                invoke(gs4);
                return Unit.INSTANCE;
            }

            public final void invoke(gs4 gs4) {
                Intrinsics.checkNotNullParameter(gs4, "$this$fireEventSafe");
                gs4.b();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(mx0 mx0) {
            super(0);
            this.this$0 = mx0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.b("AnimationControl", 5, "[contentAnimator] onAnimationEnd");
            zx0.b(this.this$0.m, a.INSTANCE);
            mx0.c(this.this$0, 13);
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<gs4, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(gs4 gs4) {
                invoke(gs4);
                return Unit.INSTANCE;
            }

            public final void invoke(gs4 gs4) {
                Intrinsics.checkNotNullParameter(gs4, "$this$fireEventSafe");
                gs4.b();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(mx0 mx0) {
            super(0);
            this.this$0 = mx0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.b("AnimationControl", 5, "[contentAnimator] onNoNeedAnimate");
            zx0.b(this.this$0.m, a.INSTANCE);
            mx0.c(this.this$0, 13);
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function1<CompoundMatrixProxy, Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<qpm, Unit> {
            final /* synthetic */ CompoundMatrixProxy $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(CompoundMatrixProxy compoundMatrixProxy) {
                super(1);
                this.$it = compoundMatrixProxy;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(qpm qpm) {
                invoke(qpm);
                return Unit.INSTANCE;
            }

            public final void invoke(qpm qpm) {
                Intrinsics.checkNotNullParameter(qpm, "$this$fireEventSafe");
                qpm.a(this.$it.getFinalMatrix());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(mx0 mx0) {
            super(1);
            this.this$0 = mx0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CompoundMatrixProxy compoundMatrixProxy) {
            invoke(compoundMatrixProxy);
            return Unit.INSTANCE;
        }

        public final void invoke(CompoundMatrixProxy compoundMatrixProxy) {
            Intrinsics.checkNotNullParameter(compoundMatrixProxy, "it");
            this.this$0.r.set(compoundMatrixProxy.getFinalMatrix());
            zx0.b(this.this$0.k, new a(compoundMatrixProxy));
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function1<CompoundMatrixProxy, Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<qpm, Unit> {
            final /* synthetic */ CompoundMatrixProxy $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(CompoundMatrixProxy compoundMatrixProxy) {
                super(1);
                this.$it = compoundMatrixProxy;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(qpm qpm) {
                invoke(qpm);
                return Unit.INSTANCE;
            }

            public final void invoke(qpm qpm) {
                Intrinsics.checkNotNullParameter(qpm, "$this$fireEventSafe");
                qpm.a(this.$it.getFinalMatrix());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(mx0 mx0) {
            super(1);
            this.this$0 = mx0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CompoundMatrixProxy compoundMatrixProxy) {
            invoke(compoundMatrixProxy);
            return Unit.INSTANCE;
        }

        public final void invoke(CompoundMatrixProxy compoundMatrixProxy) {
            Intrinsics.checkNotNullParameter(compoundMatrixProxy, "it");
            this.this$0.s.set(compoundMatrixProxy.getFinalMatrix());
            zx0.b(this.this$0.l, new a(compoundMatrixProxy));
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function1<Float, Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<hq0, Unit> {
            final /* synthetic */ float $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(float f) {
                super(1);
                this.$it = f;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(hq0 hq0) {
                invoke(hq0);
                return Unit.INSTANCE;
            }

            public final void invoke(hq0 hq0) {
                Intrinsics.checkNotNullParameter(hq0, "$this$fireEventSafe");
                hq0.c();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(mx0 mx0) {
            super(1);
            this.this$0 = mx0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            kg8.b("AnimationControl", 3, "[overlapAlphaAnimator] start");
            zx0.b(this.this$0.q, new a(f));
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function1<Float, Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<hq0, Unit> {
            final /* synthetic */ float $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(float f) {
                super(1);
                this.$it = f;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(hq0 hq0) {
                invoke(hq0);
                return Unit.INSTANCE;
            }

            public final void invoke(hq0 hq0) {
                Intrinsics.checkNotNullParameter(hq0, "$this$fireEventSafe");
                hq0.a(this.$it);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(mx0 mx0) {
            super(1);
            this.this$0 = mx0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            zx0.b(this.this$0.q, new a(f));
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function1<Float, Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<hq0, Unit> {
            final /* synthetic */ float $it;
            final /* synthetic */ mx0 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(float f, mx0 mx0) {
                super(1);
                this.$it = f;
                this.this$0 = mx0;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(hq0 hq0) {
                invoke(hq0);
                return Unit.INSTANCE;
            }

            public final void invoke(hq0 hq0) {
                Intrinsics.checkNotNullParameter(hq0, "$this$fireEventSafe");
                hq0.b();
                mx0.c(this.this$0, 7);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(mx0 mx0) {
            super(1);
            this.this$0 = mx0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            kg8.b("AnimationControl", 3, "[overlapAlphaAnimator] end");
            mx0 mx0 = this.this$0;
            zx0.b(mx0.q, new a(f, mx0));
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<fni, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(fni fni) {
                invoke(fni);
                return Unit.INSTANCE;
            }

            public final void invoke(fni fni) {
                Intrinsics.checkNotNullParameter(fni, "$this$fireEventSafe");
                fni.c();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(mx0 mx0) {
            super(0);
            this.this$0 = mx0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.e("AnimationControl", "[contentRegionClipAnimator] start", null);
            zx0.b(this.this$0.p, a.INSTANCE);
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<fni, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(fni fni) {
                invoke(fni);
                return Unit.INSTANCE;
            }

            public final void invoke(fni fni) {
                Intrinsics.checkNotNullParameter(fni, "$this$fireEventSafe");
                fni.a();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(mx0 mx0) {
            super(0);
            this.this$0 = mx0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.e("AnimationControl", "[contentRegionClipAnimator] end", null);
            zx0.b(this.this$0.p, a.INSTANCE);
            mx0.c(this.this$0, 11);
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class t extends Lambda implements Function0<Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<fni, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(fni fni) {
                invoke(fni);
                return Unit.INSTANCE;
            }

            public final void invoke(fni fni) {
                Intrinsics.checkNotNullParameter(fni, "$this$fireEventSafe");
                fni.a();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(mx0 mx0) {
            super(0);
            this.this$0 = mx0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.e("AnimationControl", "[contentRegionClipAnimator] noNeedAnimate", null);
            zx0.b(this.this$0.p, a.INSTANCE);
            mx0.c(this.this$0, 11);
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function1<float[], Unit> {
        final /* synthetic */ mx0 this$0;

        /* compiled from: AnimationControl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<fni, Unit> {
            final /* synthetic */ float[] $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(float[] fArr) {
                super(1);
                this.$it = fArr;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(fni fni) {
                invoke(fni);
                return Unit.INSTANCE;
            }

            public final void invoke(fni fni) {
                Intrinsics.checkNotNullParameter(fni, "$this$fireEventSafe");
                fni.b(this.$it);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(mx0 mx0) {
            super(1);
            this.this$0 = mx0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(float[] fArr) {
            invoke(fArr);
            return Unit.INSTANCE;
        }

        public final void invoke(float[] fArr) {
            Intrinsics.checkNotNullParameter(fArr, "it");
            zx0.b(this.this$0.p, new a(fArr));
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class v implements vpm {

        /* renamed from: a  reason: collision with root package name */
        public Size f7363a = new Size(0, 0);
        public final /* synthetic */ mx0 b;

        public v(mx0 mx0) {
            this.b = mx0;
        }

        @Override // com.oplus.aiunit.vision.vpm
        public final RectF a() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.vpm
        public final RectF b() {
            return this.b.u;
        }

        @Override // com.oplus.aiunit.vision.vpm
        public final Size getContentSize() {
            return this.f7363a;
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class w extends Lambda implements Function0<String> {
        final /* synthetic */ float $constraintScale;
        final /* synthetic */ float $degree;
        final /* synthetic */ float $deltaScale;
        final /* synthetic */ mx0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(float f, float f2, mx0 mx0, float f3) {
            super(0);
            this.$degree = f;
            this.$constraintScale = f2;
            this.this$0 = mx0;
            this.$deltaScale = f3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[rotateWithConstraint] degree:" + this.$degree + ", constraintScale:" + this.$constraintScale + ", finalContentPose.scale:" + this.this$0.b.g.getScale() + ", deltaScale:" + this.$deltaScale;
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class x extends Lambda implements Function1<hpm<?>, Unit> {
        public static final x INSTANCE = new x();

        public x() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(hpm<?> hpm) {
            invoke(hpm);
            return Unit.INSTANCE;
        }

        public final void invoke(hpm<?> hpm) {
            Intrinsics.checkNotNullParameter(hpm, "$this$applyAnimatorChange");
            hpm.p();
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class y extends Lambda implements Function1<hpm<?>, Unit> {
        public static final y INSTANCE = new y();

        public y() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(hpm<?> hpm) {
            invoke(hpm);
            return Unit.INSTANCE;
        }

        public final void invoke(hpm<?> hpm) {
            Intrinsics.checkNotNullParameter(hpm, "$this$applyAnimatorChange");
            hpm.c();
        }
    }

    /* compiled from: AnimationControl.kt */
    /* loaded from: classes9.dex */
    public static final class z extends Lambda implements Function1<hpm<?>, Unit> {
        public static final z INSTANCE = new z();

        public z() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(hpm<?> hpm) {
            invoke(hpm);
            return Unit.INSTANCE;
        }

        public final void invoke(hpm<?> hpm) {
            Intrinsics.checkNotNullParameter(hpm, "$this$applyAnimatorChange");
            hpm.p();
        }
    }

    public mx0(SizeF sizeF) {
        Intrinsics.checkNotNullParameter(sizeF, "minContentSize");
        h hVar = new h(this);
        oc3 oc3 = new oc3(hVar);
        oc3.l = sizeF.getWidth();
        oc3.m = sizeF.getHeight();
        oc3.t = new d(this);
        oc3.q = e.INSTANCE;
        oc3.s = new f(this);
        oc3.p = new g(this);
        this.f7361a = oc3;
        is4 is4 = new is4(hVar);
        is4.l = sizeF.getWidth();
        is4.m = sizeF.getHeight();
        is4.q = new i(this);
        is4.r = new j(this);
        is4.s = new k(this);
        is4.p = new l(this);
        is4.t = new m(this);
        is4.u = new n(this);
        this.b = is4;
        v vVar = new v(this);
        this.d = vVar;
        eni eni = new eni(vVar, new RectF());
        eni.l = sizeF.getWidth();
        eni.m = sizeF.getHeight();
        eni.q = new r(this);
        eni.s = new s(this);
        eni.p = new t(this);
        eni.t = new u(this);
        this.e = eni;
        fq0 fq0 = new fq0();
        fq0.c = new o(this);
        fq0.d = new p(this);
        fq0.e = new q(this);
        this.f = fq0;
    }

    public static void c(mx0 mx0, int i2) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        if ((i2 & 1) != 0) {
            z2 = mx0.f7361a.v;
        } else {
            z2 = false;
        }
        if ((i2 & 2) != 0) {
            z3 = mx0.b.v;
        } else {
            z3 = false;
        }
        if ((i2 & 4) != 0) {
            z4 = mx0.e.v;
        } else {
            z4 = false;
        }
        if ((i2 & 8) != 0) {
            z5 = mx0.f.h;
        }
        mx0.getClass();
        if (!z2 && !z3 && !z4 && !z5) {
            ax0 ax0 = mx0.g;
            ax0.getClass();
            ax0.a(zw0.g.h);
        }
    }

    public static void w(mx0 mx0, float f2, float f3) {
        ax0 ax0 = mx0.g;
        if (!ax0.i) {
            mx0.f7361a.s(f2, f3, 0.0f);
        }
        if (!ax0.e) {
            Triple<Float, Float, Float> o2 = mx0.o(f2, f3);
            mx0.b.s(o2.component1().floatValue(), o2.component2().floatValue(), o2.component3().floatValue());
        }
    }

    public final void a(Function1<? super hpm<?>, Unit> function1) {
        function1.invoke(this.b);
        function1.invoke(this.f7361a);
        function1.invoke(this.e);
    }

    public final void b() {
        kg8.e("AnimationControl", "[changeOrientation]", null);
        ax0 ax0 = this.g;
        ax0.getClass();
        ax0.b(zw0.a.h);
        oc3 oc3 = this.f7361a;
        float centerX = oc3.C.centerX();
        RectF rectF = oc3.C;
        float centerY = rectF.centerY();
        float height = rectF.height();
        float width = rectF.width();
        RectF rectF2 = this.u;
        k(oya.e(height, width, rectF2.width(), rectF2.height()), centerX, centerY);
        if (!ax0.k) {
            oc3.v(-90.0f, centerX, centerY);
        }
        if (!ax0.g) {
            is4 is4 = this.b;
            is4.getClass();
            CompoundMatrixProxy compoundMatrixProxy = is4.b;
            compoundMatrixProxy.reset();
            compoundMatrixProxy.rotate(-90.0f, centerX, centerY);
            is4.d.postConcat(compoundMatrixProxy);
            is4.j();
        }
    }

    public final void d() {
        kg8.b("AnimationControl", 5, "[flipHorizontal]");
        ax0 ax0 = this.g;
        ax0.getClass();
        ax0.b(zw0.e.h);
        is4 is4 = this.b;
        boolean equalsAxisAngleTransform = is4.g.equalsAxisAngleTransform(is4.f);
        oc3 oc3 = this.f7361a;
        CompoundMatrixProxy compoundMatrixProxy = is4.d;
        float f2 = 180.0f;
        if (equalsAxisAngleTransform) {
            RectF rectF = this.u;
            compoundMatrixProxy.makeFinalMatrix(rectF.centerX(), rectF.centerY());
            Vector calculateRelativelyYAxis = compoundMatrixProxy.calculateRelativelyYAxis();
            if (!ax0.k) {
                oc3.o(calculateRelativelyYAxis, 180.0f);
            }
            if (!ax0.g) {
                is4.o(calculateRelativelyYAxis, 180.0f);
                return;
            }
            return;
        }
        AxisAngleTransform axisAngleTransform = compoundMatrixProxy.getAxisAngleTransform();
        if (axisAngleTransform.getAngle() >= is4.c.getAxisAngleTransform().getAngle()) {
            f2 = -180.0f;
        }
        Vector axis = axisAngleTransform.getAxis();
        if (!ax0.k) {
            oc3.o(axis, f2);
        }
        if (!ax0.g) {
            is4.o(axis, f2);
        }
    }

    public final void e() {
        float f2;
        ax0 ax0 = this.g;
        ax0.getClass();
        ax0.a(zw0.g.h);
        this.b.d();
        this.f7361a.d();
        fq0 fq0 = this.f;
        ValueAnimator valueAnimator = fq0.f4234a;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            Function1<? super Float, Unit> function1 = fq0.e;
            if (function1 != null) {
                if (fq0.b) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                function1.invoke(Float.valueOf(f2));
            }
            fq0.h = false;
        }
    }

    public final RectF f() {
        Matrix obtain = Matrix.obtain();
        this.s.invert(obtain);
        RectF rectF = this.f7361a.C;
        AABBBox aABBBox = this.i;
        aABBBox.set(rectF);
        aABBBox.mapByMatrix(obtain);
        RectF outBound = aABBBox.getOutBound();
        Intrinsics.checkNotNullExpressionValue(outBound, "getOutBound(...)");
        return outBound;
    }

    public final void g() {
        float width = (float) this.x.getWidth();
        float height = (float) this.x.getHeight();
        RectF rectF = this.v;
        float j2 = oya.j(width, height, rectF.width(), rectF.height(), 2);
        float f2 = width * j2;
        float f3 = j2 * height;
        this.w = new Size((int) f2, (int) f3);
        this.j.set(0.0f, 0.0f, f2, f3);
        this.b.i();
        this.f7361a.i();
        this.e.i();
    }

    public final void h() {
        oc3 oc3 = this.f7361a;
        boolean h2 = oc3.h();
        is4 is4 = this.b;
        if (h2 || is4.h()) {
            kg8.e("AnimationControl", "[revert]", null);
            ax0 ax0 = this.g;
            ax0.getClass();
            ax0.b(zw0.i.h);
            oc3.n();
            is4.n();
            return;
        }
        kg8.b("AnimationControl", 5, "[revert] unnecessary revert because there are not change");
    }

    public final void i() {
        p(null);
        Size size = new Size(this.w.getWidth(), this.w.getHeight());
        v vVar = this.d;
        vVar.getClass();
        Intrinsics.checkNotNullParameter(size, "<set-?>");
        vVar.f7363a = size;
        eni eni = this.e;
        eni.y.set(this.f7361a.C);
        eni.i();
        eni.n();
        eni.d();
    }

    public final void j(float f2, float f3) {
        boolean z2;
        ax0 ax0 = this.g;
        ax0.getClass();
        ax0.b(zw0.j.h);
        is4 is4 = this.b;
        float scale = f3 / is4.g.getScale();
        kg8.c("AnimationControl", 3, new w(f2, f3, this, scale));
        oc3 oc3 = this.f7361a;
        float centerX = oc3.C.centerX();
        RectF rectF = oc3.C;
        k(scale, centerX, rectF.centerY());
        float centerX2 = rectF.centerX();
        float centerY = rectF.centerY();
        if (!ax0.k) {
            oc3.v(f2, centerX2, centerY);
        }
        if (!ax0.g) {
            is4.getClass();
            if (f2 == 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                CompoundMatrixProxy compoundMatrixProxy = is4.b;
                compoundMatrixProxy.reset();
                compoundMatrixProxy.rotate(f2, centerX2, centerY);
                is4.d.postConcat(compoundMatrixProxy);
                is4.j();
            }
        }
        v();
    }

    public final void k(float f2, float f3, float f4) {
        l(f2, f2, f2, f3, f4);
    }

    public final void l(float f2, float f3, float f4, float f5, float f6) {
        ax0 ax0 = this.g;
        if (!ax0.j) {
            this.f7361a.q(f2, f3, f4, f5, f6);
        }
        if (!ax0.f) {
            this.b.q(f2, f3, f4, f5, f6);
        }
    }

    public final void m(float f2, float f3, float f4) {
        ax0 ax0 = this.g;
        if (ax0.b.invoke().booleanValue()) {
            ax0.f = true;
            ax0.g = true;
            ax0.e = true;
            ax0.h = true;
            ax0.j = true;
            ax0.k = true;
            ax0.i = true;
        } else {
            ax0.b(zw0.b.h);
        }
        k(f2, f3, f4);
    }

    public final void n(float f2, float f3) {
        ax0 ax0 = this.g;
        if (!ax0.i) {
            this.f7361a.s(-f2, -f3, 0.0f);
        }
        if (!ax0.e) {
            Triple<Float, Float, Float> o2 = o(f2, f3);
            this.b.s(o2.component1().floatValue(), o2.component2().floatValue(), o2.component3().floatValue());
        }
    }

    public final Triple<Float, Float, Float> o(float f2, float f3) {
        RectF rectF = this.u;
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        Vector vector = new Vector(centerX, centerY, 0.0f, 1);
        Vector vector2 = new Vector(centerX - f2, centerY - f3, 0.0f, 1);
        Matrix matrix = new Matrix();
        is4 is4 = this.b;
        is4.d.getFinalMatrixWithoutTilt().invert(matrix);
        matrix.mapVector(vector);
        matrix.mapVector(vector2);
        float[] fArr = {vector2.getX() - vector.getX(), vector2.getY() - vector.getY(), vector2.getZ() - vector.getZ()};
        is4.d.map3DVectors(fArr);
        return new Triple<>(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]));
    }

    public final void p(RectF rectF) {
        boolean z2 = !Intrinsics.areEqual(this.c, rectF);
        this.c = rectF;
        if (z2) {
            g();
            h();
        }
    }

    public final void q(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "area");
        kg8.b("AnimationControl", 5, "[setFullVisibleArea] area:" + rectF);
        a(x.INSTANCE);
        this.v.set(rectF);
        g();
        a(y.INSTANCE);
        e();
    }

    public final boolean r(int i2, int i3, boolean z2) {
        boolean z3 = false;
        if (i2 <= 0 || i3 <= 0) {
            kg8.b("AnimationControl", 3, "[setImageSize] can't set because size less than 0");
            return false;
        } else if (i2 == this.x.getWidth() && i3 == this.x.getHeight()) {
            return false;
        } else {
            RectF rectF = this.y;
            float width = rectF.width();
            float height = rectF.height();
            float f2 = (float) i2;
            float f3 = (float) i3;
            boolean z4 = true;
            if (width <= 0.0f || height <= 0.0f || f2 <= 0.0f || f3 <= 0.0f) {
                kg8.c("AnimationControl", 5, new nx0(width, height, f2, f3));
            } else {
                float j2 = oya.j(f2, f3, width, height, 1);
                if (((double) Math.abs((width / (f2 * j2)) - (height / (j2 * f3)))) > 0.01d) {
                    z3 = true;
                }
                z4 = z3;
            }
            StringBuilder a2 = bl2.a("[setImageSize] width:", i2, ", height:", i3, ", isRatioChange:");
            a2.append(z4);
            kg8.b("AnimationControl", 3, a2.toString());
            this.x = new Size(i2, i3);
            rectF.set(0.0f, 0.0f, f2, f3);
            if (z2 || z4) {
                a(z.INSTANCE);
                g();
                a(a0.INSTANCE);
                e();
            } else {
                g();
            }
            return z4;
        }
    }

    public final void s(wx0 wx0) {
        kg8.b("AnimationControl", 3, "[setInterpolatorStrategy] interpolatorStrategy:" + wx0);
        if (wx0 == null) {
            wx0 = new ma5();
        }
        this.h = wx0;
    }

    public final boolean t(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "previewArea");
        RectF rectF2 = this.u;
        if (Intrinsics.areEqual(rectF, rectF2)) {
            return false;
        }
        kg8.b("AnimationControl", 3, "[setPreviewArea] previewArea:" + rectF);
        rectF2.set(rectF);
        g();
        return true;
    }

    public final void u() {
        kg8.b("AnimationControl", 5, "[showOverlap]");
        ax0 ax0 = this.g;
        ax0.getClass();
        ax0.b(zw0.k.h);
        fq0 fq0 = this.f;
        fq0.b = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
        ValueAnimator valueAnimator = fq0.f4234a;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = fq0.f4234a;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ofFloat.setInterpolator(fq0.f);
        ofFloat.setDuration(fq0.g);
        ofFloat.addUpdateListener(new qf6(fq0, 1));
        ofFloat.addListener(new cq0(new eq0(fq0), new dq0(fq0)));
        fq0.f4234a = ofFloat;
        ofFloat.start();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:124:0x03eb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r6v3. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.List] */
    /* JADX WARNING: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x020a  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0226  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x02ed  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v() {
        /*
        // Method dump skipped, instructions count: 1168
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mx0.v():void");
    }

    public final void x(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "clipRect");
        kg8.b("AnimationControl", 5, "[updateClipRect] clipRect:" + rectF);
        if (rectF.isEmpty()) {
            kg8.l("AnimationControl", 5, "[updateClipRect] can't updateClipRect because clipRect is invalid", null);
            return;
        }
        ax0 ax0 = this.g;
        ax0.getClass();
        ax0.b(zw0.m.h);
        float centerX = rectF.centerX();
        oc3 oc3 = this.f7361a;
        float centerX2 = centerX - oc3.C.centerX();
        float centerY = rectF.centerY();
        RectF rectF2 = oc3.C;
        w(this, centerX2, centerY - rectF2.centerY());
        l(rectF.width() / rectF2.width(), rectF.height() / rectF2.height(), 1.0f, rectF.centerX(), rectF.centerY());
    }

    public final void y(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "transformMatrix");
        kg8.b("AnimationControl", 5, "[updateContentTransform]");
        ax0 ax0 = this.g;
        ax0.getClass();
        ax0.b(zw0.n.h);
        this.b.r(matrix);
    }

    public final void z() {
        kg8.b("AnimationControl", 5, "[zoomToCenter]");
        ax0 ax0 = this.g;
        ax0.getClass();
        ax0.b(zw0.o.h);
        oc3 oc3 = this.f7361a;
        float centerX = oc3.C.centerX();
        RectF rectF = this.u;
        float centerX2 = centerX - rectF.centerX();
        float centerY = oc3.C.centerY() - rectF.centerY();
        float j2 = oya.j(oc3.C.width(), oc3.C.height(), rectF.width(), rectF.height(), 2);
        n(centerX2, centerY);
        k(j2, rectF.centerX(), rectF.centerY());
    }
}
