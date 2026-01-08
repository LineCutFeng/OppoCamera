package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LabelBRComponent.kt */
@SourceDebugExtension({"SMAP\nLabelBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/LabelBRComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1855#2,2:95\n*S KotlinDebug\n*F\n+ 1 LabelBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/LabelBRComponent\n*L\n70#1:95,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ghb extends nk1 {
    public final String c = "LabelBRComponent";
    public final String d = "/Gallery/Labels/";
    public final int e = 10;
    public final String f = " SELECT  *  FROM scan_label ORDER BY _data";
    public final String g = "_data";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ghb(LinkedHashMap linkedHashMap) {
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
        hhb hhb = new hhb();
        hhb.e(cursor);
        if (hhb.c(hhb.d())) {
            return hhb;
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
        context.getContentResolver().notifyChange(qt8.a(), null);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final LinkedHashMap t(String str, HashSet hashSet) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        Type type = new TypeToken<List<? extends hhb>>() { // from class: com.oplus.gallery.phoneclonepage.br.ai.LabelBRComponent$parseDataList$listType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        List<hhb> list = (List) ydb.d(str, type);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            for (hhb hhb : list) {
                String d = hhb.d();
                hhb.f8536a = d;
                if (!TextUtils.isEmpty(d) && r(hhb, hashSet)) {
                    if (linkedHashMap.containsKey(hhb.f8536a)) {
                        Object obj = linkedHashMap.get(hhb.f8536a);
                        Intrinsics.checkNotNull(obj);
                        ((List) obj).add(hhb);
                    } else {
                        String str2 = hhb.f8536a;
                        Intrinsics.checkNotNull(str2);
                        linkedHashMap.put(str2, CollectionsKt.mutableListOf(hhb));
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("parseAIBRDataList ");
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
        kg8.b("LabelBRComponent", 3, sb.toString());
        return linkedHashMap;
    }
}
