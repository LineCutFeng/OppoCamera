package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ehm;
import com.oplus.aiunit.vision.tw3;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.assets.LivePhotoAsset;
import com.oplus.gallery.cobox.components.ExportType;
import com.oplus.gallery.cobox.components.PlaybackOrder;
import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.gallery.cobox.workflow.ExportMediaType;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: CoBoxPlaybackManager.kt */
@SourceDebugExtension({"SMAP\nCoBoxPlaybackManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxPlaybackManager.kt\ncom/oplus/gallery/cobox/systemdependencies/playback/CoBoxPlaybackManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,750:1\n1855#2,2:751\n1855#2,2:753\n1747#2,3:755\n1864#2,3:758\n1855#2,2:761\n1864#2,3:763\n1855#2,2:766\n1855#2,2:768\n*S KotlinDebug\n*F\n+ 1 CoBoxPlaybackManager.kt\ncom/oplus/gallery/cobox/systemdependencies/playback/CoBoxPlaybackManager\n*L\n332#1:751,2\n393#1:753,2\n484#1:755,3\n500#1:758,3\n528#1:761,2\n544#1:763,3\n631#1:766,2\n640#1:768,2\n*E\n"})
/* loaded from: classes8.dex */
public final class w24 extends b16 implements uch {
    public boolean g;
    public boolean h;
    public boolean i;
    public final rbh l;
    public boolean p;
    public long q;
    public final Lazy r;
    public final String b = "playback";
    public PlaybackOrder c = PlaybackOrder.Once;
    public PlaybackState d = PlaybackState.Pause;
    public final sdh e = new sdh();
    public final LinkedHashMap f = new LinkedHashMap();
    public final b j = new b(null);
    public ehm k = ehm.b.f3695a;
    public ehm m = new ghm(0);
    public final tbh n = new tbh();
    public long o = -1;

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(tw3.a aVar);

        void b(tw3.b bVar);
    }

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class b implements a {

        /* renamed from: a  reason: collision with root package name */
        public Function0<Unit> f11529a;
        public Function1<? super PlaybackState, Unit> b;

        public b() {
            this(null);
        }

        @Override // com.oplus.aiunit.vision.w24.a
        public final void a(tw3.a aVar) {
            this.f11529a = aVar;
        }

        @Override // com.oplus.aiunit.vision.w24.a
        public final void b(tw3.b bVar) {
            this.b = bVar;
        }

        public final void c() {
            Function0<Unit> function0 = this.f11529a;
            if (function0 != null) {
                function0.invoke();
                Unit unit = Unit.INSTANCE;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f11529a, bVar.f11529a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            Function0<Unit> function0 = this.f11529a;
            int i2 = 0;
            if (function0 == null) {
                i = 0;
            } else {
                i = function0.hashCode();
            }
            int i3 = i * 31;
            Function1<? super PlaybackState, Unit> function1 = this.b;
            if (function1 != null) {
                i2 = function1.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            Function0<Unit> function0 = this.f11529a;
            Function1<? super PlaybackState, Unit> function1 = this.b;
            return "EventPortImpl(onPlaybackInvalidate=" + function0 + ", onPlayComplete=" + function1 + ")";
        }

        public b(Object obj) {
            this.f11529a = null;
            this.b = null;
        }
    }

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11530a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[ExportMediaType.values().length];
            try {
                iArr[ExportMediaType.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f11530a = iArr;
            int[] iArr2 = new int[ExportType.values().length];
            try {
                iArr2[ExportType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[ExportType.LIVEPHOTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            b = iArr2;
            int[] iArr3 = new int[PlaybackState.values().length];
            try {
                iArr3[PlaybackState.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr3[PlaybackState.Resume.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[PlaybackState.Pause.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[PlaybackState.Stop.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            c = iArr3;
            int[] iArr4 = new int[PlaybackOrder.values().length];
            try {
                iArr4[PlaybackOrder.Once.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[PlaybackOrder.Loop.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[PlaybackOrder.Sequence.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            d = iArr4;
        }
    }

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $assetVersionSum;
        final /* synthetic */ gch $playbackCtrl;
        final /* synthetic */ w24 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(w24 w24, long j, gch gch) {
            super(0);
            this.this$0 = w24;
            this.$assetVersionSum = j;
            this.$playbackCtrl = gch;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            w24 w24 = this.this$0;
            long j = w24.o;
            long j2 = this.$assetVersionSum;
            PlaybackOrder playbackOrder = this.$playbackCtrl.b;
            PlaybackOrder playbackOrder2 = w24.c;
            StringBuilder a2 = gq.a("[checkNeedCalcTimeline] lastAssetVersionSum:", j, " assetVersionSum:");
            a2.append(j2);
            a2.append(" playbackCtrl.playbackOrder:playbackOrder=");
            a2.append(playbackOrder);
            a2.append(EventType.EventAssociationExtra.JOINT);
            a2.append(playbackOrder2);
            return a2.toString();
        }
    }

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<vy3> {
        final /* synthetic */ ly3 $coboxContext;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ly3 ly3) {
            super(0);
            this.$coboxContext = ly3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final vy3 invoke() {
            wol wol = this.$coboxContext.b().c.get("export");
            if (wol instanceof vy3) {
                return (vy3) wol;
            }
            return null;
        }
    }

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<ehm> $nowTimestamp;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.ObjectRef<ehm> objectRef) {
            super(0);
            this.$nowTimestamp = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return k35.a("[refreshTimeline] all asset play complete, realTime:", this.$nowTimestamp.element);
        }
    }

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ lc3 $clip;
        final /* synthetic */ Ref.ObjectRef<ehm> $nowTimestamp;
        final /* synthetic */ gch $playbackCtrl;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(gch gch, lc3 lc3, Ref.ObjectRef<ehm> objectRef) {
            super(0);
            this.$playbackCtrl = gch;
            this.$clip = lc3;
            this.$nowTimestamp = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            PlaybackOrder playbackOrder = this.$playbackCtrl.b;
            lc3 lc3 = this.$clip;
            ehm ehm = this.$nowTimestamp.element;
            return "[refreshTimeline] not all asset play complete, playbackOrder:" + playbackOrder + " nowClip:" + lc3 + " nowTimestamp:" + ehm;
        }
    }

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ lc3 $clip;
        final /* synthetic */ ehm $realTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ehm ehm, lc3 lc3) {
            super(0);
            this.$realTime = ehm;
            this.$clip = lc3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ehm ehm = this.$realTime;
            ehm c = this.$clip.c();
            ehm a2 = this.$clip.a();
            return "[refreshTimeline] pts[" + ehm + "] " + c + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + a2;
        }
    }

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ ehm $realTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(ehm ehm) {
            super(0);
            this.$realTime = ehm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ehm ehm = this.$realTime;
            return "[refreshTimeline] all asset play complete, realTime:" + ehm;
        }
    }

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ lc3 $clip;
        final /* synthetic */ Ref.ObjectRef<ehm> $nowTimestamp;
        final /* synthetic */ gch $playbackCtrl;
        final /* synthetic */ ehm $realTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(gch gch, lc3 lc3, Ref.ObjectRef<ehm> objectRef, ehm ehm) {
            super(0);
            this.$playbackCtrl = gch;
            this.$clip = lc3;
            this.$nowTimestamp = objectRef;
            this.$realTime = ehm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            PlaybackOrder playbackOrder = this.$playbackCtrl.b;
            lc3 lc3 = this.$clip;
            ehm ehm = this.$nowTimestamp.element;
            ehm ehm2 = this.$realTime;
            return "[refreshTimeline] not all asset play complete, playbackOrder:" + playbackOrder + " nowClip:" + lc3 + " nowTimestamp:" + ehm + "realTime:" + ehm2;
        }
    }

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ yc1 $audioTarget;
        final /* synthetic */ gch $playbackCtrl;
        final /* synthetic */ w24 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(w24 w24, yc1 yc1, gch gch) {
            super(0);
            this.this$0 = w24;
            this.$audioTarget = yc1;
            this.$playbackCtrl = gch;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ehm a2 = this.this$0.l.a();
            ehm ehm = this.$audioTarget.f;
            w24 w24 = this.this$0;
            PlaybackState playbackState = w24.d;
            PlaybackState playbackState2 = this.$playbackCtrl.c;
            PlaybackOrder playbackOrder = w24.c;
            return "[updateFrame] now clock: " + a2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + ehm + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + playbackState + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + playbackState2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + playbackOrder;
        }
    }

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ w24 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(w24 w24) {
            super(0);
            this.this$0 = w24;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            w24 w24 = this.this$0;
            boolean z = w24.p;
            long j = w24.q;
            return "[updateFrame][exporting] exporting hasExportedContentCover=" + z + " currentVideoFrameIndex=" + j;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w24(ly3 ly3) {
        super(ly3.b());
        Intrinsics.checkNotNullParameter(ly3, "coboxContext");
        rbh rbh = new rbh();
        this.l = rbh;
        this.r = LazyKt.lazy(new e(ly3));
        rbh.c();
        rbh.b();
    }

    public static boolean X0(List list) {
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((ya8) it.next()).c.F2() > 0) {
                z = true;
            }
        }
        return z;
    }

    public static ExportType Z0(List list) {
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            b71 c2 = c71.c((b71) it.next());
            if (!(c2 instanceof com.oplus.gallery.cobox.assets.c) && (c2 instanceof LivePhotoAsset)) {
                z = true;
            }
        }
        if (z) {
            return ExportType.LIVEPHOTO;
        }
        return ExportType.IMAGE;
    }

    @Override // com.oplus.aiunit.vision.tch
    public final boolean I0() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.tch
    public final boolean S() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.uch
    public final void V(Function1<? super sbh, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "config");
        function1.invoke(this.n);
    }

    public final void V0(gch gch, List<ya8> list) {
        jhm jhm = hhm.f5082a;
        ehm ghm = new ghm(0);
        ghm ghm2 = new ghm(0);
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ya8 ya8 = (ya8) obj;
            this.n.f10280a.invoke(Integer.valueOf(ya8.f), gch.c, ghm2);
            this.f.put(Integer.valueOf(i2), ya8);
            Intrinsics.checkNotNullParameter(ghm, "other");
            ghm ghm3 = new ghm(ghm.u2() + 0);
            int i4 = c.d[gch.b.ordinal()];
            sdh sdh = this.e;
            int i5 = ya8.f;
            ehm ehm = ya8.f12466a;
            if (i4 == 1 || i4 == 2) {
                if (ehm.q1(this.m) > 0) {
                    this.m = ehm;
                }
                sdh.f9859a.add(new qbh(i2, i5, ghm3, ehm));
            } else if (i4 == 3) {
                ghm = ghm.m2(ehm);
                if (ghm.q1(this.m) > 0) {
                    this.m = ghm;
                }
                sdh.f9859a.add(new qbh(i2, i5, ghm3, ghm));
            }
            i2 = i3;
        }
    }

    public final void W0(List list, PlaybackState playbackState) {
        ehm.b bVar = ehm.b.f3695a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.n.f10280a.invoke(Integer.valueOf(((ya8) it.next()).f), playbackState, bVar);
        }
    }

    public final boolean Y0(gch gch, long j2, List<ya8> list) {
        boolean z;
        boolean z2;
        int i2 = (this.o > j2 ? 1 : (this.o == j2 ? 0 : -1));
        LinkedHashMap linkedHashMap = this.f;
        if (i2 == 0 && gch.b == this.c) {
            if (linkedHashMap.size() != list.size()) {
                z = true;
                break;
            }
            Set<Map.Entry> entrySet = linkedHashMap.entrySet();
            if (!(entrySet instanceof Collection) || !entrySet.isEmpty()) {
                for (Map.Entry entry : entrySet) {
                    int intValue = ((Number) entry.getKey()).intValue();
                    ya8 ya8 = (ya8) entry.getValue();
                    ya8 ya82 = (ya8) CollectionsKt.getOrNull(list, intValue);
                    if (ya82 != null && ya8.g == ya82.g && ya8.f == ya82.f) {
                        z2 = false;
                        continue;
                    } else {
                        z2 = true;
                        continue;
                    }
                    if (z2) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            if (!z && gch.e == -1) {
                return false;
            }
        }
        cj.g("CoBoxPlaybackManager", null, new d(this, j2, gch));
        PlaybackOrder playbackOrder = gch.b;
        Intrinsics.checkNotNullParameter(playbackOrder, "<set-?>");
        this.c = playbackOrder;
        jhm jhm = hhm.f5082a;
        this.m = new ghm(0);
        this.o = j2;
        linkedHashMap.clear();
        this.e.f9859a.clear();
        return true;
    }

    public final boolean a1(ehm ehm) {
        lc3 lc3;
        Iterator it = this.e.f9859a.iterator();
        do {
            boolean z = true;
            if (it.hasNext()) {
                lc3 = (lc3) it.next();
                ehm c2 = lc3.c();
                ehm a2 = lc3.a();
                Intrinsics.checkNotNullParameter(c2, "start");
                Intrinsics.checkNotNullParameter(a2, "endInclusive");
                jhm jhm = hhm.f5082a;
                ghm ghm = new ghm(33333);
                Intrinsics.checkNotNullParameter(c2, "start");
                Intrinsics.checkNotNullParameter(a2, "endInclusive");
                Intrinsics.checkNotNullParameter(ghm, "step");
                a2.u2();
                Intrinsics.checkNotNullParameter(ehm, "value");
                if (ehm.q1(c2) < 0 || ehm.q1(a2) > 0) {
                    z = false;
                }
                if (z) {
                    break;
                }
            } else {
                return true;
            }
        } while (ehm.q1(lc3.a()) > 0);
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r30v0, resolved type: com.oplus.aiunit.vision.ehm */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r4v9. Raw type applied. Possible types: T, ? super com.oplus.aiunit.vision.ehm */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, com.oplus.aiunit.vision.ehm] */
    /* JADX WARN: Type inference failed for: r1v21, types: [T, com.oplus.aiunit.vision.ghm] */
    public final boolean b1(gch gch, yc1 yc1, ehm ehm) {
        Ref.ObjectRef objectRef;
        gch gch2;
        w24 w24;
        yc1 yc12;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        ghm ghm;
        boolean z3;
        ArrayList arrayList2;
        w24 w242 = this;
        gch gch3 = gch;
        yc1 yc13 = yc1;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = ehm;
        Iterator it = w242.e.f9859a.iterator();
        boolean z4 = false;
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            lc3 lc3 = (lc3) next;
            int i4 = c.d[gch3.b.ordinal()];
            LinkedHashMap linkedHashMap = w242.f;
            ehm.b bVar = ehm.b.f3695a;
            tbh tbh = w242.n;
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        objectRef = objectRef2;
                        z = z4;
                        gch2 = gch3;
                        w24 = w242;
                        yc12 = yc13;
                    }
                } else if (((ehm) objectRef2.element).q1(w242.m) > 0) {
                    w242.l.c();
                    objectRef2.element = hhm.b(0);
                    w242.c1(PlaybackState.Pause);
                    return z4;
                } else {
                    if (Intrinsics.areEqual(lc3.c(), lc3.a())) {
                        ghm = hhm.b(0);
                    } else {
                        ghm = hhm.b(((ehm) objectRef2.element).r3() % lc3.a().r3());
                    }
                    ehm c2 = lc3.c();
                    z = z4;
                    ehm a2 = lc3.a();
                    Intrinsics.checkNotNullParameter(c2, "start");
                    Intrinsics.checkNotNullParameter(a2, "endInclusive");
                    jhm jhm = hhm.f5082a;
                    ghm ghm2 = new ghm(33333);
                    Intrinsics.checkNotNullParameter(c2, "start");
                    Intrinsics.checkNotNullParameter(a2, "endInclusive");
                    Intrinsics.checkNotNullParameter(ghm2, "step");
                    a2.u2();
                    Intrinsics.checkNotNullParameter(ghm, "value");
                    if (ghm.q1(c2) < 0 || ghm.q1(a2) > 0) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        cj.d("CoBoxPlaybackManager", null, new h(ghm, lc3), 2);
                        tbh.f10280a.invoke(Integer.valueOf(lc3.b()), PlaybackState.Resume, ghm);
                        ya8 ya8 = (ya8) linkedHashMap.get(Integer.valueOf(i2));
                        if (ya8 != null) {
                            if (ya8.b.q1(new ghm(0)) > 0) {
                                xam xam = yc1.g;
                                if (xam != null) {
                                    ArrayList a3 = xam.a();
                                    if (TypeIntrinsics.isMutableList(a3)) {
                                        arrayList2 = a3;
                                    } else {
                                        arrayList2 = null;
                                    }
                                    if (arrayList2 != null) {
                                        arrayList2.add(lc3);
                                    }
                                }
                                gch2 = gch;
                                yc12 = yc1;
                                objectRef = objectRef2;
                                z4 = true;
                                w24 = this;
                                gch3 = gch2;
                                objectRef2 = objectRef;
                                it = it;
                                i2 = i3;
                                yc13 = yc12;
                                w242 = w24;
                            }
                        }
                        gch2 = gch;
                        yc12 = yc1;
                        objectRef = objectRef2;
                        z4 = true;
                        w24 = this;
                        gch3 = gch2;
                        objectRef2 = objectRef;
                        it = it;
                        i2 = i3;
                        yc13 = yc12;
                        w242 = w24;
                    } else if (w242.a1(ghm)) {
                        w242.c1(PlaybackState.Pause);
                        cj.a("CoBoxPlaybackManager", new i(ghm));
                        gch2 = gch;
                        w24 = w242;
                        yc12 = yc1;
                        objectRef = objectRef2;
                    } else {
                        gch2 = gch;
                        objectRef = objectRef2;
                        cj.a("CoBoxPlaybackManager", new j(gch2, lc3, objectRef, ghm));
                        w24 = w242;
                        yc12 = yc1;
                    }
                }
                z4 = z;
                gch3 = gch2;
                objectRef2 = objectRef;
                it = it;
                i2 = i3;
                yc13 = yc12;
                w242 = w24;
            }
            objectRef = objectRef2;
            z = z4;
            gch2 = gch3;
            ehm c3 = lc3.c();
            ehm a4 = lc3.a();
            Intrinsics.checkNotNullParameter(c3, "start");
            Intrinsics.checkNotNullParameter(a4, "endInclusive");
            jhm jhm2 = hhm.f5082a;
            ghm ghm3 = new ghm(33333);
            Intrinsics.checkNotNullParameter(c3, "start");
            Intrinsics.checkNotNullParameter(a4, "endInclusive");
            Intrinsics.checkNotNullParameter(ghm3, "step");
            a4.u2();
            ehm ehm2 = (ehm) objectRef.element;
            Intrinsics.checkNotNullParameter(ehm2, "value");
            if (ehm2.q1(c3) < 0 || ehm2.q1(a4) > 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                objectRef.element = ((ehm) objectRef.element).m(lc3.c());
                tbh.f10280a.invoke(Integer.valueOf(lc3.b()), PlaybackState.Resume, objectRef.element);
                ya8 ya82 = (ya8) linkedHashMap.get(Integer.valueOf(i2));
                if (ya82 != null) {
                    jhm jhm3 = hhm.f5082a;
                    if (ya82.b.q1(new ghm(0)) > 0) {
                        yc12 = yc1;
                        xam xam2 = yc12.g;
                        if (xam2 != null) {
                            ArrayList a5 = xam2.a();
                            if (TypeIntrinsics.isMutableList(a5)) {
                                arrayList = a5;
                            } else {
                                arrayList = null;
                            }
                            if (arrayList != null) {
                                arrayList.add(lc3);
                            }
                        }
                        z4 = true;
                        w24 = this;
                        gch3 = gch2;
                        objectRef2 = objectRef;
                        it = it;
                        i2 = i3;
                        yc13 = yc12;
                        w242 = w24;
                    }
                }
                yc12 = yc1;
                z4 = true;
                w24 = this;
                gch3 = gch2;
                objectRef2 = objectRef;
                it = it;
                i2 = i3;
                yc13 = yc12;
                w242 = w24;
            } else {
                yc12 = yc1;
                if (gch2.b == PlaybackOrder.Sequence) {
                    tbh.f10280a.invoke(Integer.valueOf(lc3.b()), PlaybackState.Pause, bVar);
                    w24 = this;
                } else {
                    w24 = this;
                    if (w24.a1((ehm) objectRef.element)) {
                        w24.c1(PlaybackState.Pause);
                        cj.a("CoBoxPlaybackManager", new f(objectRef));
                    } else {
                        cj.a("CoBoxPlaybackManager", new g(gch2, lc3, objectRef));
                    }
                }
                z4 = z;
                gch3 = gch2;
                objectRef2 = objectRef;
                it = it;
                i2 = i3;
                yc13 = yc12;
                w242 = w24;
            }
        }
        return z4;
    }

    public final void c1(PlaybackState playbackState) {
        ehm.b bVar = ehm.b.f3695a;
        Iterator it = this.e.f9859a.iterator();
        while (it.hasNext()) {
            this.n.f10280a.invoke(Integer.valueOf(((lc3) it.next()).b()), playbackState, bVar);
        }
    }

    @Override // com.oplus.aiunit.vision.tch
    public final void d0() {
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.tch
    public final boolean m() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.uch
    public final void reset() {
        cj.f("CoBoxPlaybackManager", y24.INSTANCE);
        this.i = false;
        this.h = false;
        this.g = false;
        this.p = false;
        this.q = 0;
    }

    @Override // com.oplus.aiunit.vision.tch
    public final ExportType u0(List<? extends b71> list, ExportMediaType exportMediaType, ExportMediaType exportMediaType2) {
        Intrinsics.checkNotNullParameter(list, "assets");
        Intrinsics.checkNotNullParameter(exportMediaType, "exceptedExportMediaType");
        Intrinsics.checkNotNullParameter(exportMediaType2, "actualExportMediaType");
        ExportType exportType = ExportType.IMAGE;
        ExportMediaType exportMediaType3 = ExportMediaType.AUTO;
        if (exportMediaType2 == exportMediaType3) {
            if (c.f11530a[exportMediaType.ordinal()] == 1) {
                return Z0(list);
            }
            return exportType;
        } else if (exportMediaType2 == exportMediaType || exportMediaType == exportMediaType3) {
            return exportType;
        } else {
            return Z0(list);
        }
    }

    @Override // com.oplus.aiunit.vision.tch
    public final void v() {
        this.i = true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:120:0x02f4, code lost:
        if (r2.r0() == true) goto L_0x02f8;
     */
    @Override // com.oplus.aiunit.vision.uch
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w0(com.oplus.aiunit.vision.gch r20, com.oplus.aiunit.vision.yc1 r21, com.oplus.aiunit.vision.zri r22, java.util.List<com.oplus.aiunit.vision.ya8> r23, long r24, com.oplus.aiunit.vision.yk7 r26) {
        /*
        // Method dump skipped, instructions count: 804
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w24.w0(com.oplus.aiunit.vision.gch, com.oplus.aiunit.vision.yc1, com.oplus.aiunit.vision.zri, java.util.List, long, com.oplus.aiunit.vision.yk7):void");
    }
}
