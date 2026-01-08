package com.oplus.gallery.business_lib.timeline.viewmodel;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.afi;
import com.oplus.aiunit.vision.cdm;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lh0;
import com.oplus.aiunit.vision.mi5;
import com.oplus.aiunit.vision.nbb;
import com.oplus.aiunit.vision.pam;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.ux1;
import com.oplus.aiunit.vision.ybm;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: TimeReloadTask.kt */
/* loaded from: classes8.dex */
public abstract class g extends AbsLoadTask<Unit> {
    public final String j;
    public final ybm k;
    public final afi l;
    public final ux1 m;
    public final cdm n;
    public final String o;
    public a p;
    public final b q = new b();

    /* compiled from: TimeReloadTask.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void e(g gVar);

        void p(g gVar);

        void x(g gVar, List<gam> list, mi5 mi5);
    }

    /* compiled from: TimeReloadTask.kt */
    /* loaded from: classes8.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        public long f13687a = -1;
        public int b = -1;
        public int c;
        public int d;
        public IntRange e;
        public IntRange f;
        public IntRange g;
        public IntRange h;
        public IntRange i;

        public b() {
            IntRange.Companion companion = IntRange.Companion;
            this.e = companion.getEMPTY();
            this.f = companion.getEMPTY();
            this.g = companion.getEMPTY();
            this.h = companion.getEMPTY();
            this.i = companion.getEMPTY();
        }

        public final String toString() {
            return "reload: [ver=" + this.f13687a + ", start=" + this.b + ", count=" + this.c + ", total=" + this.d + "],range:[visR=" + this.e + ", actR=" + this.f + ", cacR=" + this.g + ", visB=" + this.h + ", actB=" + this.i + "])";
        }
    }

    /* compiled from: TimeReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ List<qlc> $mediaItems;
        final /* synthetic */ int $reloadCount;
        final /* synthetic */ int $reloadStart;
        final /* synthetic */ long $startMillis;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.qlc> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2, List<? extends qlc> list, long j) {
            super(0);
            this.$reloadStart = i;
            this.$reloadCount = i2;
            this.$mediaItems = list;
            this.$startMillis = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("loadMediaItems. start:");
            sb.append(this.$reloadStart);
            sb.append(", count:");
            sb.append(this.$reloadCount);
            sb.append(", loadedCount:");
            sb.append(this.$mediaItems.size());
            sb.append(", cost:");
            return lh0.a(System.currentTimeMillis(), this.$startMillis, sb, "ms");
        }
    }

    /* compiled from: TimeReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ StringBuilder $debugLog;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(g gVar, StringBuilder sb) {
            super(0);
            this.this$0 = gVar;
            this.$debugLog = sb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadingReloadInfo. " + this.this$0 + ", " + ((Object) this.$debugLog);
        }
    }

    public g(String str, ybm ybm, afi afi, ux1 ux1, cdm cdm) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(ybm, "timelineInfo");
        Intrinsics.checkNotNullParameter(afi, "rangeInfo");
        Intrinsics.checkNotNullParameter(ux1, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(cdm, "reloadInfo");
        this.j = str;
        this.k = ybm;
        this.l = afi;
        this.m = ux1;
        this.n = cdm;
        this.o = "TIMELINE." + getClass().getSimpleName() + '#' + str;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String b() {
        return "type:" + this.j + ", " + this.q;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final void g(Unit unit) {
        super.g(unit);
        kg8.e(p(), "onReloadFinished.", null);
        a aVar = this.p;
        if (aVar != null) {
            aVar.e(this);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final Unit h() {
        t();
        qi8.b(p() + ".onReloading", new pam(this));
        return null;
    }

    public int o() {
        return this.k.f12487a.j;
    }

    public String p() {
        return this.o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r0v7. Raw type applied. Possible types: java.util.List<? extends com.oplus.aiunit.vision.qlc>, java.util.List */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004a, code lost:
        if (com.oplus.aiunit.vision.rcm.d(r1, r8) == false) goto L_0x004c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public kotlin.Pair<kotlin.ranges.IntRange, java.util.List<com.oplus.aiunit.vision.qlc>> q(int r13, int r14) {
        /*
            r12 = this;
            long r4 = java.lang.System.currentTimeMillis()
            kotlin.ranges.IntRange r6 = new kotlin.ranges.IntRange
            int r0 = r13 + r14
            r1 = 1
            int r0 = r0 - r1
            r6.<init>(r13, r0)
            kotlin.Lazy r0 = com.oplus.aiunit.vision.rcm.f9373a
            java.util.List<? extends com.oplus.aiunit.vision.qlc> r0 = com.oplus.aiunit.vision.rcm.e
            r7 = 3
            r2 = 0
            if (r0 != 0) goto L_0x0016
            goto L_0x005f
        L_0x0016:
            boolean r3 = com.oplus.aiunit.vision.rcm.i
            java.lang.String r8 = "TimelinePreLoader"
            if (r3 == 0) goto L_0x0022
            com.oplus.aiunit.vision.tcm r0 = com.oplus.aiunit.vision.tcm.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r8, r7, r0)
            goto L_0x005f
        L_0x0022:
            if (r13 != 0) goto L_0x005f
            int r0 = r0.size()
            r3 = 0
            if (r14 != r0) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r1 = r3
        L_0x002d:
            if (r1 == 0) goto L_0x005f
            java.util.List<? extends com.oplus.aiunit.vision.qlc> r0 = com.oplus.aiunit.vision.rcm.e
            if (r0 == 0) goto L_0x005f
            com.oplus.aiunit.vision.ucm r1 = new com.oplus.aiunit.vision.ucm
            r1.<init>(r0)
            com.oplus.aiunit.vision.kg8.c(r8, r7, r1)
            com.oplus.aiunit.vision.x8j r1 = com.oplus.aiunit.vision.rcm.g
            if (r1 == 0) goto L_0x005c
            com.oplus.aiunit.vision.rcm$c r8 = com.oplus.aiunit.vision.rcm.f
            if (r8 == 0) goto L_0x004c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            boolean r8 = com.oplus.aiunit.vision.rcm.d(r1, r8)
            if (r8 != 0) goto L_0x005c
        L_0x004c:
            com.oplus.aiunit.vision.rcm$c r8 = new com.oplus.aiunit.vision.rcm$c
            int r9 = r1.g
            int r10 = r1.r
            int r11 = r1.i
            int r1 = r1.f
            r8.<init>(r11, r10, r1, r9)
            com.oplus.aiunit.vision.rcm.h(r0, r8, r3)
        L_0x005c:
            com.oplus.aiunit.vision.rcm.e = r2
            r2 = r0
        L_0x005f:
            if (r2 != 0) goto L_0x0067
            com.oplus.aiunit.vision.ux1 r0 = r12.m
            java.util.List r2 = r0.getItems(r13, r14)
        L_0x0067:
            r8 = r2
            java.lang.String r12 = r12.p()
            com.oplus.gallery.business_lib.timeline.viewmodel.g$c r9 = new com.oplus.gallery.business_lib.timeline.viewmodel.g$c
            r0 = r9
            r1 = r13
            r2 = r14
            r3 = r8
            r0.<init>(r1, r2, r3, r4)
            com.oplus.aiunit.vision.kg8.c(r12, r7, r9)
            kotlin.Pair r12 = new kotlin.Pair
            r12.<init>(r6, r8)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.g.q(int, int):kotlin.Pair");
    }

    public void r(long j) {
        boolean z;
        int i;
        afi afi;
        cdm cdm = this.n;
        int i2 = cdm.c;
        int i3 = cdm.d;
        int i4 = 0;
        if (i2 < 0 || i2 >= cdm.e) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            kg8.o(p(), cfi.a("loadingReloadInfo. startIndex out of range. start=", i2, ",count=", i3), null);
        } else if (i3 <= 0) {
            kg8.o(p(), cfi.a("loadingReloadInfo. invalid reloadCount. start=", i2, ",count=", i3), null);
        } else {
            b bVar = this.q;
            bVar.getClass();
            Intrinsics.checkNotNullParameter(cdm, "reloadInfo");
            afi afi2 = this.l;
            Intrinsics.checkNotNullParameter(afi2, "rInfo");
            bVar.f13687a = cdm.f2743a;
            bVar.c = cdm.d;
            bVar.b = cdm.c;
            bVar.d = cdm.e;
            bVar.f = afi2.b;
            bVar.g = afi2.c;
            bVar.e = afi2.f1913a;
            bVar.i = afi2.e;
            bVar.h = afi2.d;
            StringBuilder sb = new StringBuilder();
            Pair<IntRange, List<qlc>> q = q(i2, i3);
            IntRange first = q.getFirst();
            List<qlc> second = q.getSecond();
            if (!second.isEmpty()) {
                int first2 = first.getFirst();
                int last = (first.getLast() - first.getFirst()) + 1 + first2;
                int i5 = first2;
                while (i5 < last) {
                    if (!afi2.c.contains(i5)) {
                        sb.append("[" + i5 + ":outRange]");
                    } else {
                        int i6 = i5 - first2;
                        if (i6 >= second.size()) {
                            sb.append("[" + i5 + ":outBound]");
                        } else {
                            nbb b2 = cdm.b(i5);
                            if (b2 == null) {
                                b2 = new nbb(i4);
                            }
                            b2.d = j;
                            qlc qlc = second.get(i6);
                            long j2 = qlc.f13572a;
                            i = first2;
                            afi = afi2;
                            if (b2.c == j2 && b2.f7521a == i5) {
                                sb.append("[" + i5 + ":same]");
                            } else {
                                cdm.d(i5, new nbb(i5, j2, j, qlc));
                            }
                            i5++;
                            i4 = 0;
                            afi2 = afi;
                            first2 = i;
                        }
                    }
                    i = first2;
                    afi = afi2;
                    i5++;
                    i4 = 0;
                    afi2 = afi;
                    first2 = i;
                }
                kg8.c(p(), 3, new d(this, sb));
                return;
            }
            kg8.l(p(), 3, "loadingReloadInfo. mediaItems is empty.", null);
        }
    }

    public void t() {
        kg8.e(p(), "onReloadStart.", null);
        this.n.d = this.k.f12487a.i;
        a aVar = this.p;
        if (aVar != null) {
            aVar.p(this);
        }
    }

    public abstract boolean u();

    public abstract boolean v(long j);
}
