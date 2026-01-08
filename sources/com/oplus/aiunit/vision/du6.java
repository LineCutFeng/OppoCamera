package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.SparseArray;
import com.oplus.aiunit.vision.rg6;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.track.config.AddClipStrategy;
import com.oplus.gallery.videoeditorpage.video.business.track.config.AlignmentStrategy;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: EditorTrackBaseState.kt */
@SourceDebugExtension({"SMAP\nEditorTrackBaseState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorTrackBaseState.kt\ncom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseState\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,814:1\n46#2,3:815\n46#2,3:818\n46#2,3:821\n46#2,3:824\n46#2,3:827\n46#2,3:832\n46#2,3:835\n45#2,4:846\n46#2,3:852\n45#2,4:882\n46#2,3:886\n1855#3,2:830\n288#3,2:838\n1864#3,2:840\n1864#3,3:842\n1866#3:845\n1855#3,2:850\n819#3:855\n847#3,2:856\n2634#3:858\n1855#3,2:861\n766#3:863\n857#3,2:864\n819#3:866\n847#3,2:867\n1855#3,2:869\n766#3:871\n857#3,2:872\n533#3,6:874\n1855#3,2:880\n1864#3,3:889\n766#3:892\n857#3,2:893\n1045#3:895\n1603#3,9:896\n1855#3:905\n1856#3:907\n1612#3:908\n1#4:859\n1#4:860\n1#4:906\n1#4:909\n*S KotlinDebug\n*F\n+ 1 EditorTrackBaseState.kt\ncom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseState\n*L\n129#1:815,3\n130#1:818,3\n138#1:821,3\n139#1:824,3\n140#1:827,3\n161#1:832,3\n162#1:835,3\n333#1:846,4\n371#1:852,3\n590#1:882,4\n627#1:886,3\n149#1:830,2\n204#1:838,2\n216#1:840,2\n228#1:842,3\n216#1:845\n351#1:850,2\n374#1:855\n374#1:856,2\n375#1:858\n406#1:861,2\n447#1:863\n447#1:864,2\n448#1:866\n448#1:867,2\n449#1:869,2\n492#1:871\n492#1:872,2\n532#1:874,6\n551#1:880,2\n630#1:889,3\n698#1:892\n698#1:893,2\n699#1:895\n700#1:896,9\n700#1:905\n700#1:907\n700#1:908\n375#1:859\n700#1:906\n*E\n"})
/* loaded from: classes11.dex */
public abstract class du6<T extends EditorTrackBaseUIController<Object>> extends ee6<T> {
    public static final /* synthetic */ int v = 0;
    public IBaseClip l;
    @JvmField
    public final HashMap<d6a, nc3> m;
    public final HashMap<IBaseClip, nc3> n;
    public final ArrayList o;
    public final rg6 p;
    public final WeakReference<igm> q;
    public xaa r;
    public boolean s;
    public final ArrayList t;
    public final Lazy u;

    /* compiled from: EditorTrackBaseState.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3417a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[AlignmentStrategy.values().length];
            try {
                iArr[AlignmentStrategy.ALIGN_CLIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlignmentStrategy.ALIGN_FIXED_LENGTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3417a = iArr;
            int[] iArr2 = new int[AddClipStrategy.values().length];
            try {
                iArr2[AddClipStrategy.ADD_CLIP_AT_END_THEN_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[AddClipStrategy.ADD_CLIP_AT_END_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    /* compiled from: EditorTrackBaseState.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ du6<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(du6<T> du6) {
            super(0);
            this.this$0 = du6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            spa O0 = this.this$0.O0();
            return Integer.valueOf(O0 != null ? O0.u2() : 0);
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 EditorTrackBaseState.kt\ncom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseState\n*L\n1#1,328:1\n699#2:329\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((BaseCaption) t).getInTime()), Long.valueOf(((BaseCaption) t2).getInTime()));
        }
    }

    /* compiled from: EditorTrackBaseState.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "pause()";
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public du6(String str, Context context, EditorControlView editorControlView) {
        this(str, context, editorControlView, null);
        Intrinsics.checkNotNullParameter(str, "editorType");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
    }

    public static Integer N0(spa spa, int i) {
        Integer num;
        if (spa.t0(i - 1) != null) {
            num = 1;
        } else {
            num = null;
        }
        if (spa.t0(i) == null) {
            return num;
        }
        if (num == null) {
            return 2;
        }
        return Integer.valueOf(2 | num.intValue());
    }

    public List<IBaseClip> A0() {
        return null;
    }

    public final ipa B0(long j, long j2) {
        List<ipa> s;
        boolean z;
        spa O0 = O0();
        Object obj = null;
        if (O0 == null || (s = O0.s()) == null) {
            return null;
        }
        Iterator<T> it = s.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ipa ipa = (ipa) next;
            if (ipa.getInPoint() == j && ipa.getOutPoint() == j2) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                obj = next;
                break;
            }
        }
        return (ipa) obj;
    }

    public final SparseArray<ArrayList<nc3>> C0(ITimeline iTimeline) {
        if (iTimeline == null) {
            kg8.l("du6", 3, "getClipArrayFromTimeline: timeline is null", null);
            return new SparseArray<>();
        }
        SparseArray<ArrayList<nc3>> J0 = J0(iTimeline);
        int audioTrackCount = iTimeline.getAudioTrackCount();
        if (audioTrackCount > 0) {
            for (int i = 0; i < audioTrackCount; i++) {
                u3a audioTrack = iTimeline.getAudioTrack(i);
                if (audioTrack != null) {
                    int i2 = i + 1;
                    J0.put(i2, S0(audioTrack, i2));
                }
            }
        }
        List<BaseCaption> captionList = iTimeline.getCaptionList();
        Intrinsics.checkNotNullExpressionValue(captionList, "getCaptionList(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : captionList) {
            if (!((BaseCaption) obj).getIsDefaultCaption()) {
                arrayList.add(obj);
            }
        }
        ArrayList<nc3> arrayList2 = new ArrayList<>();
        for (BaseCaption baseCaption : CollectionsKt.sortedWith(arrayList, new c())) {
            Intrinsics.checkNotNull(baseCaption);
            nc3 Q0 = Q0(baseCaption);
            if (Q0 != null) {
                Q0.f7530a++;
                Q0.n = baseCaption;
                Q0.h = 4;
                Q0.l = baseCaption.getText();
            } else {
                Q0 = null;
            }
            if (Q0 != null) {
                arrayList2.add(Q0);
            }
        }
        J0.put(audioTrackCount + 1, arrayList2);
        return J0;
    }

    public final int D0() {
        return ((Number) this.u.getValue()).intValue();
    }

    public int E0() {
        return 0;
    }

    public final by6 F0(IBaseClip iBaseClip, List<? extends IBaseClip> list) {
        Long l;
        Long l2;
        Intrinsics.checkNotNullParameter(list, "effectLists");
        int i = a.f3417a[M0().f9466a.ordinal()];
        if (i == 1) {
            ipa G0 = G0();
            if (G0 != null) {
                l = Long.valueOf(((brc) G0).getInPoint());
            } else {
                l = null;
            }
            ipa G02 = G0();
            if (G02 != null) {
                l2 = Long.valueOf(((brc) G02).getOutPoint());
            } else {
                l2 = null;
            }
            by6 H0 = H0(l, l2, list);
            if (H0 != null && H0.a()) {
                return H0;
            }
            List<ipa> U = U();
            if (U == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (ipa ipa : U) {
                by6 H02 = H0(Long.valueOf(ipa.getInPoint()), Long.valueOf(ipa.getOutPoint()), list);
                if (H02 != null && H02.a()) {
                    arrayList.add(H02);
                }
            }
            return K0(arrayList);
        } else if (i == 2) {
            if (iBaseClip == null) {
                kg8.K("[getCopyEffectStartEndTime] originalEffect is null", "getOrLog:  is null.", null);
                iBaseClip = null;
            }
            if (iBaseClip != null) {
                return I0(iBaseClip.getInPoint(), iBaseClip.getOutPoint() - iBaseClip.getInPoint(), list);
            }
            return null;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final ipa G0() {
        brc brc;
        Intrinsics.checkNotNullExpressionValue("du6", "TAG");
        ch6 ch6 = this.f;
        if (ch6 == null) {
            kg8.K("du6", "getOrLog: editor engine is null is null.", null);
            ch6 = null;
        }
        if (ch6 == null) {
            return null;
        }
        spa O0 = O0();
        if (O0 != null) {
            brc = O0.q3(ch6.B());
        } else {
            brc = null;
        }
        Intrinsics.checkNotNullExpressionValue("du6", "TAG");
        if (brc != null) {
            return brc;
        }
        kg8.K("du6", "getOrLog: video clip is null is null.", null);
        return null;
    }

    public final by6 H0(Long l, Long l2, List<? extends IBaseClip> list) {
        Intrinsics.checkNotNullParameter(list, "effectLists");
        if (l == null || l2 == null) {
            kg8.l("du6", 3, "[getEffectRangeInTargetClip]: inTime or outTime is null", null);
            return null;
        } else if (list.isEmpty()) {
            return new by6(l.longValue(), l2.longValue());
        } else {
            long C = this.f.C();
            Intrinsics.checkNotNullParameter(list, "effectLists");
            ArrayList a2 = fy6.a(C, list);
            ArrayList arrayList = new ArrayList();
            Iterator it = a2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((by6) next).a()) {
                    arrayList.add(next);
                }
            }
            by6 K0 = K0(CollectionsKt.toMutableList((Collection) arrayList));
            if (M0().f9466a == AlignmentStrategy.ALIGN_CLIP && K0 != null) {
                long longValue = l.longValue();
                long longValue2 = l2.longValue();
                K0.f2583a = RangesKt.coerceAtLeast(K0.f2583a, longValue);
                K0.b = RangesKt.coerceAtMost(K0.b, longValue2);
            }
            return K0;
        }
    }

    public final by6 I0(long j, long j2, List<? extends IBaseClip> list) {
        if (list.isEmpty()) {
            return new by6(j, j2 + j);
        }
        by6 K0 = K0(fy6.a(this.f.C(), list));
        if (K0 == null) {
            return null;
        }
        long j3 = K0.b;
        long j4 = K0.f2583a;
        if (j3 - j4 > j2) {
            return new by6(j4, j2 + j4);
        }
        return K0;
    }

    public final SparseArray<ArrayList<nc3>> J0(ITimeline iTimeline) {
        Intrinsics.checkNotNullParameter(iTimeline, "timeline");
        SparseArray<ArrayList<nc3>> sparseArray = new SparseArray<>();
        spa videoTrack = iTimeline.getVideoTrack(0);
        Intrinsics.checkNotNullExpressionValue("du6", "TAG");
        if (videoTrack == null) {
            kg8.K("du6", "getOrLog: mainTrack is null! is null.", null);
            videoTrack = null;
        }
        if (videoTrack == null) {
            return sparseArray;
        }
        List<ipa> s = videoTrack.s();
        ArrayList<nc3> arrayList = new ArrayList<>();
        Intrinsics.checkNotNull(s);
        int i = 0;
        for (Object obj : s) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ipa ipa = (ipa) obj;
            HashMap<d6a, nc3> hashMap = this.m;
            nc3 nc3 = hashMap.get(ipa);
            if (nc3 == null) {
                nc3 = new nc3(ipa);
                Intrinsics.checkNotNull(ipa);
                hashMap.put(ipa, nc3);
            }
            nc3.k(ipa);
            nc3.j = N0(videoTrack, i);
            nc3.f7530a = 0;
            nc3.b = i;
            arrayList.add(nc3);
            i = i2;
        }
        sparseArray.put(0, arrayList);
        return sparseArray;
    }

    public final by6 K0(List<by6> list) {
        Object obj;
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((by6) obj2).a()) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            kg8.b("du6", 3, "[getNearestEffectRange]: no valid effect range");
            return null;
        }
        long B = this.f.B();
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            int i2 = i + 1;
            by6 by6 = (by6) it.next();
            long j = by6.f2583a;
            if (B >= by6.b || j > B) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 || j >= B) {
                break;
            }
            i = i2;
        }
        int i3 = a.b[M0().c.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (i == -1) {
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (((by6) obj).b <= B) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            by6 by62 = (by6) obj;
            if (by62 != null) {
                i = arrayList.indexOf(by62);
            }
        }
        if (i < 0) {
            return null;
        }
        if (!M0().b) {
            return (by6) arrayList.get(i);
        }
        if (((by6) arrayList.get(i)).f2583a >= B) {
            B = ((by6) arrayList.get(i)).f2583a;
        }
        return new by6(B, ((by6) arrayList.get(i)).b);
    }

    public final ITimeline L0() {
        Intrinsics.checkNotNullExpressionValue("du6", "TAG");
        ch6 ch6 = this.f;
        if (ch6 == null) {
            kg8.K("du6", "getOrLog: editor engine is null is null.", null);
            ch6 = null;
        }
        if (ch6 == null) {
            return null;
        }
        MeicamTimeline t = ch6.t();
        Intrinsics.checkNotNullExpressionValue("du6", "TAG");
        if (t != null) {
            return t;
        }
        kg8.K("du6", "getOrLog: timeline is null is null.", null);
        return null;
    }

    public rg6 M0() {
        return this.p;
    }

    public final spa O0() {
        Intrinsics.checkNotNullExpressionValue("du6", "TAG");
        ch6 ch6 = this.f;
        if (ch6 == null) {
            kg8.K("du6", "getOrLog: editor engine is null is null.", null);
            ch6 = null;
        }
        if (ch6 == null) {
            return null;
        }
        MeicamTimeline t = ch6.t();
        Intrinsics.checkNotNullExpressionValue("du6", "TAG");
        if (t == null) {
            kg8.K("du6", "getOrLog: timeline is null is null.", null);
            t = null;
        }
        if (t == null) {
            return null;
        }
        spa videoTrack = t.getVideoTrack(0);
        Intrinsics.checkNotNullExpressionValue("du6", "TAG");
        if (videoTrack != null) {
            return videoTrack;
        }
        kg8.K("du6", "getOrLog: video track is null is null.", null);
        return null;
    }

    public final ArrayList P0() {
        List<ipa> s;
        ArrayList arrayList = this.t;
        arrayList.clear();
        spa O0 = O0();
        if (!(O0 == null || (s = O0.s()) == null)) {
            for (ipa ipa : s) {
                List<BaseVideoClipEffect> U0 = ipa.U0();
                Intrinsics.checkNotNullExpressionValue(U0, "getEffectList(...)");
                arrayList.addAll(U0);
                List<BaseVideoClipEffect> x0 = ipa.x0();
                Intrinsics.checkNotNullExpressionValue(x0, "getRawEffectList(...)");
                arrayList.addAll(x0);
            }
        }
        return arrayList;
    }

    public final nc3 Q0(IBaseClip iBaseClip) {
        long j;
        HashMap<IBaseClip, nc3> hashMap = this.n;
        nc3 nc3 = hashMap.get(iBaseClip);
        if (nc3 == null) {
            if (iBaseClip instanceof d6a) {
                nc3 = new nc3((d6a) iBaseClip);
            } else {
                nc3 = new nc3();
            }
            hashMap.put(iBaseClip, nc3);
            Unit unit = Unit.INSTANCE;
        }
        nc3 nc32 = nc3;
        if (nc32 == null) {
            return null;
        }
        nc32.e = iBaseClip.getInPoint();
        nc32.c = 360000000;
        long outPoint = iBaseClip.getOutPoint();
        ch6 ch6 = this.f;
        if (outPoint > ch6.t().getDuration()) {
            j = ch6.t().getDuration();
        } else {
            j = iBaseClip.getOutPoint();
        }
        nc32.d = (j - iBaseClip.getInPoint()) + nc32.c;
        nc32.f7530a = iBaseClip.getTrackIndex() + 1;
        nc32.h = E0();
        W0(nc32, iBaseClip);
        return nc32;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public void R() {
        this.n.clear();
        this.m.clear();
        this.o.clear();
        super.R();
    }

    public boolean R0() {
        return true;
    }

    public final ArrayList<nc3> S0(u3a u3a, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(u3a, "audioTrack");
        ArrayList<nc3> arrayList = new ArrayList<>();
        List<t3a> s = u3a.s();
        int size = s.size();
        for (int i3 = 0; i3 < size; i3++) {
            t3a t3a = s.get(i3);
            if (t3a != null && t3a.getOutPoint() - t3a.getInPoint() >= 100000) {
                HashMap<d6a, nc3> hashMap = this.m;
                nc3 nc3 = hashMap.get(t3a);
                if (nc3 == null) {
                    nc3 = new nc3(t3a);
                    hashMap.put(t3a, nc3);
                }
                nc3.k(t3a);
                if (t3a.N("category_id") == null) {
                    i2 = 3;
                } else {
                    i2 = 7;
                }
                nc3.h = i2;
                nc3.l = t3a.n();
                nc3.f7530a = i;
                nc3.b = i3;
                arrayList.add(nc3);
            }
        }
        return arrayList;
    }

    public final void T0() {
        U0(E0(), this.l);
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            IBaseClip iBaseClip = (IBaseClip) it.next();
            y0(iBaseClip, new by6(iBaseClip.getInPoint(), iBaseClip.getOutPoint()));
        }
    }

    public final void U0(int i, IBaseClip iBaseClip) {
        List<ipa> s;
        boolean z;
        kg8.b("du6", 3, "removeAllVideoFx");
        if (i == 4) {
            ITimeline L0 = L0();
            Intrinsics.checkNotNullExpressionValue("du6", "TAG");
            if (L0 == null) {
                kg8.K("du6", "getOrLog: [removeAllVideoFx] timeline is null is null.", null);
                L0 = null;
            }
            if (L0 != null) {
                Intrinsics.checkNotNull(iBaseClip, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx");
                L0.removeVideoFx((BaseVideoFx) iBaseClip);
                return;
            }
            return;
        }
        spa O0 = O0();
        if (!(O0 == null || (s = O0.s()) == null)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : s) {
                ipa ipa = (ipa) obj;
                boolean z2 = true;
                if (iBaseClip == null || ipa.getInPoint() != iBaseClip.getInPoint()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z || ipa.getOutPoint() != iBaseClip.getOutPoint()) {
                    z2 = false;
                }
                if (!z2) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ipa) it.next()).W0(i);
            }
        }
    }

    public final void V0(ITimeline iTimeline) {
        Intrinsics.checkNotNullParameter(iTimeline, "timeline");
        spa videoTrack = iTimeline.getVideoTrack(0);
        if (videoTrack != null) {
            boolean q1 = videoTrack.q1();
            igm igm = ((EditorTrackBaseUIController) this.f3646a).w;
            if (igm != null) {
                TrackLayout trackLayout = igm.b;
                trackLayout.getClass();
                trackLayout.post(new cnm(trackLayout, q1));
            }
        }
    }

    public void W0(nc3 nc3, IBaseClip iBaseClip) {
        Intrinsics.checkNotNullParameter(nc3, "clipModel");
        Intrinsics.checkNotNullParameter(iBaseClip, "baseVideoFx");
    }

    public void X0(ITimeline iTimeline, SparseArray<ArrayList<nc3>> sparseArray) {
        Intrinsics.checkNotNullParameter(iTimeline, "timeline");
        Intrinsics.checkNotNullParameter(sparseArray, "clipModelArray");
        int i = 0;
        int i2 = 0;
        for (Object obj : a0()) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            IBaseClip iBaseClip = (IBaseClip) obj;
            int trackIndex = iBaseClip.getTrackIndex() + 1;
            ArrayList<nc3> arrayList = sparseArray.get(trackIndex);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (trackIndex > i2) {
                i2 = trackIndex;
            }
            nc3 Q0 = Q0(iBaseClip);
            if (Q0 != null) {
                boolean z = false;
                int i4 = 0;
                int i5 = 0;
                for (Object obj2 : arrayList) {
                    int i6 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    nc3 nc3 = (nc3) obj2;
                    if (Q0.e < nc3.e && !z) {
                        nc3.b = i4;
                        i5 = i4;
                        z = true;
                    }
                    if (z) {
                        arrayList.get(i4).b = i6;
                    }
                    i4 = i6;
                    trackIndex = trackIndex;
                    arrayList = arrayList;
                }
                if (z || i5 != 0) {
                    arrayList.add(i5, Q0);
                } else {
                    ArrayList<nc3> arrayList2 = arrayList;
                    Q0.b = arrayList2.size();
                    arrayList2.add(Q0);
                }
                sparseArray.set(trackIndex, arrayList);
                i = i3;
            } else {
                return;
            }
        }
    }

    public final void Y0() {
        T t = this.f3646a;
        ((EditorTrackBaseUIController) t).l.post(new eg8(1, ((EditorTrackBaseUIController) t).w, this));
    }

    public final nc3 Z0(ipa ipa, int i) {
        nc3 nc3;
        igm igm;
        Intrinsics.checkNotNullParameter(ipa, "videoClip");
        spa O0 = O0();
        if (O0 == null) {
            return null;
        }
        WeakReference<igm> weakReference = this.q;
        if (weakReference == null || (igm = weakReference.get()) == null) {
            nc3 = null;
        } else {
            nc3 = igm.k(0, i);
        }
        if (nc3 == null) {
            return null;
        }
        nc3.k(ipa);
        nc3.j = N0(O0, i);
        nc3.f7530a = 0;
        nc3.b = i;
        return nc3;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public List<IBaseClip> a0() {
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public void i0(long j) {
        igm igm;
        WeakReference<igm> weakReference = this.q;
        if (weakReference != null && (igm = weakReference.get()) != null) {
            igm.u(j);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public void j0(long j) {
        igm igm;
        WeakReference<igm> weakReference = this.q;
        if (weakReference != null && (igm = weakReference.get()) != null) {
            igm.u(j);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public void n0(boolean z) {
        super.n0(z);
        kg8.c("du6", 3, d.INSTANCE);
        Y0();
    }

    public void y0(IBaseClip iBaseClip, by6 by6) {
        Intrinsics.checkNotNullParameter(iBaseClip, "videoFx");
        Intrinsics.checkNotNullParameter(by6, "range");
    }

    public final void z0(Boolean bool) {
        boolean z;
        List<IBaseClip> A0;
        if (!this.s && (A0 = A0()) != null) {
            this.o.addAll(A0);
        }
        this.s = true;
        U0(E0(), this.l);
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            IBaseClip iBaseClip = this.l;
            if (iBaseClip == null) {
                kg8.l("du6", 3, "[applyVideoFxToAllClips] videoFx is null!", null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            List<ipa> U = U();
            if (U != null) {
                for (ipa ipa : U) {
                    arrayList.add(new by6(ipa.getInPoint(), ipa.getOutPoint()));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((by6) next).a()) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                by6 by6 = (by6) next2;
                if (by6.f2583a == iBaseClip.getInPoint() && by6.b == iBaseClip.getOutPoint()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    arrayList3.add(next2);
                }
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                y0(iBaseClip, (by6) it3.next());
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public du6(String str, Context context, EditorControlView editorControlView, WeakReference<igm> weakReference) {
        super(str, context, editorControlView);
        Intrinsics.checkNotNullParameter(str, "editorType");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        this.m = new HashMap<>();
        this.n = new HashMap<>();
        this.o = new ArrayList();
        this.p = rg6.a.a(EditorTrackScene.TRIM);
        this.t = new ArrayList();
        this.u = LazyKt.lazy(new b(this));
        this.q = weakReference;
    }
}
