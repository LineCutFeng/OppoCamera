package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.tg2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: WidgetBackupRestore.kt */
@SourceDebugExtension({"SMAP\nWidgetBackupRestore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetBackupRestore.kt\ncom/oplus/gallery/widgetpage/br/WidgetBackupRestore\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n215#2,2:309\n215#2,2:311\n1855#3,2:313\n1855#3:317\n1856#3:319\n1855#3,2:322\n766#3:324\n857#3,2:325\n37#4,2:315\n37#4,2:320\n37#4,2:327\n37#4,2:329\n1#5:318\n*S KotlinDebug\n*F\n+ 1 WidgetBackupRestore.kt\ncom/oplus/gallery/widgetpage/br/WidgetBackupRestore\n*L\n136#1:309,2\n211#1:311,2\n265#1:313,2\n285#1:317\n285#1:319\n289#1:322,2\n294#1:324\n294#1:325,2\n283#1:315,2\n289#1:320,2\n162#1:327,2\n228#1:329,2\n*E\n"})
/* loaded from: classes11.dex */
public final class a2o {
    public static void a(JSONArray jSONArray) {
        List list;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            ContentValues contentValues = new ContentValues();
            contentValues.put("_data", jSONObject.getString("_data"));
            contentValues.put("display_list_id", jSONObject.getString("display_list_id"));
            contentValues.put("invalid", Integer.valueOf(jSONObject.getInt("invalid")));
            ((List) linkedHashMap.computeIfAbsent(contentValues.getAsString("display_list_id"), new vcc(z1o.INSTANCE, 1))).add(contentValues);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            if (Intrinsics.areEqual(str, "recommended")) {
                arrayList.addAll(list2);
            } else {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 26;
                aVar.f = new String[]{"_data"};
                aVar.g = "display_list_id = ?";
                aVar.h = new String[]{str};
                aVar.m = new vv7();
                Set set = CollectionsKt.toSet((Iterable) loi.a(aVar, "exec(...)"));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                List<ContentValues> list3 = list2;
                for (ContentValues contentValues2 : list3) {
                    String asString = contentValues2.getAsString("_data");
                    if (!set.contains(asString)) {
                        Intrinsics.checkNotNull(asString);
                        linkedHashMap2.put(asString, contentValues2);
                    }
                }
                if (linkedHashMap2.isEmpty()) {
                    list = CollectionsKt.emptyList();
                } else {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    ebi.a aVar2 = new ebi.a();
                    aVar2.f6623a = 0;
                    aVar2.b = 0;
                    aVar2.f = new String[]{"_data"};
                    aVar2.g = m65.G(linkedHashMap2.size(), "_data");
                    aVar2.h = (String[]) linkedHashMap2.keySet().toArray(new String[0]);
                    aVar2.m = new vv7();
                    for (String str2 : (Iterable) loi.a(aVar2, "exec(...)")) {
                        ContentValues contentValues3 = (ContentValues) linkedHashMap2.remove(str2);
                        if (contentValues3 != null) {
                            linkedHashSet.add(contentValues3);
                        }
                    }
                    List<String> p = e01.f().p((String[]) linkedHashMap2.keySet().toArray(new String[0]));
                    if (p != null) {
                        for (String str3 : p) {
                            ContentValues contentValues4 = (ContentValues) linkedHashMap2.get(str3);
                            if (contentValues4 != null) {
                                linkedHashSet.add(contentValues4);
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list3) {
                        if (linkedHashSet.contains((ContentValues) obj)) {
                            arrayList2.add(obj);
                        }
                    }
                    list = arrayList2.subList(0, Math.min(arrayList2.size(), 50 - set.size()));
                }
                arrayList.addAll(list);
            }
        }
        if (!arrayList.isEmpty()) {
            tg2.a aVar3 = new tg2.a();
            aVar3.f6623a = 0;
            aVar3.b = 26;
            aVar3.f = new tt1(arrayList, 1);
            kg8.e("WidgetBackupRestore", "restoreWidgetDisplayList: new=" + jSONArray.length() + " insertCount=" + new tg2(aVar3).a(), null);
            return;
        }
        kg8.e("WidgetBackupRestore", "restoreWidgetDisplayList: no new data", null);
    }

    public static void b(JSONArray jSONArray) {
        int i;
        int i2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i3);
            String string = jSONObject.getString("widget_code");
            ContentValues a2 = xn.a("widget_code", string);
            a2.put(RequestParamConstant.RSP_KEY_MODE, Integer.valueOf(jSONObject.getInt(RequestParamConstant.RSP_KEY_MODE)));
            a2.put("last_display_data", jSONObject.optString("last_display_data"));
            a2.put("dirty", Integer.valueOf(jSONObject.getInt("dirty")));
            Intrinsics.checkNotNull(string);
            linkedHashMap.put(string, a2);
        }
        if (!linkedHashMap.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 25;
            aVar.f = new String[]{"widget_code"};
            aVar.m = new bc3();
            Set set = (Set) loi.a(aVar, "exec(...)");
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                ContentValues contentValues = (ContentValues) entry.getValue();
                if (set.contains(str)) {
                    h6n.a aVar2 = new h6n.a();
                    aVar2.f6623a = 0;
                    aVar2.b = 25;
                    aVar2.e.put("no-notify", "1");
                    aVar2.g = "widget_code = ?";
                    aVar2.h = new String[]{str};
                    aVar2.f = new kxm(contentValues, 1);
                    h6n h6n = new h6n(aVar2);
                    Intrinsics.checkNotNullExpressionValue(h6n, "build(...)");
                    arrayList2.add(h6n);
                } else {
                    arrayList.add(contentValues);
                }
            }
            if (!arrayList.isEmpty()) {
                tg2.a aVar3 = new tg2.a();
                aVar3.f6623a = 0;
                aVar3.b = 25;
                aVar3.e.put("no-notify", "1");
                aVar3.f = new c23(arrayList, 1);
                i = new tg2(aVar3).a();
            } else {
                i = 0;
            }
            if (!arrayList2.isEmpty()) {
                nz1.a aVar4 = new nz1.a();
                aVar4.f6623a = 0;
                aVar4.b(arrayList2);
                i2 = new nz1(aVar4).a().length;
            } else {
                i2 = 0;
            }
            u7n.b(null, 25, 0);
            StringBuilder sb = new StringBuilder("restoreWidgetSet: restore=");
            sb.append(jSONArray.length());
            sb.append(",insertCount=");
            sb.append(i);
            sb.append(",updateCount=");
            d3c.a(sb, i2, "WidgetBackupRestore", null);
            return;
        }
        kg8.e("WidgetBackupRestore", "restoreWidgetSet: no restore data", null);
    }
}
