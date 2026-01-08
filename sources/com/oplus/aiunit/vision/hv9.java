package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HealthBRComponent.kt */
@SourceDebugExtension({"SMAP\nHealthBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/HealthBRComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1855#2,2:102\n*S KotlinDebug\n*F\n+ 1 HealthBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/HealthBRComponent\n*L\n69#1:102,2\n*E\n"})
/* loaded from: classes9.dex */
public final class hv9 extends nk1 {
    public final String c = "HealthBRComponent";
    public final String d = "/Gallery/Health/";
    public final int e = 53;
    public final String f = " SELECT  *  FROM scan_health ORDER BY _data";
    public final String g = "_data";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hv9(LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        Intrinsics.checkNotNullParameter(linkedHashMap, "existFileMap");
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
        iv9 iv9 = new iv9();
        iv9.e(cursor);
        if (iv9.c(iv9.d())) {
            return iv9;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String k() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String l() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final int m() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String n() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void s() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getContentResolver().notifyChange(Uri.parse("content://com.oplus.gallery.database.provider.gallery/scan_health"), null);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final LinkedHashMap t(String str, HashSet hashSet) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        Type type = new TypeToken<List<? extends iv9>>() { // from class: com.oplus.gallery.phoneclonepage.br.ai.HealthBRComponent$parseDataList$listType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        List<iv9> list = (List) ydb.d(str, type);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            for (iv9 iv9 : list) {
                String d = iv9.d();
                iv9.f8536a = d;
                if (!TextUtils.isEmpty(d) && r(iv9, hashSet)) {
                    if (linkedHashMap.containsKey(iv9.f8536a)) {
                        List list2 = (List) linkedHashMap.get(iv9.f8536a);
                        if (list2 != null) {
                            list2.add(iv9);
                        }
                    } else {
                        String str2 = iv9.f8536a;
                        if (str2 != null) {
                            linkedHashMap.put(str2, CollectionsKt.mutableListOf(iv9));
                        }
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("parseDataList ");
        sb.append(this.d);
        sb.append(' ');
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append("->");
        sb.append(linkedHashMap.size());
        kg8.b("HealthBRComponent", 3, sb.toString());
        return linkedHashMap;
    }
}
