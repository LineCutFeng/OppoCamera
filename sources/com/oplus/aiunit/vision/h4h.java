package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PickedBRComponent.kt */
@SourceDebugExtension({"SMAP\nPickedBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/PickedBRComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,226:1\n1855#2,2:227\n*S KotlinDebug\n*F\n+ 1 PickedBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/PickedBRComponent\n*L\n106#1:227,2\n*E\n"})
/* loaded from: classes9.dex */
public final class h4h extends nk1 {
    public static final String[] h = {"_data", "quality_version", "crop_rect_version"};
    public final String c = "PickedBRComponent";
    public final String d = "/Gallery/Picked/";
    public final String e = " SELECT  *  FROM 0 ORDER BY _data";
    public final String f = "_data";
    public final boolean g = true;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h4h(LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        Intrinsics.checkNotNullParameter(linkedHashMap, "existFileMap");
        Intrinsics.checkNotNullExpressionValue(" SELECT  *  FROM 0 ORDER BY _data", "toString(...)");
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String g() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final pk1 i(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        i4h i4h = new i4h();
        i4h.f(cursor);
        if (i4h.c(i4h.e())) {
            return i4h;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String k() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String l() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final int m() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String n() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final boolean p() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void s() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getContentResolver().notifyChange(jt8.f6042a, null);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final LinkedHashMap t(String str, HashSet hashSet) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        Type type = new TypeToken<List<? extends i4h>>() { // from class: com.oplus.gallery.phoneclonepage.br.ai.PickedBRComponent$parseDataList$listType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        List<i4h> list = (List) ydb.d(str, type);
        kg8.b("PickedBRComponent", 3, "parseDataList " + this.d + ' ' + list.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (i4h i4h : list) {
            String e = i4h.e();
            i4h.f8536a = e;
            if (e == null || e.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (linkedHashMap.containsKey(i4h.f8536a)) {
                    List list2 = (List) linkedHashMap.get(i4h.f8536a);
                    if (list2 != null) {
                        list2.add(i4h);
                    }
                } else {
                    String str2 = i4h.f8536a;
                    if (str2 != null) {
                        linkedHashMap.put(str2, CollectionsKt.mutableListOf(i4h));
                    }
                }
            }
        }
        return linkedHashMap;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final oz1[] v(List<? extends pk1> list) {
        Object obj;
        i4h i4h;
        ContentValues contentValues;
        Unit unit;
        String str = this.f;
        ArrayList a2 = k90.a(list, "list");
        HashMap hashMap = new HashMap();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        StringBuilder sb = new StringBuilder(" SELECT DISTINCT ");
        Integer num = null;
        sb.append((CharSequence) m65.P(null, h));
        sb.append(" FROM 0 WHERE (quality_version IS NULL OR quality_version <= 0 OR crop_rect_version IS NULL OR crop_rect_version <= 0) ORDER BY _data");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        aVar.f = sb2;
        aVar.g = null;
        aVar.h = new e93();
        gfi gfi = new gfi(aVar);
        try {
            Result.Companion companion = Result.Companion;
            Cursor cursor = (Cursor) j35.b.d(gfi);
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(cursor3.getColumnIndex(str));
                    i4h i4h2 = new i4h();
                    i4h2.g(cursor3);
                    Intrinsics.checkNotNull(string);
                    hashMap.put(string, i4h2);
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
            kg8.G(3, "PickedBRComponent", "getExitMainValueMap, Exception = " + r3);
        }
        for (pk1 pk1 : list) {
            if (pk1 instanceof i4h) {
                i4h = (i4h) pk1;
            } else {
                i4h = null;
            }
            if (i4h != null) {
                contentValues = i4h.d(hashMap);
            } else {
                contentValues = null;
            }
            h6n.a aVar2 = new h6n.a();
            aVar2.f6623a = 0;
            aVar2.e.put("no-notify", "1");
            aVar2.b = 0;
            aVar2.g = eq.a(str, " = ? ");
            aVar2.h = new String[]{pk1.f8536a};
            aVar2.f = new g4h(contentValues, 0);
            h6n h6n = new h6n(aVar2);
            Intrinsics.checkNotNull(h6n);
            a2.add(h6n);
        }
        nz1.a aVar3 = new nz1.a();
        aVar3.f6623a = 0;
        aVar3.b(a2);
        oz1[] a3 = new nz1(aVar3).a();
        s();
        StringBuilder sb3 = new StringBuilder("updateToLocalDB  brFolder = ");
        sb3.append(this.d);
        sb3.append(" operations.size:");
        sb3.append(a2.size());
        sb3.append(" results.size:");
        if (a3 != null) {
            num = Integer.valueOf(a3.length);
        }
        sb3.append(num);
        kg8.b("PickedBRComponent", 3, sb3.toString());
        Intrinsics.checkNotNull(a3);
        return a3;
    }
}
