package com.oplus.gallery.videoeditorpage.video.business.speeder;

import android.app.Application;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.i9a;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.x3l;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.y3l;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseViewModel;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorSpeederVM.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/speeder/EditorSpeederVM;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorBaseViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorSpeederVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSpeederVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/speeder/EditorSpeederVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,435:1\n1855#2,2:436\n1271#2,2:438\n1285#2,4:440\n1726#2,3:444\n1726#2,3:447\n350#2,7:451\n1726#2,3:458\n1864#2,3:461\n1855#2,2:464\n1#3:450\n*S KotlinDebug\n*F\n+ 1 EditorSpeederVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/speeder/EditorSpeederVM\n*L\n56#1:436,2\n96#1:438,2\n96#1:440,4\n103#1:444,3\n136#1:447,3\n185#1:451,7\n220#1:458,3\n227#1:461,3\n365#1:464,2\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorSpeederVM extends EditorBaseViewModel implements LifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public final jge f15801a;
    public final ch6 b;
    public final List<x3l> c;
    public final ipa d;
    public final List<i9a> e;
    public final List<ipa> f;
    public final LinkedHashMap g;
    public final Lazy h;
    public final MutableLiveData i;
    public final MutableLiveData<Double> j;
    public final MutableLiveData<Double> k;
    public final MutableLiveData<Boolean> l;
    public final MutableLiveData<Integer> m;

    /* compiled from: EditorSpeederVM.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<MutableLiveData<Boolean>> {
        final /* synthetic */ EditorSpeederVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorSpeederVM editorSpeederVM) {
            super(0);
            this.this$0 = editorSpeederVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MutableLiveData<Boolean> invoke() {
            return new MutableLiveData<>(Boolean.valueOf(!this.this$0.E()));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.i9a> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorSpeederVM(Application application, jge jge, ch6 ch6, List<x3l> list, ipa ipa, List<? extends i9a> list2) {
        super(application);
        List<ipa> list3;
        double d;
        y3l F;
        y3l F2;
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(jge, "operationSaveHelper");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        Intrinsics.checkNotNullParameter(list, "changeSpeedCurveTemplateList");
        this.f15801a = jge;
        this.b = ch6;
        this.c = list;
        this.d = ipa;
        this.e = list2;
        MeicamTimeline t = ch6.t();
        Intrinsics.checkNotNullExpressionValue(t, "getCurrentTimeline(...)");
        boolean z = false;
        spa videoTrack = t.getVideoTrack(0);
        String str = null;
        if (videoTrack == null) {
            kg8.l("TimelineOperationManager", 3, "[getClipList] video track is null", null);
            list3 = null;
        } else {
            list3 = videoTrack.s();
        }
        list3 = list3 == null ? CollectionsKt.emptyList() : list3;
        this.f = list3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ipa ipa2 : list3) {
            y3l F3 = ipa2.F();
            Intrinsics.checkNotNullExpressionValue(F3, "getSpeederParams(...)");
            linkedHashMap.put(ipa2, F3);
        }
        this.g = linkedHashMap;
        Lazy lazy = LazyKt.lazy(new a(this));
        this.h = lazy;
        this.i = (MutableLiveData) lazy.getValue();
        ipa ipa3 = this.d;
        double d2 = 1.0d;
        if (ipa3 != null) {
            d = ipa3.getSpeed();
        } else {
            d = 1.0d;
        }
        this.j = new MutableLiveData<>(Double.valueOf(d));
        ipa ipa4 = this.d;
        this.k = new MutableLiveData<>(Double.valueOf(ipa4 != null ? ipa4.getSpeed() : d2));
        ipa ipa5 = this.d;
        if (!(ipa5 == null || (F2 = ipa5.F()) == null || !F2.a())) {
            z = true;
        }
        this.l = new MutableLiveData<>(Boolean.valueOf(z));
        ipa ipa6 = this.d;
        if (!(ipa6 == null || (F = ipa6.F()) == null)) {
            str = F.b;
        }
        this.m = new MutableLiveData<>(Integer.valueOf(B(str)));
    }

    public static boolean F(ipa ipa, y3l y3l) {
        boolean z;
        y3l F = ipa.F();
        if (!Intrinsics.areEqual(F.b, y3l.b)) {
            return false;
        }
        if (F.f12393a == y3l.f12393a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x02d9 A[LOOP:5: B:102:0x02d9->B:104:0x02df, LOOP_START, PHI: r3 
      PHI: (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:101:0x02d7, B:104:0x02df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01cd  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0201  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02ba A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x02c3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void z(com.oplus.aiunit.vision.y3l r24, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline r25, com.oplus.aiunit.vision.ipa r26, int r27) {
        /*
        // Method dump skipped, instructions count: 748
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederVM.z(com.oplus.aiunit.vision.y3l, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline, com.oplus.aiunit.vision.ipa, int):void");
    }

    public final void A(ipa ipa, y3l y3l, boolean z) {
        long j;
        boolean z2;
        Intrinsics.checkNotNullParameter(y3l, "newSpeederParams");
        List<ipa> list = this.f;
        ch6 ch6 = null;
        if (list.isEmpty() || ipa == null) {
            kg8.l("TimelineOperationManager", 3, "[changeClipSpeed]current edit clip is invalid when clip change speed!", null);
            return;
        }
        ch6 ch62 = this.b;
        MeicamTimeline t = ch62.t();
        Intrinsics.checkNotNullExpressionValue(t, "getCurrentTimeline(...)");
        int indexOf = list.indexOf(ipa);
        if (indexOf < 0 || indexOf >= list.size()) {
            kg8.l("TimelineOperationManager", 3, "[changeClipSpeed] Invalid clip index: " + indexOf, null);
            return;
        }
        if (z) {
            List<ipa> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (ipa ipa2 : list2) {
                    if (!F(ipa2, y3l)) {
                        z2 = false;
                        break;
                    }
                }
            }
            z2 = true;
            if (!z2) {
                if (ch62.J()) {
                    ch6 = ch62;
                }
                if (ch6 != null) {
                    ch6.n0();
                }
                int i = 0;
                for (Object obj : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    z(y3l, t, (ipa) obj, i);
                    i = i2;
                }
            } else {
                return;
            }
        } else {
            ipa C = C(indexOf);
            if (C == null || F(C, y3l)) {
                kg8.l("TimelineOperationManager", 3, "[changeClipSpeed] current edit clip is not a video clip!", null);
                return;
            }
            if (ch62.J()) {
                ch6 = ch62;
            }
            if (ch6 != null) {
                ch6.n0();
            }
            z(y3l, t, C, indexOf);
        }
        ch62.a0(0, xmm.c(xmm.f(ipa.getInPoint()) + 1));
        t.setNeedTrimMusic(false);
        ch62.W(t, true);
        ipa C2 = C(indexOf);
        if (C2 != null) {
            if (z) {
                j = list.get(list.size() - 1).getOutPoint();
            } else {
                j = C2.getOutPoint();
            }
            ch62.m0(xmm.c(xmm.f(C2.getInPoint()) + 1), xmm.c(xmm.f(j) - 1));
        }
        boolean z3 = !E();
        Lazy lazy = this.h;
        if (!Intrinsics.areEqual(((MutableLiveData) lazy.getValue()).getValue(), Boolean.valueOf(z3))) {
            ((MutableLiveData) lazy.getValue()).setValue(Boolean.valueOf(z3));
        }
        double d = y3l.f12393a;
        MutableLiveData<Double> mutableLiveData = this.j;
        if (!Intrinsics.areEqual(mutableLiveData.getValue(), d)) {
            mutableLiveData.setValue(Double.valueOf(d));
        }
        H(y3l.f12393a);
        int B = B(y3l.b);
        MutableLiveData<Integer> mutableLiveData2 = this.m;
        Integer value = mutableLiveData2.getValue();
        if (value == null || value.intValue() != B) {
            mutableLiveData2.setValue(Integer.valueOf(B));
        }
    }

    public final int B(String str) {
        int i = 0;
        for (x3l x3l : this.c) {
            if (Intrinsics.areEqual(x3l.b, str)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final ipa C(int i) {
        spa videoTrack;
        MeicamTimeline t = this.b.t();
        if (t == null || (videoTrack = t.getVideoTrack(0)) == null) {
            return null;
        }
        d6a O3 = videoTrack.O3(i);
        if (O3 instanceof ipa) {
            return (ipa) O3;
        }
        return null;
    }

    public final boolean D() {
        List<ipa> list = this.f;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (ipa ipa : list) {
                y3l y3l = (y3l) this.g.get(ipa);
                if (y3l == null) {
                    y3l = y3l.a.b(0.0d, 3);
                }
                if (!F(ipa, y3l)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0049 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean E() {
        /*
            r6 = this;
            java.util.List<com.oplus.aiunit.vision.ipa> r6 = r6.f
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r0 = r6 instanceof java.util.Collection
            r1 = 1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0013
            goto L_0x004a
        L_0x0013:
            java.util.Iterator r6 = r6.iterator()
        L_0x0017:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x004a
            java.lang.Object r0 = r6.next()
            com.oplus.aiunit.vision.ipa r0 = (com.oplus.aiunit.vision.ipa) r0
            double r2 = r0.getSpeed()
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto L_0x0030
            r2 = r1
            goto L_0x0031
        L_0x0030:
            r2 = r3
        L_0x0031:
            if (r2 == 0) goto L_0x0046
            com.oplus.aiunit.vision.y3l r0 = r0.F()
            java.lang.String r0 = r0.b
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0041
            r0 = r1
            goto L_0x0042
        L_0x0041:
            r0 = r3
        L_0x0042:
            if (r0 == 0) goto L_0x0046
            r0 = r1
            goto L_0x0047
        L_0x0046:
            r0 = r3
        L_0x0047:
            if (r0 != 0) goto L_0x0017
            r1 = r3
        L_0x004a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederVM.E():boolean");
    }

    public final void H(double d) {
        MutableLiveData<Double> mutableLiveData = this.k;
        if (!Intrinsics.areEqual(mutableLiveData.getValue(), d)) {
            mutableLiveData.setValue(Double.valueOf(d));
        }
    }

    public final void I(boolean z) {
        MutableLiveData<Boolean> mutableLiveData = this.l;
        if (!Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.valueOf(z))) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
    }
}
