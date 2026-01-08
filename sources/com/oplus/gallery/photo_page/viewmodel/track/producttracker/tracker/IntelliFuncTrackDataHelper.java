package com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker;

import com.oplus.aiunit.vision.t5b;
import com.oplus.aiunit.vision.ydb;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.c;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntelliFuncProductTracker.kt */
@SourceDebugExtension({"SMAP\nIntelliFuncProductTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntelliFuncProductTracker.kt\ncom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/IntelliFuncTrackDataHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,367:1\n1855#2,2:368\n*S KotlinDebug\n*F\n+ 1 IntelliFuncProductTracker.kt\ncom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/IntelliFuncTrackDataHelper\n*L\n201#1:368,2\n*E\n"})
/* loaded from: classes8.dex */
public final class IntelliFuncTrackDataHelper {

    /* renamed from: a  reason: collision with root package name */
    public static t5b f14649a = new t5b(0);
    public static t5b b;

    /* compiled from: IntelliFuncProductTracker.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/IntelliFuncTrackDataHelper$RecommendType;", "", "(Ljava/lang/String;I)V", "TEXT_OCR", "DE_BLUR", "DE_REFLECTION", "PASSERBY", "IMAGE_QUALITY_ENHANCE", "AI_LIGHTING", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class RecommendType extends Enum<RecommendType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RecommendType[] $VALUES;
        public static final RecommendType TEXT_OCR = new RecommendType("TEXT_OCR", 0);
        public static final RecommendType DE_BLUR = new RecommendType("DE_BLUR", 1);
        public static final RecommendType DE_REFLECTION = new RecommendType("DE_REFLECTION", 2);
        public static final RecommendType PASSERBY = new RecommendType("PASSERBY", 3);
        public static final RecommendType IMAGE_QUALITY_ENHANCE = new RecommendType("IMAGE_QUALITY_ENHANCE", 4);
        public static final RecommendType AI_LIGHTING = new RecommendType("AI_LIGHTING", 5);

        private static final /* synthetic */ RecommendType[] $values() {
            return new RecommendType[]{TEXT_OCR, DE_BLUR, DE_REFLECTION, PASSERBY, IMAGE_QUALITY_ENHANCE, AI_LIGHTING};
        }

        static {
            RecommendType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private RecommendType(String str, int i) {
        }

        public static EnumEntries<RecommendType> getEntries() {
            return $ENTRIES;
        }

        public static RecommendType valueOf(String str) {
            return (RecommendType) Enum.valueOf(RecommendType.class, str);
        }

        public static RecommendType[] values() {
            return (RecommendType[]) $VALUES.clone();
        }
    }

    /* compiled from: IntelliFuncProductTracker.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/IntelliFuncTrackDataHelper$ScanType;", "", "(Ljava/lang/String;I)V", "TEXT_OCR", "FLAW", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ScanType extends Enum<ScanType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ScanType[] $VALUES;
        public static final ScanType TEXT_OCR = new ScanType("TEXT_OCR", 0);
        public static final ScanType FLAW = new ScanType("FLAW", 1);

        private static final /* synthetic */ ScanType[] $values() {
            return new ScanType[]{TEXT_OCR, FLAW};
        }

        static {
            ScanType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ScanType(String str, int i) {
        }

        public static EnumEntries<ScanType> getEntries() {
            return $ENTRIES;
        }

        public static ScanType valueOf(String str) {
            return (ScanType) Enum.valueOf(ScanType.class, str);
        }

        public static ScanType[] values() {
            return (ScanType[]) $VALUES.clone();
        }
    }

    /* compiled from: IntelliFuncProductTracker.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14650a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[RecommendType.values().length];
            try {
                iArr[RecommendType.TEXT_OCR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommendType.DE_BLUR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommendType.DE_REFLECTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommendType.PASSERBY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RecommendType.IMAGE_QUALITY_ENHANCE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RecommendType.AI_LIGHTING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f14650a = iArr;
            int[] iArr2 = new int[ScanType.values().length];
            try {
                iArr2[ScanType.TEXT_OCR.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ScanType.FLAW.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    public static String a(t5b t5b, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(t5b, "trackData");
        Pair[] pairArr = new Pair[6];
        if (z) {
            i = t5b.o();
        } else {
            i = t5b.m();
        }
        pairArr[0] = TuplesKt.to("text", Integer.valueOf(i));
        if (z) {
            i2 = t5b.d();
        } else {
            i2 = t5b.c();
        }
        pairArr[1] = TuplesKt.to("blur", Integer.valueOf(i2));
        if (z) {
            i3 = t5b.f();
        } else {
            i3 = t5b.e();
        }
        pairArr[2] = TuplesKt.to("ref", Integer.valueOf(i3));
        if (z) {
            i4 = t5b.l();
        } else {
            i4 = t5b.k();
        }
        pairArr[3] = TuplesKt.to("elim", Integer.valueOf(i4));
        if (z) {
            i5 = t5b.j();
        } else {
            i5 = t5b.i();
        }
        pairArr[4] = TuplesKt.to("enh", Integer.valueOf(i5));
        if (z) {
            i6 = t5b.b();
        } else {
            i6 = t5b.a();
        }
        pairArr[5] = TuplesKt.to("lighting", Integer.valueOf(i6));
        String h = ydb.h(MapsKt.mapOf(pairArr));
        Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
        return h;
    }

    public static void b(RecommendType recommendType) {
        Intrinsics.checkNotNullParameter(recommendType, "type");
        switch (a.f14650a[recommendType.ordinal()]) {
            case 1:
                t5b t5b = f14649a;
                t5b.D(t5b.m() + 1);
                return;
            case 2:
                t5b t5b2 = f14649a;
                t5b2.t(t5b2.c() + 1);
                return;
            case 3:
                t5b t5b3 = f14649a;
                t5b3.v(t5b3.e() + 1);
                return;
            case 4:
                t5b t5b4 = f14649a;
                t5b4.B(t5b4.k() + 1);
                return;
            case 5:
                t5b t5b5 = f14649a;
                t5b5.z(t5b5.i() + 1);
                return;
            case 6:
                t5b t5b6 = f14649a;
                t5b6.r(t5b6.a() + 1);
                return;
            default:
                return;
        }
    }

    public static void c(ScanType scanType) {
        Intrinsics.checkNotNullParameter(scanType, "type");
        int i = a.b[scanType.ordinal()];
        if (i == 1) {
            t5b t5b = f14649a;
            t5b.E(t5b.n() + 1);
        } else if (i == 2) {
            t5b t5b2 = f14649a;
            t5b2.x(t5b2.g() + 1);
        }
    }

    public static void d(ScanType scanType, long j) {
        Intrinsics.checkNotNullParameter(scanType, "type");
        int i = a.b[scanType.ordinal()];
        if (i == 1) {
            t5b t5b = f14649a;
            t5b.G(t5b.p() + j);
        } else if (i == 2) {
            t5b t5b2 = f14649a;
            t5b2.y(t5b2.h() + j);
        }
    }

    public static void e(List list) {
        Intrinsics.checkNotNullParameter(list, "funcList");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar instanceof c.k) {
                t5b t5b = f14649a;
                t5b.F(t5b.o() + 1);
            } else if (cVar instanceof c.C0843c) {
                t5b t5b2 = f14649a;
                t5b2.u(t5b2.d() + 1);
            } else if (cVar instanceof c.d) {
                t5b t5b3 = f14649a;
                t5b3.w(t5b3.f() + 1);
            } else if (cVar instanceof c.i) {
                t5b t5b4 = f14649a;
                t5b4.C(t5b4.l() + 1);
            } else if (cVar instanceof c.g) {
                t5b t5b5 = f14649a;
                t5b5.A(t5b5.j() + 1);
            } else if (cVar instanceof c.a) {
                t5b t5b6 = f14649a;
                t5b6.s(t5b6.b() + 1);
            }
        }
    }
}
