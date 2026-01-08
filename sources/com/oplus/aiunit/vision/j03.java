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

/* compiled from: CaptionBRComponent.kt */
@SourceDebugExtension({"SMAP\nCaptionBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/CaptionBRComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1855#2,2:111\n*S KotlinDebug\n*F\n+ 1 CaptionBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/CaptionBRComponent\n*L\n71#1:111,2\n*E\n"})
/* loaded from: classes9.dex */
public final class j03 extends nk1 {
    public final String c = "CaptionBRComponent";
    public final String d = "/Gallery/Caption/";
    public final int e = 52;
    public final String f = " SELECT  *  FROM 52 ORDER BY _data";
    public final String g = "_data";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j03(LinkedHashMap linkedHashMap) {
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
        l03 l03 = new l03();
        l03.e(cursor);
        if (l03.c(l03.d())) {
            return l03;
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
    public final boolean q() {
        return bq4.e("feature_is_support_caption", false, 6);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void s() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getContentResolver().notifyChange(Uri.parse("content://com.oplus.gallery.database.provider.gallery/scan_caption"), null);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final LinkedHashMap t(String str, HashSet hashSet) {
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        Type type = new TypeToken<List<? extends l03>>() { // from class: com.oplus.gallery.phoneclonepage.br.ai.CaptionBRComponent$parseDataList$listType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        List<l03> list = (List) ydb.d(str, type);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            for (l03 l03 : list) {
                String d = l03.d();
                l03.f8536a = d;
                if (!TextUtils.isEmpty(d) && r(l03, hashSet)) {
                    if (linkedHashMap.containsKey(l03.f8536a)) {
                        List list2 = (List) linkedHashMap.get(l03.f8536a);
                        if (list2 != null) {
                            list2.add(l03);
                        }
                    } else {
                        String str2 = l03.f8536a;
                        if (str2 != null) {
                            linkedHashMap.put(str2, CollectionsKt.mutableListOf(l03));
                        }
                    }
                }
            }
        }
        kg8.c("CaptionBRComponent", 3, new i03(this, list, linkedHashMap));
        return linkedHashMap;
    }
}
