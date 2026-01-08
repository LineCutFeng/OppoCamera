package com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.ahj;
import com.oplus.aiunit.vision.c21;
import com.oplus.aiunit.vision.chj;
import com.oplus.aiunit.vision.cj;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.ipm;
import com.oplus.aiunit.vision.k38;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.lne;
import com.oplus.aiunit.vision.nne;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.o38;
import com.oplus.aiunit.vision.q38;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.red;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.zgj;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy;
import java.util.LinkedList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;

/* compiled from: ScrollablePresentationTransformStrategy.kt */
@SourceDebugExtension({"SMAP\nScrollablePresentationTransformStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollablePresentationTransformStrategy.kt\ncom/oplus/gallery/cobox/systemdependencies/presentation/transformstrategy/ScrollablePresentationTransformStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,848:1\n1#2:849\n*E\n"})
/* loaded from: classes8.dex */
public final class a implements PresentationTransformStrategy {
    public static final PathInterpolator i = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public static final PathInterpolator j = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public Configs.PresentationView f13811a;
    public final lne c;
    public final nne d;
    public final b e;
    public Function0<ipm> b = j.INSTANCE;
    public final C0724a f = new C0724a(0);
    public final float[] g = new float[16];
    public final float[] h = new float[16];

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* renamed from: com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0724a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f13812a;
        public boolean b;
        public final o38 c;
        public boolean d;
        public boolean e;

        public C0724a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0724a)) {
                return false;
            }
            C0724a aVar = (C0724a) obj;
            if (this.f13812a == aVar.f13812a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d && this.e == aVar.e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int a2 = rd5.a(this.b, Boolean.hashCode(this.f13812a) * 31, 31);
            return Boolean.hashCode(this.e) + rd5.a(this.d, (this.c.hashCode() + a2) * 31, 31);
        }

        public final String toString() {
            boolean z = this.f13812a;
            boolean z2 = this.b;
            boolean z3 = this.d;
            boolean z4 = this.e;
            StringBuilder b = nx9.b("OperatingStates(hasSnapbackAfterInitialized=", z, ", isDragging=", z2, ", autoscrollDistancePerFrame=");
            b.append(this.c);
            b.append(", shouldSkipScaleAndScrollAnimation=");
            b.append(z3);
            b.append(", isPresentationViewChanged=");
            return c21.b(b, z4, ")");
        }

        public C0724a(int i) {
            o38 o38 = new o38(new float[]{0.0f, 0.0f, 0.0f, 0.0f}, 0);
            Intrinsics.checkNotNullParameter(o38, "autoscrollDistancePerFrame");
            this.f13812a = false;
            this.b = false;
            this.c = o38;
            this.d = true;
            this.e = false;
        }
    }

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public ClosedRange<Float> f13813a;
        public ClosedRange<Float> b;
        public ClosedRange<Float> c;
        public final PresentationTransformStrategy.ScrollDirection d;
        public final tii e;
        public final red f;
        public final red g;
        public final tii h;
        public final tii i;

        public b() {
            throw null;
        }

        public b(PresentationTransformStrategy.ScrollDirection scrollDirection) {
            ClosedFloatingPointRange<Float> rangeTo = RangesKt.rangeTo(1.0f, 1.0f);
            ClosedFloatingPointRange<Float> rangeTo2 = RangesKt.rangeTo(0.0f, 0.0f);
            ClosedFloatingPointRange<Float> rangeTo3 = RangesKt.rangeTo(0.0f, 0.0f);
            LinkedList linkedList = tii.d;
            tii d = tii.b.d(0, 0, 0, 0);
            red red = new red(0.0f, 0.0f);
            red red2 = new red(0.0f, 0.0f);
            tii d2 = tii.b.d(0, 0, 0, 0);
            tii d3 = tii.b.d(0, 0, 0, 0);
            Intrinsics.checkNotNullParameter(rangeTo, "scaleRange");
            Intrinsics.checkNotNullParameter(rangeTo2, "scrollRangeX");
            Intrinsics.checkNotNullParameter(rangeTo3, "scrollRangeY");
            Intrinsics.checkNotNullParameter(scrollDirection, "scrollDirection");
            Intrinsics.checkNotNullParameter(d, "constraintArea");
            Intrinsics.checkNotNullParameter(red, "containerSize");
            Intrinsics.checkNotNullParameter(red2, "contentSize");
            Intrinsics.checkNotNullParameter(d2, "detailContentArea");
            Intrinsics.checkNotNullParameter(d3, "overallContentArea");
            this.f13813a = rangeTo;
            this.b = rangeTo2;
            this.c = rangeTo3;
            this.d = scrollDirection;
            this.e = d;
            this.f = red;
            this.g = red2;
            this.h = d2;
            this.i = d3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f13813a, bVar.f13813a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && this.d == bVar.d && Intrinsics.areEqual(this.e, bVar.e) && Intrinsics.areEqual(this.f, bVar.f) && Intrinsics.areEqual(this.g, bVar.g) && Intrinsics.areEqual(this.h, bVar.h) && Intrinsics.areEqual(this.i, bVar.i)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            int hashCode2 = this.c.hashCode();
            int hashCode3 = this.d.hashCode();
            int hashCode4 = this.e.hashCode();
            int hashCode5 = this.f.hashCode();
            int hashCode6 = this.g.hashCode();
            int hashCode7 = this.h.hashCode();
            return this.i.hashCode() + ((hashCode7 + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f13813a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            ClosedRange<Float> closedRange = this.f13813a;
            ClosedRange<Float> closedRange2 = this.b;
            ClosedRange<Float> closedRange3 = this.c;
            return "PresentationViewContext(scaleRange=" + closedRange + ", scrollRangeX=" + closedRange2 + ", scrollRangeY=" + closedRange3 + ", scrollDirection=" + this.d + ", constraintArea=" + this.e + ", containerSize=" + this.f + ", contentSize=" + this.g + ", detailContentArea=" + this.h + ", overallContentArea=" + this.i + ")";
        }
    }

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f13814a;
        public final boolean b;
        public final boolean c;
        public final boolean d;

        public c(boolean z, boolean z2, boolean z3, boolean z4) {
            this.f13814a = z;
            this.b = z2;
            this.c = z3;
            this.d = z4;
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f13814a == (cVar = (c) obj).f13814a && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.d) + rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f13814a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TransformContextChangeEvent(isConstraintAreaChanged=");
            sb.append(this.f13814a);
            sb.append(", isContainerSizeChanged=");
            sb.append(this.b);
            sb.append(", isContentSizeChanged=");
            sb.append(this.c);
            sb.append(", isContentAspectRatioChanged=");
            return c21.b(sb, this.d, ")");
        }
    }

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13815a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Configs.PresentationView.values().length];
            try {
                iArr[Configs.PresentationView.OverallView.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Configs.PresentationView.DetailView.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13815a = iArr;
            int[] iArr2 = new int[PresentationTransformStrategy.ScrollDirection.values().length];
            try {
                iArr2[PresentationTransformStrategy.ScrollDirection.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PresentationTransformStrategy.ScrollDirection.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function3<Float, Float, Float, Unit> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(a aVar) {
            super(3);
            this.this$0 = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
            invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f, float f2, float f3) {
            this.this$0.d.a();
            nne nne = this.this$0.d;
            float f4 = nne.f7673a.d;
            float f5 = nne.b.d;
            nne.d(300, f4, f5, f - f4, f2 - f5);
            lne.a aVar = this.this$0.c.f6842a;
            float f6 = aVar.c;
            aVar.b = f6;
            aVar.f = true;
            aVar.f = false;
            aVar.f6843a = f6;
            aVar.c = f6 + (f3 - f6);
            aVar.d = AnimationUtils.currentAnimationTimeMillis();
            aVar.e = 300;
            aVar.getClass();
            aVar.getClass();
        }
    }

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculateSnapback] the size or aspect ratio of content has changed, recorrect position now";
        }
    }

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function4<Float, Float, Float, Float, tii> {
        public static final g INSTANCE = new g();

        public g() {
            super(4);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ tii invoke(Float f, Float f2, Float f3, Float f4) {
            return invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue());
        }

        public final tii invoke(float f, float f2, float f3, float f4) {
            LinkedList linkedList = tii.d;
            tii b = tii.b.b();
            b.q3(f, f2, f3, f4);
            return b;
        }
    }

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function4<Float, Float, Float, Float, Unit> {
        final /* synthetic */ g38 $operating;
        final /* synthetic */ a this$0;

        /* compiled from: ScrollablePresentationTransformStrategy.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.a$h$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0725a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f13816a;

            static {
                int[] iArr = new int[PresentationTransformStrategy.ScrollDirection.values().length];
                try {
                    iArr[PresentationTransformStrategy.ScrollDirection.HORIZONTAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PresentationTransformStrategy.ScrollDirection.VERTICAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f13816a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(a aVar, g38 g38) {
            super(4);
            this.this$0 = aVar;
            this.$operating = g38;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3, Float f4) {
            invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f, float f2, float f3, float f4) {
            float f5;
            a aVar = this.this$0;
            int i = C0725a.f13816a[aVar.e.d.ordinal()];
            b bVar = aVar.e;
            if (i == 1) {
                f5 = bVar.h.L1() / (f4 - f2);
            } else if (i == 2) {
                f5 = bVar.h.m2() / (f3 - f);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            g38 g38 = this.$operating;
            red red = this.this$0.e.f;
            g38.q1(f5, f5, red.d / 2.0f, red.e / 2.0f);
            g38.e3(this.$operating, this.this$0.h);
            this.this$0.m(this.$operating);
        }
    }

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function4<Float, Float, Float, Float, Unit> {
        final /* synthetic */ PointF $mapToScreen;
        final /* synthetic */ a this$0;

        /* compiled from: ScrollablePresentationTransformStrategy.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.a$i$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0726a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f13817a;

            static {
                int[] iArr = new int[PresentationTransformStrategy.ScrollDirection.values().length];
                try {
                    iArr[PresentationTransformStrategy.ScrollDirection.HORIZONTAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PresentationTransformStrategy.ScrollDirection.VERTICAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f13817a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(a aVar, PointF pointF) {
            super(4);
            this.this$0 = aVar;
            this.$mapToScreen = pointF;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3, Float f4) {
            invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f, float f2, float f3, float f4) {
            this.this$0.d.a();
            int i = C0726a.f13817a[this.this$0.e.d.ordinal()];
            if (i == 1) {
                float coerceAtMost = RangesKt.coerceAtMost((-(f3 - f)) + this.this$0.e.f.d, 0.0f);
                nne nne = this.this$0.d;
                float f5 = nne.b.d;
                nne.b(nne.f7673a.d, f5, this.$mapToScreen.x, 0.0f, coerceAtMost, 0.0f, f5, f5);
            } else if (i == 2) {
                a aVar = this.this$0;
                float f6 = aVar.d.f7673a.d;
                float coerceAtMost2 = RangesKt.coerceAtMost((-(f4 - f2)) + aVar.e.f.e, 0.0f);
                nne nne2 = this.this$0.d;
                nne2.b(nne2.f7673a.d, nne2.b.d, 0.0f, this.$mapToScreen.y, f6, f6, coerceAtMost2, 0.0f);
            }
        }
    }

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0 {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            return null;
        }
    }

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function4<Float, Float, Float, Float, Unit> {
        final /* synthetic */ float $distanceX;
        final /* synthetic */ float $distanceY;
        final /* synthetic */ Function5<Float, Float, Float, Float, Function0<Float>, Float> $ensureLowerLimitation;
        final /* synthetic */ Function5<Float, Float, Float, Float, Function0<Float>, Float> $ensureUpperLimitation;
        final /* synthetic */ a this$0;

        /* compiled from: ScrollablePresentationTransformStrategy.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.a$k$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0727a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f13818a;

            static {
                int[] iArr = new int[PresentationTransformStrategy.ScrollDirection.values().length];
                try {
                    iArr[PresentationTransformStrategy.ScrollDirection.HORIZONTAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PresentationTransformStrategy.ScrollDirection.VERTICAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f13818a = iArr;
            }
        }

        /* compiled from: ScrollablePresentationTransformStrategy.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<Float> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        /* compiled from: ScrollablePresentationTransformStrategy.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<Float> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        /* compiled from: ScrollablePresentationTransformStrategy.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function0<Float> {
            final /* synthetic */ float $containerWidth;
            final /* synthetic */ float $contentWidth;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(float f, float f2) {
                super(0);
                this.$contentWidth = f;
                this.$containerWidth = f2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(RangesKt.coerceAtMost((-this.$contentWidth) + this.$containerWidth, 0.0f));
            }
        }

        /* compiled from: ScrollablePresentationTransformStrategy.kt */
        /* loaded from: classes8.dex */
        public static final class e extends Lambda implements Function0<Float> {
            final /* synthetic */ float $containerHeight;
            final /* synthetic */ float $contentHeight;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(float f, float f2) {
                super(0);
                this.$contentHeight = f;
                this.$containerHeight = f2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(RangesKt.coerceAtMost((-this.$contentHeight) + this.$containerHeight, 0.0f));
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function5<? super java.lang.Float, ? super java.lang.Float, ? super java.lang.Float, ? super java.lang.Float, ? super kotlin.jvm.functions.Function0<java.lang.Float>, java.lang.Float> */
        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function5<? super java.lang.Float, ? super java.lang.Float, ? super java.lang.Float, ? super java.lang.Float, ? super kotlin.jvm.functions.Function0<java.lang.Float>, java.lang.Float> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(a aVar, Function5<? super Float, ? super Float, ? super Float, ? super Float, ? super Function0<Float>, Float> function5, Function5<? super Float, ? super Float, ? super Float, ? super Float, ? super Function0<Float>, Float> function52, float f, float f2) {
            super(4);
            this.this$0 = aVar;
            this.$ensureLowerLimitation = function5;
            this.$ensureUpperLimitation = function52;
            this.$distanceX = f;
            this.$distanceY = f2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3, Float f4) {
            invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f, float f2, float f3, float f4) {
            this.this$0.d.a();
            int i = C0727a.f13818a[this.this$0.e.d.ordinal()];
            if (i == 1) {
                float floatValue = this.$ensureLowerLimitation.invoke(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), new d(f3 - f, this.this$0.e.f.d)).floatValue();
                float floatValue2 = this.$ensureUpperLimitation.invoke(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), b.INSTANCE).floatValue();
                nne nne = this.this$0.d;
                float f5 = nne.f7673a.c;
                float f6 = nne.b.c;
                float coerceIn = RangesKt.coerceIn(this.$distanceX + f5, floatValue, floatValue2);
                nne nne2 = this.this$0.d;
                nne2.d(300, f5, f6, coerceIn - f5, nne2.b.d - f6);
            } else if (i == 2) {
                float floatValue3 = this.$ensureLowerLimitation.invoke(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), new e(f4 - f2, this.this$0.e.f.e)).floatValue();
                float floatValue4 = this.$ensureUpperLimitation.invoke(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), c.INSTANCE).floatValue();
                nne nne3 = this.this$0.d;
                nne.a aVar = nne3.f7673a;
                float f7 = aVar.c;
                float f8 = nne3.b.c;
                this.this$0.d.d(300, f7, f8, aVar.d - f7, RangesKt.coerceIn(this.$distanceY + f8, floatValue3, floatValue4) - f8);
            }
        }
    }

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function5<Float, Float, Float, Float, Function0<? extends Float>, Float> {
        final /* synthetic */ Function4<Float, Float, Float, Float, Float> $optionLowerLimitation;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function4<? super java.lang.Float, ? super java.lang.Float, ? super java.lang.Float, ? super java.lang.Float, java.lang.Float> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Function4<? super Float, ? super Float, ? super Float, ? super Float, Float> function4) {
            super(5);
            this.$optionLowerLimitation = function4;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Float invoke(Float f, Float f2, Float f3, Float f4, Function0<? extends Float> function0) {
            return invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue(), (Function0<Float>) function0);
        }

        public final Float invoke(float f, float f2, float f3, float f4, Function0<Float> function0) {
            Intrinsics.checkNotNullParameter(function0, "onCalcLimitation");
            float floatValue = this.$optionLowerLimitation.invoke(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)).floatValue();
            if (Float.isNaN(floatValue)) {
                floatValue = function0.invoke().floatValue();
            }
            return Float.valueOf(floatValue);
        }
    }

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function5<Float, Float, Float, Float, Function0<? extends Float>, Float> {
        final /* synthetic */ Function4<Float, Float, Float, Float, Float> $optionUpperLimitation;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function4<? super java.lang.Float, ? super java.lang.Float, ? super java.lang.Float, ? super java.lang.Float, java.lang.Float> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Function4<? super Float, ? super Float, ? super Float, ? super Float, Float> function4) {
            super(5);
            this.$optionUpperLimitation = function4;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Float invoke(Float f, Float f2, Float f3, Float f4, Function0<? extends Float> function0) {
            return invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue(), (Function0<Float>) function0);
        }

        public final Float invoke(float f, float f2, float f3, float f4, Function0<Float> function0) {
            Intrinsics.checkNotNullParameter(function0, "onCalcLimitation");
            float floatValue = this.$optionUpperLimitation.invoke(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)).floatValue();
            if (Float.isNaN(floatValue)) {
                floatValue = function0.invoke().floatValue();
            }
            return Float.valueOf(floatValue);
        }
    }

    public a(Context context, PresentationTransformStrategy.ScrollDirection scrollDirection, Configs.PresentationView presentationView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scrollDirection, "scrollDirection");
        Intrinsics.checkNotNullParameter(presentationView, "defaultView");
        this.f13811a = presentationView;
        lne lne = new lne(context);
        lne.b = i;
        lne.a aVar = lne.f6842a;
        aVar.f = false;
        aVar.f6843a = 1.0f;
        aVar.c = 1.0f;
        aVar.d = AnimationUtils.currentAnimationTimeMillis();
        aVar.e = 250;
        aVar.getClass();
        aVar.getClass();
        aVar.b = aVar.c;
        aVar.f = true;
        this.c = lne;
        nne nne = new nne(context);
        nne.c = j;
        nne.d(250, 0.0f, 0.0f, 0.0f, 0.0f);
        nne.a();
        this.d = nne;
        this.e = new b(scrollDirection);
    }

    public static float n(float f2, float f3, float f4) {
        float f5;
        float coerceIn = RangesKt.coerceIn(0.2f, 0.0f, 1.0f) * (f4 - f3);
        ClosedFloatingPointRange<Float> rangeTo = RangesKt.rangeTo(f3, f3 + coerceIn);
        ClosedFloatingPointRange<Float> rangeTo2 = RangesKt.rangeTo(f4 - coerceIn, f4);
        if (f2 < rangeTo.getEndInclusive().floatValue()) {
            f5 = -RangesKt.coerceIn((rangeTo.getEndInclusive().floatValue() - f2) / (rangeTo.getEndInclusive().floatValue() - rangeTo.getStart().floatValue()), 0.0f, 1.0f);
        } else if (f2 <= rangeTo2.getStart().floatValue()) {
            return 0.0f;
        } else {
            f5 = RangesKt.coerceIn((f2 - rangeTo2.getStart().floatValue()) / (rangeTo2.getEndInclusive().floatValue() - rangeTo2.getStart().floatValue()), 0.0f, 1.0f);
        }
        return f5 * 200.0f;
    }

    public static c t(a aVar, tii tii, k38 k38, k38 k382) {
        boolean z;
        i iVar = i.INSTANCE;
        b bVar = aVar.e;
        boolean z2 = !Intrinsics.areEqual(bVar.e, tii);
        red red = bVar.f;
        boolean z3 = !Intrinsics.areEqual(red, k38);
        red red2 = bVar.g;
        boolean z4 = !Intrinsics.areEqual(red2, k382);
        if (red2.d / red2.e == k382.b() / k382.a()) {
            z = true;
        } else {
            z = false;
        }
        boolean z5 = true ^ z;
        tii tii2 = bVar.e;
        tii2.getClass();
        Intrinsics.checkNotNullParameter(tii, "rect");
        tii2.s(tii);
        red.d = k38.b();
        red.e = k38.a();
        red2.d = k382.b();
        red2.e = k382.a();
        c cVar = new c(z2, z3, z4, z5);
        if (z2 || z3 || z4 || z5) {
            iVar.invoke((i) cVar);
        }
        return cVar;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void a(float f2, float f3) {
        ipm invoke;
        if (this.c.f6842a.f && (invoke = this.b.invoke()) != null) {
            LinkedList linkedList = q38.c;
            q38 b2 = q38.a.b(f2, f3, 0.0f, 0.0f);
            g38.t0(invoke.f, b2);
            try {
                float[] fArr = b2.f8797a;
                PointF pointF = new PointF(fArr[0], fArr[1]);
                CloseableKt.closeFinally(b2, null);
                if (this.f13811a == Configs.PresentationView.DetailView) {
                    int i2 = d.b[this.e.d.ordinal()];
                    if (i2 == 1) {
                        r(-pointF.x, 0.0f, zgj.INSTANCE, ahj.INSTANCE);
                    } else if (i2 == 2) {
                        r(0.0f, -pointF.y, zgj.INSTANCE, ahj.INSTANCE);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(b2, th);
                    throw th2;
                }
            }
        }
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void b(Configs.PresentationView presentationView) {
        Intrinsics.checkNotNullParameter(presentationView, "value");
        if (this.f13811a != presentationView) {
            this.f13811a = presentationView;
            this.f.e = true;
        }
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void c(tii tii, k38 k38, k38 k382, g38 g38) {
        float f2;
        float f3;
        float f4;
        Intrinsics.checkNotNullParameter(tii, "constraintArea");
        Intrinsics.checkNotNullParameter(k38, "containerSize");
        Intrinsics.checkNotNullParameter(k382, "contentSize");
        Intrinsics.checkNotNullParameter(g38, "outOperatingTransform");
        t(this, tii, k38, k382);
        C0724a aVar = this.f;
        boolean z = aVar.b;
        lne lne = this.c;
        if (z && lne.f6842a.f) {
            b bVar = this.e;
            float floatValue = bVar.f13813a.getEndInclusive().floatValue();
            float floatValue2 = ((bVar.f13813a.getEndInclusive().floatValue() - bVar.f13813a.getStart().floatValue()) / 2.0f) + bVar.f13813a.getStart().floatValue();
            int i2 = d.b[bVar.d.ordinal()];
            red red = bVar.f;
            if (i2 == 1) {
                f4 = red.d;
            } else if (i2 == 2) {
                f4 = red.e;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            float f5 = f4 / 2.0f;
            float f6 = f5 - ((floatValue2 * f5) / floatValue);
            float[] fArr = aVar.c.f8797a;
            r(fArr[0], fArr[1], new b(this, f6), new c(this, f6));
        }
        lne.a aVar2 = lne.f6842a;
        boolean z2 = aVar2.f;
        lne.a aVar3 = lne.f6842a;
        if (!z2 && !z2) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - aVar2.d;
            long j2 = aVar2.e;
            if (currentAnimationTimeMillis < j2) {
                float f7 = ((float) currentAnimationTimeMillis) / ((float) j2);
                Interpolator interpolator = lne.b;
                if (interpolator == null) {
                    f3 = chj.a(f7);
                } else {
                    f3 = interpolator.getInterpolation(f7);
                }
                float f8 = aVar2.f6843a;
                aVar2.b = kw5.a(aVar2.c, f8, f3, f8);
            } else {
                aVar3.b = aVar3.c;
                aVar3.f = true;
            }
        }
        nne nne = this.d;
        boolean c2 = nne.c();
        nne.a aVar4 = nne.b;
        nne.a aVar5 = nne.f7673a;
        if (!c2 && !nne.c()) {
            int i3 = nne.d;
            if (i3 == 0) {
                long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis() - aVar5.h;
                long j3 = aVar5.i;
                if (currentAnimationTimeMillis2 < j3) {
                    float f9 = ((float) currentAnimationTimeMillis2) / ((float) j3);
                    Interpolator interpolator2 = nne.c;
                    if (interpolator2 == null) {
                        f2 = chj.a(f9);
                    } else {
                        f2 = interpolator2.getInterpolation(f9);
                    }
                    float f10 = aVar5.b;
                    aVar5.c = kw5.a(aVar5.d, f10, f2, f10);
                    float f11 = aVar4.b;
                    aVar4.c = kw5.a(aVar4.d, f11, f2, f11);
                } else {
                    nne.a();
                }
            } else if (i3 == 1) {
                if (!aVar5.l && !aVar5.g() && !aVar5.b()) {
                    aVar5.c();
                }
                if (!aVar4.l && !aVar4.g() && !aVar4.b()) {
                    aVar4.c();
                }
            }
        }
        if (aVar.d) {
            aVar3.b = aVar3.c;
            aVar3.f = true;
            nne.a();
            aVar.d = false;
        }
        float[] fArr2 = this.g;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.translateM(fArr2, 0, aVar5.c, aVar4.c, 0.0f);
        float f12 = aVar3.b;
        Matrix.scaleM(fArr2, 0, f12, f12, 1.0f);
        g38.k(0, fArr2);
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void d(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (this.f13811a != Configs.PresentationView.OverallView) {
            LinkedList linkedList = g38.g;
            g38 a2 = g38.a.a();
            try {
                a2.k(0, this.g);
                s(a2, new h(this, a2));
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(a2, null);
                C0724a aVar = this.f;
                aVar.b = true;
                q38.Q(aVar.c, 0.0f, 0.0f);
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void e() {
        if (this.f13811a != Configs.PresentationView.OverallView) {
            LinkedList linkedList = g38.g;
            g38 a2 = g38.a.a();
            try {
                g38 a3 = g38.a.a();
                a3.k(0, this.g);
                s(a3, new h(this, a3));
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(a3, null);
                CloseableKt.closeFinally(a2, null);
                C0724a aVar = this.f;
                aVar.b = false;
                q38.Q(aVar.c, 0.0f, 0.0f);
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        }
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void g(float f2, float f3) {
        ipm invoke;
        if (this.c.f6842a.f && this.f13811a != Configs.PresentationView.OverallView && (invoke = this.b.invoke()) != null) {
            LinkedList linkedList = q38.c;
            q38 b2 = q38.a.b(f2, f3, 0.0f, 0.0f);
            g38.t0(invoke.f, b2);
            try {
                float[] fArr = b2.f8797a;
                PointF pointF = new PointF(fArr[0], fArr[1]);
                th = null;
                CloseableKt.closeFinally(b2, th);
                b2 = g38.a.a();
                try {
                    b2.k(0, this.g);
                    s(b2, new i(this, pointF));
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final boolean h() {
        return this.f.b;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void i(tii tii, k38 k38, k38 k382, g38 g38, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(tii, "constraintArea");
        Intrinsics.checkNotNullParameter(k38, "containerSize");
        Intrinsics.checkNotNullParameter(k382, "contentSize");
        Intrinsics.checkNotNullParameter(g38, "outSnapbackTransform");
        LinkedList linkedList = g38.g;
        g38 a2 = g38.a.a();
        try {
            a2.k(0, this.g);
            tii tii2 = (tii) s(a2, g.INSTANCE);
            CloseableKt.closeFinally(a2, null);
            c t = t(this, tii, k38, k382);
            LinkedList linkedList2 = tii.d;
            tii b2 = tii.b.b();
            try {
                b2.q3(0.0f, 0.0f, k38.b(), k38.a());
                g38 q = q(k382, b2);
                g38.s();
                g38.m(q);
                CloseableKt.closeFinally(q, null);
                CloseableKt.closeFinally(b2, null);
                boolean z3 = true;
                boolean z4 = t.f13814a;
                boolean z5 = t.b;
                boolean z6 = t.c;
                if (z4 || z5 || z6 || z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                C0724a aVar = this.f;
                if (z2) {
                    if (!aVar.f13812a) {
                        aVar.f13812a = true;
                        p(this.f13811a);
                    } else if (aVar.e || z) {
                        p(this.f13811a);
                    } else if (z6 || t.d) {
                        cj.a("ScrollablePresentationTransformStrategy", f.INSTANCE);
                        int i2 = d.f13815a[this.f13811a.ordinal()];
                        if (i2 == 1) {
                            o();
                        } else if (i2 == 2) {
                            b bVar = this.e;
                            float[] fArr = tii2.f8797a;
                            float f2 = fArr[0];
                            float f3 = fArr[1];
                            float f4 = fArr[2];
                            float f5 = fArr[3];
                            a2 = g38.a.a();
                            try {
                                int i3 = d.b[bVar.d.ordinal()];
                                red red = bVar.f;
                                if (i3 == 1) {
                                    a2.s();
                                    a2.q1(bVar.f13813a.getEndInclusive().floatValue(), bVar.f13813a.getEndInclusive().floatValue(), 0.0f, red.e / 2.0f);
                                    if (!bVar.b.contains(Float.valueOf(f2))) {
                                        cj.a("ScrollablePresentationTransformStrategy", new f(f2, f4, this));
                                        a2.L1(bVar.b.getStart().floatValue(), 0.0f, 0.0f);
                                    } else {
                                        cj.a("ScrollablePresentationTransformStrategy", new g(f2, f4, this));
                                        a2.L1(f2, 0.0f, 0.0f);
                                    }
                                } else if (i3 == 2) {
                                    a2.s();
                                    a2.q1(bVar.f13813a.getEndInclusive().floatValue(), bVar.f13813a.getEndInclusive().floatValue(), red.d / 2.0f, 0.0f);
                                    if (!bVar.c.contains(Float.valueOf(f3))) {
                                        cj.a("ScrollablePresentationTransformStrategy", new d(f3, f5, this));
                                        a2.L1(0.0f, bVar.c.getStart().floatValue(), 0.0f);
                                    } else {
                                        cj.a("ScrollablePresentationTransformStrategy", new e(f3, f5, this));
                                        a2.L1(0.0f, f3, 0.0f);
                                    }
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                                g38.e3(a2, this.h);
                                m(a2);
                                CloseableKt.closeFinally(a2, null);
                            } finally {
                                try {
                                    throw th;
                                } catch (Throwable th) {
                                }
                            }
                        }
                        this.d.a();
                        lne.a aVar2 = this.c.f6842a;
                        aVar2.b = aVar2.c;
                        aVar2.f = true;
                    }
                }
                if (!aVar.d && !z4 && !z5) {
                    z3 = false;
                }
                aVar.d = z3;
                tii2.getClass();
                tii.b.e(tii2);
                aVar.e = false;
            } finally {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(b2, th);
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
                CloseableKt.closeFinally(a2, th);
            }
        }
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final boolean j() {
        if (!this.c.f6842a.f || !this.d.c() || this.f.b) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void k(Function0<ipm> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.b = function0;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void l(MotionEvent motionEvent, float f2, float f3) {
        ipm invoke;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (this.f13811a != Configs.PresentationView.OverallView && (invoke = this.b.invoke()) != null) {
            LinkedList linkedList = q38.c;
            q38 d2 = q38.a.d(f2, f3, 4);
            g38.t0(invoke.f, d2);
            try {
                float[] fArr = d2.f8797a;
                PointF pointF = new PointF(fArr[0], fArr[1]);
                CloseableKt.closeFinally(d2, null);
                b bVar = this.e;
                int i2 = d.b[bVar.d.ordinal()];
                tii tii = bVar.e;
                C0724a aVar = this.f;
                if (i2 == 1) {
                    float f4 = pointF.x;
                    float[] fArr2 = tii.f8797a;
                    float n = n(f4, fArr2[0], fArr2[2]);
                    aVar.b = true;
                    q38.Q(aVar.c, -n, 0.0f);
                } else if (i2 == 2) {
                    float f5 = pointF.y;
                    float[] fArr3 = tii.f8797a;
                    float n2 = n(f5, fArr3[1], fArr3[3]);
                    aVar.b = true;
                    q38.Q(aVar.c, 0.0f, -n2);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(d2, th);
                    throw th2;
                }
            }
        }
    }

    public final void m(g38 g38) {
        e eVar = new e(this);
        LinkedList linkedList = q38.c;
        q38 c2 = q38.a.c(0.0f, 0.0f, 0.0f);
        q38 c3 = q38.a.c(1.0f, 1.0f, 0.0f);
        Intrinsics.checkNotNullParameter(g38, "transform");
        c2.a(g38);
        c3.a(g38);
        float[] fArr = c2.f8797a;
        eVar.invoke((e) Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(c3.f8797a[0] - fArr[0]));
    }

    public final void o() {
        LinkedList linkedList = g38.g;
        g38 a2 = g38.a.a();
        try {
            a2.s();
            g38.e3(a2, this.h);
            m(a2);
            Unit unit = Unit.INSTANCE;
            th = null;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final void p(Configs.PresentationView presentationView) {
        int i2 = d.f13815a[presentationView.ordinal()];
        if (i2 == 1) {
            o();
        } else if (i2 == 2) {
            b bVar = this.e;
            LinkedList linkedList = g38.g;
            g38 a2 = g38.a.a();
            try {
                int i3 = d.b[bVar.d.ordinal()];
                red red = bVar.f;
                if (i3 == 1) {
                    a2.s();
                    a2.q1(bVar.f13813a.getEndInclusive().floatValue(), bVar.f13813a.getEndInclusive().floatValue(), 0.0f, red.e / 2.0f);
                } else if (i3 == 2) {
                    a2.s();
                    a2.q1(bVar.f13813a.getEndInclusive().floatValue(), bVar.f13813a.getEndInclusive().floatValue(), red.d / 2.0f, 0.0f);
                }
                g38.e3(a2, this.h);
                m(a2);
                Unit unit = Unit.INSTANCE;
                th = null;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    CloseableKt.closeFinally(a2, th);
                }
            }
        }
    }

    public final g38 q(k38 k38, tii tii) {
        tii tii2;
        ClosedFloatingPointRange<Float> closedFloatingPointRange;
        ClosedFloatingPointRange<Float> closedFloatingPointRange2;
        float f2;
        float f3;
        float f4;
        float f5;
        b bVar = this.e;
        PresentationTransformStrategy.ScrollDirection scrollDirection = bVar.d;
        int[] iArr = d.b;
        int i2 = iArr[scrollDirection.ordinal()];
        float[] fArr = tii.f8797a;
        if (i2 == 1) {
            Intrinsics.checkNotNullParameter(k38, "contentSize");
            Intrinsics.checkNotNullParameter(tii, "layoutArea");
            float L1 = tii.L1() * (k38.b() / k38.a());
            float L12 = tii.L1();
            if (L1 > tii.m2()) {
                f2 = fArr[0];
                f3 = fArr[1];
            } else {
                f2 = ((tii.m2() - L1) / 2.0f) + fArr[0];
                f3 = fArr[1];
            }
            LinkedList linkedList = tii.d;
            tii2 = tii.b.c(f2, f3, L1 + f2, L12 + f3);
        } else if (i2 == 2) {
            Intrinsics.checkNotNullParameter(k38, "contentSize");
            Intrinsics.checkNotNullParameter(tii, "layoutArea");
            float b2 = k38.b() / k38.a();
            float m2 = tii.m2();
            float m22 = tii.m2() / b2;
            if (m22 > tii.L1()) {
                f5 = fArr[0];
                f4 = fArr[1];
            } else {
                f5 = fArr[0];
                f4 = fArr[1] + ((tii.L1() - m22) / 2.0f);
            }
            LinkedList linkedList2 = tii.d;
            tii2 = tii.b.c(f5, f4, m2 + f5, m22 + f4);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        tii a2 = hnh.a(k38, tii);
        tii tii3 = bVar.h;
        tii3.getClass();
        Intrinsics.checkNotNullParameter(tii2, "rect");
        tii3.s(tii2);
        tii tii4 = bVar.i;
        tii4.getClass();
        Intrinsics.checkNotNullParameter(a2, "rect");
        tii4.s(a2);
        ClosedFloatingPointRange<Float> rangeTo = RangesKt.rangeTo(1.0f, tii2.m2() / a2.m2());
        Intrinsics.checkNotNullParameter(rangeTo, "<set-?>");
        bVar.f13813a = rangeTo;
        PresentationTransformStrategy.ScrollDirection scrollDirection2 = bVar.d;
        int i3 = iArr[scrollDirection2.ordinal()];
        float[] fArr2 = a2.f8797a;
        float[] fArr3 = tii2.f8797a;
        if (i3 == 1) {
            closedFloatingPointRange = RangesKt.rangeTo(RangesKt.coerceAtMost(fArr2[2] - fArr3[2], 0.0f), 0.0f);
        } else if (i3 == 2) {
            closedFloatingPointRange = RangesKt.rangeTo(0.0f, 0.0f);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNullParameter(closedFloatingPointRange, "<set-?>");
        bVar.b = closedFloatingPointRange;
        int i4 = iArr[scrollDirection2.ordinal()];
        if (i4 == 1) {
            closedFloatingPointRange2 = RangesKt.rangeTo(0.0f, 0.0f);
        } else if (i4 == 2) {
            closedFloatingPointRange2 = RangesKt.rangeTo(RangesKt.coerceAtMost(fArr2[3] - fArr3[3], 0.0f), 0.0f);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNullParameter(closedFloatingPointRange2, "<set-?>");
        bVar.c = closedFloatingPointRange2;
        LinkedList linkedList3 = g38.g;
        g38 a3 = g38.a.a();
        a3.s();
        a3.a1(a2.m2(), a2.L1(), 1.0f);
        a3.L1(fArr2[0], fArr2[1], 0.0f);
        tii.b.e(a2);
        tii.b.e(tii2);
        return a3;
    }

    public final void r(float f2, float f3, Function4<? super Float, ? super Float, ? super Float, ? super Float, Float> function4, Function4<? super Float, ? super Float, ? super Float, ? super Float, Float> function42) {
        l lVar = new l(function4);
        m mVar = new m(function42);
        LinkedList linkedList = g38.g;
        g38 a2 = g38.a.a();
        try {
            a2.k(0, this.g);
            s(a2, new k(this, lVar, mVar, f2, f3));
            Unit unit = Unit.INSTANCE;
            th = null;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final <R> R s(g38 g38, Function4<? super Float, ? super Float, ? super Float, ? super Float, ? extends R> function4) {
        tii tii = this.e.i;
        float[] fArr = tii.f8797a;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float L1 = tii.L1() + f3;
        LinkedList linkedList = q38.c;
        q38 d2 = q38.a.d(f2, f3, 4);
        g38.t0(g38, d2);
        q38 d3 = q38.a.d(tii.m2() + f2, L1, 4);
        g38.t0(g38, d3);
        float[] fArr2 = d2.f8797a;
        Float valueOf = Float.valueOf(fArr2[0]);
        Float valueOf2 = Float.valueOf(fArr2[1]);
        float[] fArr3 = d3.f8797a;
        return (R) function4.invoke(valueOf, valueOf2, Float.valueOf(fArr3[0]), Float.valueOf(fArr3[1]));
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy
    public final void f() {
    }
}
