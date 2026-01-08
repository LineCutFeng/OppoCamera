package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SeniorMediaDBOperation.kt */
@SourceDebugExtension({"SMAP\nSeniorMediaDBOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeniorMediaDBOperation.kt\ncom/oplus/gallery/business_lib/seniorpicked/SeniorMediaDBOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,372:1\n766#2:373\n857#2,2:374\n1549#2:376\n1620#2,3:377\n766#2:380\n857#2,2:381\n*S KotlinDebug\n*F\n+ 1 SeniorMediaDBOperation.kt\ncom/oplus/gallery/business_lib/seniorpicked/SeniorMediaDBOperation\n*L\n177#1:373\n177#1:374,2\n177#1:376\n177#1:377,3\n185#1:380\n185#1:381,2\n*E\n"})
/* loaded from: classes8.dex */
public final class uwj {

    /* renamed from: a  reason: collision with root package name */
    public static final uwj f11008a = new uwj();

    /* compiled from: SeniorMediaDBOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "batchInsertOrUpdateMarkUserAttention. insertOrUpdateList is empty. skip.";
        }
    }

    /* compiled from: SeniorMediaDBOperation.kt */
    @SourceDebugExtension({"SMAP\nSeniorMediaDBOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeniorMediaDBOperation.kt\ncom/oplus/gallery/business_lib/seniorpicked/SeniorMediaDBOperation$batchInsertOrUpdateMarkUserAttention$2\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,372:1\n37#2,2:373\n37#2,2:375\n*S KotlinDebug\n*F\n+ 1 SeniorMediaDBOperation.kt\ncom/oplus/gallery/business_lib/seniorpicked/SeniorMediaDBOperation$batchInsertOrUpdateMarkUserAttention$2\n*L\n188#1:373,2\n189#1:375,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<String> $insertTargetList;
        final /* synthetic */ List<String> $updateTargetList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<String> list, List<String> list2) {
            super(0);
            this.$insertTargetList = list;
            this.$updateTargetList = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("batchInsertOrUpdateMarkUserAttention. insertTargetList=");
            String arrays = Arrays.toString(this.$insertTargetList.toArray(new String[0]));
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            sb.append(", updateTargetList=");
            String arrays2 = Arrays.toString(this.$updateTargetList.toArray(new String[0]));
            Intrinsics.checkNotNullExpressionValue(arrays2, "toString(...)");
            sb.append(arrays2);
            return sb.toString();
        }
    }

    public static void a(List list) {
        Intrinsics.checkNotNullParameter(list, "mediaItems");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((qlc) next).G() != 1) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((qlc) it2.next()).w());
        }
        if (arrayList2.isEmpty()) {
            kg8.P("SeniorMediaDBOperation", null, a.INSTANCE, 2);
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        new wwj(arrayList2, arrayList3).a();
        ArrayList e = e(arrayList2);
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (!e.contains((String) next2)) {
                arrayList4.add(next2);
            }
        }
        kg8.i("SeniorMediaDBOperation", new b(arrayList4, arrayList3), 2);
        b(arrayList4);
        g(arrayList3);
    }

    public static void b(List list) {
        Object obj;
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ContentValues a2 = xn.a("_data", (String) it.next());
                a2.put("version", (Integer) 2);
                x2b.a aVar = new x2b.a();
                aVar.f6623a = 0;
                aVar.b = 24;
                aVar.e.put("no-notify", "1");
                aVar.f = new twj(0, a2);
                x2b x2b = new x2b(aVar);
                Intrinsics.checkNotNull(x2b);
                arrayList.add(x2b);
            }
            try {
                Result.Companion companion = Result.Companion;
                arrayList.isEmpty();
                nz1.a aVar2 = new nz1.a();
                aVar2.f6623a = 0;
                aVar2.b(arrayList);
                new nz1(aVar2).a();
                u7n.b(null, 24, 0);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r7 = Result.m102exceptionOrNullimpl(obj);
            if (r7 != null) {
                kg8.o("SeniorMediaDBOperation", "insertMarkUserAttention error:", r7);
            }
        }
    }

    public static ArrayList c(String str) {
        Object obj;
        ArrayList b2 = vk4.b(str, "sql");
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = str;
            Boolean bool = null;
            aVar.g = null;
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                ArrayList<bua> b3 = bua.b(cursor2);
                Intrinsics.checkNotNullExpressionValue(b3, "buildImageInfoListFromLocalMedia(...)");
                Boolean valueOf = Boolean.valueOf(b2.addAll(b3));
                CloseableKt.closeFinally(cursor2, null);
                bool = valueOf;
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.K("SeniorMediaDBOperation", "queryImageInfo, Exception =", r4);
        }
        return b2;
    }

    public static int d() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = " SELECT  MAX (similar_group_id) FROM senior_media";
            Unit unit = null;
            aVar.g = null;
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.moveToNext()) {
                    int i = cursor3.getInt(0);
                    CloseableKt.closeFinally(cursor2, null);
                    return i;
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.K("SeniorMediaDBOperation", "queryMaxSimilarGroupId, Exception =", r1);
        }
        return 0;
    }

    public static ArrayList e(List list) {
        ArrayList a2 = k90.a(list, "dataList");
        new xwj(list, a2).a();
        return a2;
    }

    public static void f(String str, String str2) {
        Object obj;
        Cursor cursor;
        Unit unit;
        float f;
        Intrinsics.checkNotNullParameter(str2, "targetPath");
        if (str != null) {
            try {
                Result.Companion companion = Result.Companion;
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 24;
                aVar.f = new String[]{GalleryOpenProvider.COLUMN_SENIOR_SCORE};
                aVar.g = "_data =  ? ";
                aVar.h = new String[]{str};
                aVar.m = new e93();
                cursor = (Cursor) j35.b.c(new ebi(aVar));
                unit = null;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.moveToNext()) {
                    f = cursor3.getFloat(0);
                    CloseableKt.closeFinally(cursor2, null);
                    int d = d();
                    ContentValues a2 = xn.a("_data", str2);
                    a2.put(GalleryOpenProvider.COLUMN_SENIOR_SCORE, Float.valueOf(f));
                    a2.put("similar_group_id", Integer.valueOf(d + 1));
                    a2.put("senior_result", (Integer) 1);
                    a2.put("senior_result_version", "");
                    a2.put("version", (Integer) 2);
                    x2b.a aVar2 = new x2b.a();
                    aVar2.f6623a = 0;
                    aVar2.b = 24;
                    aVar2.f = new pci(1, a2);
                    q15.c(aVar2);
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
            Throwable r6 = Result.m102exceptionOrNullimpl(obj);
            if (r6 != null) {
                kg8.o("SeniorMediaDBOperation", "querySeniorScore error:", r6);
            }
        }
        f = 0.0f;
        int d = d();
        ContentValues a2 = xn.a("_data", str2);
        a2.put(GalleryOpenProvider.COLUMN_SENIOR_SCORE, Float.valueOf(f));
        a2.put("similar_group_id", Integer.valueOf(d + 1));
        a2.put("senior_result", (Integer) 1);
        a2.put("senior_result_version", "");
        a2.put("version", (Integer) 2);
        x2b.a aVar2 = new x2b.a();
        aVar2.f6623a = 0;
        aVar2.b = 24;
        aVar2.f = new pci(1, a2);
        q15.c(aVar2);
    }

    public static void g(List list) {
        Object obj;
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            String G = m65.G(list.size(), "_data");
            String[] C = m65.C(list);
            ContentValues contentValues = new ContentValues();
            contentValues.put("version", (Integer) 2);
            contentValues.put("senior_result_version", "");
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 24;
            aVar.g = G;
            aVar.h = C;
            aVar.f = new ut4(contentValues);
            h6n h6n = new h6n(aVar);
            Intrinsics.checkNotNull(h6n);
            arrayList.add(h6n);
            try {
                Result.Companion companion = Result.Companion;
                arrayList.isEmpty();
                nz1.a aVar2 = new nz1.a();
                aVar2.f6623a = 0;
                aVar2.b(arrayList);
                obj = Result.m99constructorimpl(new nz1(aVar2).a());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r6 = Result.m102exceptionOrNullimpl(obj);
            if (r6 != null) {
                kg8.o("SeniorMediaDBOperation", "updateMarkUserAttention error:", r6);
            }
        }
    }
}
