package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MemorySetMapBRComponent.kt */
@SourceDebugExtension({"SMAP\nMemorySetMapBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemorySetMapBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/MemorySetMapBRComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n1855#2,2:117\n*S KotlinDebug\n*F\n+ 1 MemorySetMapBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/MemorySetMapBRComponent\n*L\n77#1:117,2\n*E\n"})
/* loaded from: classes9.dex */
public final class lwc extends nk1 {
    public final HashMap<Long, Long> c;
    public final String d = "MemorySetMapBRComponent";
    public final String e = "/Gallery/MemorySetMaps/";
    public final int f = 4;
    public final String g = " SELECT  *  FROM 4 WHERE is_recycled = 0 ";
    public final String h = "_data";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lwc(HashMap<Long, Long> hashMap, Map<String, Boolean> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "existFileMap");
        this.c = hashMap;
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
        mwc mwc = new mwc();
        mwc.f(cursor);
        if (mwc.c(mwc.d())) {
            return mwc;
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
    public final void s() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getContentResolver().notifyChange(mt8.a(), null);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final LinkedHashMap t(String str, HashSet hashSet) {
        Long l;
        Integer num;
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        Type type = new TypeToken<List<? extends mwc>>() { // from class: com.oplus.gallery.phoneclonepage.br.ai.MemorySetMapBRComponent$parseDataList$listType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        List<mwc> list = (List) ydb.d(str, type);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer num2 = null;
        if (list != null) {
            for (mwc mwc : list) {
                HashMap<Long, Long> hashMap = this.c;
                if (hashMap != null) {
                    Integer e = mwc.e();
                    if (e != null) {
                        l = Long.valueOf((long) e.intValue());
                    } else {
                        l = null;
                    }
                    if (hashMap.containsKey(l)) {
                        Long l2 = hashMap.get(l);
                        if (l2 != null) {
                            num = Integer.valueOf((int) l2.longValue());
                        } else {
                            num = null;
                        }
                        mwc.g(num);
                    }
                }
                String d = mwc.d();
                mwc.f8536a = d;
                if (!TextUtils.isEmpty(d) && r(mwc, hashSet)) {
                    if (linkedHashMap.containsKey(mwc.f8536a)) {
                        Object obj = linkedHashMap.get(mwc.f8536a);
                        Intrinsics.checkNotNull(obj);
                        ((List) obj).add(mwc);
                    } else {
                        String str2 = mwc.f8536a;
                        Intrinsics.checkNotNull(str2);
                        linkedHashMap.put(str2, CollectionsKt.mutableListOf(mwc));
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("parseDataList ");
        if (list != null) {
            num2 = Integer.valueOf(list.size());
        }
        sb.append(num2);
        sb.append("->");
        sb.append(linkedHashMap.size());
        kg8.b("MemorySetMapBRComponent", 3, sb.toString());
        return linkedHashMap;
    }
}
