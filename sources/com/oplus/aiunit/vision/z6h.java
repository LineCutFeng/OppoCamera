package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.scroll.COUIIOverScroller;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: PickedYearPresentation.kt */
@SourceDebugExtension({"SMAP\nPickedYearPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedYearPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/PickedYearPresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n1#2:373\n*E\n"})
/* loaded from: classes10.dex */
public final class z6h extends cw1<q6h, k7h> {
    public static final w6h c0 = new w6h();
    public final String R;
    public final Lazy S = LazyKt.lazy(new x6h(this));
    public final Lazy T = LazyKt.lazy(new b7h(this));
    public final v6h U = new v6h(-1);
    public final a7h V;
    public final boolean W;
    public final boolean X;
    public final d7h Y;
    public final ff Z;
    public xs7 a0;
    public final c7h b0;

    /* compiled from: PickedYearPresentation.kt */
    /* loaded from: classes10.dex */
    public static final class a implements TimelineView.d {

        /* renamed from: a  reason: collision with root package name */
        public int f12865a = -1;
        public int b;
        public int c;
        public final /* synthetic */ z6h d;

        public a(z6h z6h) {
            this.d = z6h;
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.d
        public final void a(MotionEvent motionEvent) {
            int i;
            Object obj;
            float f;
            boolean z;
            Intrinsics.checkNotNullParameter(motionEvent, "eventMove");
            int x = ((int) motionEvent.getX()) - this.b;
            this.b = (int) motionEvent.getX();
            int i2 = this.c;
            if (i2 * x >= 0) {
                this.c = i2 + x;
            } else {
                this.c = 0;
            }
            z6h z6h = this.d;
            gam g = z6h.n().g(this.f12865a);
            if (g != null) {
                int i3 = this.c;
                Lazy lazy = z6h.S;
                int intValue = ((Number) lazy.getValue()).intValue();
                IntRange intRange = g.e;
                if (i3 >= intValue) {
                    this.c = 0;
                    i = ((Number) tgc.f(Integer.valueOf(g.l - 1), Integer.valueOf(intRange.getFirst()), Integer.valueOf(intRange.getLast()))).intValue();
                } else if (this.c <= (-((Number) lazy.getValue()).intValue())) {
                    this.c = 0;
                    i = ((Number) tgc.f(Integer.valueOf(g.l + 1), Integer.valueOf(intRange.getFirst()), Integer.valueOf(intRange.getLast()))).intValue();
                } else {
                    i = g.l;
                }
                Float f2 = null;
                if (i != g.l) {
                    Context context = z6h.o().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    VibratorUtils.d(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
                    g.d(i);
                    z6h.o().invalidate();
                    kg8.e(z6h.R, "onHorizontalSliding. coverIndex=" + g.l, null);
                }
                z6h.o().k();
                z6h.A = g.l;
                k7h V = z6h.V();
                int i4 = g.l;
                if (V.K != -1) {
                    if (V.M == 1.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        V.K = i4;
                        kg8.e("PickedYearSlotDrawer", "showSubtitle. subtitle already shown. skip.", null);
                    }
                }
                sum.a("showSubtitle. index=", i4, "PickedYearSlotDrawer", null);
                V.K = i4;
                ValueAnimator valueAnimator = V.L;
                if (valueAnimator != null) {
                    obj = valueAnimator.getAnimatedValue();
                } else {
                    obj = null;
                }
                if (obj instanceof Float) {
                    f2 = (Float) obj;
                }
                if (f2 != null) {
                    f = f2.floatValue();
                } else {
                    f = 0.0f;
                }
                V.M = 1.0f;
                ValueAnimator valueAnimator2 = V.L;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, V.M);
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(new COUIEaseInterpolator());
                ofFloat.addUpdateListener(new wyn(V, 1));
                ofFloat.start();
                V.L = ofFloat;
            }
            TimelineView o = z6h.o();
            ff ffVar = z6h.Z;
            o.removeCallbacks(ffVar);
            z6h.o().postDelayed(ffVar, 2000);
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.d
        public final boolean b(MotionEvent motionEvent) {
            gam g;
            Intrinsics.checkNotNullParameter(motionEvent, "eventDown");
            z6h z6h = this.d;
            if (!z6h.h) {
                return false;
            }
            this.b = (int) motionEvent.getX();
            this.f12865a = -1;
            Pair s = BaseLayouter.s(z6h.i(), (int) motionEvent.getX(), (int) motionEvent.getY(), null, false, false, 60);
            int intValue = ((Number) s.component1()).intValue();
            int intValue2 = ((Number) s.component2()).intValue();
            String str = z6h.R;
            if (intValue == -1 || (g = z6h.n().g(intValue)) == null) {
                sum.a("onInterceptHorizontalSlide. skip. itemIndex=", intValue2, str, null);
                return false;
            }
            int i = g.j;
            String str2 = g.f4497a;
            if (i > 1) {
                this.f12865a = intValue;
                z6h.n().l(intValue);
                StringBuilder sb = new StringBuilder("onInterceptHorizontalSlide. Enter horizontalSlide mode. nodeIndex=");
                sb.append(intValue);
                sb.append(", node=");
                sb.append(str2);
                sb.append(", itemCount=");
                d3c.a(sb, g.j, str, null);
                if (intValue2 >= 0) {
                    return true;
                }
                return false;
            }
            if3.b("onInterceptHorizontalSlide. itemCount<=1. skip. node=", str2, str, null);
            return false;
        }
    }

    /* compiled from: PickedYearPresentation.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $durationTime;
        final /* synthetic */ int $dy;
        final /* synthetic */ int $finalIndex;
        final /* synthetic */ boolean $isDownWhenTop;
        final /* synthetic */ boolean $isUpWhenBottom;
        final /* synthetic */ Rect $rect;
        final /* synthetic */ int $viewCenter;
        final /* synthetic */ z6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2, int i3, Rect rect, z6h z6h, boolean z, boolean z2, int i4) {
            super(0);
            this.$dy = i;
            this.$finalIndex = i2;
            this.$viewCenter = i3;
            this.$rect = rect;
            this.this$0 = z6h;
            this.$isDownWhenTop = z;
            this.$isUpWhenBottom = z2;
            this.$durationTime = i4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "snapToCenterItem. Snap to center item. dy=" + this.$dy + ", finalIndex=" + this.$finalIndex + " viewCenter:" + this.$viewCenter + " centerY:" + this.$rect.centerY() + " rect:" + this.$rect + " scrollPosition:" + ((q6h) this.this$0.i()).A + " paddingTop:" + ((q6h) this.this$0.i()).j + " paddingBottom:" + ((q6h) this.this$0.i()).k + " viewHeight:" + ((q6h) this.this$0.i()).i + " scrollStart:" + ((q6h) this.this$0.i()).T() + " scrollLimit:" + ((q6h) this.this$0.i()).S() + " isDownWhenTop:" + this.$isDownWhenTop + " isUpWhenBottom:" + this.$isUpWhenBottom + " forceTime:" + this.$durationTime;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z6h(glb glb, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(glb, lifecycleCoroutineScope);
        Intrinsics.checkNotNullParameter(glb, "config");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
        this.R = "TIMELINE.PickedYearPresentation#" + glb.f4628a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.V = new a7h(this, context);
        this.W = true;
        this.X = true;
        this.Y = new d7h(this);
        this.Z = new ff(this, 5);
        this.b0 = new c7h(this);
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void A() {
        super.A();
        o().h(this.Y);
        o().setOnHorizontalSlideListener(new a(this));
        o().g(this.b0);
        a7h a7h = this.V;
        a7h.b.m = 0.03f;
        a7h.c.m = 0.03f;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    @Override // com.oplus.aiunit.vision.jt1
    public final qna D(jt1<?> jt1, int i, int i2) {
        Intrinsics.checkNotNullParameter(jt1, TypedValues.AttributesType.S_TARGET);
        if (i == -1 || i2 == -1) {
            return new awk(i(), jt1.i());
        }
        if (Intrinsics.areEqual(jt1.i.f4628a, "PICKED_MONTH")) {
            return new o6h(this, jt1, true);
        }
        if (Intrinsics.areEqual(jt1.i.f4628a, "PICKED_DAY")) {
            return new n6h(this, jt1, false);
        }
        if (CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH", "DAY_MORE_COL", "DAY", "DAY_LESS_COL"}).contains(jt1.i.f4628a)) {
            return new f4h(this, jt1, ((Number) this.T.getValue()).intValue(), true);
        }
        return new awk(i(), jt1.i());
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.jt1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int G() {
        /*
            r5 = this;
            boolean r0 = r5.h
            if (r0 == 0) goto L_0x005b
            com.oplus.aiunit.vision.glb r0 = r5.i
            int r0 = r0.b
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L_0x000d
            goto L_0x000e
        L_0x000d:
            r2 = r1
        L_0x000e:
            if (r2 == 0) goto L_0x005b
            com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r0 = r5.i()
            com.oplus.aiunit.vision.q6h r0 = (com.oplus.aiunit.vision.q6h) r0
            boolean r0 = r0.z()
            if (r0 == 0) goto L_0x001d
            goto L_0x005b
        L_0x001d:
            com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r0 = r5.i()
            com.oplus.aiunit.vision.q6h r0 = (com.oplus.aiunit.vision.q6h) r0
            int r2 = r0.i
            int r3 = r0.j
            int r2 = r2 - r3
            int r0 = r0.k
            r4 = 2
            int r0 = com.oplus.aiunit.vision.kk.b(r2, r0, r4, r3)
            com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r2 = r5.i()
            com.oplus.aiunit.vision.q6h r2 = (com.oplus.aiunit.vision.q6h) r2
            boolean r3 = r2.u()
            if (r3 == 0) goto L_0x003d
            r2 = r1
            goto L_0x0043
        L_0x003d:
            kotlin.ranges.IntRange r2 = r2.m
            int r2 = r2.getLast()
        L_0x0043:
            com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r3 = r5.i()
            android.graphics.Rect r4 = r5.e
            r3.N(r1, r2, r4)
            int r1 = r4.centerY()
            int r1 = r1 - r0
            com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r5 = r5.i()
            com.oplus.aiunit.vision.q6h r5 = (com.oplus.aiunit.vision.q6h) r5
            int r5 = r5.A
            int r1 = r1 - r5
            return r1
        L_0x005b:
            int r5 = super.G()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z6h.G():int");
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void J(boolean z) {
        kg8.K(this.R, "setRevertLayoutDirection. PickedMonthPresentation don't support revertLayoutDirection, skip.", null);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean K() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean L() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void N(glb glb) {
        Intrinsics.checkNotNullParameter(glb, "config");
        super.N(glb);
        k7h k7h = new k7h(o());
        this.d.add(k7h);
        Intrinsics.checkNotNullParameter(k7h, "<set-?>");
        this.G = k7h;
        c0();
    }

    /* Return type fixed from 'com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer' to match base method */
    @Override // com.oplus.aiunit.vision.cw1
    public final k7h Y() {
        k7h k7h = new k7h(o());
        this.d.add(k7h);
        return k7h;
    }

    @Override // com.oplus.aiunit.vision.jt1, com.oplus.aiunit.vision.lae
    public final void a() {
        super.a();
        d0(0);
    }

    @Override // com.oplus.aiunit.vision.cw1
    public final boolean a0(int i) {
        gam g = n().g(((q6h) i()).J(i));
        boolean z = false;
        if (g != null && g.l == i) {
            z = true;
        }
        return !z;
    }

    public final void c0() {
        COUIIOverScroller cOUIIOverScroller;
        TimelineView o = o();
        if (this.h) {
            boolean z = true;
            if (this.i.b != 1) {
                z = false;
            }
            if (z) {
                cOUIIOverScroller = this.V;
                o.setOverScroller(cOUIIOverScroller);
            }
        }
        cOUIIOverScroller = o().getDefaultOverScroller();
        o.setOverScroller(cOUIIOverScroller);
    }

    public final void d0(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.h) {
            if (this.i.b == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z && !((q6h) i()).z()) {
                Rect rect = new Rect();
                q6h q6h = (q6h) i();
                int i2 = q6h.i;
                int i3 = q6h.j;
                int b2 = kk.b(i2 - i3, q6h.k, 2, i3);
                int Z = ((q6h) i()).Z(((q6h) i()).A + b2, rect);
                int centerY = (rect.centerY() - b2) - ((q6h) i()).A;
                if (centerY >= 0 || !((q6h) i()).z()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (centerY <= 0 || !((q6h) i()).y()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (Math.abs(centerY) > 5 && !z2 && !z3) {
                    if (i < 0) {
                        o().h.a(centerY, RangesKt.coerceAtMost((int) (((((float) Math.abs(centerY)) / ((float) o().getHeight())) + ((float) 1)) * ((float) 300)), 2000));
                    } else if (i == 0) {
                        o().scrollBy(0, centerY);
                    } else {
                        o().h.a(centerY, i);
                    }
                }
                kg8.i(this.R, new b(centerY, Z, b2, rect, this, z2, z3, i), 2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean h() {
        return this.W;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean j() {
        return this.X;
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final boolean k() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final String m() {
        return this.R;
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void s() {
        super.s();
        c0();
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final BaseLayouter t() {
        return new q6h(this.i, new y6h(this), this.D);
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void v() {
        TimelineView o = o();
        o.getClass();
        d7h d7h = this.Y;
        Intrinsics.checkNotNullParameter(d7h, "listener");
        o.d0.remove(d7h);
        o().setOnHorizontalSlideListener(null);
        super.v();
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void w(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Z(canvas);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void y(Canvas canvas) {
        ow1 ow1;
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        qna qna = this.n;
        d95 d95 = null;
        if (qna instanceof ow1) {
            ow1 = (ow1) qna;
        } else {
            ow1 = null;
        }
        if (ow1 != null) {
            Iterator<Map.Entry<Integer, d95>> it = ow1.e.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    d95 value = it.next().getValue();
                    if (value != null) {
                        d95 = value;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (d95 != null) {
                f = d95.b;
            } else {
                f = 1.0f;
            }
            v6h v6h = this.U;
            v6h.f6426a = f;
            S(canvas, v6h);
        }
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void z() {
        super.z();
        c0();
        d0(0);
    }
}
