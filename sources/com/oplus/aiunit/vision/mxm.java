package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.tg2;
import com.oplus.aiunit.vision.zzm;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.StringJoiner;
import java.util.stream.Collectors;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelDBTableHelper.kt */
@SourceDebugExtension({"SMAP\nTravelDBTableHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelDBTableHelper.kt\ncom/oplus/gallery/business_lib/model/data/travel/utils/TravelDBTableHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1352:1\n1855#2,2:1353\n1855#2,2:1360\n1855#2,2:1362\n13309#3,2:1355\n13309#3,2:1357\n1#4:1359\n37#5,2:1364\n*S KotlinDebug\n*F\n+ 1 TravelDBTableHelper.kt\ncom/oplus/gallery/business_lib/model/data/travel/utils/TravelDBTableHelper\n*L\n730#1:1353,2\n1212#1:1360,2\n1233#1:1362,2\n742#1:1355,2\n746#1:1357,2\n253#1:1364,2\n*E\n"})
/* loaded from: classes8.dex */
public final class mxm {

    /* renamed from: a  reason: collision with root package name */
    public static final mxm f7372a = new mxm();
    public static final String[] b = {"_id", "_data", "media_type", "invalid", "is_trashed", "order_type", "travel_destination", "travel_start_time", "travel_end_time", "travel_id", "score", "is_default_cover", "is_current_cover", "model_version"};
    public static final String[] c = {"travel_destination", "travel_start_time", "travel_end_time", "travel_id", "order_type", GalleryOpenProvider.COLUMN_COUNT, "image_count", "video_count"};
    public static final String[] d = {GalleryOpenProvider.COLUMN_COUNT, "image_count", "video_count"};
    public static final String[] e = {"datetaken", "_data", "relative_path", "media_type", "invalid", "is_trashed"};
    public static final String[] f = {"_id", "_data", GalleryOpenProvider.COLUMN_MEDIA_ID, "media_type", "datetaken", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "title", "order_type", "travel_destination", "travel_start_time", "travel_end_time", "travel_id", "score", "is_default_cover", "is_current_cover", "is_favorite", GalleryOpenProvider.COLUMN_COUNT, "image_count", "video_count"};

    /* compiled from: TravelDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f7373a;
        public final long b;
        public final long c;
        public final String d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;

        public a(String str, long j, long j2, String str2, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(str, "travelName");
            Intrinsics.checkNotNullParameter(str2, "travelId");
            this.f7373a = str;
            this.b = j;
            this.c = j2;
            this.d = str2;
            this.e = i;
            this.f = i2;
            this.g = i3;
            this.h = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f7373a, aVar.f7373a) && this.b == aVar.b && this.c == aVar.c && Intrinsics.areEqual(this.d, aVar.d) && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g && this.h == aVar.h) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.h) + l65.a(this.g, l65.a(this.f, l65.a(this.e, nl.b(this.d, u8b.a(this.c, u8b.a(this.b, this.f7373a.hashCode() * 31, 31), 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TravelGroupEntry(travelName=");
            sb.append(this.f7373a);
            sb.append(", travelStartTime=");
            sb.append(this.b);
            sb.append(", travelEndTime=");
            sb.append(this.c);
            sb.append(", travelId=");
            sb.append(this.d);
            sb.append(", orderType=");
            sb.append(this.e);
            sb.append(", count=");
            sb.append(this.f);
            sb.append(", imageCount=");
            sb.append(this.g);
            sb.append(", videoCount=");
            return kj1.a(sb, this.h, ')');
        }
    }

    /* compiled from: TravelDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public int f7374a;
        public long b;
        public fue c;
    }

    /* compiled from: TravelDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteTravelData exception, " + this.$it;
        }
    }

    /* compiled from: TravelDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ List<zzm> $list;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<zzm> list, long j) {
            super(0);
            this.$list = list;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("deleteTravelData, list size:");
            nd5.a(this.$list, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: TravelDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $insertNewTravelData;
        final /* synthetic */ long $startTime;
        final /* synthetic */ ArrayList<a> $travelGroupEntry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ArrayList<a> arrayList, Ref.IntRef intRef, long j) {
            super(0);
            this.$travelGroupEntry = arrayList;
            this.$insertNewTravelData = intRef;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("insertExistNewTravelDataNotInTravelTable, travelAlbum size:");
            u4c.b(this.$travelGroupEntry, sb, ", insertNewTravelData size:");
            sb.append(this.$insertNewTravelData.element);
            sb.append(", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: TravelDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "insertTravelData exception, " + this.$it;
        }
    }

    /* compiled from: TravelDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ List<zzm> $list;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(List<zzm> list, long j) {
            super(0);
            this.$list = list;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("insertTravelData, list size:");
            nd5.a(this.$list, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: TravelDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadTravelGroupEntries exception, " + this.$it;
        }
    }

    /* compiled from: TravelDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<a> $groupEntryList;
        final /* synthetic */ long $startTime;
        final /* synthetic */ String $year;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, ArrayList<a> arrayList, long j) {
            super(0);
            this.$year = str;
            this.$groupEntryList = arrayList;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("loadTravelGroupEntries, year:");
            sb.append(this.$year);
            sb.append(", groupEntryList size:");
            u4c.b(this.$groupEntryList, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    public static void a(List list) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "list");
        if (!list.isEmpty()) {
            long currentTimeMillis = System.currentTimeMillis();
            StringBuilder a2 = wdo.a("_id IN (");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                a2.append(((zzm) it.next()).f2950a);
                a2.append(",");
            }
            a2.deleteCharAt(a2.length() - 1);
            a2.append(")");
            try {
                Result.Companion companion = Result.Companion;
                ld5.a aVar = new ld5.a();
                aVar.f6623a = 0;
                aVar.b = 40;
                aVar.f = a2.toString();
                obj = Result.m99constructorimpl(new ld5(aVar).a());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.c("TravelDBTableHelper", 3, new c(r2));
            }
            kg8.c("TravelDBTableHelper", 3, new d(list, currentTimeMillis));
        }
    }

    public static String b(List list, String[] strArr) {
        StringJoiner stringJoiner = new StringJoiner(",");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            stringJoiner.add("'" + ((String) it.next()) + '\'');
        }
        StringJoiner stringJoiner2 = new StringJoiner(",");
        for (String str : strArr) {
            stringJoiner2.add(str);
        }
        StringJoiner stringJoiner3 = new StringJoiner(",");
        for (String str2 : strArr) {
            stringJoiner3.add("travel_table." + str2);
        }
        return " SELECT " + stringJoiner2 + " FROM ( SELECT " + stringJoiner3 + ", CASE  WHEN travel_table.is_default_cover = 1  THEN 1 WHEN (face_table.group_id BETWEEN 3 AND 1073741822) OR (pet_table.group_id BETWEEN 3 AND 1073741822) THEN 2 ELSE 3 END AS priority, CASE  WHEN  COALESCE (( SELECT count(*) FROM scan_face WHERE group_id = face_table.group_id),0) >=  COALESCE (( SELECT count(*) FROM pet WHERE group_id = pet_table.group_id),0) THEN  COALESCE (( SELECT count(*) FROM scan_face WHERE group_id = face_table.group_id),0) ELSE  COALESCE (( SELECT count(*) FROM pet WHERE group_id = pet_table.group_id),0) END AS group_count,travel_table.is_favorite AS is_favorite_flag FROM scan_travel_view travel_table LEFT JOIN scan_face face_table ON travel_table._data = face_table._data LEFT JOIN pet pet_table ON travel_table._data = pet_table._data WHERE travel_table.travel_id IN (" + stringJoiner + ") ORDER BY priority = 1  DESC ,is_favorite_flag DESC , CASE  WHEN priority = 2 THEN group_count ELSE 0 END DESC ,travel_table.score DESC ,travel_table.datetaken DESC ) GROUP BY travel_id;";
    }

    public static ArrayList c(long j, long j2, String str, String str2) {
        Object obj;
        Boolean bool;
        Throwable th;
        Intrinsics.checkNotNullParameter(str, "travelId");
        Intrinsics.checkNotNullParameter(str2, "travelDestination");
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        String a2 = mu7.a(gq.a(" SELECT local_media._data,local_media.relative_path,local_media.media_type,local_media.invalid,local_media.is_trashed FROM local_media LEFT JOIN scan_travel ON local_media._data = scan_travel._data WHERE scan_travel._data IS NULL AND local_media.datetaken >= ", j, " AND local_media.datetaken <= "), j2, ';');
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = a2;
            aVar.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                try {
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    bool = Boolean.valueOf(arrayList.addAll(zzm.a.b(str, str2, j, j2, cursor2)));
                    CloseableKt.closeFinally(cursor2, null);
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } else {
                bool = null;
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th4));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("TravelDBTableHelper", 3, null, new uxm(r0), 4);
        }
        kg8.c("TravelDBTableHelper", 3, new vxm(arrayList, currentTimeMillis, j, j2));
        return arrayList;
    }

    public static ArrayList d(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "travelId");
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        String a2 = if3.a("travel_id = '", str, "' AND invalid = 0  AND is_trashed = 0 ");
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 40;
            aVar.f = b;
            aVar.g = a2;
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            Boolean bool = null;
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Boolean valueOf = Boolean.valueOf(arrayList.addAll(zzm.a.c(cursor2)));
                CloseableKt.closeFinally(cursor2, null);
                bool = valueOf;
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.c("TravelDBTableHelper", 3, new aym(r6));
        }
        kg8.c("TravelDBTableHelper", 3, new bym(arrayList, currentTimeMillis));
        return arrayList;
    }

    public static int e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList j = j(null);
        Ref.IntRef intRef = new Ref.IntRef();
        Iterator it = j.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            String str = aVar.d;
            String str2 = aVar.f7373a;
            long j2 = aVar.b;
            long j3 = aVar.c;
            f7372a.getClass();
            ArrayList c2 = c(j2, j3, str, str2);
            uzm.a(context, aVar.f7373a, c2);
            f(c2);
            intRef.element = c2.size() + intRef.element;
        }
        kg8.c("TravelDBTableHelper", 3, new e(j, intRef, currentTimeMillis));
        return intRef.element;
    }

    public static void f(List list) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "list");
        if (!list.isEmpty()) {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                Result.Companion companion = Result.Companion;
                tg2.a aVar = new tg2.a();
                aVar.f6623a = 0;
                aVar.b = 40;
                aVar.f = new s7a(list) { // from class: com.oplus.aiunit.vision.hxm

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ List f5256a;

                    {
                        this.f5256a = r1;
                    }

                    @Override // com.oplus.aiunit.vision.s7a
                    public final Object convert(Object obj2) {
                        Void r8 = (Void) obj2;
                        List list2 = this.f5256a;
                        ArrayList a2 = k90.a(list2, "$list");
                        int size = list2.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            zzm zzm = (zzm) list2.get(i2);
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("_data", zzm.f);
                            contentValues.put("media_type", Integer.valueOf(zzm.c));
                            contentValues.put("invalid", Boolean.valueOf(zzm.g));
                            contentValues.put("is_trashed", Boolean.valueOf(zzm.h));
                            contentValues.put("order_type", Integer.valueOf(zzm.s));
                            contentValues.put("travel_destination", zzm.o);
                            contentValues.put("travel_start_time", Long.valueOf(zzm.p));
                            contentValues.put("travel_end_time", Long.valueOf(zzm.q));
                            contentValues.put("travel_id", zzm.r);
                            contentValues.put("score", Float.valueOf(zzm.t));
                            contentValues.put("is_default_cover", Integer.valueOf(zzm.u));
                            contentValues.put("is_current_cover", Integer.valueOf(zzm.v));
                            contentValues.put("model_version", zzm.w);
                            a2.add(contentValues);
                        }
                        return (ContentValues[]) a2.toArray(new ContentValues[0]);
                    }
                };
                obj = Result.m99constructorimpl(new tg2(aVar).a());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.s("TravelDBTableHelper", 3, null, new f(r2), 4);
            }
            kg8.c("TravelDBTableHelper", 3, new g(list, currentTimeMillis));
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(22:2|99|3|(3:106|(8:5|104|6|(7:9|101|10|(2:12|(1:14)(1:15))(1:16)|(7:18|(1:20)(1:21)|22|(1:24)(1:25)|26|(1:28)(1:29)|(2:31|109)(2:32|110))(2:33|108)|34|7)|107|35|36|37)(1:43)|44)|49|(1:51)(1:52)|53|(1:55)|56|(2:59|57)|111|60|103|61|(11:66|(5:69|(2:71|(1:73)(1:74))(1:75)|(5:112|77|(1:79)|80|(3:114|82|118)(1:117))(1:116)|115|67)|113|83|88|(1:90)(1:91)|92|93|(1:95)(1:96)|97|98)|84|85|93|(0)(0)|97|98|(1:(0))) */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x022c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x022d, code lost:
        r2 = kotlin.Result.Companion;
        r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0151  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x017d A[LOOP:1: B:57:0x0177->B:59:0x017d, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01cd A[Catch: all -> 0x022c, TryCatch #4 {all -> 0x022c, blocks: (B:61:0x019d, B:63:0x01b8, B:66:0x01bf, B:67:0x01c7, B:69:0x01cd, B:73:0x01db, B:74:0x01e5, B:75:0x01e8, B:77:0x01ec, B:79:0x01fc, B:80:0x020d, B:82:0x0213, B:83:0x021d, B:84:0x0224), top: B:103:0x019d }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x023d  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0248  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0260  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0262  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void g(com.oplus.aiunit.vision.fue r22, java.util.List r23) {
        /*
        // Method dump skipped, instructions count: 641
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mxm.g(com.oplus.aiunit.vision.fue, java.util.List):void");
    }

    public static LinkedHashMap h(List list) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(list, "travelIdList");
        long currentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = b(list, f);
            aVar.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("_data");
                int columnIndex2 = cursor3.getColumnIndex("travel_id");
                int columnIndex3 = cursor3.getColumnIndex("is_current_cover");
                while (cursor3.moveToNext()) {
                    if (cursor3.getInt(columnIndex3) != 1) {
                        String string = cursor3.getString(columnIndex);
                        String string2 = cursor3.getString(columnIndex2);
                        Intrinsics.checkNotNull(string2);
                        Intrinsics.checkNotNull(string);
                        linkedHashMap.put(string2, string);
                    }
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
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.s("TravelDBTableHelper", 3, null, new eym(r4), 4);
        }
        kg8.c("TravelDBTableHelper", 3, new fym(list, linkedHashMap, currentTimeMillis));
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r9v15, types: [T, com.oplus.aiunit.vision.fue] */
    /* JADX WARN: Type inference failed for: r9v17, types: [T, com.oplus.aiunit.vision.fue] */
    public static HashMap i(String str, ArrayList arrayList) {
        Object obj;
        Unit unit;
        long currentTimeMillis = System.currentTimeMillis();
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("media_id IN (");
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            int i2 = 0;
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = qwb.h0();
            aVar.k = "datetaken DESC, _id DESC";
            aVar.m = new e93();
            Set set = (Set) arrayList.parallelStream().map(new jxm(nym.INSTANCE, 0)).collect(Collectors.toSet());
            Intrinsics.checkNotNull(set);
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(set, ",", null, null, 0, null, null, 62, null));
            sb.append(")");
            aVar.g = m65.b(sb.toString(), str);
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    long j = cursor3.getLong(i2);
                    long j2 = cursor3.getLong(1);
                    int i3 = cursor3.getInt(14);
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (i3 == 1) {
                        objectRef.element = uvb.q0.d(j);
                    } else if (i3 == 3) {
                        objectRef.element = lxb.n0.d(j);
                    }
                    T t = objectRef.element;
                    if (t != 0) {
                        qwb j0 = qwb.j0((fue) t, cursor3);
                        if (bi8.g()) {
                            kg8.c("TravelDBTableHelper", 3, new mym(j, j2, i3, objectRef, j0));
                        }
                        Long valueOf = Long.valueOf(j2);
                        Intrinsics.checkNotNull(j0);
                        hashMap.put(valueOf, j0);
                        i2 = 0;
                    }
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
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("TravelDBTableHelper", 3, null, new oym(r0), 4);
        }
        kg8.c("TravelDBTableHelper", 3, new pym(hashMap, currentTimeMillis));
        return hashMap;
    }

    public static ArrayList j(String str) {
        String str2;
        Object obj;
        Unit unit;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            StringBuilder a2 = yxh.a("travel_start_time >= strftime('%s', '", str, "-01-01', 'localtime') * 1000 AND travel_start_time < strftime('%s', '");
            a2.append(Integer.parseInt(str) + 1);
            a2.append("-01-01', 'localtime') * 1000");
            str2 = a2.toString();
        } else {
            str2 = null;
        }
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 41;
            aVar.f = c;
            aVar.g = str2;
            aVar.k = "travel_start_time DESC";
            aVar.i = "travel_id";
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("travel_destination");
                int columnIndex2 = cursor3.getColumnIndex("travel_start_time");
                int columnIndex3 = cursor3.getColumnIndex("travel_end_time");
                int columnIndex4 = cursor3.getColumnIndex("travel_id");
                int columnIndex5 = cursor3.getColumnIndex("order_type");
                int columnIndex6 = cursor3.getColumnIndex(GalleryOpenProvider.COLUMN_COUNT);
                int columnIndex7 = cursor3.getColumnIndex("image_count");
                int columnIndex8 = cursor3.getColumnIndex("video_count");
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(columnIndex);
                    long j = cursor3.getLong(columnIndex2);
                    long j2 = cursor3.getLong(columnIndex3);
                    String string2 = cursor3.getString(columnIndex4);
                    int i2 = cursor3.getInt(columnIndex5);
                    int i3 = cursor3.getInt(columnIndex6);
                    int i4 = cursor3.getInt(columnIndex7);
                    int i5 = cursor3.getInt(columnIndex8);
                    Intrinsics.checkNotNull(string);
                    Intrinsics.checkNotNull(string2);
                    arrayList.add(new a(string, j, j2, string2, i2, i3, i4, i5));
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
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("TravelDBTableHelper", 3, null, new h(r0), 4);
        }
        kg8.c("TravelDBTableHelper", 3, new i(str, arrayList, currentTimeMillis));
        return arrayList;
    }

    public static void k(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "filePath");
        long currentTimeMillis = System.currentTimeMillis();
        Ref.IntRef intRef = new Ref.IntRef();
        String a2 = gc7.a("_data = '", str, '\'');
        try {
            Result.Companion companion = Result.Companion;
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 40;
            aVar.g = a2;
            aVar.f = new ixm(0);
            Integer a3 = new h6n(aVar).a();
            Intrinsics.checkNotNullExpressionValue(a3, "exec(...)");
            intRef.element = a3.intValue();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.s("TravelDBTableHelper", 3, null, new szm(r7), 4);
        }
        kg8.c("TravelDBTableHelper", 3, new tzm(intRef, currentTimeMillis));
    }
}
