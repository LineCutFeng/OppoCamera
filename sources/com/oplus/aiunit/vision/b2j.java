package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;

/* compiled from: RestrictWatermarkMasterGuidePopDataHelper.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkMasterGuidePopDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkMasterGuidePopDataHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkMasterGuidePopDataHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,251:1\n1#2:252\n*E\n"})
/* loaded from: classes9.dex */
public final class b2j {

    /* renamed from: a  reason: collision with root package name */
    public static final b2j f2196a = new b2j();
    public static LinkedHashSet b;

    /* compiled from: RestrictWatermarkMasterGuidePopDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[queryEntity] failed! error: " + this.$it;
        }
    }

    public static ContentValues a(v1j v1j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("guide_pop_id", v1j.f11068a);
        contentValues.put("picture_url", v1j.b);
        contentValues.put("picture_md5", v1j.d);
        contentValues.put("picture_filepath", v1j.c);
        contentValues.put("title_text_id", v1j.e);
        contentValues.put("description_text_id", v1j.f);
        contentValues.put("confirm_text_id", v1j.g);
        contentValues.put("version", v1j.h);
        contentValues.put("has_shown", Integer.valueOf(v1j.i));
        return contentValues;
    }

    public static v1j b(String str) {
        Object obj;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(str, "guidePopId");
        String[] strArr = {str};
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 5;
            aVar.b = 3;
            aVar.g = "guide_pop_id = ? ";
            aVar.h = strArr;
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                ArrayList arrayList2 = new ArrayList();
                int columnIndex = cursor3.getColumnIndex("guide_pop_id");
                int columnIndex2 = cursor3.getColumnIndex("picture_url");
                int columnIndex3 = cursor3.getColumnIndex("picture_filepath");
                int columnIndex4 = cursor3.getColumnIndex("picture_md5");
                int columnIndex5 = cursor3.getColumnIndex("title_text_id");
                int columnIndex6 = cursor3.getColumnIndex("description_text_id");
                int columnIndex7 = cursor3.getColumnIndex("confirm_text_id");
                int columnIndex8 = cursor3.getColumnIndex("version");
                int columnIndex9 = cursor3.getColumnIndex("has_shown");
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(columnIndex);
                    String string2 = cursor3.getString(columnIndex2);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = cursor3.getString(columnIndex3);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String string4 = cursor3.getString(columnIndex4);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String string5 = cursor3.getString(columnIndex5);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    String string6 = cursor3.getString(columnIndex6);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    String string7 = cursor3.getString(columnIndex7);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    String string8 = cursor3.getString(columnIndex8);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    arrayList2.add(new v1j(string, string2, string3, string4, string5, string6, string7, string8, cursor3.getInt(columnIndex9), 512));
                    columnIndex = columnIndex;
                    columnIndex2 = columnIndex2;
                    columnIndex3 = columnIndex3;
                    columnIndex4 = columnIndex4;
                    columnIndex5 = columnIndex5;
                }
                CloseableKt.closeFinally(cursor2, null);
                arrayList = arrayList2;
            } else {
                arrayList = CollectionsKt.emptyList();
            }
            obj = Result.m99constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.s("RestrictWatermarkMasterGuidePopDataHelper", 3, null, new c2j(r1), 4);
        }
        List emptyList = CollectionsKt.emptyList();
        boolean r2 = Result.m105isFailureimpl(obj);
        List list = obj;
        if (r2) {
            list = emptyList;
        }
        return (v1j) CollectionsKt.firstOrNull((List<? extends Object>) ((List) list));
    }

    public static List c() {
        Object obj;
        ArrayList arrayList;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 5;
            aVar.b = 3;
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                ArrayList arrayList2 = new ArrayList();
                int columnIndex = cursor3.getColumnIndex("guide_pop_id");
                int columnIndex2 = cursor3.getColumnIndex("picture_url");
                int columnIndex3 = cursor3.getColumnIndex("picture_filepath");
                int columnIndex4 = cursor3.getColumnIndex("picture_md5");
                int columnIndex5 = cursor3.getColumnIndex("title_text_id");
                int columnIndex6 = cursor3.getColumnIndex("description_text_id");
                int columnIndex7 = cursor3.getColumnIndex("confirm_text_id");
                int columnIndex8 = cursor3.getColumnIndex("version");
                int columnIndex9 = cursor3.getColumnIndex("has_shown");
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(columnIndex);
                    String string2 = cursor3.getString(columnIndex2);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = cursor3.getString(columnIndex3);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String string4 = cursor3.getString(columnIndex4);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String string5 = cursor3.getString(columnIndex5);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    String string6 = cursor3.getString(columnIndex6);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    String string7 = cursor3.getString(columnIndex7);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    String string8 = cursor3.getString(columnIndex8);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    arrayList2.add(new v1j(string, string2, string3, string4, string5, string6, string7, string8, cursor3.getInt(columnIndex9), 512));
                    columnIndex = columnIndex;
                    columnIndex2 = columnIndex2;
                    columnIndex3 = columnIndex3;
                    columnIndex4 = columnIndex4;
                    columnIndex5 = columnIndex5;
                }
                CloseableKt.closeFinally(cursor2, null);
                arrayList = arrayList2;
            } else {
                arrayList = CollectionsKt.emptyList();
            }
            obj = Result.m99constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.s("RestrictWatermarkMasterGuidePopDataHelper", 3, null, new a(r1), 4);
        }
        List emptyList = CollectionsKt.emptyList();
        boolean r2 = Result.m105isFailureimpl(obj);
        List list = obj;
        if (r2) {
            list = emptyList;
        }
        return (List) list;
    }

    public static int d(b2j b2j, v1j v1j) {
        String str = "guide_pop_id == \"" + v1j.f11068a + Typography.quote;
        b2j.getClass();
        Intrinsics.checkNotNullParameter(v1j, Downloads.Impl.COLUMN_APP_DATA);
        Intrinsics.checkNotNullParameter(str, "where");
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 5;
        aVar.b = 3;
        aVar.g = str;
        aVar.f = new joi(v1j, 1);
        Integer a2 = new h6n(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        return a2.intValue();
    }
}
