package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.timelinepage.a;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: TimelineTabSyncScrollStrategy.kt */
@SourceDebugExtension({"SMAP\nTimelineTabSyncScrollStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineTabSyncScrollStrategy.kt\ncom/oplus/gallery/timelinepage/strategy/TimelineTabSyncScrollStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1#2:215\n*E\n"})
/* loaded from: classes10.dex */
public final class efm implements tna {

    /* renamed from: a  reason: collision with root package name */
    public final TimelineViewModel f3667a;
    public final Function0<String> b;

    /* compiled from: TimelineTabSyncScrollStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "synchronizeScroll. invalid target.";
        }
    }

    /* compiled from: TimelineTabSyncScrollStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ jt1<?> $follower;
        final /* synthetic */ int $followerIndex;
        final /* synthetic */ jt1<?> $trigger;
        final /* synthetic */ int $triggerItemIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(jt1<?> jt1, int i, jt1<?> jt12, int i2) {
            super(0);
            this.$trigger = jt1;
            this.$triggerItemIndex = i;
            this.$follower = jt12;
            this.$followerIndex = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "syncScrollByTimestamp. trigger[" + this.$trigger.i.f4628a + "]:" + this.$triggerItemIndex + " -> follower[" + this.$follower.i.f4628a + "]:" + this.$followerIndex;
        }
    }

    /* compiled from: TimelineTabSyncScrollStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ jt1<?> $follower;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(jt1<?> jt1) {
            super(0);
            this.$follower = jt1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("syncScrollByTimestamp. follower["), this.$follower.i.f4628a, "] haven't nearest TimeNode.");
        }
    }

    /* compiled from: TimelineTabSyncScrollStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $coverIndex;
        final /* synthetic */ jt1<?> $trigger;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(jt1<?> jt1, Integer num) {
            super(0);
            this.$trigger = jt1;
            this.$coverIndex = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "syncScrollByTimestamp. trigger[" + this.$trigger.i.f4628a + "]'s coverIndex[" + this.$coverIndex + "] is invalid.";
        }
    }

    /* compiled from: TimelineTabSyncScrollStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ jt1<?> $trigger;
        final /* synthetic */ IntRange $visibleItemRange;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(jt1<?> jt1, IntRange intRange) {
            super(0);
            this.$trigger = jt1;
            this.$visibleItemRange = intRange;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "syncScrollByTimestamp. trigger[" + this.$trigger.i.f4628a + "]'s visibleItemRange[" + this.$visibleItemRange + "] is invalid.";
        }
    }

    public efm(TimelineViewModel timelineViewModel, a.f fVar) {
        Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(fVar, "myPhotoTypeGetter");
        this.f3667a = timelineViewModel;
        this.b = fVar;
    }

    public static void d(jt1 jt1, jt1 jt12) {
        IntRange intRange = jt1.i().p;
        int last = (intRange.getLast() + intRange.getFirst()) / 2;
        if (last < 0) {
            kg8.u("TIMELINE.TimelineTabSyncScrollStrategy", null, a.INSTANCE, 2);
        } else {
            jt12.i().R(last);
        }
    }

    public final long a(jt1<?> jt1, int i) {
        qlc N = this.f3667a.N(i, jt1.i.f4628a);
        if (N != null) {
            return N.q();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.tna
    public final List<String> b(String str) {
        Intrinsics.checkNotNullParameter(str, "currentType");
        int hashCode = str.hashCode();
        Function0<String> function0 = this.b;
        switch (hashCode) {
            case -947784899:
                if (str.equals("PICKED_DAY")) {
                    return CollectionsKt.listOf((Object[]) new String[]{"PICKED_YEAR", "PICKED_MONTH", function0.invoke()});
                }
                break;
            case -304379175:
                if (str.equals("DAY_MORE_COL")) {
                    return CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH", "DAY", "DAY_LESS_COL", "PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY"});
                }
                break;
            case -279500319:
                if (str.equals("PICKED_MONTH")) {
                    return CollectionsKt.listOf((Object[]) new String[]{"PICKED_YEAR", "PICKED_DAY", function0.invoke()});
                }
                break;
            case 67452:
                if (str.equals("DAY")) {
                    return CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH", "DAY_MORE_COL", "DAY_LESS_COL", "PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY"});
                }
                break;
            case 2719805:
                if (str.equals("YEAR")) {
                    return CollectionsKt.listOf((Object[]) new String[]{"MONTH", "DAY_MORE_COL", "DAY", "DAY_LESS_COL", "PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY"});
                }
                break;
            case 73542240:
                if (str.equals("MONTH")) {
                    return CollectionsKt.listOf((Object[]) new String[]{"YEAR", "DAY_MORE_COL", "DAY", "DAY_LESS_COL", "PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY"});
                }
                break;
            case 684067996:
                if (str.equals("PICKED_YEAR")) {
                    return CollectionsKt.listOf((Object[]) new String[]{"PICKED_MONTH", "PICKED_DAY", function0.invoke()});
                }
                break;
            case 2004234013:
                if (str.equals("DAY_LESS_COL")) {
                    return CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH", "DAY_MORE_COL", "DAY", "PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY"});
                }
                break;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.tna
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(com.oplus.aiunit.vision.jt1<?> r19, com.oplus.aiunit.vision.jt1<?> r20) {
        /*
        // Method dump skipped, instructions count: 421
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.efm.c(com.oplus.aiunit.vision.jt1, com.oplus.aiunit.vision.jt1):void");
    }

    public final void e(jt1<?> jt1, jt1<?> jt12) {
        int i;
        Unit unit;
        Integer d2;
        Integer num;
        boolean z;
        Integer num2;
        if (Intrinsics.areEqual(jt1.i.f4628a, "PICKED_YEAR")) {
            gam g = jt1.n().g(jt1.i().e());
            if (g != null) {
                num = Integer.valueOf(g.l);
            } else {
                num = null;
            }
            if (num != null) {
                if (num.intValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    num2 = num;
                } else {
                    num2 = null;
                }
                if (num2 != null) {
                    i = num2.intValue();
                }
            }
            kg8.P("TIMELINE.TimelineTabSyncScrollStrategy", null, new d(jt1, num), 2);
            return;
        }
        IntRange intRange = jt1.i().p;
        Integer d3 = w65.d(intRange);
        if (d3 != null) {
            i = d3.intValue();
        } else {
            kg8.P("TIMELINE.TimelineTabSyncScrollStrategy", null, new e(jt1, intRange), 2);
            return;
        }
        long a2 = a(jt1, i);
        if (a2 <= 0) {
            gam m = jt1.n().m(i);
            if (m != null) {
                a2 = m.c;
            } else {
                a2 = 0;
            }
        }
        gam f = jt12.n().f(a2);
        if (f == null || (d2 = w65.d(f.e)) == null) {
            unit = null;
        } else {
            int intValue = d2.intValue();
            jt12.i().R(intValue);
            if (rfm.f9454a) {
                kg8.i("TIMELINE.TimelineTabSyncScrollStrategy", new b(jt1, i, jt12, intValue), 2);
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.u("TIMELINE.TimelineTabSyncScrollStrategy", null, new c(jt12), 2);
        }
    }
}
