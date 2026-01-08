package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.os.IBinder;
import androidx.annotation.RequiresApi;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.codec.language.Soundex;

/* compiled from: TravelScanner.kt */
@SourceDebugExtension({"SMAP\nTravelScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelScanner.kt\ncom/oplus/gallery/framework/abilities/scan/travel/TravelScanner\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,731:1\n76#2:732\n96#2,2:733\n98#2,3:739\n1549#3:735\n1620#3,3:736\n1045#3:742\n1855#3:743\n1549#3:744\n1620#3,3:745\n1856#3:748\n766#3:750\n857#3,2:751\n1855#3:753\n766#3:754\n857#3,2:755\n1856#3:757\n1855#3,2:758\n766#3:760\n857#3,2:761\n1855#3,2:763\n81#4:749\n81#4:765\n81#4:766\n*S KotlinDebug\n*F\n+ 1 TravelScanner.kt\ncom/oplus/gallery/framework/abilities/scan/travel/TravelScanner\n*L\n162#1:732\n162#1:733,2\n162#1:739,3\n163#1:735\n163#1:736,3\n164#1:742\n259#1:743\n275#1:744\n275#1:745,3\n259#1:748\n351#1:750\n351#1:751,2\n382#1:753\n395#1:754\n395#1:755,2\n382#1:757\n423#1:758,2\n474#1:760\n474#1:761,2\n544#1:763,2\n315#1:749\n621#1:765\n635#1:766\n*E\n"})
/* loaded from: classes9.dex */
public final class p0n extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8303a;
    public int b;
    public int c;
    public final ArrayList d = new ArrayList();

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Map<String, Pair<String, List<String>>> f8304a;

        public a(LinkedHashMap linkedHashMap) {
            Intrinsics.checkNotNullParameter(linkedHashMap, "residenceMap");
            this.f8304a = linkedHashMap;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f8304a, ((a) obj).f8304a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f8304a.hashCode();
        }

        public final String toString() {
            return q15.b(new StringBuilder("DTResidence(residenceMap="), this.f8304a, ')');
        }
    }

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final List<Pair<String, Pair<Long, Long>>> f8305a;
        public long b;
        public long c;

        public b() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f8305a, bVar.f8305a) && this.b == bVar.b && this.c == bVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.c) + u8b.a(this.b, this.f8305a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OriginalTravelData(locationAndTimeList=");
            sb.append(this.f8305a);
            sb.append(", travelStartTime=");
            sb.append(this.b);
            sb.append(", travelEndTime=");
            return mu7.a(sb, this.c, ')');
        }

        public b(List<Pair<String, Pair<Long, Long>>> list, long j, long j2) {
            Intrinsics.checkNotNullParameter(list, "locationAndTimeList");
            this.f8305a = list;
            this.b = j;
            this.c = j2;
        }

        public /* synthetic */ b(int i) {
            this(new ArrayList(), 0, 0);
        }
    }

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ List<zzm> $data;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<zzm> list) {
            super(0);
            this.$data = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$data, new StringBuilder("compareOldTravelData, first generate travel album, size:"));
        }
    }

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ List<zzm> $data;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<zzm> list) {
            super(0);
            this.$data = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "compareOldTravelData, first generate travel album fail, size:" + this.$data.size() + " < 20";
        }
    }

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Set<zzm> $delData;
        final /* synthetic */ Set<zzm> $insData;
        final /* synthetic */ Set<zzm> $newData;
        final /* synthetic */ Set<zzm> $oldData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Set<zzm> set, Set<zzm> set2, Set<zzm> set3, Set<zzm> set4) {
            super(0);
            this.$oldData = set;
            this.$newData = set2;
            this.$delData = set3;
            this.$insData = set4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "compareOldTravelData, repeat generate travel album, oldData:" + this.$oldData.size() + ", newData:" + this.$newData.size() + ", delData:" + this.$delData.size() + ", insData:" + this.$insData.size();
        }
    }

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $insertExistTravelData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i) {
            super(0);
            this.$insertExistTravelData = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dealExistTravelInfoNotInTravelTable, insertExistTravelData size:" + this.$insertExistTravelData;
        }
    }

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Map<String, String> $filePathMap;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Map<String, String> map, long j) {
            super(0);
            this.$filePathMap = map;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("doCoverBackgroundBlurred, album size:");
            q62.b(this.$filePathMap, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "doScan, not allow travel scan";
        }
    }

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Map<String, List<Pair<Long, Long>>> $dtLocationAndTimeMap;
        final /* synthetic */ Set<String> $dtResidenceSet;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Map<String, List<Pair<Long, Long>>> map, Set<String> set) {
            super(0);
            this.$dtLocationAndTimeMap = map;
            this.$dtResidenceSet = set;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("isNeedScan, LocationAndTimeMap:");
            q62.b(this.$dtLocationAndTimeMap, sb, ", residence:");
            sb.append(this.$dtResidenceSet.size());
            sb.append(", return");
            return sb.toString();
        }
    }

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ Map<String, List<Pair<Long, Long>>> $dtLocationAndTimeMap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Map<String, List<Pair<Long, Long>>> map) {
            super(0);
            this.$dtLocationAndTimeMap = map;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isNeedScan, LocationAndTimeList:" + this.$dtLocationAndTimeMap.size() + ", return";
        }
    }

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z) {
            super(0);
            this.$result = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isNeedScan, result:" + this.$result;
        }
    }

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ int $triggerType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i) {
            super(0);
            this.$triggerType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, start scan travel triggerType:" + this.$triggerType;
        }
    }

    /* compiled from: TravelScanner.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, travel scan end";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p0n(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8303a = context;
    }

    public static ArrayList a(String str, long j2, long j3, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        String str2 = str + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + j2 + Soundex.SILENT_MARKER + j3;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zzm zzm = (zzm) it.next();
            zzm zzm2 = new zzm();
            zzm2.f = zzm.f;
            zzm2.c = zzm.c;
            zzm2.g = zzm.g;
            zzm2.h = zzm.h;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            zzm2.o = str;
            zzm2.p = j2;
            zzm2.q = j3;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            zzm2.r = str2;
            arrayList2.add(zzm2);
        }
        return arrayList2;
    }

    public static void k(String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        boolean z;
        boolean z2;
        List list = StringsKt__StringsKt.split$default(str, new String[]{"/"}, false, 0, 6, (Object) null);
        boolean z3 = true;
        if (arrayList == null || arrayList.contains(list.get(0))) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            arrayList.add(list.get(0));
        }
        if (arrayList2 == null || arrayList2.contains(list.get(1))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            arrayList2.add(list.get(1));
        }
        if (arrayList3 == null || arrayList3.contains(list.get(2))) {
            z3 = false;
        }
        if (z3) {
            arrayList3.add(list.get(2));
        }
    }

    public final void b(String str, List<zzm> list) {
        Object obj;
        Unit unit;
        mxm.f7372a.getClass();
        Set set = CollectionsKt.toSet(mxm.d(str));
        Set set2 = CollectionsKt.toSet(list);
        boolean isEmpty = set.isEmpty();
        Context context = this.f8303a;
        if (!isEmpty) {
            Set mutableSet = CollectionsKt.toMutableSet(SetsKt.minus(set, (Iterable) set2));
            Set mutableSet2 = CollectionsKt.toMutableSet(SetsKt.minus(set2, (Iterable) set));
            uzm.a(context, ((zzm) CollectionsKt.first(set)).o, CollectionsKt.toList(mutableSet2));
            mxm.f(CollectionsKt.toList(mutableSet2));
            mxm.a(CollectionsKt.toList(mutableSet));
            i(mutableSet2.size());
            this.c = mutableSet2.size() + this.c;
            kg8.H("GalleryScan.TravelScanner", 3, new e(set, set2, mutableSet, mutableSet2));
        } else if (set2.size() >= 20) {
            long j2 = ((zzm) CollectionsKt.first((List<? extends Object>) list)).p;
            long j3 = ((zzm) CollectionsKt.first((List<? extends Object>) list)).q;
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            StringBuilder a2 = gq.a("travel_start_time >= ", j2, " AND travel_end_time <= ");
            a2.append(j3);
            String sb = a2.toString();
            try {
                Result.Companion companion = Result.Companion;
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 40;
                aVar.f = new String[]{"_id"};
                aVar.g = sb;
                aVar.m = new e93();
                Cursor cursor = (Cursor) new ebi(aVar).a();
                if (cursor != null) {
                    Intrinsics.checkNotNull(cursor);
                    Cursor cursor2 = cursor;
                    Cursor cursor3 = cursor2;
                    int columnIndex = cursor3.getColumnIndex("_id");
                    while (cursor3.moveToNext()) {
                        zzm zzm = new zzm();
                        zzm.f2950a = cursor3.getLong(columnIndex);
                        arrayList.add(zzm);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor2, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r13 = Result.m102exceptionOrNullimpl(obj);
            if (r13 != null) {
                kg8.s("TravelDBTableHelper", 3, null, new pxm(r13), 4);
            }
            kg8.c("TravelDBTableHelper", 3, new qxm(arrayList, currentTimeMillis));
            kg8.c("GalleryScan.TravelScanner", 3, new q0n(arrayList));
            mxm.f7372a.getClass();
            mxm.a(arrayList);
            uzm.a(context, ((zzm) CollectionsKt.first((List<? extends Object>) list)).o, list);
            mxm.f(list);
            i(list.size());
            this.c = list.size() + this.c;
            kg8.H("GalleryScan.TravelScanner", 3, new c(list));
        } else {
            kg8.H("GalleryScan.TravelScanner", 3, new d(list));
        }
    }

    /* JADX WARN: Type inference failed for: r11v5, types: [T, com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x011c A[Catch: all -> 0x016f, TryCatch #4 {all -> 0x016f, blocks: (B:19:0x00b7, B:21:0x00d0, B:23:0x00d9, B:27:0x00e3, B:29:0x00e7, B:31:0x00ed, B:37:0x00f9, B:39:0x00fd, B:41:0x0104, B:52:0x011c, B:53:0x0125), top: B:86:0x00b7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0125 A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #4 {all -> 0x016f, blocks: (B:19:0x00b7, B:21:0x00d0, B:23:0x00d9, B:27:0x00e3, B:29:0x00e7, B:31:0x00ed, B:37:0x00f9, B:39:0x00fd, B:41:0x0104, B:52:0x011c, B:53:0x0125), top: B:86:0x00b7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0182  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x018e  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0196  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0199 A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
        // Method dump skipped, instructions count: 563
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p0n.c():void");
    }

    public final void d() {
        Object obj;
        Unit unit;
        long currentTimeMillis = System.currentTimeMillis();
        mxm.f7372a.getClass();
        long currentTimeMillis2 = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 40;
            aVar.f = new String[]{"travel_id"};
            aVar.i = "travel_id";
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("travel_id");
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(columnIndex);
                    Intrinsics.checkNotNull(string);
                    arrayList.add(string);
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.s("TravelDBTableHelper", 3, null, new yxm(r2), 4);
        }
        kg8.c("TravelDBTableHelper", 3, new zxm(arrayList, currentTimeMillis2));
        mxm.f7372a.getClass();
        LinkedHashMap h2 = mxm.h(arrayList);
        nwm.f7818a.getClass();
        nwm.b(this.f8303a, h2);
        kg8.c("GalleryScan.TravelScanner", 3, new g(h2, currentTimeMillis));
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0330 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
        // Method dump skipped, instructions count: 823
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p0n.e():void");
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        boolean z;
        if (!arrayList.isEmpty()) {
            long longValue = ((Number) ((Pair) ((Pair) CollectionsKt.first((List<? extends Object>) arrayList)).getSecond()).getFirst()).longValue();
            long longValue2 = ((Number) ((Pair) ((Pair) CollectionsKt.last((List<? extends Object>) arrayList)).getSecond()).getSecond()).longValue();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : arrayList3) {
                long j2 = ((zzm) obj).x;
                if (longValue > j2 || j2 > longValue2) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    arrayList4.add(obj);
                }
            }
            if (arrayList4.size() >= 20) {
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    k((String) it.next(), null, arrayList5, arrayList6);
                }
                kg8.c("GalleryScan.TravelScanner", 3, new t0n(arrayList4, arrayList5, arrayList6, longValue, longValue2));
                g(arrayList5, arrayList6, arrayList4, longValue, longValue2);
            }
            arrayList.clear();
            arrayList2.clear();
        }
    }

    public final void g(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, long j2, long j3) {
        String str;
        new ArrayList();
        if (arrayList2.size() == 1) {
            str = (String) CollectionsKt.first((List<? extends Object>) arrayList2);
        } else {
            int size = arrayList2.size();
            Context context = this.f8303a;
            if (size == 2) {
                str = ((String) CollectionsKt.first((List<? extends Object>) arrayList2)) + context.getString(R$string.and) + ((String) arrayList2.get(1));
            } else if (arrayList.size() == 1) {
                str = (String) CollectionsKt.first((List<? extends Object>) arrayList);
            } else {
                String str2 = (String) CollectionsKt.first((List<? extends Object>) arrayList);
                if (arrayList.size() == 2) {
                    StringBuilder a2 = wdo.a(str2);
                    a2.append(context.getString(R$string.and));
                    a2.append((String) arrayList.get(1));
                    str = a2.toString();
                } else {
                    int size2 = arrayList.size() - 1;
                    for (int i2 = 1; i2 < size2; i2++) {
                        StringBuilder a3 = wdo.a(str2);
                        a3.append(context.getString(R$string.name_separator));
                        a3.append((String) arrayList.get(i2));
                        str2 = a3.toString();
                    }
                    StringBuilder a4 = wdo.a(str2);
                    a4.append(context.getString(R$string.and));
                    a4.append((String) CollectionsKt.last((List<? extends Object>) arrayList));
                    str = a4.toString();
                }
            }
        }
        if (!Intrinsics.areEqual(str, "")) {
            List<zzm> mutableList = CollectionsKt.toMutableList((Collection) a(str, j2, j3, arrayList3));
            kg8.c("GalleryScan.TravelScanner", 3, new u0n(arrayList3, arrayList, arrayList2, j2, j3));
            b(str + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + j2 + Soundex.SILENT_MARKER + j3, mutableList);
        }
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 2097152;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "TravelScanner";
    }

    /* JADX WARN: Type inference failed for: r6v51, types: [T, java.lang.String] */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0134, code lost:
        if (r0.containsKey("query_result_user_profile") != false) goto L_0x0162;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0273  */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0223 A[Catch: all -> 0x0244, TryCatch #4 {all -> 0x0244, blocks: (B:75:0x01e9, B:77:0x0202, B:80:0x0212, B:89:0x0223, B:90:0x023d), top: B:233:0x01e9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x023d A[Catch: all -> 0x0244, TRY_LEAVE, TryCatch #4 {all -> 0x0244, blocks: (B:75:0x01e9, B:77:0x0202, B:80:0x0212, B:89:0x0223, B:90:0x023d), top: B:233:0x01e9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x026a  */
    @androidx.annotation.RequiresApi(33)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h(com.oplus.aiunit.vision.t25 r28) {
        /*
        // Method dump skipped, instructions count: 1801
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p0n.h(com.oplus.aiunit.vision.t25):boolean");
    }

    public final void i(int i2) {
        m7a m7a;
        int i3;
        int i4 = 0;
        boolean c2 = qz1.c(false);
        th = null;
        Context context = this.f8303a;
        if (!c2) {
            an8.v(context);
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
            m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
            if (m7a != null) {
                try {
                    Integer d4 = m7a.d4(0, "travel_scan_count_24h");
                    if (d4 != null) {
                        i3 = d4.intValue();
                    } else {
                        i3 = 0;
                    }
                    int i5 = i3 + i2;
                    this.b = i5;
                    m7a.z1(i5, "travel_scan_count_24h");
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        if (at8.i) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
            m7a = (m7a) ((GalleryApplication) applicationContext).a(m7a.class);
            if (m7a != null) {
                try {
                    Integer d42 = m7a.d4(0, "travel_scan_count_all");
                    if (d42 != null) {
                        i4 = d42.intValue();
                    }
                    int i6 = i4 + i2;
                    m7a.z1(i6, "travel_scan_count_all");
                    at8.b(this.f8303a, "GalleryScan.TravelScanner", (long) this.b, (long) i6);
                    Unit unit2 = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
    }

    public final void j() {
        Context context = this.f8303a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        m7a m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
        if (m7a != null) {
            boolean z = true;
            try {
                Boolean l6 = m7a.l6("travel_first_scan", true);
                if (l6 != null) {
                    z = l6.booleanValue();
                }
                this.mIsFirstScan = z;
                int i2 = 0;
                if (z) {
                    m7a.w2("travel_first_scan", false);
                }
                Integer d4 = m7a.d4(0, "travel_scan_count_24h");
                if (d4 != null) {
                    i2 = d4.intValue();
                }
                this.b = i2;
                Unit unit = Unit.INSTANCE;
                th = null;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(m7a, th);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vm8
    @RequiresApi(33)
    public final void onScan(int i2, aej aej) {
        Object obj;
        IBinder iBinder;
        kg8.H("GalleryScan.TravelScanner", 3, new l(i2));
        super.onScan(i2, aej);
        Context context = this.f8303a;
        if (an8.i(context, false, false) && !isInterrupt()) {
            t25 t25 = new t25(context);
            try {
                Result.Companion companion = Result.Companion;
                long currentTimeMillis = System.currentTimeMillis();
                markConditionsOnStartScan();
                j();
                t25.b();
                this.d.clear();
                if (h(t25)) {
                    e();
                }
                mxm.f7372a.getClass();
                int e2 = mxm.e(context);
                i(e2);
                this.c += e2;
                kg8.c("GalleryScan.TravelScanner", 3, new r0n(e2));
                c();
                d();
                updateLastScanTime();
                kg8.H("GalleryScan.TravelScanner", 3, new b1n(currentTimeMillis, this));
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r6 = Result.m102exceptionOrNullimpl(obj);
            if (r6 != null) {
                kg8.s("GalleryScan.TravelScanner", 3, null, new c1n(r6), 4);
            }
            ec3 ec3 = t25.c;
            if (!(ec3 == null || (iBinder = ec3.i) == null)) {
                try {
                    iBinder.unlinkToDeath(ec3.f, 0);
                } catch (NoSuchElementException unused) {
                }
            }
            t25.e.clear();
        }
        kg8.H("GalleryScan.TravelScanner", 3, m.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return false;
    }
}
