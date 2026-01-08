package com.oplus.aiunit.vision;

import android.graphics.Rect;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.timelinepage.presentation.PickedDayPresentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: TimelineTabSwitchFocusStrategy.kt */
/* loaded from: classes10.dex */
public final class cfm implements rna {

    /* renamed from: a  reason: collision with root package name */
    public final TimelineViewModel f2777a;

    /* compiled from: TimelineTabSwitchFocusStrategy.kt */
    /* loaded from: classes10.dex */
    public static abstract class a implements rna {

        /* renamed from: a  reason: collision with root package name */
        public final TimelineViewModel f2778a;

        /* compiled from: TimelineTabSwitchFocusStrategy.kt */
        /* renamed from: com.oplus.aiunit.vision.cfm$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0132a extends Lambda implements Function1<Integer, Integer> {
            final /* synthetic */ int $order;
            final /* synthetic */ jt1<?> $this_findClosestItemIndex;
            final /* synthetic */ long $timestamp;
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0132a(a aVar, jt1<?> jt1, long j, int i) {
                super(1);
                this.this$0 = aVar;
                this.$this_findClosestItemIndex = jt1;
                this.$timestamp = j;
                this.$order = i;
            }

            public final Integer invoke(int i) {
                return Integer.valueOf(MathKt.getSign(this.this$0.d(this.$this_findClosestItemIndex, i) - this.$timestamp) * this.$order);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        public a(TimelineViewModel timelineViewModel) {
            Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
            this.f2778a = timelineViewModel;
        }

        public static void e(jt1 jt1, int i, jt1 jt12, int i2) {
            Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
            Intrinsics.checkNotNullParameter(jt12, "toPresentation");
            Rect rect = new Rect();
            boolean z = true;
            jt1.i().N(true, i, rect);
            Rect rect2 = new Rect();
            jt12.i().N(false, i2, rect2);
            int coerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(rect.centerY() - (rect2.height() / 2), jt12.i().j), (jt12.i().i - jt12.i().k) - rect2.height());
            BaseLayouter i3 = jt12.i();
            if (rect2.top <= i3.I) {
                BaseLayouter.U(i3, i3.T());
            } else if (rect2.bottom >= (i3.S() + i3.i) - i3.I) {
                BaseLayouter.U(i3, i3.S());
            } else {
                z = false;
            }
            if (!z) {
                BaseLayouter.U(jt12.i(), rect2.top - coerceAtMost);
            }
        }

        public static void f(int i, jt1 jt1, jt1 jt12) {
            aza aza;
            Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
            Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
            BaseLayouter i2 = jt12.i();
            if (i2 instanceof aza) {
                aza = (aza) i2;
            } else {
                aza = null;
            }
            if (aza != null && aza.b() >= aza.d.b * 4) {
                Rect rect = new Rect();
                jt1.i().N(false, i, rect);
                Rect rect2 = new Rect();
                jt12.i().N(false, i, rect2);
                int roundToInt = MathKt.roundToInt(((float) (rect.centerX() - rect2.centerX())) / ((float) jt12.i().H));
                int i3 = (aza.X + roundToInt) % aza.d.b;
                kg8.c("TIMELINE.TimelineTabSwitchFocusStrategy", 3, new dfm(jt1, jt12, rect, rect2, roundToInt, aza, i3));
                aza.H0(i3);
                BaseLayouter.Y(aza, true, 3);
                aza.v0();
                jt12.M();
            }
        }

        public final int c(jt1<?> jt1, long j) {
            boolean z;
            Intrinsics.checkNotNullParameter(jt1, "<this>");
            gam f = jt1.n().f(j);
            if (f == null) {
                return -1;
            }
            IntRange intRange = f.e;
            int a2 = w65.a(intRange, new C0132a(this, jt1, j, MathKt.getSign(d(jt1, intRange.getLast()) - d(jt1, intRange.getFirst()))));
            List mutableListOf = CollectionsKt.mutableListOf(Integer.valueOf(a2 - 1), Integer.valueOf(a2), Integer.valueOf(a2 + 1));
            Pair pair = new Pair(mutableListOf.get(0), Long.valueOf(Math.abs(d(jt1, ((Number) mutableListOf.get(0)).intValue()) - j)));
            int size = mutableListOf.size();
            for (int i = 1; i < size; i++) {
                int first = intRange.getFirst();
                int last = intRange.getLast();
                int intValue = ((Number) mutableListOf.get(i)).intValue();
                if (first > intValue || intValue > last) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    long abs = Math.abs(d(jt1, ((Number) mutableListOf.get(i)).intValue()) - j);
                    if (abs < ((Number) pair.getSecond()).longValue()) {
                        pair = new Pair(mutableListOf.get(i), Long.valueOf(abs));
                    }
                }
            }
            return ((Number) pair.getFirst()).intValue();
        }

        public final long d(jt1<?> jt1, int i) {
            Intrinsics.checkNotNullParameter(jt1, "<this>");
            qlc N = this.f2778a.N(i, jt1.i.f4628a);
            if (N != null) {
                return N.q();
            }
            return 0;
        }
    }

    /* compiled from: TimelineTabSwitchFocusStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class b {
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00a3  */
        /* JADX WARNING: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static final int a(com.oplus.aiunit.vision.jt1 r4) {
            /*
                com.oplus.aiunit.vision.glb r0 = r4.i
                java.lang.String r0 = r0.f4628a
                java.lang.String r1 = "PICKED_YEAR"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                r1 = -1
                if (r0 == 0) goto L_0x0066
                com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r0 = r4.i()
                boolean r0 = r0.z()
                if (r0 == 0) goto L_0x003a
                com.oplus.aiunit.vision.ybm r0 = r4.n()
                java.util.concurrent.locks.ReentrantReadWriteLock r2 = r0.h
                java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r2.readLock()
                r2.lock()
                java.util.List<com.oplus.aiunit.vision.gam> r0 = r0.b     // Catch: all -> 0x0035
                java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)     // Catch: all -> 0x0035
                com.oplus.aiunit.vision.gam r0 = (com.oplus.aiunit.vision.gam) r0     // Catch: all -> 0x0035
                r2.unlock()
                if (r0 == 0) goto L_0x00a0
                int r0 = r0.l
                goto L_0x00a1
            L_0x0035:
                r4 = move-exception
                r2.unlock()
                throw r4
            L_0x003a:
                com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r0 = r4.i()
                boolean r0 = r0.y()
                if (r0 == 0) goto L_0x00a0
                com.oplus.aiunit.vision.ybm r0 = r4.n()
                java.util.concurrent.locks.ReentrantReadWriteLock r2 = r0.h
                java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r2.readLock()
                r2.lock()
                java.util.List<com.oplus.aiunit.vision.gam> r0 = r0.b     // Catch: all -> 0x0061
                java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)     // Catch: all -> 0x0061
                com.oplus.aiunit.vision.gam r0 = (com.oplus.aiunit.vision.gam) r0     // Catch: all -> 0x0061
                r2.unlock()
                if (r0 == 0) goto L_0x00a0
                int r0 = r0.l
                goto L_0x00a1
            L_0x0061:
                r4 = move-exception
                r2.unlock()
                throw r4
            L_0x0066:
                com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r0 = r4.i()
                boolean r0 = r0.z()
                r2 = 0
                if (r0 == 0) goto L_0x0084
                com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r0 = r4.i()
                boolean r3 = r0.u()
                if (r3 == 0) goto L_0x0082
                kotlin.ranges.IntRange r0 = r0.m
                int r0 = r0.getLast()
                goto L_0x00a1
            L_0x0082:
                r0 = r2
                goto L_0x00a1
            L_0x0084:
                com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r0 = r4.i()
                boolean r0 = r0.y()
                if (r0 == 0) goto L_0x00a0
                com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r0 = r4.i()
                boolean r3 = r0.u()
                if (r3 == 0) goto L_0x0099
                goto L_0x0082
            L_0x0099:
                kotlin.ranges.IntRange r0 = r0.m
                int r0 = r0.getLast()
                goto L_0x00a1
            L_0x00a0:
                r0 = r1
            L_0x00a1:
                if (r0 != r1) goto L_0x00ab
                com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r4 = r4.i()
                int r0 = r4.e()
            L_0x00ab:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cfm.b.a(com.oplus.aiunit.vision.jt1):int");
        }

        public static final void b(int i, int i2, jt1 jt1, jt1 jt12) {
            boolean z;
            if (i2 != -1) {
                if (Intrinsics.areEqual(jt12.i.f4628a, "PICKED_YEAR")) {
                    if (jt12.i.b == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        jt12.i().R(i2);
                        return;
                    }
                }
                Rect rect = new Rect();
                jt1.i().N(true, i, rect);
                Rect rect2 = new Rect();
                jt12.i().N(false, i2, rect2);
                int coerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(rect.top, (jt12.i().i - jt12.i().k) - rect2.height()), jt12.i().j);
                if (!d(jt12.i(), rect2)) {
                    BaseLayouter.U(jt12.i(), rect2.top - coerceAtLeast);
                }
            }
        }

        public static final void c(jt1 jt1, int i) {
            if (Intrinsics.areEqual(jt1.i.f4628a, "PICKED_YEAR") && i != -1) {
                int J = jt1.i().J(i);
                gam g = jt1.n().g(J);
                if (g != null) {
                    g.d(i);
                }
                jt1.n().l(J);
            }
        }

        public static boolean d(BaseLayouter baseLayouter, Rect rect) {
            if (rect.top <= baseLayouter.I) {
                BaseLayouter.U(baseLayouter, baseLayouter.T());
            } else if (rect.bottom < (baseLayouter.S() + baseLayouter.i) - baseLayouter.I) {
                return false;
            } else {
                BaseLayouter.U(baseLayouter, baseLayouter.S());
            }
            return true;
        }
    }

    /* compiled from: TimelineTabSwitchFocusStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class c extends a {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TimelineViewModel timelineViewModel) {
            super(timelineViewModel);
            Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
        }

        @Override // com.oplus.aiunit.vision.rna
        public final Pair<Integer, Integer> a(int i, jt1<?> jt1, jt1<?> jt12) {
            Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
            Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
            a.f(i, jt1, jt12);
            if (!(jt12.i() instanceof aza)) {
                return new Pair<>(Integer.valueOf(i), Integer.valueOf(i));
            }
            return new Pair<>(Integer.valueOf(i), Integer.valueOf((jt12.i.b / 2) + i));
        }

        @Override // com.oplus.aiunit.vision.rna
        public final void b(jt1<?> jt1, int i, jt1<?> jt12, int i2) {
            Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
            Intrinsics.checkNotNullParameter(jt12, "toPresentation");
            boolean z = true;
            jt1.i().N(true, i, new Rect());
            Rect rect = new Rect();
            jt12.i().N(false, i2, rect);
            int coerceAtLeast = RangesKt.coerceAtLeast(-jt12.i().T(), jt12.i().j);
            BaseLayouter i3 = jt12.i();
            if (rect.top <= i3.I) {
                BaseLayouter.U(i3, i3.T());
            } else if (rect.bottom >= (i3.S() + i3.i) - i3.I) {
                BaseLayouter.U(i3, i3.S());
            } else {
                z = false;
            }
            if (!z) {
                BaseLayouter.U(jt12.i(), rect.top - coerceAtLeast);
            }
        }
    }

    /* compiled from: TimelineTabSwitchFocusStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class d extends a {
        public final TimelineViewModel b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TimelineViewModel timelineViewModel) {
            super(timelineViewModel);
            Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
            this.b = timelineViewModel;
        }

        @Override // com.oplus.aiunit.vision.rna
        public final Pair<Integer, Integer> a(int i, jt1<?> jt1, jt1<?> jt12) {
            int i2;
            String id;
            Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
            Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
            int i3 = -1;
            if (i == -1) {
                i = b.a(jt1);
            }
            int c = c(jt12, d(jt1, i));
            if (c != -1) {
                jt12.i().R(c);
                StringBuilder sb = new StringBuilder("MyPhoto2PickedDay.syncScroll. trigger[");
                q2o.a(sb, jt1.i.f4628a, "]:", i, "->follower[");
                sb.append(jt1.i.f4628a);
                sb.append("]:");
                sb.append(c);
                kg8.e("TIMELINE.TimelineTabSwitchFocusStrategy", sb.toString(), null);
            }
            int a0 = ((b5h) ((PickedDayPresentation) jt12).i()).a0(-1);
            if (a0 != -1) {
                vam p = jt12.p(a0);
                if (p == null || (id = p.getId()) == null) {
                    i2 = -1;
                } else {
                    i2 = this.b.M(jt1.i.f4628a, id);
                }
                if (jt1.i().A(i2)) {
                    i3 = i2;
                }
            }
            kg8.e("TIMELINE.TimelineTabSwitchFocusStrategy", cfi.a("MyPhoto2PickedDay.invoke. index: ", i3, "->", a0), null);
            return new Pair<>(Integer.valueOf(i3), Integer.valueOf(a0));
        }

        @Override // com.oplus.aiunit.vision.rna
        public final void b(jt1<?> jt1, int i, jt1<?> jt12, int i2) {
            Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
            Intrinsics.checkNotNullParameter(jt12, "toPresentation");
            if (i2 > -1) {
                jt12.i().R(i2);
            }
        }
    }

    /* compiled from: TimelineTabSwitchFocusStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class e extends a {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TimelineViewModel timelineViewModel) {
            super(timelineViewModel);
            Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
        }

        @Override // com.oplus.aiunit.vision.rna
        public final Pair<Integer, Integer> a(int i, jt1<?> jt1, jt1<?> jt12) {
            Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
            Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
            if (!(jt1.i() instanceof aza) || !(jt12.i() instanceof aza)) {
                return new Pair<>(Integer.valueOf(i), Integer.valueOf(i));
            }
            a.f(i, jt1, jt12);
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i));
        }

        @Override // com.oplus.aiunit.vision.rna
        public final void b(jt1<?> jt1, int i, jt1<?> jt12, int i2) {
            Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
            Intrinsics.checkNotNullParameter(jt12, "toPresentation");
            if (i > -1 && i2 > -1) {
                if (!(jt1.i() instanceof aza) || !(jt12.i() instanceof aza)) {
                    b.b(i, i2, jt1, jt12);
                } else {
                    a.e(jt1, i, jt12, i2);
                }
            }
        }
    }

    /* compiled from: TimelineTabSwitchFocusStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class f implements rna {

        /* renamed from: a  reason: collision with root package name */
        public final TimelineViewModel f2779a;

        public f(TimelineViewModel timelineViewModel) {
            Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
            this.f2779a = timelineViewModel;
        }

        @Override // com.oplus.aiunit.vision.rna
        public final Pair<Integer, Integer> a(int i, jt1<?> jt1, jt1<?> jt12) {
            String id;
            Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
            Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
            int i2 = -1;
            if (i == -1) {
                i = ((b5h) ((PickedDayPresentation) jt1).i()).a0(-1);
            }
            vam p = jt1.p(i);
            if (!(p == null || (id = p.getId()) == null)) {
                i2 = this.f2779a.M(jt12.i.f4628a, id);
                zr2.e(bl2.a("PickedDay2MyPhoto.invoke, index: ", i, "->", i2, ", anchorPath="), id, "TIMELINE.TimelineTabSwitchFocusStrategy", null);
            }
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        }

        @Override // com.oplus.aiunit.vision.rna
        public final void b(jt1<?> jt1, int i, jt1<?> jt12, int i2) {
            Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
            Intrinsics.checkNotNullParameter(jt12, "toPresentation");
            if (i2 > -1) {
                jt12.i().R(i2);
            }
        }
    }

    /* compiled from: TimelineTabSwitchFocusStrategy.kt */
    @SourceDebugExtension({"SMAP\nTimelineTabSwitchFocusStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineTabSwitchFocusStrategy.kt\ncom/oplus/gallery/timelinepage/strategy/TimelineTabSwitchFocusStrategy$PickedDayOrMyPhoto2PickedYearMonthStrategy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,517:1\n1855#2,2:518\n1603#2,9:520\n1855#2:529\n1856#2:531\n1612#2:532\n288#2,2:533\n1#3:530\n*S KotlinDebug\n*F\n+ 1 TimelineTabSwitchFocusStrategy.kt\ncom/oplus/gallery/timelinepage/strategy/TimelineTabSwitchFocusStrategy$PickedDayOrMyPhoto2PickedYearMonthStrategy\n*L\n343#1:518,2\n347#1:520,9\n347#1:529\n347#1:531\n347#1:532\n347#1:533,2\n347#1:530\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class g extends a {
        public final TimelineViewModel b;

        /* compiled from: TimelineTabSwitchFocusStrategy.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $closestItem;
            final /* synthetic */ Ref.IntRef $fromIndex;
            final /* synthetic */ Ref.IntRef $toIndex;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, Ref.IntRef intRef, Ref.IntRef intRef2) {
                super(0);
                this.$closestItem = i;
                this.$fromIndex = intRef;
                this.$toIndex = intRef2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "PickedDayOrMyPhoto2PickedYM.invoke. bingo. closestItem=" + this.$closestItem + ", fromIndex=" + this.$fromIndex.element + ", toIndex=" + this.$toIndex.element;
            }
        }

        /* compiled from: TimelineTabSwitchFocusStrategy.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $closestItem;
            final /* synthetic */ Ref.IntRef $fromIndex;
            final /* synthetic */ Ref.IntRef $toIndex;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, Ref.IntRef intRef, Ref.IntRef intRef2) {
                super(0);
                this.$closestItem = i;
                this.$fromIndex = intRef;
                this.$toIndex = intRef2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "PickedDayOrMyPhoto2PickedYM.invoke. invisible. closestItem=" + this.$closestItem + ", fromIndex=" + this.$fromIndex.element + ", toIndex=" + this.$toIndex.element;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(TimelineViewModel timelineViewModel) {
            super(timelineViewModel);
            Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
            this.b = timelineViewModel;
        }

        @Override // com.oplus.aiunit.vision.rna
        public final Pair<Integer, Integer> a(int i, jt1<?> jt1, jt1<?> jt12) {
            int i2;
            boolean z;
            Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
            Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
            if (i == -1) {
                i = b.a(jt1);
            }
            long d = d(jt1, i);
            if (jt1.i().z()) {
                BaseLayouter i3 = jt12.i();
                if (i3.u()) {
                    i2 = i3.m.getLast();
                }
                i2 = 0;
            } else if (jt1.i().y()) {
                BaseLayouter i4 = jt12.i();
                if (!i4.u()) {
                    i2 = i4.m.getLast();
                }
                i2 = 0;
            } else {
                i2 = c(jt12, d);
            }
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = i2;
            List<Number> mutableListOf = CollectionsKt.mutableListOf(Integer.valueOf(i2));
            Iterator<Integer> it = RangesKt.until(1, 12).iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                mutableListOf.add(Integer.valueOf(i2 - nextInt));
                mutableListOf.add(Integer.valueOf(nextInt + i2));
            }
            ArrayList arrayList = new ArrayList();
            for (Number number : mutableListOf) {
                vam e = jt12.n().e(number.intValue());
                if (e != null) {
                    arrayList.add(e);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                vam vam = (vam) it2.next();
                int M = this.b.M(jt1.i.f4628a, vam.getId());
                if (jt1.i().A(M)) {
                    intRef.element = M;
                    intRef2.element = vam.getPosition();
                    kg8.i("TIMELINE.TimelineTabSwitchFocusStrategy", new a(i2, intRef, intRef2), 2);
                    z = true;
                    continue;
                } else {
                    kg8.i("TIMELINE.TimelineTabSwitchFocusStrategy", new b(i2, intRef, intRef2), 2);
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            b.c(jt12, intRef2.element);
            kg8.e("TIMELINE.TimelineTabSwitchFocusStrategy", "PickedDayOrMyPhoto2PickedYM.invoke, index: " + intRef.element + "->" + intRef2.element, null);
            return new Pair<>(Integer.valueOf(intRef.element), Integer.valueOf(intRef2.element));
        }

        @Override // com.oplus.aiunit.vision.rna
        public final void b(jt1<?> jt1, int i, jt1<?> jt12, int i2) {
            Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
            Intrinsics.checkNotNullParameter(jt12, "toPresentation");
            b.b(i, i2, jt1, jt12);
        }
    }

    /* compiled from: TimelineTabSwitchFocusStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class h extends a {
        public final TimelineViewModel b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(TimelineViewModel timelineViewModel) {
            super(timelineViewModel);
            Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
            this.b = timelineViewModel;
        }

        @Override // com.oplus.aiunit.vision.rna
        public final Pair<Integer, Integer> a(int i, jt1<?> jt1, jt1<?> jt12) {
            String id;
            gam f;
            Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
            Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
            if (i == -1) {
                i = b.a(jt1);
            }
            vam e = jt1.n().e(i);
            if (e == null || (id = e.getId()) == null) {
                return new Pair<>(-1, -1);
            }
            int M = this.b.M(jt12.i.f4628a, id);
            if (M == -1 && (f = jt12.n().f(d(jt1, i))) != null) {
                M = f.e.getFirst();
                kg8.e("TIMELINE.TimelineTabSwitchFocusStrategy", cfi.a("PickedYearMonth2MyPhoto.invoke. node bingo! index: ", i, "->", M), null);
            }
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(M));
        }

        @Override // com.oplus.aiunit.vision.rna
        public final void b(jt1<?> jt1, int i, jt1<?> jt12, int i2) {
            Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
            Intrinsics.checkNotNullParameter(jt12, "toPresentation");
            if (i2 > -1) {
                jt12.i().R(i2);
            }
        }
    }

    /* compiled from: TimelineTabSwitchFocusStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class i extends a {
        public final TimelineViewModel b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(TimelineViewModel timelineViewModel) {
            super(timelineViewModel);
            Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
            this.b = timelineViewModel;
        }

        @Override // com.oplus.aiunit.vision.rna
        public final Pair<Integer, Integer> a(int i, jt1<?> jt1, jt1<?> jt12) {
            String id;
            Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
            Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
            if (i == -1) {
                i = b.a(jt1);
            }
            vam e = jt1.n().e(i);
            if (e == null || (id = e.getId()) == null) {
                return new Pair<>(-1, -1);
            }
            int M = this.b.M(jt12.i.f4628a, id);
            if (M == -1) {
                gam f = jt12.n().f(d(jt1, i));
                if (f != null) {
                    M = f.e.getFirst();
                    kg8.e("TIMELINE.TimelineTabSwitchFocusStrategy", cfi.a("PickedYearMonth2PickedDay.invoke. timestamp bingo! index: ", i, "->", M), null);
                }
            } else {
                kg8.e("TIMELINE.TimelineTabSwitchFocusStrategy", cfi.a("PickedYearMonth2PickedDay.invoke. path bingo! index: ", i, "->", M), null);
            }
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(M));
        }

        @Override // com.oplus.aiunit.vision.rna
        public final void b(jt1<?> jt1, int i, jt1<?> jt12, int i2) {
            Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
            Intrinsics.checkNotNullParameter(jt12, "toPresentation");
            if (i > -1 && i2 > -1) {
                b.b(i, i2, jt1, jt12);
            }
        }
    }

    /* compiled from: TimelineTabSwitchFocusStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class j implements rna {
        @Override // com.oplus.aiunit.vision.rna
        public final Pair<Integer, Integer> a(int i, jt1<?> jt1, jt1<?> jt12) {
            Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
            Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
            if (i == -1) {
                i = b.a(jt1);
            }
            b.c(jt12, i);
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i));
        }

        @Override // com.oplus.aiunit.vision.rna
        public final void b(jt1<?> jt1, int i, jt1<?> jt12, int i2) {
            Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
            Intrinsics.checkNotNullParameter(jt12, "toPresentation");
            if (i > -1 && i2 > -1) {
                b.b(i, i2, jt1, jt12);
            }
        }
    }

    /* compiled from: TimelineTabSwitchFocusStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class k extends a {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(TimelineViewModel timelineViewModel) {
            super(timelineViewModel);
            Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
        }

        @Override // com.oplus.aiunit.vision.rna
        public final Pair<Integer, Integer> a(int i, jt1<?> jt1, jt1<?> jt12) {
            Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
            Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
            a.f(i, jt1, jt12);
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i));
        }

        @Override // com.oplus.aiunit.vision.rna
        public final void b(jt1<?> jt1, int i, jt1<?> jt12, int i2) {
            Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
            Intrinsics.checkNotNullParameter(jt12, "toPresentation");
            a.e(jt1, i, jt12, i2);
        }
    }

    static {
        new b();
    }

    public cfm(TimelineViewModel timelineViewModel) {
        Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
        this.f2777a = timelineViewModel;
    }

    @Override // com.oplus.aiunit.vision.rna
    public final Pair<Integer, Integer> a(int i2, jt1<?> jt1, jt1<?> jt12) {
        Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
        return c(jt1, jt12).a(i2, jt1, jt12);
    }

    @Override // com.oplus.aiunit.vision.rna
    public final void b(jt1<?> jt1, int i2, jt1<?> jt12, int i3) {
        Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
        Intrinsics.checkNotNullParameter(jt12, "toPresentation");
        c(jt1, jt12).b(jt1, i2, jt12, i3);
    }

    public final rna c(jt1<?> jt1, jt1<?> jt12) {
        String str = jt1.i().d.f4628a;
        String str2 = jt12.i().d.f4628a;
        List listOf = CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH", "DAY_MORE_COL", "DAY", "DAY_LESS_COL"});
        List listOf2 = CollectionsKt.listOf((Object[]) new String[]{"PICKED_YEAR", "PICKED_MONTH"});
        boolean contains = listOf.contains(str);
        TimelineViewModel timelineViewModel = this.f2777a;
        if (contains && listOf.contains(str2)) {
            return new e(timelineViewModel);
        }
        if (listOf2.contains(str) && listOf2.contains(str2)) {
            return new j();
        }
        if (Intrinsics.areEqual(str, "PICKED_DAY") && listOf.contains(str2)) {
            return new f(timelineViewModel);
        }
        if (listOf.contains(str) && Intrinsics.areEqual(str2, "PICKED_DAY")) {
            return new d(timelineViewModel);
        }
        if (listOf2.contains("PICKED_MONTH") && Intrinsics.areEqual(str2, "PICKED_DAY")) {
            return new i(timelineViewModel);
        }
        if (listOf2.contains(str) && listOf.contains(str2)) {
            return new h(timelineViewModel);
        }
        if ((Intrinsics.areEqual(str, "PICKED_DAY") || listOf.contains(str)) && listOf2.contains(str2)) {
            return new g(timelineViewModel);
        }
        return new d();
    }
}
