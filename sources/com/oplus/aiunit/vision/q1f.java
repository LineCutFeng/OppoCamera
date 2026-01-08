package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.gfi;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.StringJoiner;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PersonPetGroupBRComponent.kt */
@SourceDebugExtension({"SMAP\nPersonPetGroupBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/PersonPetGroupBRComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,186:1\n1855#2,2:187\n1855#2,2:189\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 PersonPetGroupBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/PersonPetGroupBRComponent\n*L\n122#1:187,2\n126#1:189,2\n157#1:191,2\n*E\n"})
/* loaded from: classes9.dex */
public final class q1f extends nk1 {
    public int c;
    public final String d = "PersonPetGroupBRComponent";
    public final String e = "/Gallery/PersonPetGroup/";
    public final int f = 47;
    public final String g = " SELECT  *  FROM 47 ORDER BY _data";
    public final String h = "_data";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q1f(LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        Intrinsics.checkNotNullParameter(linkedHashMap, "existFileMap");
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String g() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final pk1 i(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        r1f r1f = new r1f();
        r1f.h(cursor);
        if (r1f.c(r1f.d())) {
            return r1f;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String k() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String l() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final int m() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String n() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final boolean r(pk1 pk1, Set<String> set) {
        List<String> list;
        Intrinsics.checkNotNullParameter(pk1, "baseAIBRData");
        Intrinsics.checkNotNullParameter(set, "existSet");
        int i = 0;
        if (!super.r(pk1, set)) {
            return false;
        }
        r1f r1f = (r1f) pk1;
        String f = r1f.f();
        List<String> list2 = null;
        if (f != null) {
            list = StringsKt__StringsKt.split$default(f, new String[]{","}, false, 0, 6, (Object) null);
        } else {
            list = null;
        }
        String g = r1f.g();
        if (g != null) {
            list2 = StringsKt__StringsKt.split$default(g, new String[]{","}, false, 0, 6, (Object) null);
        }
        StringJoiner stringJoiner = new StringJoiner(",");
        StringJoiner stringJoiner2 = new StringJoiner(",");
        if (list != null) {
            for (String str : list) {
                String str2 = ym7.j.getValue().get(str);
                if (str2 != null) {
                    str = str2;
                }
                stringJoiner.add(str);
            }
        }
        if (list2 != null) {
            for (String str3 : list2) {
                String str4 = q3f.j.getValue().get(str3);
                if (str4 != null) {
                    str3 = str4;
                }
                stringJoiner2.add(str3);
            }
        }
        r1f.j(stringJoiner.toString());
        r1f.k(stringJoiner2.toString());
        if (this.c <= 0) {
            return true;
        }
        Integer e = r1f.e();
        if (e != null) {
            i = e.intValue();
        }
        r1f.i(Integer.valueOf(i + this.c));
        return true;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void s() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getContentResolver().notifyChange(Uri.parse("content://com.oplus.gallery.database.provider.gallery/person_pet_group"), null);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final LinkedHashMap t(String str, HashSet hashSet) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!bq4.e("feature_is_support_pet_classify", false, 6)) {
            ym7.j.getValue().clear();
            q3f.j.getValue().clear();
            return linkedHashMap;
        }
        Type type = new TypeToken<List<? extends r1f>>() { // from class: com.oplus.gallery.phoneclonepage.br.ai.PersonPetGroupBRComponent$parseDataList$listType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        List<r1f> list = (List) ydb.d(str, type);
        if (list != null) {
            for (r1f r1f : list) {
                String d = r1f.d();
                r1f.f8536a = d;
                if (!TextUtils.isEmpty(d) && r(r1f, hashSet)) {
                    if (linkedHashMap.containsKey(r1f.f8536a)) {
                        List list2 = (List) linkedHashMap.get(r1f.f8536a);
                        if (list2 != null) {
                            list2.add(r1f);
                        }
                    } else {
                        String str2 = r1f.f8536a;
                        if (str2 != null) {
                            linkedHashMap.put(str2, CollectionsKt.mutableListOf(r1f));
                        }
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("parseDataList ");
        sb.append(this.e);
        sb.append(' ');
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append("->");
        sb.append(linkedHashMap.size());
        kg8.b("PersonPetGroupBRComponent", 3, sb.toString());
        ym7.j.getValue().clear();
        q3f.j.getValue().clear();
        return linkedHashMap;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void u(Context context, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 47;
            aVar.f = nk1.f(47, "merge_group_id");
            aVar.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar).a();
            Unit unit = null;
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("merge_group_id");
                while (cursor3.moveToNext()) {
                    int i = cursor3.getInt(columnIndex);
                    if (i > this.c) {
                        this.c = i;
                    }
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
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.H("PersonPetGroupBRComponent", 3, new o1f(r0));
        }
        kg8.c("PersonPetGroupBRComponent", 3, new p1f(this));
        super.u(context, str);
    }
}
