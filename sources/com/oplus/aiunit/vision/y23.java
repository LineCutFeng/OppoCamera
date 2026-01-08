package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.oplus.aiunit.vision.d13;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.IOUtils;

/* compiled from: CaptionScanProviderHelper.kt */
@SourceDebugExtension({"SMAP\nCaptionScanProviderHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionScanProviderHelper.kt\ncom/oplus/gallery/framework/abilities/search/caption/CaptionScanProviderHelper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1220:1\n215#2:1221\n216#2:1223\n1#3:1222\n37#4,2:1224\n37#4,2:1226\n*S KotlinDebug\n*F\n+ 1 CaptionScanProviderHelper.kt\ncom/oplus/gallery/framework/abilities/search/caption/CaptionScanProviderHelper\n*L\n772#1:1221\n772#1:1223\n1172#1:1224,2\n195#1:1226,2\n*E\n"})
/* loaded from: classes9.dex */
public final class y23 {

    /* renamed from: a  reason: collision with root package name */
    public static final y23 f12368a = new y23();
    public static final String[] b = {"local_media_table_id", "festival", "gps_key", "location", "poi_name", "scan_state", "caption_content0", "caption_content1", "caption_content2", "caption_content3", "embedding_content0", "embedding_content1", "embedding_content2", "embedding_content3", "embedding_version"};
    public static final String[] c = {"country", NearFieldEvent.BUNDLE_KEY_PROVINCE, NearFieldEvent.BUNDLE_KEY_CITY, "district"};

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $sql;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$sql = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getNeedScanForFaceTable, sql:" + this.$sql;
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getNeedScanForFaceTable exception, " + this.$it;
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Map<Long, d13>> $result;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.ObjectRef<Map<Long, d13>> objectRef, long j) {
            super(0);
            this.$result = objectRef;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getNeedScanForFaceTable, result:");
            q62.b(this.$result.element, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $sql;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.$sql = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getNeedScanForLabelTable, sql:" + this.$sql;
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getNeedScanForLabelTable exception, " + this.$it;
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Map<Long, d13>> $result;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.ObjectRef<Map<Long, d13>> objectRef, long j) {
            super(0);
            this.$result = objectRef;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getNeedScanForLabelTable, result:");
            q62.b(this.$result.element, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ String $sql;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.$sql = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getNeedScanForLocalMedia, sql:" + this.$sql;
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getNeedScanForLocalMedia exception, " + this.$it;
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Map<Long, d13>> $result;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Ref.ObjectRef<Map<Long, d13>> objectRef, long j) {
            super(0);
            this.$result = objectRef;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getNeedScanForLocalMedia, result:");
            q62.b(this.$result.element, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ String $sql;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str) {
            super(0);
            this.$sql = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getNeedScanRecentTwoWeeksForLocalMedia, sql:" + this.$sql;
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getNeedScanRecentTwoWeeksForLocalMedia exception, " + this.$it;
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Map<Long, d13>> $result;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Ref.ObjectRef<Map<Long, d13>> objectRef, long j) {
            super(0);
            this.$result = objectRef;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getNeedScanRecentTwoWeeksForLocalMedia, result:");
            q62.b(this.$result.element, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadFestival exception, " + this.$it;
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ List<d13> $list;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(List<d13> list, long j) {
            super(0);
            this.$list = list;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("loadFestival, size:");
            nd5.a(this.$list, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadLocation exception, " + this.$it;
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ List<d13> $list;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(List<d13> list, long j) {
            super(0);
            this.$list = list;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("loadLocation, size:");
            nd5.a(this.$list, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateCaptionScanState exception, " + this.$it;
        }
    }

    /* compiled from: CaptionScanProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateCaptionScanState, cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    public static ArrayList a(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int columnIndex = cursor.getColumnIndex("local_media_table_id");
        int columnIndex2 = cursor.getColumnIndex("embedding_version");
        while (cursor.moveToNext()) {
            d13 d13 = new d13();
            d13.f2950a = (long) cursor.getInt(columnIndex);
            d13.A = v61.b(cursor, columnIndex2, "getString(...)", "<set-?>");
            arrayList.add(d13);
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.LinkedHashMap, T] */
    /* JADX WARN: Type inference failed for: r6v7, types: [T, java.util.Map] */
    public static Map b(int i2) {
        Object obj;
        Unit unit;
        long currentTimeMillis = System.currentTimeMillis();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        String a2 = ghc.a(" SELECT local_media._id,local_media._data,local_media.datetaken,local_media.invalid,local_media.is_trashed,local_media.gps_key FROM local_media WHERE local_media.invalid = 0  AND local_media.is_trashed = 0  AND local_media.media_type = 1  AND  EXISTS ( SELECT  1  FROM scan_face WHERE scan_face._data = local_media._data AND scan_face.no_face = 0 ) AND  NOT EXISTS ( SELECT  1  FROM scan_caption WHERE scan_caption.local_media_table_id = local_media._id) ORDER BY local_media.datetaken DESC LIMIT ", i2, ';');
        if (bi8.T()) {
            kg8.c("CaptionScanProviderHelper", 3, new a(a2));
        }
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = a2;
            aVar.g = null;
            aVar.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                objectRef.element = MapsKt.toMutableMap(d13.a.d(cursor2));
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
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.s("CaptionScanProviderHelper", 3, null, new b(r8), 4);
        }
        kg8.c("CaptionScanProviderHelper", 3, new c(objectRef, currentTimeMillis));
        return (Map) objectRef.element;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.LinkedHashMap, T] */
    /* JADX WARN: Type inference failed for: r6v7, types: [T, java.util.Map] */
    public static Map c(int i2) {
        Object obj;
        Unit unit;
        long currentTimeMillis = System.currentTimeMillis();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        String a2 = ghc.a(" SELECT local_media._id,local_media._data,local_media.datetaken,local_media.invalid,local_media.is_trashed,local_media.gps_key FROM local_media WHERE local_media.invalid = 0  AND local_media.is_trashed = 0  AND local_media.media_type = 1  AND  EXISTS ( SELECT  1  FROM scan_label WHERE scan_label._data = local_media._data AND scan_label.scene_id != 0 ) AND  NOT EXISTS ( SELECT  1  FROM scan_caption WHERE scan_caption.local_media_table_id = local_media._id) ORDER BY local_media.datetaken DESC LIMIT ", i2, ';');
        if (bi8.T()) {
            kg8.c("CaptionScanProviderHelper", 3, new d(a2));
        }
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = a2;
            aVar.g = null;
            aVar.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                objectRef.element = MapsKt.toMutableMap(d13.a.d(cursor2));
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
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.s("CaptionScanProviderHelper", 3, null, new e(r8), 4);
        }
        kg8.c("CaptionScanProviderHelper", 3, new f(objectRef, currentTimeMillis));
        return (Map) objectRef.element;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.LinkedHashMap, T] */
    /* JADX WARN: Type inference failed for: r7v7, types: [T, java.util.Map] */
    public static Map d() {
        Object obj;
        Unit unit;
        long currentTimeMillis = System.currentTimeMillis();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        if (bi8.T()) {
            kg8.c("CaptionScanProviderHelper", 3, new g(" SELECT local_media._id,local_media._data,local_media.datetaken,local_media.invalid,local_media.is_trashed,local_media.gps_key FROM local_media LEFT JOIN scan_caption ON local_media._id = scan_caption.local_media_table_id WHERE local_media.invalid = 0  AND local_media.is_trashed = 0  AND local_media.media_type = 1  AND scan_caption.local_media_table_id IS NULL ORDER BY local_media.datetaken DESC LIMIT 200;"));
        }
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = " SELECT local_media._id,local_media._data,local_media.datetaken,local_media.invalid,local_media.is_trashed,local_media.gps_key FROM local_media LEFT JOIN scan_caption ON local_media._id = scan_caption.local_media_table_id WHERE local_media.invalid = 0  AND local_media.is_trashed = 0  AND local_media.media_type = 1  AND scan_caption.local_media_table_id IS NULL ORDER BY local_media.datetaken DESC LIMIT 200;";
            aVar.g = null;
            aVar.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                objectRef.element = MapsKt.toMutableMap(d13.a.d(cursor2));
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
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.s("CaptionScanProviderHelper", 3, null, new h(r6), 4);
        }
        kg8.c("CaptionScanProviderHelper", 3, new i(objectRef, currentTimeMillis));
        return (Map) objectRef.element;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.LinkedHashMap, T] */
    /* JADX WARN: Type inference failed for: r7v7, types: [T, java.util.Map] */
    public static Map e() {
        Object obj;
        Unit unit;
        long currentTimeMillis = System.currentTimeMillis();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        String a2 = lp6.a(" SELECT local_media._id,local_media._data,local_media.datetaken,local_media.invalid,local_media.is_trashed,local_media.gps_key FROM local_media LEFT JOIN scan_caption ON local_media._id = scan_caption.local_media_table_id WHERE local_media.invalid = 0  AND local_media.is_trashed = 0  AND local_media.media_type = 1  AND local_media.datetaken >= ", currentTimeMillis - ((long) 1209600000), " AND scan_caption.local_media_table_id IS NULL ORDER BY local_media.datetaken DESC LIMIT 200;");
        if (bi8.T()) {
            kg8.c("CaptionScanProviderHelper", 3, new j(a2));
        }
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = a2;
            aVar.g = null;
            aVar.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                objectRef.element = MapsKt.toMutableMap(d13.a.d(cursor2));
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
            kg8.s("CaptionScanProviderHelper", 3, null, new k(r2), 4);
        }
        kg8.c("CaptionScanProviderHelper", 3, new l(objectRef, currentTimeMillis));
        return (Map) objectRef.element;
    }

    public static HashMap f() {
        Object obj;
        Unit unit;
        long currentTimeMillis = System.currentTimeMillis();
        HashMap hashMap = new HashMap();
        String[] strArr = {"_id", "name"};
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 2;
            aVar.b = 10;
            aVar.f = strArr;
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("_id");
                int columnIndex2 = cursor3.getColumnIndex("name");
                while (cursor3.moveToNext()) {
                    int i2 = cursor3.getInt(columnIndex);
                    String string = cursor3.getString(columnIndex2);
                    Integer valueOf = Integer.valueOf(i2);
                    Intrinsics.checkNotNull(string);
                    hashMap.put(valueOf, string);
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
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.s("CaptionScanProviderHelper", 3, null, new d33(r3), 4);
        }
        kg8.c("CaptionScanProviderHelper", 3, new e33(hashMap, currentTimeMillis));
        return hashMap;
    }

    public static void g(List list) {
        Object obj;
        String str;
        List list2;
        Set set;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d13 d13 = (d13) it.next();
                gfi.a aVar = new gfi.a();
                aVar.f6623a = 0;
                aVar.b = 20;
                aVar.f = " SELECT  group_concat (festival.festival_name,'/') AS festival FROM festival WHERE festival.date = strftime('%Y%m%d', datetime(" + d13.e + " / 1000, 'unixepoch', '+8 hours')) AND festival.country_name = '中国';";
                aVar.g = null;
                aVar.h = new e93();
                Cursor cursor = (Cursor) new gfi(aVar).a();
                if (cursor != null) {
                    Intrinsics.checkNotNull(cursor);
                    Cursor cursor2 = cursor;
                    Cursor cursor3 = cursor2;
                    int columnIndex = cursor3.getColumnIndex("festival");
                    while (cursor3.moveToNext()) {
                        String string = cursor3.getString(columnIndex);
                        if (string == null || (list2 = StringsKt__StringsKt.split$default(string, new String[]{"/"}, false, 0, 6, (Object) null)) == null || (set = CollectionsKt.toSet(list2)) == null || (str = CollectionsKt___CollectionsKt.joinToString$default(set, "/", null, null, 0, null, null, 62, null)) == null) {
                            str = "";
                        }
                        Intrinsics.checkNotNullParameter(str, "<set-?>");
                        d13.w = str;
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor2, null);
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("CaptionScanProviderHelper", 3, null, new m(r0), 4);
        }
        kg8.c("CaptionScanProviderHelper", 3, new n(list, currentTimeMillis));
    }

    public static void h(List list) {
        Object obj;
        String str;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d13 d13 = (d13) it.next();
                if (d13.x != 0) {
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 0;
                    aVar.b = 13;
                    aVar.f = c;
                    aVar.g = "gps_key = " + d13.x;
                    aVar.m = new e93();
                    Cursor cursor = (Cursor) new ebi(aVar).a();
                    if (cursor != null) {
                        Intrinsics.checkNotNull(cursor);
                        Cursor cursor2 = cursor;
                        Cursor cursor3 = cursor2;
                        int columnIndex = cursor3.getColumnIndex("country");
                        int columnIndex2 = cursor3.getColumnIndex(NearFieldEvent.BUNDLE_KEY_PROVINCE);
                        int columnIndex3 = cursor3.getColumnIndex(NearFieldEvent.BUNDLE_KEY_CITY);
                        int columnIndex4 = cursor3.getColumnIndex("district");
                        while (cursor3.moveToNext()) {
                            String string = cursor3.getString(columnIndex);
                            String str2 = "";
                            if (string == null) {
                                string = str2;
                            } else {
                                Intrinsics.checkNotNull(string);
                            }
                            String string2 = cursor3.getString(columnIndex2);
                            if (string2 == null) {
                                string2 = str2;
                            } else {
                                Intrinsics.checkNotNull(string2);
                            }
                            String string3 = cursor3.getString(columnIndex3);
                            if (string3 == null) {
                                string3 = str2;
                            } else {
                                Intrinsics.checkNotNull(string3);
                            }
                            String string4 = cursor3.getString(columnIndex4);
                            if (string4 == null) {
                                string4 = str2;
                            } else {
                                Intrinsics.checkNotNull(string4);
                            }
                            if (!Intrinsics.areEqual(string, str2)) {
                                if (Intrinsics.areEqual(string, "中国")) {
                                    str = string2 + IOUtils.DIR_SEPARATOR_UNIX + string3 + IOUtils.DIR_SEPARATOR_UNIX + string4;
                                } else {
                                    str = string + IOUtils.DIR_SEPARATOR_UNIX + string2 + IOUtils.DIR_SEPARATOR_UNIX + string3 + IOUtils.DIR_SEPARATOR_UNIX + string4;
                                }
                                str2 = str;
                            }
                            Intrinsics.checkNotNullParameter(str2, "<set-?>");
                            d13.y = str2;
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursor2, null);
                    }
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("CaptionScanProviderHelper", 3, null, new o(r0), 4);
        }
        kg8.c("CaptionScanProviderHelper", 3, new p(list, currentTimeMillis));
    }

    public static void i(List list, HashMap hashMap) {
        Object obj;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d13 d13 = (d13) it.next();
                if (d13.x != 0) {
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 0;
                    aVar.b = 48;
                    aVar.f = new String[]{"poi_id"};
                    aVar.g = "gps_key = " + d13.x;
                    aVar.m = new e93();
                    Cursor cursor = (Cursor) new ebi(aVar).a();
                    if (cursor != null) {
                        Intrinsics.checkNotNull(cursor);
                        Cursor cursor2 = cursor;
                        Cursor cursor3 = cursor2;
                        int columnIndex = cursor3.getColumnIndex("poi_id");
                        while (cursor3.moveToNext()) {
                            String str = "";
                            int i2 = cursor3.getInt(columnIndex);
                            String str2 = (String) hashMap.get(Integer.valueOf(i2));
                            if (!(i2 == 0 || str2 == null)) {
                                str = str2;
                            }
                            Intrinsics.checkNotNullParameter(str, "<set-?>");
                            d13.z = str;
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursor2, null);
                    }
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r13 = Result.m102exceptionOrNullimpl(obj);
        if (r13 != null) {
            kg8.s("CaptionScanProviderHelper", 3, null, new k33(r13), 4);
        }
        kg8.c("CaptionScanProviderHelper", 3, new l33(list, currentTimeMillis));
    }

    public static void j() {
        Object obj;
        long currentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put("scan_state", (Integer) 2);
        try {
            Result.Companion companion = Result.Companion;
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 52;
            aVar.f = new c23(contentValues, 0);
            obj = Result.m99constructorimpl(new h6n(aVar).a());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.s("CaptionScanProviderHelper", 3, null, new q(r2), 4);
        }
        kg8.c("CaptionScanProviderHelper", 3, new r(currentTimeMillis));
    }
}
