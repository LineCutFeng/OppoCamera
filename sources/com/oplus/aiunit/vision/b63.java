package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.s8d;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CardCaseDataOperationApi.kt */
@SourceDebugExtension({"SMAP\nCardCaseDataOperationApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardCaseDataOperationApi.kt\ncom/oplus/gallery/business_lib/cardcase/api/CardCaseDataOperationApi\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,733:1\n1549#2:734\n1620#2,3:735\n*S KotlinDebug\n*F\n+ 1 CardCaseDataOperationApi.kt\ncom/oplus/gallery/business_lib/cardcase/api/CardCaseDataOperationApi\n*L\n171#1:734\n171#1:735,3\n*E\n"})
/* loaded from: classes8.dex */
public final class b63 {

    /* renamed from: a  reason: collision with root package name */
    public static final b63 f2224a = new b63();
    public static final y53 b = new y53(0, 0, 0, 0);

    /* compiled from: CardCaseDataOperationApi.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getMovableCountWithHealthCare] it.count <= 0 ";
        }
    }

    /* compiled from: CardCaseDataOperationApi.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $count;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.IntRef intRef, long j) {
            super(0);
            this.$count = intRef;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getMovableCountWithHealthCare], count = ");
            sb.append(this.$count.element);
            sb.append(", cost time = ");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    /* JADX WARN: Type inference failed for: r9v6, types: [T, java.util.ArrayList] */
    public static void a(ArrayList arrayList, ArrayList arrayList2) {
        boolean z;
        Object obj;
        long currentTimeMillis = System.currentTimeMillis();
        j63.f5769a.b();
        String h = y63.h(j63.i);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (h == null || h.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            try {
                Result.Companion companion = Result.Companion;
                gfi.a aVar = new gfi.a();
                aVar.f6623a = 0;
                aVar.b = 20;
                aVar.f = h;
                aVar.h = new e93();
                Closeable closeable = (Closeable) new gfi(aVar).a();
                Cursor cursor = (Cursor) closeable;
                Intrinsics.checkNotNull(cursor);
                objectRef.element = d(cursor, arrayList2);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(closeable, null);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r9 = Result.m102exceptionOrNullimpl(obj);
            if (r9 != null) {
                kg8.l("CardCaseDataOperationApi", 3, "buildMovableCardCaseData error", r9);
            }
        }
        ArrayList arrayList3 = (ArrayList) objectRef.element;
        if (arrayList3 != null) {
            arrayList.addAll(arrayList3);
        }
        kg8.c("CardCaseDataOperationApi", 3, new a63(h, objectRef, currentTimeMillis));
    }

    public static int b(ArrayList arrayList) {
        int i;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        z8d z8d = new z8d(context, 1, null);
        or7 a2 = or7.a();
        Intrinsics.checkNotNullExpressionValue(a2, "getInstance(...)");
        synchronized (a2) {
            i = 0;
            while (!arrayList.isEmpty()) {
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList<zj1> arrayList2 = new ArrayList<>();
                if (arrayList.size() >= 50) {
                    arrayList2.addAll(arrayList.subList(0, 50));
                } else {
                    arrayList2.addAll(arrayList);
                }
                arrayList.removeAll(arrayList2);
                i += z8d.i(arrayList2);
                kg8.e("CardCaseDataOperationApi", "doMoveOperation batchList's size = " + arrayList2.size() + ", cost time = " + (System.currentTimeMillis() - currentTimeMillis) + "ms", null);
            }
            Unit unit = Unit.INSTANCE;
        }
        return i;
    }

    public static ArrayList c() {
        Object obj;
        Unit unit;
        s6o.b();
        long currentTimeMillis = System.currentTimeMillis();
        String a2 = y63.a();
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new String[]{"_id", "media_type"};
            aVar.g = a2;
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.getCount() <= 0) {
                    kg8.e("CardCaseDataOperationApi", "getCardCaseAlbumPaths  it.count <= 0 ", null);
                    CloseableKt.closeFinally(cursor2, null);
                    return arrayList;
                }
                int columnIndex = cursor3.getColumnIndex("_id");
                int columnIndex2 = cursor3.getColumnIndex("media_type");
                while (cursor3.moveToNext()) {
                    int i = cursor3.getInt(columnIndex);
                    if (cursor3.getInt(columnIndex2) == 1) {
                        arrayList.add(uvb.q0.c(i));
                    } else {
                        arrayList.add(lxb.n0.c(i));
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
            kg8.o("CardCaseDataOperationApi", "getCardCaseAlbumPaths", r0);
        }
        kg8.e("CardCaseDataOperationApi", "getCardCaseAlbumPaths result size = " + arrayList.size() + ", cost time = " + (System.currentTimeMillis() - currentTimeMillis) + " ms", null);
        return arrayList;
    }

    public static ArrayList d(Cursor cursor, ArrayList arrayList) {
        if (cursor.getCount() <= 0) {
            kg8.e("CardCaseDataOperationApi", "getMovableCardCaseDataByCursor count<=0 so return", null);
            return null;
        }
        ArrayList<zj1> arrayList2 = new ArrayList<>();
        HashMap<Long, zj1> hashMap = new HashMap<>();
        while (cursor.moveToNext()) {
            s8d.a aVar = new s8d.a();
            aVar.f9799a = 1;
            aVar.d = "卡证档案";
            aVar.f = false;
            zj1 c = zj1.c(cursor, new s8d(aVar));
            if (!TextUtils.isEmpty(c.d) && !TextUtils.isEmpty(c.n) && !c.d.equals(c.n) && arrayList.contains(Integer.valueOf(c.f13019a))) {
                arrayList2.add(c);
                if (!m65.I(c.l) || hashMap.containsKey(Long.valueOf(c.l))) {
                    x63.b(new StringBuilder("getMovableCardCaseDataByCursor, repeat cshot or cshot Id is in invali mCshotId =  "), c.l, "CardCaseDataOperationApi", null);
                } else {
                    hashMap.put(Long.valueOf(c.l), c);
                }
            }
        }
        if (!hashMap.isEmpty()) {
            if (zt4.f13129a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            s8d.a aVar2 = new s8d.a();
            aVar2.f9799a = 1;
            aVar2.b = hashMap;
            aVar2.c = arrayList2;
            aVar2.d = "卡证档案";
            aVar2.f = false;
            z8d.e(new s8d(aVar2));
        }
        return arrayList2;
    }

    public static int e(String str) {
        Object obj;
        Unit unit;
        HashSet c = w63.c(str);
        int i = 0;
        if (c.isEmpty()) {
            kg8.e("CardCaseDataOperationApi", "getMovableCount  cardCaseKey = " + str + " , types.isEmpty() so return 0", null);
            return 0;
        }
        String str2 = y63.f12424a;
        Intrinsics.checkNotNullParameter(c, "sceneIdSet");
        String g = y63.g(y63.f12424a, c);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = g;
            aVar.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.getCount() <= 0) {
                    kg8.e("CardCaseDataOperationApi", "getMovableCount  it.count <= 0 ", null);
                    CloseableKt.closeFinally(cursor2, null);
                    return 0;
                }
                cursor3.moveToFirst();
                i = cursor3.getInt(0);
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
            kg8.o("CardCaseDataOperationApi", "getMovableCount", r0);
        }
        wy5.a(currentTimeMillis, xr4.b("getMovableCount cardCaseKey = ", str, " , count = ", i, ", cost time = "), "ms", "CardCaseDataOperationApi", null);
        return i;
    }

    public static y53 f() {
        s6o.b();
        return new y53(e("card_case_card_type_certificates"), e("card_case_card_type_bank_card"), e("card_case_card_type_bill"), g());
    }

    public static int g() {
        Object obj;
        Ref.IntRef intRef = new Ref.IntRef();
        String f = y63.f(y63.f12424a);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = f;
            aVar.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar).a();
            Unit unit = null;
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.getCount() <= 0) {
                    kg8.c("CardCaseDataOperationApi", 3, a.INSTANCE);
                    CloseableKt.closeFinally(cursor2, null);
                    return 0;
                }
                cursor3.moveToFirst();
                intRef.element = cursor3.getInt(0);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.l("CardCaseDataOperationApi", 3, "[getMovableCountWithHealthCare]", r2);
        }
        kg8.c("CardCaseDataOperationApi", 3, new b(intRef, currentTimeMillis));
        return intRef.element;
    }

    public static boolean h() {
        s6o.b();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        boolean b2 = r8j.b(context, null, "sp_key_is_having_new_movable_card_case_data", false);
        nl.f("isHavingNewMovableData result = ", b2, "CardCaseDataOperationApi", null);
        return b2;
    }

    public static void i(boolean z) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.h(context, null, "sp_key_is_having_new_movable_card_case_data", z);
        kg8.e("CardCaseDataOperationApi", "setHavingNewMovableData isHavingNewMovableData = " + z, null);
    }
}
