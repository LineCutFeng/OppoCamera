package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SeniorMediaBRComponent.kt */
@SourceDebugExtension({"SMAP\nSeniorMediaBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeniorMediaBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/SeniorMediaBRComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1855#2,2:116\n*S KotlinDebug\n*F\n+ 1 SeniorMediaBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/SeniorMediaBRComponent\n*L\n84#1:116,2\n*E\n"})
/* loaded from: classes9.dex */
public final class swj extends nk1 {
    public final String c = "SeniorBRComponent";
    public final String d = "/Gallery/SeniorMedia/";
    public final int e = 24;
    public final String f = " SELECT  *  FROM 24 ORDER BY _data";
    public final String g = "_data";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public swj(LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        Intrinsics.checkNotNullParameter(linkedHashMap, "existFileMap");
        Intrinsics.checkNotNullExpressionValue(" SELECT  *  FROM 24 ORDER BY _data", "toString(...)");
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
        rwj rwj = new rwj();
        rwj.e(cursor);
        if (rwj.c(rwj.d())) {
            return rwj;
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
        context.getContentResolver().notifyChange(Uri.parse("content://com.oplus.gallery.database.provider.gallery/senior_media"), null);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final LinkedHashMap t(String str, HashSet hashSet) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        Type type = new TypeToken<List<? extends rwj>>() { // from class: com.oplus.gallery.phoneclonepage.br.ai.SeniorMediaBRComponent$parseDataList$listType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        List<rwj> list = (List) ydb.d(str, type);
        kg8.b("SeniorBRComponent", 3, "parseDataList " + this.d + ' ' + list.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (rwj rwj : list) {
            String d = rwj.d();
            rwj.f8536a = d;
            if (d == null || d.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z && r(rwj, hashSet)) {
                if (linkedHashMap.containsKey(rwj.f8536a)) {
                    List list2 = (List) linkedHashMap.get(rwj.f8536a);
                    if (list2 != null) {
                        list2.add(rwj);
                    }
                } else {
                    String str2 = rwj.f8536a;
                    if (str2 != null) {
                        linkedHashMap.put(str2, CollectionsKt.mutableListOf(rwj));
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
