package com.oplus.gallery.business_lib.model.data.base.timeline;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.vision.a5h;
import com.oplus.aiunit.vision.bt1;
import com.oplus.aiunit.vision.cg2;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.j6h;
import com.oplus.aiunit.vision.k4h;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l4h;
import com.oplus.aiunit.vision.l73;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.nt7;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.t4h;
import com.oplus.aiunit.vision.u5h;
import com.oplus.aiunit.vision.uyj;
import com.oplus.aiunit.vision.vxb;
import com.oplus.aiunit.vision.w4h;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.y4h;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.seniorpicked.PageState;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PickedDayAlbum.kt */
@SourceDebugExtension({"SMAP\nPickedDayAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedDayAlbum.kt\ncom/oplus/gallery/business_lib/model/data/base/timeline/PickedDayAlbum\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1098:1\n1#2:1099\n1855#3,2:1100\n766#3:1102\n857#3,2:1103\n1864#3,3:1105\n1855#3,2:1108\n*S KotlinDebug\n*F\n+ 1 PickedDayAlbum.kt\ncom/oplus/gallery/business_lib/model/data/base/timeline/PickedDayAlbum\n*L\n191#1:1100,2\n270#1:1102\n270#1:1103,2\n276#1:1105,3\n713#1:1108,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PickedDayAlbum extends bt1 {
    public static final /* synthetic */ int Y = 0;
    public String S;
    public int T;
    public int U;
    public int R = -1;
    public final ReentrantReadWriteLock V = new ReentrantReadWriteLock();
    public final int W = ((Number) j6h.n.getValue()).intValue();
    public final Bundle X = new Bundle();

    /* compiled from: PickedDayAlbum.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/business_lib/model/data/base/timeline/PickedDayAlbum$Count;", "", "key", "", "value", "", "mediaTypeIndex", "countType", "(Ljava/lang/String;ILjava/lang/String;III)V", "getCountType", "()I", "getKey", "()Ljava/lang/String;", "getMediaTypeIndex", "getValue", "SENIOR_IMAGE", "SENIOR_VIDEO", "IMAGE_NOT_SCANNED", "VIDEO_NOT_SCANNED", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class Count extends Enum<Count> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Count[] $VALUES;
        private final int countType;
        private final String key;
        private final int mediaTypeIndex;
        private final int value;
        public static final Count SENIOR_IMAGE = new Count("SENIOR_IMAGE", 0, "key_senior_image_count", 1, 0, 0);
        public static final Count SENIOR_VIDEO = new Count("SENIOR_VIDEO", 1, "key_senior_video_count", 2, 1, 0);
        public static final Count IMAGE_NOT_SCANNED = new Count("IMAGE_NOT_SCANNED", 2, "key_image_not_scanned_count", 4, 0, 1);
        public static final Count VIDEO_NOT_SCANNED = new Count("VIDEO_NOT_SCANNED", 3, "key_video_not_scanned_count", 8, 1, 1);

        private static final /* synthetic */ Count[] $values() {
            return new Count[]{SENIOR_IMAGE, SENIOR_VIDEO, IMAGE_NOT_SCANNED, VIDEO_NOT_SCANNED};
        }

        static {
            Count[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Count(String str, int i, String str2, int i2, int i3, int i4) {
            this.key = str2;
            this.value = i2;
            this.mediaTypeIndex = i3;
            this.countType = i4;
        }

        public static EnumEntries<Count> getEntries() {
            return $ENTRIES;
        }

        public static Count valueOf(String str) {
            return (Count) Enum.valueOf(Count.class, str);
        }

        public static Count[] values() {
            return (Count[]) $VALUES.clone();
        }

        public final int getCountType() {
            return this.countType;
        }

        public final String getKey() {
            return this.key;
        }

        public final int getMediaTypeIndex() {
            return this.mediaTypeIndex;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* compiled from: PickedDayAlbum.kt */
    @SourceDebugExtension({"SMAP\nPickedDayAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedDayAlbum.kt\ncom/oplus/gallery/business_lib/model/data/base/timeline/PickedDayAlbum$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1098:1\n1864#2,3:1099\n*S KotlinDebug\n*F\n+ 1 PickedDayAlbum.kt\ncom/oplus/gallery/business_lib/model/data/base/timeline/PickedDayAlbum$Companion\n*L\n1082#1:1099,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
        public static final String a(List list) {
            int i = PickedDayAlbum.Y;
            String str = "";
            if (list.isEmpty()) {
                return str;
            }
            StringBuilder sb = new StringBuilder("{");
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                gam gam = (gam) obj;
                String substring = gam.f4497a.substring(0, 4);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                if (!Intrinsics.areEqual(substring, str)) {
                    sb.append(" [" + substring + "]:");
                    str = substring;
                }
                sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + gam.j);
                gam gam2 = (gam) CollectionsKt.getOrNull(list, i3);
                if (gam2 != null) {
                    int i4 = PickedDayAlbum.Y;
                    String substring2 = gam2.f4497a.substring(0, 6);
                    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                    String substring3 = gam.f4497a.substring(0, 6);
                    Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
                    if (!Intrinsics.areEqual(substring2, substring3)) {
                        sb.append(",");
                    }
                }
                i2 = i3;
            }
            return uyj.a(sb, "}", "toString(...)");
        }
    }

    /* compiled from: PickedDayAlbum.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13573a;

        static {
            int[] iArr = new int[PageState.values().length];
            try {
                iArr[PageState.STATE_ALL_MEDIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PageState.STATE_PICKED_MEDIA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13573a = iArr;
        }
    }

    /* compiled from: PickedDayAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getMediaItemInDateRange.";
        }
    }

    /* compiled from: PickedDayAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $endTime;
        final /* synthetic */ Ref.ObjectRef<List<qlc>> $limitMediaItemList;
        final /* synthetic */ List<qlc> $mediaItemList;
        final /* synthetic */ long $startTime;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, long j2, List<qlc> list, Ref.ObjectRef<List<qlc>> objectRef, long j3) {
            super(0);
            this.$startTime = j;
            this.$endTime = j2;
            this.$mediaItemList = list;
            this.$limitMediaItemList = objectRef;
            this.$time = j3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getMediaItemInDateRange. timeRange=");
            sb.append(new LongRange(this.$startTime, this.$endTime));
            sb.append(", itemSize=");
            nd5.a(this.$mediaItemList, sb, ", limitItemSize=");
            nd5.a(this.$limitMediaItemList.element, sb, ", consume=");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: PickedDayAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<qlc, Comparable<?>> {
        public static final e INSTANCE = new e();

        public e() {
            super(1);
        }

        public final Comparable<?> invoke(qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, "it");
            return Long.valueOf(qlc.q());
        }
    }

    /* compiled from: PickedDayAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<qlc, Comparable<?>> {
        public static final f INSTANCE = new f();

        public f() {
            super(1);
        }

        public final Comparable<?> invoke(qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, "it");
            return Integer.valueOf(qlc.F());
        }
    }

    /* compiled from: PickedDayAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<qlc, Comparable<?>> {
        public static final g INSTANCE = new g();

        public g() {
            super(1);
        }

        public final Comparable<?> invoke(qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, "it");
            return Long.valueOf(qlc.l);
        }
    }

    /* compiled from: PickedDayAlbum.kt */
    @SourceDebugExtension({"SMAP\nPickedDayAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedDayAlbum.kt\ncom/oplus/gallery/business_lib/model/data/base/timeline/PickedDayAlbum$getMediaItemInTimeRange$stringBuilder$1$2\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1098:1\n37#2,2:1099\n*S KotlinDebug\n*F\n+ 1 PickedDayAlbum.kt\ncom/oplus/gallery/business_lib/model/data/base/timeline/PickedDayAlbum$getMediaItemInTimeRange$stringBuilder$1$2\n*L\n214#1:1099,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ long $endTime;
        final /* synthetic */ long $startTime;
        final /* synthetic */ List<Pair<LongRange, Boolean>> $subTimeRangeList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j, long j2, List<Pair<LongRange, Boolean>> list) {
            super(0);
            this.$startTime = j;
            this.$endTime = j2;
            this.$subTimeRangeList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getMediaItemInDateRange. timeRange=");
            sb.append(new LongRange(this.$startTime, this.$endTime));
            sb.append(", subTimeRanges=");
            String arrays = Arrays.toString(this.$subTimeRangeList.toArray(new Pair[0]));
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            return sb.toString();
        }
    }

    /* compiled from: PickedDayAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ List<fue> $pathList;
        final /* synthetic */ int $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i, int i2, List<fue> list) {
            super(0);
            this.$start = i;
            this.$count = i2;
            this.$pathList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getPaths. start=");
            sb.append(this.$start);
            sb.append(", count=");
            sb.append(this.$count);
            sb.append("), resultCount=");
            return dic.a(this.$pathList, sb);
        }
    }

    static {
        new a();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PickedDayAlbum(Context context, fue fue) {
        super(context, fue);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(context, "application");
        String[] strArr = j6h.f5778a;
        Intrinsics.checkNotNullParameter("day ASC, senior_score DESC, datetaken DESC, media_id DESC", "<set-?>");
        this.O = "day ASC, senior_score DESC, datetaken DESC, media_id DESC";
        Intrinsics.checkNotNullParameter("day DESC, senior_score DESC, datetaken DESC, media_id DESC", "<set-?>");
        this.P = "day DESC, senior_score DESC, datetaken DESC, media_id DESC";
    }

    public static int Q0(ArrayList arrayList) {
        float f2;
        Iterator it = arrayList.iterator();
        int i2 = -1;
        float f3 = 0.0f;
        int i3 = 0;
        while (it.hasNext()) {
            int i4 = i3 + 1;
            qlc qlc = (qlc) it.next();
            if (qlc instanceof a5h) {
                f2 = ((a5h) qlc).r0;
                if (f2 <= f3) {
                    i3 = i4;
                }
                f3 = f2;
                i2 = i3;
                i3 = i4;
            } else {
                if (qlc instanceof u5h) {
                    f2 = ((u5h) qlc).o0;
                    if (f2 <= f3) {
                    }
                    f3 = f2;
                    i2 = i3;
                }
                i3 = i4;
            }
        }
        return i2;
    }

    public static gam V0(int i2, List list) {
        gam gam = (gam) CollectionsKt.first((List<? extends Object>) list);
        gam gam2 = (gam) CollectionsKt.last((List<? extends Object>) list);
        LongRange longRange = new LongRange(Math.min(gam.d.getFirst(), gam2.d.getFirst()), Math.max(gam.d.getLast(), gam2.d.getLast()));
        IntRange intRange = gam.e;
        int first = intRange.getFirst();
        IntRange intRange2 = gam2.e;
        gam gam3 = new gam(gam.f4497a, i2, gam.c, longRange, new IntRange(Math.min(first, intRange2.getFirst()), Math.max(intRange.getLast(), intRange2.getLast())), IntRange.Companion.getEMPTY(), gam.g, gam.h, gam.i);
        List<gam> list2 = list;
        int i3 = 0;
        int i4 = 0;
        for (gam gam4 : list2) {
            i4 += gam4.j;
        }
        gam3.j = i4;
        for (gam gam5 : list2) {
            i3 += gam5.k;
        }
        gam3.k = i3;
        return gam3;
    }

    public static void W0(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            gam gam = (gam) it.next();
            int i2 = 0;
            String substring = gam.f4497a.substring(0, 6);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            Integer num = (Integer) linkedHashMap.get(substring);
            if (num != null) {
                i2 = num.intValue();
            }
            linkedHashMap.put(substring, Integer.valueOf(i2 + gam.j));
        }
        ArrayList X0 = X0(arrayList, new e(linkedHashMap));
        kg8.i("PickedDayAlbum", new t4h(arrayList, X0), 2);
        arrayList.clear();
        arrayList.addAll(X0);
    }

    public static ArrayList X0(ArrayList arrayList, Function2 function2) {
        int i2;
        boolean z;
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (i3 < arrayList.size()) {
            ArrayList arrayList3 = new ArrayList();
            while (true) {
                i2 = i3 + 1;
                arrayList3.add(arrayList.get(i3));
                if (i2 >= arrayList.size() || !((Boolean) function2.invoke(arrayList3, arrayList.get(i2))).booleanValue()) {
                    break;
                }
                i3 = i2;
            }
            Iterator it = arrayList3.iterator();
            int i5 = 0;
            while (it.hasNext()) {
                i5 += ((gam) it.next()).j;
            }
            if (i5 > 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList2.add(V0(i4, arrayList3));
                i4++;
            } else {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(V0(i4, CollectionsKt.listOf((gam) it2.next())));
                    i4++;
                }
            }
            i3 = i2;
        }
        return arrayList2;
    }

    public static Pair Y0(gam gam, gam gam2) {
        if (Intrinsics.areEqual(gam, gam2)) {
            return new Pair(gam.d, Boolean.TRUE);
        }
        return new Pair(new LongRange(Math.min(gam.d.getFirst(), gam2.d.getFirst()), Math.max(gam.d.getLast(), gam2.d.getLast())), Boolean.FALSE);
    }

    @Override // com.oplus.aiunit.vision.shc
    public final Cursor A0(TimeNodeType timeNodeType) {
        String str;
        Intrinsics.checkNotNullParameter(timeNodeType, "type");
        TimeNodeType.Companion.getClass();
        String a2 = TimeNodeType.a.a(timeNodeType);
        StringBuilder sb = new StringBuilder(" SELECT tempTable. * ,festival_name FROM ( SELECT ");
        sb.append(a2.concat(","));
        sb.append("count(DISTINCT similar_group_id),count(similar_group_id),count(*), MIN (datetaken), MAX (datetaken)");
        sb.append((CharSequence) getClass());
        sb.append(" GROUP BY ".concat(a2));
        if (r0()) {
            str = "day ASC";
        } else {
            str = "day DESC";
        }
        sb.append(" ORDER BY ".concat(str));
        sb.append(") AS tempTable");
        StringBuilder sb2 = new StringBuilder(" LEFT JOIN ( SELECT date,festival_name FROM festival WHERE region IN ('cn,oc') AND filterType & ");
        sb2.append(nt7.b.f("pickedDay"));
        sb2.append(" = ");
        sb2.append(nt7.b.f("pickedDay"));
        sb2.append(" GROUP BY date) ON date = day");
        sb.append((CharSequence) sb2);
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = sb.toString();
        aVar.g = null;
        return (Cursor) cg2.a(aVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x012b, code lost:
        if (r15 > 0) goto L_0x012e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x012e, code lost:
        r27 = r7;
        r7 = r3.getLong(4);
        r29 = r13;
        r13 = r3.getLong(5);
        r25 = r3.getString(6);
        r31 = r3;
        r11 = kotlin.ranges.RangesKt.coerceAtMost(r15, r0.W) + r4;
        r3 = new com.oplus.aiunit.vision.gam(r5, r9.size(), com.oplus.aiunit.vision.uam.g(r7), new kotlin.ranges.LongRange(r7, r13), new kotlin.ranges.IntRange(r4, r11 - 1), kotlin.ranges.IntRange.Companion.getEMPTY(), null, null, r25);
        r3.j = r15;
        r0 = (java.lang.Integer) r1.get(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x017d, code lost:
        if (r0 == null) goto L_0x0185;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x017f, code lost:
        r3.k = r0.intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0185, code lost:
        r9.add(r3);
        r4 = r11;
     */
    @Override // com.oplus.aiunit.vision.shc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void F0() {
        /*
        // Method dump skipped, instructions count: 607
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.model.data.base.timeline.PickedDayAlbum.F0():void");
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        for (qlc qlc : M(i2, i3)) {
            fue fue = qlc.b;
            Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
            arrayList.add(fue);
        }
        kg8.i("PickedDayAlbum", new i(i2, i3, arrayList), 2);
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.abm, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final Bundle L(Bundle bundle) {
        int i2 = bundle.getInt("key_require_picked_day_count", 0);
        if (i2 != 0) {
            return U0(i2, bt1.M0());
        }
        Bundle L = super.L(bundle);
        Intrinsics.checkNotNullExpressionValue(L, "getSpecifiedCount(...)");
        return L;
    }

    @Override // com.oplus.aiunit.vision.abm, com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i2, int i3) {
        kg8.e("PickedDayAlbum", "getSubMediaItem. start=" + i2 + ", count=" + i3 + FilenameUtils.EXTENSION_SEPARATOR, null);
        j jVar = new Function2<Long, Long, List<qlc>>(this) { // from class: com.oplus.gallery.business_lib.model.data.base.timeline.PickedDayAlbum.j
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<qlc> invoke(Long l, Long l2) {
                return invoke(l.longValue(), l2.longValue());
            }

            public final List<qlc> invoke(long j2, long j3) {
                return ((PickedDayAlbum) this.receiver).R0(j2, j3);
            }
        };
        int i4 = i2 + i3 + -1;
        TimeNodeType timeNodeType = TimeNodeType.PICKED_DAY;
        gam o0 = o0(timeNodeType, i2);
        gam o02 = o0(timeNodeType, i4);
        if (o0 == null || o02 == null) {
            kg8.u("PickedDayAlbum", null, new k4h(i2, i4), 2);
            return new ArrayList();
        }
        int first = i2 - o0.e.getFirst();
        LongRange longRange = o0.d;
        long first2 = longRange.getFirst();
        LongRange longRange2 = o02.d;
        List<qlc> invoke = jVar.invoke((j) Long.valueOf(Math.min(first2, longRange2.getFirst())), Long.valueOf(Math.max(longRange.getLast(), longRange2.getLast())));
        if (invoke.size() > first) {
            return invoke.subList(first, Math.min(i3 + first, invoke.size()));
        }
        kg8.i("PickedDayAlbum", new l4h(invoke, first, i3), 2);
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.bt1
    public final Uri[] N0() {
        Uri parse = Uri.parse("content://com.oplus.gallery.database.provider.gallery/festival");
        Intrinsics.checkNotNullExpressionValue(parse, "getContentUri(...)");
        return (Uri[]) ArraysKt___ArraysJvmKt.plus((Uri[]) ((Comparable[]) ArraysKt___ArraysJvmKt.plus((Uri[]) ((Comparable[]) bt1.Q), parse)), S0());
    }

    @Override // com.oplus.aiunit.vision.abm, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "PickedDayAlbum";
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:214:0x035d */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v17, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v19, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v47, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v48, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.util.ArrayList] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0393  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x03ac  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x03b5  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x0422  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x042b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.qlc> R0(long r20, long r22) {
        /*
        // Method dump skipped, instructions count: 1567
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.model.data.base.timeline.PickedDayAlbum.R0(long, long):java.util.List");
    }

    public final Uri S0() {
        StringBuilder sb = new StringBuilder("content://com.oplus.gallery.database.provider.gallery/");
        String lowerCase = "PickedDayAlbum".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        sb.append(lowerCase);
        Uri parse = Uri.parse(sb.toString());
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        return parse;
    }

    public final String T0() {
        if (this.S == null) {
            this.S = " SELECT count(*)" + ((CharSequence) vxb.j()) + " WHERE (" + ((CharSequence) y4h.a(false, null, this.z, 3)) + " AND " + ((CharSequence) vxb.a()) + " AND (similar_group_id > -1 OR similar_group_id IS NULL))";
            Unit unit = Unit.INSTANCE;
        }
        return this.S;
    }

    public final Bundle U0(int i2, PageState pageState) {
        Bundle bundle;
        boolean z;
        synchronized (this.X) {
            if (this.X.isEmpty()) {
                List O0 = bt1.O0(J0(pageState), pageState);
                Count[] values = Count.values();
                for (Count count : values) {
                    if (count.getMediaTypeIndex() < 0 || O0.size() <= count.getMediaTypeIndex()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && count.getCountType() >= 0 && ((List) O0.get(count.getMediaTypeIndex())).size() > count.getCountType() && (count.getValue() & i2) != 0) {
                        this.X.putInt(count.getKey(), ((Number) ((List) O0.get(count.getMediaTypeIndex())).get(count.getCountType())).intValue());
                    }
                }
            }
            bundle = new Bundle(this.X);
        }
        return bundle;
    }

    @Override // com.oplus.aiunit.vision.abm, com.oplus.aiunit.vision.shc
    public final void w0() {
        super.w0();
        this.R = -1;
    }

    @Override // com.oplus.aiunit.vision.bt1, com.oplus.aiunit.vision.abm, com.oplus.aiunit.vision.shc
    public final void x0() {
        kg8.e("PickedDayAlbum", "onReload", null);
        super.x0();
        this.S = null;
        synchronized (this.X) {
            this.X.clear();
            Unit unit = Unit.INSTANCE;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Bundle U0 = U0(15, PageState.STATE_PICKED_MEDIA);
        int i2 = U0.getInt("key_image_not_scanned_count") + U0.getInt("key_senior_image_count");
        int i3 = U0.getInt("key_video_not_scanned_count") + U0.getInt("key_senior_video_count");
        int i4 = i2 + i3;
        if (bt1.P0(i4, i2)) {
            synchronized (this.X) {
                this.X.clear();
            }
        }
        kg8.i("PickedDayAlbum", new w4h(i4, i2, i3, U0, currentTimeMillis), 2);
    }

    @Override // com.oplus.aiunit.vision.shc
    public final Integer y0() {
        int i2;
        List<gam> q0 = q0(TimeNodeType.PICKED_DAY);
        if (q0 != null) {
            if (!(!q0.isEmpty())) {
                q0 = null;
            }
            if (q0 != null) {
                i2 = ((gam) l73.a(q0, -1)).e.getLast() + 1;
                return Integer.valueOf(i2);
            }
        }
        i2 = 0;
        return Integer.valueOf(i2);
    }

    @Override // com.oplus.aiunit.vision.abm, com.oplus.aiunit.vision.shc
    public final int[] z0() {
        Bundle U0 = U0(15, bt1.M0());
        int i2 = U0.getInt("key_image_not_scanned_count") + U0.getInt("key_senior_image_count");
        int i3 = U0.getInt("key_video_not_scanned_count") + U0.getInt("key_senior_video_count");
        return new int[]{i2 + i3, i2, i3};
    }
}
