package com.oplus.gallery.phoneclonepage.br.ai;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kt8;
import com.oplus.aiunit.vision.kwc;
import com.oplus.aiunit.vision.lwc;
import com.oplus.aiunit.vision.nk1;
import com.oplus.aiunit.vision.oc7;
import com.oplus.aiunit.vision.oz1;
import com.oplus.aiunit.vision.pk1;
import com.oplus.aiunit.vision.v8n;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.zt4;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* compiled from: MemorySetBRComponent.kt */
@SourceDebugExtension({"SMAP\nMemorySetBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemorySetBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/MemorySetBRComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,174:1\n1855#2,2:175\n*S KotlinDebug\n*F\n+ 1 MemorySetBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/MemorySetBRComponent\n*L\n112#1:175,2\n*E\n"})
/* loaded from: classes9.dex */
public final class MemorySetBRComponent extends nk1 {
    public final String c = "MemorySetBRComponent";
    public final HashMap<Long, Long> d = new HashMap<>();
    public final String e = "/Gallery/MemorySets/";
    public final int f = 3;
    public final String g = " SELECT  *  FROM 3 ORDER BY name";
    public final String h = "taken";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MemorySetBRComponent(LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        Intrinsics.checkNotNullParameter(linkedHashMap, "existFileMap");
    }

    @Override // com.oplus.aiunit.vision.nk1, com.oplus.aiunit.vision.i4a
    public final String a(Context context, AbstractPlugin abstractPlugin, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        super.a(context, abstractPlugin, str);
        return new lwc(null, this.f7624a).a(context, abstractPlugin, str);
    }

    @Override // com.oplus.aiunit.vision.nk1, com.oplus.aiunit.vision.i4a
    public final String b(Context context, AbstractPlugin abstractPlugin, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        super.b(context, abstractPlugin, str);
        return new lwc(null, this.f7624a).b(context, abstractPlugin, str);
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
        kwc kwc = new kwc();
        kwc.f(cursor);
        return kwc;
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
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void o(String str, HashSet<String> hashSet) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        long currentTimeMillis = System.currentTimeMillis();
        Type type = new TypeToken<List<? extends kwc>>() { // from class: com.oplus.gallery.phoneclonepage.br.ai.MemorySetBRComponent$insertToLocalDBByJSONArray$listType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        List<kwc> list = (List) ydb.d(str, type);
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (kwc kwc : list) {
                Long e = kwc.e();
                if (e != null) {
                    str2 = e.toString();
                } else {
                    str2 = null;
                }
                kwc.f8536a = str2;
                if (r(kwc, hashSet)) {
                    arrayList.add(kwc);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            v(arrayList);
        }
        v8n v8n = v8n.f11143a;
        int size = arrayList.size();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_memoryset_count", size);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        v8n.C(1, "MemorySetBRComponent", jSONObject2, true);
        StringBuilder sb = new StringBuilder("insertToLocalDBByJSONArray ");
        sb.append(arrayList.size());
        sb.append(' ');
        kg8 kg8 = kg8.f6299a;
        d61.b(currentTimeMillis, sb, "MemorySetBRComponent", 3);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final boolean r(pk1 pk1, Set<String> set) {
        Intrinsics.checkNotNullParameter(pk1, "baseAIBRData");
        Intrinsics.checkNotNullParameter(set, "existSet");
        if (TextUtils.isEmpty(pk1.f8536a) || CollectionsKt.contains(set, pk1.f8536a)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void s() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getContentResolver().notifyChange(kt8.a(), null);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final LinkedHashMap t(String str, HashSet hashSet) {
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        return new LinkedHashMap();
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void u(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        HashMap<Long, Long> hashMap = this.d;
        hashMap.clear();
        super.u(context, str);
        new lwc(hashMap, this.f7624a).u(context, str);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final oz1[] v(List<? extends pk1> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        oz1[] v = super.v(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.phoneclonepage.br.bean.MemorySetBRData");
            Long d = ((kwc) obj).d();
            long i2 = oc7.i(v[i].f8278a);
            if (d != null) {
                d.longValue();
                this.d.put(d, Long.valueOf(i2));
            }
        }
        return v;
    }
}
