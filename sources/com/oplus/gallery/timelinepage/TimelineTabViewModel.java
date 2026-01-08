package com.oplus.gallery.timelinepage;

import android.app.Application;
import com.oplus.aiunit.vision.afi;
import com.oplus.aiunit.vision.c77;
import com.oplus.aiunit.vision.cdm;
import com.oplus.aiunit.vision.d3f;
import com.oplus.aiunit.vision.dh0;
import com.oplus.aiunit.vision.e5h;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lfm;
import com.oplus.aiunit.vision.n5h;
import com.oplus.aiunit.vision.p5h;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.x4m;
import com.oplus.aiunit.vision.x8j;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.ybm;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.yle;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: TimelineTabViewModel.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/timelinepage/TimelineTabViewModel;", "Lcom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel;", "Lcom/oplus/aiunit/vision/yca;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTimelineTabViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineTabViewModel.kt\ncom/oplus/gallery/timelinepage/TimelineTabViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n1603#2,9:207\n1855#2:216\n1856#2:218\n1612#2:219\n1855#2,2:220\n1#3:217\n*S KotlinDebug\n*F\n+ 1 TimelineTabViewModel.kt\ncom/oplus/gallery/timelinepage/TimelineTabViewModel\n*L\n200#1:207,9\n200#1:216\n200#1:218\n200#1:219\n202#1:220,2\n200#1:217\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineTabViewModel extends TimelineViewModel {
    public static final /* synthetic */ int g0 = 0;
    public final String X = "TimelineTab";
    public final String Y = "Tab";
    public final Lazy Z = LazyKt.lazy(c.INSTANCE);
    public final Lazy a0 = LazyKt.lazy(a.INSTANCE);
    public final Lazy b0 = LazyKt.lazy(new f(this));
    public final Lazy c0 = LazyKt.lazy(new d(this));
    public cdm d0;
    public cdm e0;
    public cdm f0;

    /* compiled from: TimelineTabViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Set<? extends String>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            return SetsKt.setOf((Object[]) new String[]{"AlbumSetTab", "ExploreTab"});
        }
    }

    /* compiled from: TimelineTabViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends n5h {
        public final String B;
        public final TimelineTabViewModel C;
        public final String D;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TimelineTabViewModel timelineTabViewModel, String str, String str2, ybm ybm, afi afi, com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, cdm cdm, boolean z) {
            super(str2, ybm, afi, (e5h) aVar, cdm, z);
            Object c77;
            Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.timeline.PickedDayModel");
            xsl taskConfigStrategy = timelineTabViewModel.getTaskConfigStrategy();
            com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = timelineTabViewModel.p;
            this.B = taskConfigStrategy.e((eVar == null || (c77 = eVar.e) == null) ? new c77() : c77);
            this.C = timelineTabViewModel;
            this.D = str;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.D;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.C;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.B;
        }
    }

    /* compiled from: TimelineTabViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Set<? extends String>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            return SetsKt.setOf("Photo");
        }
    }

    /* compiled from: TimelineTabViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<d3f> {
        final /* synthetic */ TimelineTabViewModel this$0;

        /* compiled from: TimelineTabViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<List<? extends dh0>> {
            final /* synthetic */ TimelineTabViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelineTabViewModel timelineTabViewModel) {
                super(0);
                this.this$0 = timelineTabViewModel;
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.dh0>' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final List<? extends dh0> invoke() {
                TimelineTabViewModel timelineTabViewModel = this.this$0;
                int i = TimelineTabViewModel.g0;
                return CollectionsKt.listOf((Object[]) new dh0[]{timelineTabViewModel.Y("YEAR"), this.this$0.Y("MONTH"), this.this$0.Y("DAY_MORE_COL"), this.this$0.Y("DAY"), this.this$0.Y("DAY_LESS_COL")});
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TimelineTabViewModel timelineTabViewModel) {
            super(0);
            this.this$0 = timelineTabViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final d3f invoke() {
            a aVar = new a(this.this$0);
            TimelineTabViewModel timelineTabViewModel = this.this$0;
            int i = TimelineTabViewModel.g0;
            return new d3f(aVar, timelineTabViewModel.P);
        }
    }

    /* compiled from: TimelineTabViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "reloadAllTimeNodes";
        }
    }

    /* compiled from: TimelineTabViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<lfm> {
        final /* synthetic */ TimelineTabViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TimelineTabViewModel timelineTabViewModel) {
            super(0);
            this.this$0 = timelineTabViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final lfm invoke() {
            TimelineTabViewModel timelineTabViewModel = this.this$0;
            int i = TimelineTabViewModel.g0;
            return new lfm(timelineTabViewModel.p);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineTabViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    public final g F(com.oplus.gallery.business_lib.timeline.viewmodel.a aVar, boolean z, String str) {
        boolean z2;
        if (!(aVar instanceof p5h)) {
            return super.F(aVar, z, str);
        }
        p5h p5h = (p5h) aVar;
        String str2 = p5h.f13679a.f12011a;
        ybm t = p5h.t();
        afi afi = p5h.v;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> p = p5h.p();
        cdm cdm = p5h.f;
        if (!p5h.f13679a.q || !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        b bVar = new b(this, str, str2, t, afi, p, cdm, z2);
        bVar.b = getTaskConfigStrategy().d(this, aVar);
        bVar.p = this;
        return bVar;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    public final d3f T() {
        return (d3f) this.c0.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0031, code lost:
        if (r2.equals("YEAR") == false) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003a, code lost:
        if (r2.equals("DAY") != false) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0043, code lost:
        if (r2.equals("PICKED_MONTH") == false) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0046, code lost:
        r2 = r1.f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0048, code lost:
        if (r2 != null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004a, code lost:
        r2 = new com.oplus.aiunit.vision.cdm(com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor.VIDEO_STREAM_MASK);
        r1.f0 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005a, code lost:
        if (r2.equals("DAY_MORE_COL") == false) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005d, code lost:
        r2 = r1.d0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005f, code lost:
        if (r2 != null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0061, code lost:
        r2 = new com.oplus.aiunit.vision.cdm(com.oplus.aiunit.vision.idm.g);
        r1.d0 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0015, code lost:
        if (r2.equals("DAY_LESS_COL") == false) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001f, code lost:
        if (r2.equals("PICKED_YEAR") == false) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0028, code lost:
        if (r2.equals("MONTH") == false) goto L_0x0082;
     */
    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.cdm U(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -947784899: goto L_0x006b;
                case -304379175: goto L_0x0054;
                case -279500319: goto L_0x003d;
                case 67452: goto L_0x0034;
                case 2719805: goto L_0x002b;
                case 73542240: goto L_0x0022;
                case 684067996: goto L_0x0019;
                case 2004234013: goto L_0x000f;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x0082
        L_0x000f:
            java.lang.String r0 = "DAY_LESS_COL"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x005d
            goto L_0x0082
        L_0x0019:
            java.lang.String r0 = "PICKED_YEAR"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0046
            goto L_0x0082
        L_0x0022:
            java.lang.String r0 = "MONTH"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x005d
            goto L_0x0082
        L_0x002b:
            java.lang.String r0 = "YEAR"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x005d
            goto L_0x0082
        L_0x0034:
            java.lang.String r0 = "DAY"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0082
            goto L_0x005d
        L_0x003d:
            java.lang.String r0 = "PICKED_MONTH"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0046
            goto L_0x0082
        L_0x0046:
            com.oplus.aiunit.vision.cdm r2 = r1.f0
            if (r2 != 0) goto L_0x0086
            com.oplus.aiunit.vision.cdm r2 = new com.oplus.aiunit.vision.cdm
            r0 = 240(0xf0, float:3.36E-43)
            r2.<init>(r0)
            r1.f0 = r2
            goto L_0x0086
        L_0x0054:
            java.lang.String r0 = "DAY_MORE_COL"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x005d
            goto L_0x0082
        L_0x005d:
            com.oplus.aiunit.vision.cdm r2 = r1.d0
            if (r2 != 0) goto L_0x0086
            com.oplus.aiunit.vision.cdm r2 = new com.oplus.aiunit.vision.cdm
            int r0 = com.oplus.aiunit.vision.idm.g
            r2.<init>(r0)
            r1.d0 = r2
            goto L_0x0086
        L_0x006b:
            java.lang.String r0 = "PICKED_DAY"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0074
            goto L_0x0082
        L_0x0074:
            com.oplus.aiunit.vision.cdm r2 = r1.e0
            if (r2 != 0) goto L_0x0086
            com.oplus.aiunit.vision.cdm r2 = new com.oplus.aiunit.vision.cdm
            r0 = 1000(0x3e8, float:1.401E-42)
            r2.<init>(r0)
            r1.e0 = r2
            goto L_0x0086
        L_0x0082:
            com.oplus.aiunit.vision.cdm r2 = super.U(r2)
        L_0x0086:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.TimelineTabViewModel.U(java.lang.String):com.oplus.aiunit.vision.cdm");
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    public final x4m X() {
        return new yle(this);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    public final void g0() {
        com.oplus.gallery.business_lib.timeline.viewmodel.a aVar;
        kg8.c(this.f13675a, 3, e.INSTANCE);
        ArrayList<com.oplus.gallery.business_lib.timeline.viewmodel.a> arrayList = new ArrayList();
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"DAY", "PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY", "YEAR", "MONTH", "DAY_MORE_COL", "DAY_LESS_COL"})) {
            com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = this.p;
            if (eVar != null) {
                aVar = eVar.d(str);
            } else {
                aVar = null;
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        for (com.oplus.gallery.business_lib.timeline.viewmodel.a aVar2 : arrayList) {
            g F = F(aVar2, false, "reloadAllTimeNodes");
            if (F != null) {
                F.u();
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel, com.oplus.aiunit.vision.yca
    public final Set<String> getAffinities() {
        return (Set) this.a0.getValue();
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel, com.oplus.aiunit.vision.yca
    public final String getContainer() {
        return this.Y;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.X;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel, com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        return (Set) this.Z.getValue();
    }

    @Override // com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) this.b0.getValue();
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel, com.oplus.aiunit.vision.mtk
    public final boolean j(com.oplus.gallery.business_lib.timeline.viewmodel.a aVar) {
        String str;
        int i;
        com.oplus.gallery.business_lib.timeline.viewmodel.a aVar2;
        x8j x8j;
        com.oplus.gallery.business_lib.timeline.viewmodel.a aVar3;
        Intrinsics.checkNotNullParameter(aVar, "sWindow");
        List listOf = CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH", "DAY_MORE_COL", "DAY", "DAY_LESS_COL"});
        if (!isResumed() || !listOf.contains(aVar.f13679a.f12011a)) {
            return false;
        }
        List list = listOf;
        com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = this.p;
        if (eVar == null || (aVar3 = eVar.e) == null) {
            str = null;
        } else {
            str = aVar3.f13679a.f12011a;
        }
        if (!CollectionsKt.contains(list, str)) {
            return false;
        }
        int i2 = aVar.f13679a.c;
        com.oplus.gallery.business_lib.timeline.viewmodel.e eVar2 = this.p;
        if (eVar2 == null || (aVar2 = eVar2.e) == null || (x8j = aVar2.f13679a) == null) {
            i = 1;
        } else {
            i = x8j.c;
        }
        if (i2 < i) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    public final void k0(com.oplus.gallery.business_lib.timeline.viewmodel.a aVar) {
        IntRange intRange;
        Intrinsics.checkNotNullParameter(aVar, "slidingWindow");
        x8j x8j = aVar.f13679a;
        if (Intrinsics.areEqual(x8j.f12011a, "DAY")) {
            ybm t = aVar.t();
            if (w65.j(aVar.v.f1913a)) {
                cdm cdm = aVar.f;
                cdm.c = RangesKt.coerceAtLeast(cdm.c, 0);
                IntRange intRange2 = new IntRange(0, RangesKt.coerceAtMost(t.f12487a.i - 1, aVar.f.e - 1));
                if (!w65.j(intRange2)) {
                    if (t.f12487a.o) {
                        intRange = new IntRange(t.b(intRange2.getFirst()), t.b(intRange2.getLast()));
                    } else {
                        intRange = IntRange.Companion.getEMPTY();
                    }
                    com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = this.p;
                    if (eVar != null) {
                        eVar.c(x8j.f12011a, intRange2, intRange, IntRange.Companion.getEMPTY());
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onResume() {
        com.oplus.gallery.business_lib.timeline.viewmodel.a aVar;
        super.onResume();
        com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = this.p;
        if (eVar != null) {
            aVar = eVar.e;
        } else {
            aVar = null;
        }
        f0(TimelineViewModel.H(this, aVar, "onResume"), true);
    }
}
