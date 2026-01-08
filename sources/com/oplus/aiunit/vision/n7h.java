package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: PickerHelper.kt */
@SourceDebugExtension({"SMAP\nPickerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/picker/PickerHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n1855#2,2:185\n*S KotlinDebug\n*F\n+ 1 PickerHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/picker/PickerHelper\n*L\n135#1:185,2\n*E\n"})
/* loaded from: classes11.dex */
public final class n7h {

    /* renamed from: a  reason: collision with root package name */
    public static final n7h f7473a = new n7h();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);
    public static int c;

    /* compiled from: PickerHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<ArrayList<o7h>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayList<o7h> invoke() {
            return new ArrayList<>();
        }
    }

    public static MeicamTimeline a(ArrayList arrayList, oom oom, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(arrayList, "itemList");
        if (arrayList.isEmpty()) {
            kg8.l("PickerHelper", 3, "buildTimelineByItemList itemList size == 0", null);
            return null;
        }
        ArrayList g = tgn.e.a().g(arrayList, oom, str);
        b().clear();
        b().addAll(g);
        c = arrayList.size() - g.size();
        fin c2 = c(g, false);
        fin c3 = c(g, true);
        kg8.b("PickerHelper", 3, "buildTimelineByItemList specification: " + c2);
        if (c2 == null || c3 == null) {
            kg8.l("PickerHelper", 3, "buildTimelineByItemList specification is null or srcFileSpecification is null", null);
            return null;
        }
        dh6 b2 = dh6.b();
        int roundToInt = MathKt.roundToInt(c2.c);
        b2.getClass();
        MeicamTimeline meicamTimeline = new MeicamTimeline();
        meicamTimeline.setVideoSize(c2.f4158a, c2.b);
        meicamTimeline.setFps(roundToInt);
        meicamTimeline.setNodeResolution(ewi.c(new Size(c3.f4158a, c3.b), true));
        if (Intrinsics.areEqual(meicamTimeline.getNodeResolution(), "8K")) {
            meicamTimeline.setNodeResolution("4K");
        }
        float f = c3.c;
        meicamTimeline.setSrcFileFps(MathKt.roundToInt(f));
        meicamTimeline.setNodeFps(f);
        spa appendVideoTrack = meicamTimeline.appendVideoTrack();
        if (appendVideoTrack == null) {
            kg8.l("PickerHelper", 3, "buildTimelineByItemList failed to initTimeline for videoTrack is null", null);
            return null;
        }
        Iterator it = g.iterator();
        while (it.hasNext()) {
            o7h o7h = (o7h) it.next();
            String str2 = o7h.b;
            String str3 = o7h.f9582a;
            int i = o7h.d;
            boolean z2 = o7h.e;
            long j = o7h.f;
            if (j == 0) {
                j = 3000000;
            }
            brc m2 = appendVideoTrack.m2(str2, str3, i, z2, j, o7h.g, o7h.h, o7h.c);
            if (o7h.n > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                m2.getClass();
            }
            if (!Intrinsics.areEqual(o7h.o, "")) {
                m2.getClass();
            }
            m2.B(o7h.l);
            m2.V = o7h.m;
            if (o7h.d == 0) {
                m2.w1(0.0f, meicamTimeline.isMainTrack(appendVideoTrack));
            }
        }
        return meicamTimeline;
    }

    public static ArrayList b() {
        return (ArrayList) b.getValue();
    }

    public static fin c(ArrayList arrayList, boolean z) {
        float f;
        Size size;
        Float f2;
        Integer num;
        Integer num2;
        Size size2;
        Pair pair;
        Size size3;
        fin fin = new fin(VideoUtils.VIDEO_RESOLUTION_1920, VideoUtils.VIDEO_RESOLUTION_1080, 30.0f, null);
        if (arrayList.isEmpty()) {
            return fin;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o7h o7h = (o7h) it.next();
            tgn a2 = tgn.e.a();
            String str = o7h.f9582a;
            Intrinsics.checkNotNullExpressionValue(str, "srcUri");
            egn e = a2.e(str);
            if (e == null) {
                dh6 b2 = dh6.b();
                String str2 = o7h.b;
                b2.e.getClass();
                gpc gpc = new gpc(str2);
                kg8.c("PickerHelper", 3, new m7h(gpc));
                Float valueOf = Float.valueOf(gpc.h);
                Size a3 = ewi.a(new Size(gpc.f4694a, gpc.b), ewi.b("4K"));
                int width = a3.getWidth();
                int height = a3.getHeight();
                int i = gpc.c;
                if (i == 1 || i == 3) {
                    size3 = new Size(height, width);
                } else {
                    size3 = new Size(width, height);
                }
                pair = new Pair(valueOf, size3);
            } else if (z) {
                float f3 = e.g;
                o7h.p = f3;
                pair = new Pair(Float.valueOf(f3), new Size(e.h, e.i));
            } else {
                float f4 = e.d;
                o7h.p = f4;
                pair = new Pair(Float.valueOf(f4), new Size(e.e, e.f));
            }
            arrayList2.add(Float.valueOf(((Number) pair.component1()).floatValue()));
            arrayList3.add((Size) pair.component2());
        }
        String[] strArr = ewi.f3872a;
        Intrinsics.checkNotNullParameter(arrayList2, "list");
        Float f5 = CollectionsKt___CollectionsKt.m539minOrNull((Iterable<Float>) arrayList2);
        if (f5 != null) {
            f = RangesKt.coerceAtLeast(f5.floatValue(), 30.0f);
        } else {
            f = 30.0f;
        }
        Intrinsics.checkNotNullParameter(arrayList3, "list");
        if (arrayList3.isEmpty()) {
            size = new Size(VideoUtils.VIDEO_RESOLUTION_1920, VideoUtils.VIDEO_RESOLUTION_1080);
        } else {
            Size size4 = (Size) CollectionsKt.firstOrNull((List<? extends Object>) arrayList3);
            if (size4 != null) {
                f2 = Float.valueOf(atk.a(size4));
            } else {
                f2 = null;
            }
            if (Intrinsics.areEqual(f2, 0.0f) || f2 == null) {
                StringBuilder sb = new StringBuilder("calcTimelineInitResolution list.firstOrNull width: ");
                if (size4 != null) {
                    num = Integer.valueOf(size4.getWidth());
                } else {
                    num = null;
                }
                sb.append(num);
                sb.append(", height: ");
                if (size4 != null) {
                    num2 = Integer.valueOf(size4.getHeight());
                } else {
                    num2 = null;
                }
                sb.append(num2);
                kg8.l("ResolutionUtil", 3, sb.toString(), null);
                size = null;
            } else if (arrayList3.size() == 1) {
                size = (Size) CollectionsKt.first((List<? extends Object>) arrayList3);
            } else {
                Size size5 = atk.f2078a;
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    Size size6 = (Size) it2.next();
                    size5 = new Size(Math.max(size5.getWidth(), size6.getWidth()), Math.max(size5.getHeight(), size6.getHeight()));
                }
                if (f2.floatValue() >= atk.a(size5)) {
                    size2 = new Size(tgc.x(f2.floatValue() * ((float) size5.getHeight())), size5.getHeight());
                } else {
                    size2 = new Size(size5.getWidth(), tgc.x(((float) size5.getWidth()) / f2.floatValue()));
                }
                size = atk.b(size2);
            }
        }
        kg8.b("PickerHelper", 3, "getVideoResolution minFps: " + f + ", minResolution: " + size);
        if (size == null) {
            return null;
        }
        fin h = ewi.h();
        if (h == null) {
            h = new fin(VideoUtils.VIDEO_RESOLUTION_1920, VideoUtils.VIDEO_RESOLUTION_1080, 30.0f, null);
        }
        Size a4 = ewi.a(size, new Size(h.f4158a, h.b));
        return fin.a(fin, a4.getWidth(), a4.getHeight(), RangesKt.coerceAtMost(f, h.c), 8);
    }
}
