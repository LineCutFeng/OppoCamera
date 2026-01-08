package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.x2b;
import java.util.ArrayList;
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

/* compiled from: RestrictWatermarkMasterStyleDataHelper.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkMasterStyleDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkMasterStyleDataHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkMasterStyleDataHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
/* loaded from: classes9.dex */
public final class n2j {

    /* renamed from: a  reason: collision with root package name */
    public static final n2j f7416a = new n2j();

    /* compiled from: RestrictWatermarkMasterStyleDataHelper.kt */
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

    public static ContentValues a(p2j p2j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(MapBundleKey.MapObjKey.OBJ_STYLE_ID, p2j.f8324a);
        contentValues.put("intro_title_text_id", p2j.b);
        contentValues.put("intro_description_text_id", p2j.c);
        contentValues.put("intro_description_text_id_1", p2j.d);
        contentValues.put("intro_description_text_id_2", p2j.e);
        contentValues.put("json_url", p2j.f);
        contentValues.put("json_filepath", p2j.h);
        contentValues.put("json_md5", p2j.g);
        contentValues.put("belong_to_series_id", p2j.i);
        contentValues.put("version", p2j.j);
        contentValues.put("can_show", Integer.valueOf(p2j.k));
        return contentValues;
    }

    public static void b(p2j p2j) {
        Intrinsics.checkNotNullParameter(p2j, Downloads.Impl.COLUMN_APP_DATA);
        if (p2j.f8324a != null) {
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 5;
            aVar.b = 4;
            aVar.f = new fr8(p2j, 1);
            q15.c(aVar);
        }
    }

    public static List c() {
        Object obj;
        ArrayList arrayList;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 5;
            aVar.b = 4;
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                ArrayList arrayList2 = new ArrayList();
                int columnIndex = cursor3.getColumnIndex(MapBundleKey.MapObjKey.OBJ_STYLE_ID);
                int columnIndex2 = cursor3.getColumnIndex("intro_title_text_id");
                int columnIndex3 = cursor3.getColumnIndex("intro_description_text_id");
                int columnIndex4 = cursor3.getColumnIndex("intro_description_text_id_1");
                int columnIndex5 = cursor3.getColumnIndex("intro_description_text_id_2");
                int columnIndex6 = cursor3.getColumnIndex("json_url");
                int columnIndex7 = cursor3.getColumnIndex("json_filepath");
                int columnIndex8 = cursor3.getColumnIndex("json_md5");
                int columnIndex9 = cursor3.getColumnIndex("belong_to_series_id");
                int columnIndex10 = cursor3.getColumnIndex("version");
                int columnIndex11 = cursor3.getColumnIndex("can_show");
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(columnIndex);
                    String string2 = cursor3.getString(columnIndex2);
                    String string3 = cursor3.getString(columnIndex3);
                    String string4 = cursor3.getString(columnIndex4);
                    String string5 = cursor3.getString(columnIndex5);
                    String string6 = cursor3.getString(columnIndex6);
                    String string7 = cursor3.getString(columnIndex7);
                    String string8 = cursor3.getString(columnIndex8);
                    String string9 = cursor3.getString(columnIndex9);
                    String string10 = cursor3.getString(columnIndex10);
                    int i = cursor3.getInt(columnIndex11);
                    Intrinsics.checkNotNull(string2);
                    Intrinsics.checkNotNull(string3);
                    Intrinsics.checkNotNull(string4);
                    Intrinsics.checkNotNull(string5);
                    Intrinsics.checkNotNull(string6);
                    Intrinsics.checkNotNull(string8);
                    Intrinsics.checkNotNull(string7);
                    Intrinsics.checkNotNull(string9);
                    Intrinsics.checkNotNull(string10);
                    arrayList2.add(new p2j(i, string, string2, string3, string4, string5, string6, string8, string7, string9, string10));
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
            kg8.s("WatermarkMasterResourceDataHelper", 3, null, new a(r1), 4);
        }
        List emptyList = CollectionsKt.emptyList();
        boolean r2 = Result.m105isFailureimpl(obj);
        List list = obj;
        if (r2) {
            list = emptyList;
        }
        return (List) list;
    }

    public static List d(n2j n2j, String[] strArr) {
        Object obj;
        ArrayList arrayList;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        n2j.getClass();
        Intrinsics.checkNotNullParameter("style_id = ? ", "where");
        Intrinsics.checkNotNullParameter(strArr, "whereArgs");
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 5;
            aVar.b = 4;
            aVar.g = "style_id = ? ";
            aVar.h = strArr;
            aVar.m = new e93();
            aVar.k = MapBundleKey.MapObjKey.OBJ_STYLE_ID;
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                ArrayList arrayList2 = new ArrayList();
                int columnIndex = cursor3.getColumnIndex(MapBundleKey.MapObjKey.OBJ_STYLE_ID);
                int columnIndex2 = cursor3.getColumnIndex("intro_title_text_id");
                int columnIndex3 = cursor3.getColumnIndex("intro_description_text_id");
                int columnIndex4 = cursor3.getColumnIndex("intro_description_text_id_1");
                int columnIndex5 = cursor3.getColumnIndex("intro_description_text_id_2");
                int columnIndex6 = cursor3.getColumnIndex("json_url");
                int columnIndex7 = cursor3.getColumnIndex("json_filepath");
                int columnIndex8 = cursor3.getColumnIndex("json_md5");
                int columnIndex9 = cursor3.getColumnIndex("belong_to_series_id");
                int columnIndex10 = cursor3.getColumnIndex("version");
                int columnIndex11 = cursor3.getColumnIndex("can_show");
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(columnIndex);
                    if (string == null) {
                        str = "";
                    } else {
                        Intrinsics.checkNotNull(string);
                        str = string;
                    }
                    String string2 = cursor3.getString(columnIndex2);
                    if (string2 == null) {
                        str2 = "";
                    } else {
                        Intrinsics.checkNotNull(string2);
                        str2 = string2;
                    }
                    String string3 = cursor3.getString(columnIndex3);
                    if (string3 == null) {
                        str3 = "";
                    } else {
                        Intrinsics.checkNotNull(string3);
                        str3 = string3;
                    }
                    String string4 = cursor3.getString(columnIndex4);
                    if (string4 == null) {
                        str4 = "";
                    } else {
                        Intrinsics.checkNotNull(string4);
                        str4 = string4;
                    }
                    String string5 = cursor3.getString(columnIndex5);
                    if (string5 == null) {
                        str5 = "";
                    } else {
                        Intrinsics.checkNotNull(string5);
                        str5 = string5;
                    }
                    String string6 = cursor3.getString(columnIndex6);
                    if (string6 == null) {
                        str6 = "";
                    } else {
                        Intrinsics.checkNotNull(string6);
                        str6 = string6;
                    }
                    String string7 = cursor3.getString(columnIndex7);
                    if (string7 == null) {
                        str7 = "";
                    } else {
                        Intrinsics.checkNotNull(string7);
                        str7 = string7;
                    }
                    String string8 = cursor3.getString(columnIndex8);
                    if (string8 == null) {
                        str8 = "";
                    } else {
                        Intrinsics.checkNotNull(string8);
                        str8 = string8;
                    }
                    String string9 = cursor3.getString(columnIndex9);
                    if (string9 == null) {
                        str9 = "";
                    } else {
                        Intrinsics.checkNotNull(string9);
                        str9 = string9;
                    }
                    String string10 = cursor3.getString(columnIndex10);
                    if (string10 == null) {
                        str10 = "";
                    } else {
                        Intrinsics.checkNotNull(string10);
                        str10 = string10;
                    }
                    arrayList2.add(new p2j(cursor3.getInt(columnIndex11), str, str2, str3, str4, str5, str6, str8, str7, str9, str10));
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
            kg8.s("WatermarkMasterResourceDataHelper", 3, null, new o2j(r1), 4);
        }
        List emptyList = CollectionsKt.emptyList();
        boolean r2 = Result.m105isFailureimpl(obj);
        List list = obj;
        if (r2) {
            list = emptyList;
        }
        return (List) list;
    }

    public static int g(String str, p2j p2j) {
        Intrinsics.checkNotNullParameter(p2j, Downloads.Impl.COLUMN_APP_DATA);
        Intrinsics.checkNotNullParameter(str, "where");
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 5;
        aVar.b = 4;
        aVar.g = str;
        aVar.f = new s7a() { // from class: com.oplus.aiunit.vision.l2j
            @Override // com.oplus.aiunit.vision.s7a
            public final Object convert(Object obj) {
                Void r1 = (Void) obj;
                p2j p2j2 = p2j.this;
                Intrinsics.checkNotNullParameter(p2j2, "$entity");
                n2j.f7416a.getClass();
                return n2j.a(p2j2);
            }
        };
        Integer a2 = new h6n(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        return a2.intValue();
    }

    public static void h(n2j n2j, p2j p2j) {
        n2j.getClass();
        g("style_id == \"" + p2j.f8324a + Typography.quote, p2j);
    }

    public final List<p2j> e(String str) {
        Intrinsics.checkNotNullParameter(str, "styleId");
        return d(this, new String[]{str});
    }

    public final p2j f(String str) {
        Intrinsics.checkNotNullParameter(str, "styleId");
        return (p2j) CollectionsKt.firstOrNull((List<? extends Object>) d(this, new String[]{str}));
    }
}
