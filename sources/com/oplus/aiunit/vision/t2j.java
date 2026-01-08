package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.tg2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: RestrictWatermarkMasterWordDataHelper.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkMasterWordDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkMasterWordDataHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkMasterWordDataHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n1#2:208\n*E\n"})
/* loaded from: classes9.dex */
public final class t2j {

    /* renamed from: a  reason: collision with root package name */
    public static final t2j f10193a = new t2j();

    /* compiled from: RestrictWatermarkMasterWordDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<String, Cursor> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final Cursor invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            t2j.f10193a.getClass();
            return t2j.e(new String[]{"lang_code", "lang_text"}, str, null, null);
        }
    }

    public static void a(p3j[] p3jArr) {
        Intrinsics.checkNotNullParameter(p3jArr, "entities");
        tg2.a aVar = new tg2.a();
        aVar.f6623a = 5;
        aVar.b = 8;
        aVar.f = new u8d(p3jArr, 1);
        new tg2(aVar).a();
    }

    public static void b(String str) {
        Intrinsics.checkNotNullParameter(str, "wordId");
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 5;
        aVar.b = 8;
        aVar.f = "word_id = ? ";
        aVar.g = new String[]{str};
        new ld5(aVar).a();
    }

    public static String c(String str) {
        Intrinsics.checkNotNullParameter(str, "wordId");
        String b = g1b.b(str, "word_id", "lang_code", "lang_text", a.INSTANCE);
        if (StringsKt.isBlank(b)) {
            return null;
        }
        return b;
    }

    public static Cursor e(String[] strArr, String str, String[] strArr2, String str2) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 5;
        aVar.b = 8;
        aVar.f = strArr;
        aVar.k = str2;
        aVar.g = str;
        aVar.h = strArr2;
        aVar.m = new e93();
        return (Cursor) qci.a(aVar);
    }

    public static List f(t2j t2j, String str, String[] strArr, int i) {
        Object obj;
        ArrayList arrayList;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            strArr = null;
        }
        t2j.getClass();
        try {
            Result.Companion companion = Result.Companion;
            Cursor e = e(null, str, strArr, null);
            if (e != null) {
                Cursor cursor = e;
                Cursor cursor2 = cursor;
                ArrayList arrayList2 = new ArrayList();
                int columnIndex = cursor2.getColumnIndex("word_id");
                int columnIndex2 = cursor2.getColumnIndex("lang_code");
                int columnIndex3 = cursor2.getColumnIndex("lang_text");
                while (cursor2.moveToNext()) {
                    String string = cursor2.getString(columnIndex);
                    String string2 = cursor2.getString(columnIndex2);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = cursor2.getString(columnIndex3);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    arrayList2.add(new p3j(string, string2, string3));
                }
                CloseableKt.closeFinally(cursor, null);
                arrayList = arrayList2;
            } else {
                arrayList = CollectionsKt.emptyList();
            }
            obj = Result.m99constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            kg8.s("RestrictWatermarkMasterWordDataHelper", 3, null, new u2j(r9), 4);
        }
        List emptyList = CollectionsKt.emptyList();
        boolean r10 = Result.m105isFailureimpl(obj);
        List list = obj;
        if (r10) {
            list = emptyList;
        }
        return (List) list;
    }

    public final List<p3j> d(String str) {
        Intrinsics.checkNotNullParameter(str, "wordId");
        return f(this, "word_id = ? ", new String[]{str}, 4);
    }
}
