package com.oplus.gallery.photo_page.ui.section.details.transition.controller;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.hb5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tue;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PositionController.kt */
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0839a f14362a;
    public float b;
    public float c;
    public float d;
    public final Lazy e;

    /* compiled from: PositionController.kt */
    /* renamed from: com.oplus.gallery.photo_page.ui.section.details.transition.controller.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public interface AbstractC0839a {
        void a(boolean z);

        void b();

        void c(float f);
    }

    /* compiled from: PositionController.kt */
    @SourceDebugExtension({"SMAP\nPositionController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PositionController.kt\ncom/oplus/gallery/photo_page/ui/section/details/transition/controller/PositionController$PositionValueAnimation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,454:1\n1#2:455\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final Function1<Float, Unit> f14363a;
        public final Function0<Unit> b;
        public float c;
        public float d;
        public final Lazy e;
        public final Lazy f;

        /* compiled from: PositionController.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.details.transition.controller.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0840a extends Lambda implements Function0<String> {
            final /* synthetic */ Throwable $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0840a(Throwable th) {
                super(0);
                this.$it = th;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return hb5.b(this.$it, new StringBuilder("[cancel] failure = "));
            }
        }

        public b() {
            this(null, null);
        }

        public final void a() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                c().cancel();
                b().cancel();
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                kg8.s("PositionValueAnimation", 3, null, new C0840a(r4), 4);
            }
        }

        public final COUISpringAnimation b() {
            return (COUISpringAnimation) this.f.getValue();
        }

        public final COUISpringAnimation c() {
            return (COUISpringAnimation) this.e.getValue();
        }

        public b(Function0 function0, Function1 function1) {
            this.f14363a = function1;
            this.b = function0;
            this.c = Float.MAX_VALUE;
            this.d = Float.MAX_VALUE;
            this.e = LazyKt.lazy(new g(this));
            this.f = LazyKt.lazy(new f(this));
        }
    }

    /* compiled from: PositionController.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ float $velocity;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f, a aVar) {
            super(0);
            this.$velocity = f;
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[snapBack]  velocity = ");
            sb.append(this.$velocity);
            sb.append(", currentPosition = ");
            sb.append(this.this$0.a());
            sb.append(", positionRange = [");
            sb.append(this.this$0.b);
            sb.append(BaseDrawConfig.ELLIPSIS);
            return tue.b(sb, this.this$0.c, ']');
        }
    }

    /* compiled from: PositionController.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ float $velocity;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f, a aVar) {
            super(0);
            this.$velocity = f;
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[snapExpand] velocity = ");
            sb.append(this.$velocity);
            sb.append(", currentPosition = ");
            sb.append(this.this$0.a());
            sb.append(", positionRange = [");
            sb.append(this.this$0.b);
            sb.append(BaseDrawConfig.ELLIPSIS);
            return tue.b(sb, this.this$0.c, ']');
        }
    }

    /* compiled from: PositionController.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<b> {
        final /* synthetic */ a this$0;

        /* compiled from: PositionController.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.details.transition.controller.a$e$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0841a extends Lambda implements Function1<Float, Unit> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0841a(a aVar) {
                super(1);
                this.this$0 = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f) {
                this.this$0.b(f, false);
            }
        }

        /* compiled from: PositionController.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                AbstractC0839a aVar = this.this$0.f14362a;
                if (aVar != null) {
                    aVar.b();
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            return new b(new b(this.this$0), new C0841a(this.this$0));
        }
    }

    public a() {
        this(null);
    }

    public final float a() {
        boolean z;
        float f = this.d;
        if (f == Float.MAX_VALUE) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.b;
        }
        return f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(float r9, boolean r10) {
        /*
            r8 = this;
            com.oplus.gallery.photo_page.ui.section.details.transition.controller.a$a r0 = r8.f14362a
            if (r10 == 0) goto L_0x0076
            float r10 = r8.a()
            float r9 = r9 - r10
            float r10 = r8.a()
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r2 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L_0x0018
            r2 = r3
            goto L_0x0019
        L_0x0018:
            r2 = r4
        L_0x0019:
            if (r2 != 0) goto L_0x0067
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0020
            goto L_0x0021
        L_0x0020:
            r3 = r4
        L_0x0021:
            if (r3 == 0) goto L_0x0024
            goto L_0x0067
        L_0x0024:
            float r1 = r8.b
            float r2 = r8.c
            float r1 = java.lang.Math.max(r1, r2)
            float r2 = r8.b
            float r3 = r8.c
            float r2 = java.lang.Math.min(r2, r3)
            float r3 = r1 - r2
            float r3 = java.lang.Math.abs(r3)
            int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = 1084227584(0x40a00000, float:5.0)
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r4 >= 0) goto L_0x0054
            float r10 = r10 - r2
            float r10 = java.lang.Math.abs(r10)
            float r10 = r10 * r7
            float r10 = r10 / r3
            float r10 = kotlin.ranges.RangesKt.coerceAtMost(r10, r7)
        L_0x004f:
            float r7 = r7 - r10
            float r7 = r7 * r9
            float r7 = r7 / r6
            float r7 = r7 * r5
            goto L_0x0065
        L_0x0054:
            int r2 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r2 <= 0) goto L_0x0064
            float r10 = r10 - r1
            float r10 = java.lang.Math.abs(r10)
            float r10 = r10 * r7
            float r10 = r10 / r3
            float r10 = kotlin.ranges.RangesKt.coerceAtMost(r10, r7)
            goto L_0x004f
        L_0x0064:
            r7 = r9
        L_0x0065:
            float r7 = r7 - r9
            goto L_0x0068
        L_0x0067:
            r7 = 0
        L_0x0068:
            float r9 = r9 + r7
            float r10 = r8.a()
            float r10 = r10 + r9
            r8.d = r10
            if (r0 == 0) goto L_0x007d
            r0.c(r10)
            goto L_0x007d
        L_0x0076:
            r8.d = r9
            if (r0 == 0) goto L_0x007d
            r0.c(r9)
        L_0x007d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.transition.controller.a.b(float, boolean):void");
    }

    public final void c(float f) {
        Object obj;
        boolean z;
        boolean z2;
        boolean z3;
        kg8.c("PositionController", 3, new c(f, this));
        b bVar = (b) this.e.getValue();
        float a2 = a();
        bVar.c = a2;
        float f2 = this.b;
        bVar.d = f2;
        try {
            Result.Companion companion = Result.Companion;
            z = false;
            if (a2 == Float.MAX_VALUE) {
                z2 = true;
            } else {
                z2 = false;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!z2) {
            if (f2 == Float.MAX_VALUE) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                bVar.c().cancelComplete();
                if (bVar.c == bVar.d) {
                    z = true;
                }
                if (z) {
                    kg8.c("PositionValueAnimation", 3, new b(bVar));
                    if (!bVar.b().isRunning()) {
                        Function1<Float, Unit> function1 = bVar.f14363a;
                        if (function1 != null) {
                            function1.invoke(Float.valueOf(bVar.d));
                        }
                        Function0<Unit> function0 = bVar.b;
                        if (function0 != null) {
                            function0.invoke();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!bVar.b().isRunning()) {
                    bVar.b().setStartValue(bVar.c);
                    bVar.b().setStartVelocity(f);
                }
                bVar.b().animateToFinalPosition(bVar.d);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
                Throwable r7 = Result.m102exceptionOrNullimpl(obj);
                if (r7 != null) {
                    kg8.s("PositionValueAnimation", 3, null, new c(r7), 4);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("finalPosition value is UNSET".toString());
        }
        throw new IllegalArgumentException("startPosition value is UNSET".toString());
    }

    public final void d(float f) {
        Object obj;
        boolean z;
        boolean z2;
        boolean z3;
        kg8.c("PositionController", 3, new d(f, this));
        b bVar = (b) this.e.getValue();
        float a2 = a();
        bVar.c = a2;
        float f2 = this.c;
        bVar.d = f2;
        try {
            Result.Companion companion = Result.Companion;
            z = false;
            if (a2 == Float.MAX_VALUE) {
                z2 = true;
            } else {
                z2 = false;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!z2) {
            if (f2 == Float.MAX_VALUE) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                bVar.b().cancelComplete();
                if (bVar.c == bVar.d) {
                    z = true;
                }
                if (z) {
                    kg8.c("PositionValueAnimation", 3, new d(bVar));
                    if (!bVar.c().isRunning()) {
                        Function1<Float, Unit> function1 = bVar.f14363a;
                        if (function1 != null) {
                            function1.invoke(Float.valueOf(bVar.d));
                        }
                        Function0<Unit> function0 = bVar.b;
                        if (function0 != null) {
                            function0.invoke();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!bVar.c().isRunning()) {
                    bVar.c().setStartValue(bVar.c);
                    bVar.c().setStartVelocity(f);
                }
                bVar.c().animateToFinalPosition(bVar.d);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
                Throwable r7 = Result.m102exceptionOrNullimpl(obj);
                if (r7 != null) {
                    kg8.s("PositionValueAnimation", 3, null, new e(r7), 4);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("finalPosition value is UNSET".toString());
        }
        throw new IllegalArgumentException("startPosition value is UNSET".toString());
    }

    public a(AbstractC0839a aVar) {
        this.f14362a = aVar;
        this.b = Float.MAX_VALUE;
        this.c = Float.MAX_VALUE;
        this.d = Float.MAX_VALUE;
        this.e = LazyKt.lazy(new e(this));
    }
}
