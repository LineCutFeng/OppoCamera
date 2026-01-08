package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SimpleSlidingSelectProcessor.kt */
@SourceDebugExtension({"SMAP\nSimpleSlidingSelectProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleSlidingSelectProcessor.kt\ncom/oplus/gallery/business_lib/ui/fragment/SimpleSlidingSelectProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"})
/* loaded from: classes8.dex */
public final class xqk extends otk {
    public final Function2<Integer, MotionEvent, Unit> A;
    public final Function3<Float, Float, Boolean, Integer> B;
    public final Function1<Integer, Boolean> C;
    public MotionEvent F;
    public boolean G;
    public final View y;
    public final mma z;
    public final Lazy D = LazyKt.lazy(uqk.INSTANCE);
    public int E = -1;
    public final yye H = new yye(this, 1);
    public final g31 I = new g31(this, 4);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xqk(RecyclerView recyclerView, BaseListAdapter baseListAdapter, ar1 ar1, br1 br1, cr1 cr1) {
        super(recyclerView);
        Intrinsics.checkNotNullParameter(recyclerView, "targetView");
        Intrinsics.checkNotNullParameter(baseListAdapter, "selector");
        this.y = recyclerView;
        this.z = baseListAdapter;
        this.A = ar1;
        this.B = br1;
        this.C = cr1;
        this.w.setIsLongpressEnabled(false);
    }

    @Override // com.oplus.aiunit.vision.otk
    public final int a(float f, float f2, boolean z) {
        Float valueOf = Float.valueOf(f2);
        View view = this.y;
        float floatValue = ((Number) tgc.f(valueOf, Float.valueOf((float) view.getTop()), Float.valueOf((float) view.getBottom()))).floatValue();
        Function3<Float, Float, Boolean, Integer> function3 = this.B;
        if (function3 != null) {
            return function3.invoke(Float.valueOf(f), Float.valueOf(floatValue), Boolean.valueOf(z)).intValue();
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.otk
    public final int b() {
        if (((Boolean) this.D.getValue()).booleanValue()) {
            return 1;
        }
        return 36;
    }

    @Override // com.oplus.aiunit.vision.otk
    public final void c(int i) {
        Boolean bool;
        Function1<Integer, Boolean> function1 = this.C;
        if (function1 != null) {
            bool = function1.invoke(Integer.valueOf(i));
        } else {
            bool = null;
        }
        Function2<Integer, MotionEvent, Unit> function2 = this.A;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), this.F);
        }
        if (this.m && !Intrinsics.areEqual(bool, Boolean.TRUE) && function2 != null) {
            function2.invoke(Integer.valueOf(i), this.F);
        }
    }

    @Override // com.oplus.aiunit.vision.otk
    public final void d() {
        kg8.e("SimpleSlidingSelectProcessor", "onSlidingSelectEnd.", null);
        this.z.f();
    }

    @Override // com.oplus.aiunit.vision.otk
    public final void e(int i, int i2, int i3, boolean z) {
        this.z.c(i, i2, i3, z);
    }

    @Override // com.oplus.aiunit.vision.otk
    public final boolean f(int i) {
        sum.a("onSlidingSelectStart. position=", i, "SimpleSlidingSelectProcessor", null);
        if (!this.m || !this.l) {
            return false;
        }
        return this.z.j(i, !this.r);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
        if (r0 != 3) goto L_0x00b2;
     */
    @Override // com.oplus.aiunit.vision.otk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g(android.view.MotionEvent r9) {
        /*
            r8 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = r9.getAction()
            r1 = 2
            r2 = -1
            android.view.View r3 = r8.y
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L_0x0082
            if (r0 == r4) goto L_0x006c
            if (r0 == r1) goto L_0x001a
            r1 = 3
            if (r0 == r1) goto L_0x006c
            goto L_0x00b2
        L_0x001a:
            int r0 = r8.E
            if (r0 != r2) goto L_0x00b2
            android.view.MotionEvent r0 = r8.F
            if (r0 == 0) goto L_0x0059
            float r1 = r0.getX()
            float r0 = r0.getY()
            float r6 = r9.getX()
            float r7 = r9.getY()
            float r6 = r6 - r1
            float r1 = java.lang.Math.abs(r6)
            float r7 = r7 - r0
            float r0 = java.lang.Math.abs(r7)
            float r6 = r1 * r1
            float r7 = r0 * r0
            float r7 = r7 + r6
            double r6 = (double) r7
            double r6 = java.lang.Math.sqrt(r6)
            float r6 = (float) r6
            int r7 = r8.n
            float r7 = (float) r7
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 >= 0) goto L_0x0050
            r0 = r2
            goto L_0x0057
        L_0x0050:
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0056
            r0 = r5
            goto L_0x0057
        L_0x0056:
            r0 = r4
        L_0x0057:
            r8.E = r0
        L_0x0059:
            int r0 = r8.E
            if (r0 == r2) goto L_0x00b2
            r8.l()
            int r0 = r8.E
            if (r0 == r4) goto L_0x00b2
            android.view.ViewParent r0 = r3.getParent()
            r0.requestDisallowInterceptTouchEvent(r5)
            goto L_0x00b2
        L_0x006c:
            r8.l()
            r0 = 0
            r8.F = r0
            android.view.ViewParent r0 = r3.getParent()
            r0.requestDisallowInterceptTouchEvent(r5)
            boolean r0 = r8.G
            if (r0 == 0) goto L_0x00b2
            r8.G = r5
            boolean r8 = r8.l
            return r8
        L_0x0082:
            r8.G = r5
            r8.r = r5
            r8.E = r2
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r9)
            r8.F = r0
            boolean r0 = r8.m
            if (r0 != 0) goto L_0x00b2
            android.view.ViewParent r0 = r3.getParent()
            r0.requestDisallowInterceptTouchEvent(r4)
            r8.l()
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()
            long r6 = (long) r0
            com.oplus.aiunit.vision.yye r0 = r8.H
            r3.postDelayed(r0, r6)
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()
            long r6 = (long) r0
            long r0 = (long) r1
            long r6 = r6 * r0
            com.oplus.aiunit.vision.g31 r0 = r8.I
            r3.postDelayed(r0, r6)
        L_0x00b2:
            boolean r9 = super.g(r9)
            if (r9 != 0) goto L_0x00c7
            int r9 = r8.d
            if (r9 != r4) goto L_0x00be
            r9 = r4
            goto L_0x00bf
        L_0x00be:
            r9 = r5
        L_0x00bf:
            if (r9 == 0) goto L_0x00c6
            boolean r8 = r8.r
            if (r8 == 0) goto L_0x00c6
            goto L_0x00c7
        L_0x00c6:
            r4 = r5
        L_0x00c7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xqk.g(android.view.MotionEvent):boolean");
    }

    public final void j(boolean z, boolean z2) {
        this.l = z;
        this.w.setIsLongpressEnabled(z2);
        this.m = true;
        this.r = true;
        this.z.m(rmn.d(true, z, false, 12));
    }

    public final void k() {
        this.l = true;
        this.w.setIsLongpressEnabled(false);
        this.m = false;
        this.z.m(rmn.d(false, this.l, false, 12));
        i();
    }

    public final void l() {
        View view = this.y;
        view.removeCallbacks(this.H);
        view.removeCallbacks(this.I);
    }
}
