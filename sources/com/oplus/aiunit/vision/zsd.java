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

/* compiled from: OcrBRComponent.kt */
@SourceDebugExtension({"SMAP\nOcrBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/OcrBRComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1855#2,2:97\n*S KotlinDebug\n*F\n+ 1 OcrBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/OcrBRComponent\n*L\n73#1:97,2\n*E\n"})
/* loaded from: classes9.dex */
public final class zsd extends nk1 {
    public final String c = "OcrBRComponent";
    public final String d = "/Gallery/Ocr/";
    public final int e = 15;
    public final String f = " SELECT  *  FROM ocr_pages ORDER BY _data";
    public final String g = "_data";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zsd(LinkedHashMap linkedHashMap) {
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
        atd atd = new atd();
        atd.e(cursor);
        if (atd.c(atd.d())) {
            return atd;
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
        context.getContentResolver().notifyChange(Uri.parse("content://com.oplus.gallery.database.provider.gallery/ocr_pages_v2"), null);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final LinkedHashMap t(String str, HashSet hashSet) {
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        Type type = new TypeToken<List<? extends atd>>() { // from class: com.oplus.gallery.phoneclonepage.br.ai.OcrBRComponent$parseDataList$listType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        List<atd> list = (List) ydb.d(str, type);
        kg8.b("OcrBRComponent", 3, "parseAIBRDataList " + this.d + ' ' + list.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (atd atd : list) {
            String d = atd.d();
            atd.f8536a = d;
            if (!TextUtils.isEmpty(d) && r(atd, hashSet)) {
                if (linkedHashMap.containsKey(atd.f8536a)) {
                    Object obj = linkedHashMap.get(atd.f8536a);
                    Intrinsics.checkNotNull(obj);
                    ((List) obj).add(atd);
                } else {
                    String str2 = atd.f8536a;
                    Intrinsics.checkNotNull(str2);
                    linkedHashMap.put(str2, CollectionsKt.mutableListOf(atd));
                }
            }
        }
        return linkedHashMap;
    }
}
