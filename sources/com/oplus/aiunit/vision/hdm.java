package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.view.g;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TimelineSlidingSelectProcessor.kt */
@SourceDebugExtension({"SMAP\nTimelineSlidingSelectProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineSlidingSelectProcessor.kt\ncom/oplus/gallery/business_lib/timeline/view/TimelineSlidingSelectProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,271:1\n1#2:272\n*E\n"})
/* loaded from: classes8.dex */
public final class hdm extends otk {
    public final nrj A;
    public final Function2<Integer, MotionEvent, Boolean> B;
    public boolean C;
    public MotionEvent E;
    public int F;
    public final TimelineView y;
    public final cph z;
    public int D = -1;
    public final HashSet<Integer> G = new HashSet<>();
    public final y5i H = new y5i(this, 1);
    public final f53 I = new f53(this, 2);
    public final Lazy J = LazyKt.lazy(edm.INSTANCE);

    /* compiled from: TimelineSlidingSelectProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onItemLongClick enterDragMode,index=" + this.$index;
        }
    }

    /* compiled from: TimelineSlidingSelectProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onItemLongClick enterSelectionModeWithPosition,index=" + this.$index;
        }
    }

    /* compiled from: TimelineSlidingSelectProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ hdm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(hdm hdm) {
            super(0);
            this.this$0 = hdm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSlidingSelectStart. skip. selected=" + this.this$0.C;
        }
    }

    /* compiled from: TimelineSlidingSelectProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ hdm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(hdm hdm) {
            super(0);
            this.this$0 = hdm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSlidingSelectStart, isTargetSelected=" + this.this$0.C;
        }
    }

    /* compiled from: TimelineSlidingSelectProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeCallback";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hdm(TimelineView timelineView, cph cph, TimelineViewModel timelineViewModel, g.c cVar) {
        super(timelineView);
        Intrinsics.checkNotNullParameter(timelineView, "targetView");
        Intrinsics.checkNotNullParameter(cph, "prstManager");
        Intrinsics.checkNotNullParameter(timelineViewModel, "selection");
        Intrinsics.checkNotNullParameter(cVar, "onItemLongPressedCallback");
        this.y = timelineView;
        this.z = cph;
        this.A = timelineViewModel;
        this.B = cVar;
        this.w.setIsLongpressEnabled(false);
    }

    @Override // com.oplus.aiunit.vision.otk
    public final int a(float f, float f2, boolean z) {
        int i;
        TimelineView timelineView = this.y;
        if (!(timelineView instanceof TimelineView)) {
            timelineView = null;
        }
        if (timelineView != null) {
            i = timelineView.getScrollY();
        } else {
            i = 0;
        }
        return jt1.g(this.z.d, (int) f, ((int) f2) + i, z, 20);
    }

    @Override // com.oplus.aiunit.vision.otk
    public final int b() {
        if (((Boolean) this.J.getValue()).booleanValue()) {
            return 1;
        }
        return 36;
    }

    @Override // com.oplus.aiunit.vision.otk
    public final void c(int i) {
        kg8.e("TimelineSlidingSelectProcessor", "gesture itemLongClickAction", null);
        boolean isItemSelected = this.A.isItemSelected(i);
        l(i);
        if (this.m && !isItemSelected) {
            l(i);
        }
    }

    @Override // com.oplus.aiunit.vision.otk
    public final void d() {
        kg8.e("TimelineSlidingSelectProcessor", "onSlidingSelectEnd.", null);
        this.z.d.H(true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.util.HashSet<java.lang.Integer> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0072, code lost:
        if (r6 == false) goto L_0x0074;
     */
    @Override // com.oplus.aiunit.vision.otk
    @android.annotation.SuppressLint({"SuspiciousIndentation"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(int r8, int r9, int r10, boolean r11) {
        /*
            r7 = this;
            com.oplus.aiunit.vision.cph r0 = r7.z
            com.oplus.aiunit.vision.jt1<?> r0 = r0.d
            r1 = 1
            r11 = r11 ^ r1
            r0.H(r11)
            kotlin.ranges.IntRange r11 = new kotlin.ranges.IntRange
            int r0 = java.lang.Math.min(r8, r9)
            int r9 = java.lang.Math.max(r8, r9)
            r11.<init>(r0, r9)
            kotlin.ranges.IntRange r9 = new kotlin.ranges.IntRange
            int r0 = java.lang.Math.min(r8, r10)
            int r8 = java.lang.Math.max(r8, r10)
            r9.<init>(r0, r8)
            kotlin.ranges.IntRange r8 = new kotlin.ranges.IntRange
            int r10 = r11.getFirst()
            int r0 = r9.getFirst()
            int r10 = java.lang.Math.min(r10, r0)
            int r0 = r11.getLast()
            int r2 = r9.getLast()
            int r0 = java.lang.Math.max(r0, r2)
            r8.<init>(r10, r0)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            int r0 = r8.getFirst()
            int r8 = r8.getLast()
            java.util.HashSet<java.lang.Integer> r2 = r7.G
            com.oplus.aiunit.vision.nrj r3 = r7.A
            if (r0 > r8) goto L_0x0095
        L_0x0053:
            int r4 = r11.getFirst()
            int r5 = r11.getLast()
            r6 = 0
            if (r0 > r5) goto L_0x0062
            if (r4 > r0) goto L_0x0062
            r4 = r1
            goto L_0x0063
        L_0x0062:
            r4 = r6
        L_0x0063:
            if (r4 == 0) goto L_0x0074
            int r4 = r9.getFirst()
            int r5 = r9.getLast()
            if (r0 > r5) goto L_0x0072
            if (r4 > r0) goto L_0x0072
            r6 = r1
        L_0x0072:
            if (r6 != 0) goto L_0x0090
        L_0x0074:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            boolean r4 = r2.contains(r4)
            if (r4 == 0) goto L_0x0089
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r2.remove(r4)
            r3.toggleItemSelection(r0)
            goto L_0x0090
        L_0x0089:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r10.add(r4)
        L_0x0090:
            if (r0 == r8) goto L_0x0095
            int r0 = r0 + 1
            goto L_0x0053
        L_0x0095:
            boolean r8 = r10.isEmpty()
            if (r8 == 0) goto L_0x009c
            return
        L_0x009c:
            int r8 = r10.size()
            if (r8 <= r1) goto L_0x00bd
            boolean r7 = r7.C
            if (r7 == 0) goto L_0x00af
            java.util.Set r7 = kotlin.collections.CollectionsKt.toSet(r10)
            boolean r7 = r3.selectItems(r7, r1)
            goto L_0x00b7
        L_0x00af:
            java.util.Set r7 = kotlin.collections.CollectionsKt.toSet(r10)
            boolean r7 = r3.unselectItems(r7, r1)
        L_0x00b7:
            if (r7 == 0) goto L_0x00e7
            r2.addAll(r10)
            goto L_0x00e7
        L_0x00bd:
            boolean r7 = r7.C
            if (r7 == 0) goto L_0x00d0
            java.lang.Object r7 = kotlin.collections.CollectionsKt.first(r10)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            boolean r7 = r3.selectItem(r7, r1)
            goto L_0x00de
        L_0x00d0:
            java.lang.Object r7 = kotlin.collections.CollectionsKt.first(r10)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            boolean r7 = r3.unselectItem(r7, r1)
        L_0x00de:
            if (r7 == 0) goto L_0x00e7
            java.lang.Object r7 = kotlin.collections.CollectionsKt.first(r10)
            r2.add(r7)
        L_0x00e7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hdm.e(int, int, int, boolean):void");
    }

    @Override // com.oplus.aiunit.vision.otk
    public final boolean f(int i) {
        this.G.clear();
        boolean z = this.r;
        nrj nrj = this.A;
        if (z) {
            boolean isItemSelected = nrj.isItemSelected(i);
            this.C = isItemSelected;
            if (!isItemSelected) {
                kg8.i("TimelineSlidingSelectProcessor", new c(this), 2);
                return false;
            }
        } else {
            this.C = nrj.toggleItemSelection(i);
        }
        kg8.i("TimelineSlidingSelectProcessor", new d(this), 2);
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.otk
    public final boolean g(MotionEvent motionEvent) {
        int i;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        TimelineView timelineView = this.y;
        if (action == 0) {
            this.r = false;
            this.D = -1;
            this.E = MotionEvent.obtain(motionEvent);
            if (!this.m) {
                timelineView.getParent().requestDisallowInterceptTouchEvent(true);
                m();
                timelineView.postDelayed(this.H, (long) ViewConfiguration.getLongPressTimeout());
                timelineView.postDelayed(this.I, ((long) ViewConfiguration.getLongPressTimeout()) * ((long) 2));
            }
        } else if (action != 2) {
            m();
            this.E = null;
            if (motionEvent.getPointerCount() <= 1) {
                timelineView.getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else if (this.D == -1) {
            MotionEvent motionEvent2 = this.E;
            if (motionEvent2 != null) {
                float x = motionEvent2.getX();
                float y = motionEvent2.getY();
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float abs = Math.abs(x2 - x);
                float abs2 = Math.abs(y2 - y);
                if (((float) Math.sqrt((double) ((abs2 * abs2) + (abs * abs)))) < ((float) this.n)) {
                    i = -1;
                } else if (abs > abs2) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.D = i;
            }
            if (this.D != -1) {
                m();
                if (this.D != 1 && motionEvent.getPointerCount() <= 1) {
                    timelineView.getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 3) {
            this.r = false;
        }
        if (this.m || motionEvent.getAction() == 0) {
            return super.g(motionEvent);
        }
        return false;
    }

    public final void j(boolean z, boolean z2) {
        this.l = z;
        this.w.setIsLongpressEnabled(z2);
        this.m = true;
        this.r = true;
    }

    public final void k() {
        this.l = true;
        this.w.setIsLongpressEnabled(false);
        this.m = false;
        i();
    }

    public final void l(int i) {
        TimelineView timelineView;
        boolean z;
        TimelineView timelineView2;
        boolean z2;
        TimelineView timelineView3;
        boolean z3;
        jt1<?> jt1;
        boolean z4;
        nol synergyTouchInterceptor;
        TimelineView timelineView4 = this.y;
        boolean z5 = timelineView4 instanceof TimelineView;
        Context context = null;
        if (z5) {
            timelineView = timelineView4;
        } else {
            timelineView = null;
        }
        if (timelineView != null) {
            z = timelineView.getDownInScrolling();
        } else {
            z = false;
        }
        if (z5) {
            timelineView2 = timelineView4;
        } else {
            timelineView2 = null;
        }
        if (timelineView2 != null) {
            z2 = timelineView2.u();
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            if (z5) {
                timelineView3 = timelineView4;
            } else {
                timelineView3 = null;
            }
            if (this.m) {
                if (timelineView3 == null || (synergyTouchInterceptor = timelineView3.getSynergyTouchInterceptor()) == null || !synergyTouchInterceptor.b()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4) {
                    return;
                }
            }
            boolean c2 = e01.n().c();
            if (!this.m || !c2) {
                if (!z5) {
                    timelineView4 = null;
                }
                if (timelineView4 == null || (jt1 = timelineView4.n.d) == null || !jt1.L()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    if (this.B.invoke(Integer.valueOf(i), this.E).booleanValue()) {
                        kg8.i("TimelineSlidingSelectProcessor", new a(i), 2);
                        return;
                    }
                    boolean z6 = this.m;
                    nrj nrj = this.A;
                    if (!z6) {
                        if (i != -1) {
                            nrj.enterSelectionMode();
                            nrj.selectItem(i, true);
                            Context context2 = zt4.f13129a;
                            if (context2 != null) {
                                context = context2;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                            }
                            VibratorUtils.d(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
                        }
                    } else if (!nrj.isItemSelected(i)) {
                        nrj.toggleItemSelection(i);
                    }
                    kg8.i("TimelineSlidingSelectProcessor", new b(i), 2);
                }
            }
        }
    }

    public final void m() {
        kg8.c("TimelineSlidingSelectProcessor", 5, e.INSTANCE);
        TimelineView timelineView = this.y;
        timelineView.removeCallbacks(this.H);
        timelineView.removeCallbacks(this.I);
    }
}
