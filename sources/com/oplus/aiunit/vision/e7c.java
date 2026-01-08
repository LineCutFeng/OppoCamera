package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: MapExt.kt */
@SourceDebugExtension({"SMAP\nMapExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapExt.kt\ncom/oplus/gallery/foundation/util/ext/MapExtKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,153:1\n215#2,2:154\n*S KotlinDebug\n*F\n+ 1 MapExt.kt\ncom/oplus/gallery/foundation/util/ext/MapExtKt\n*L\n31#1:154,2\n*E\n"})
/* loaded from: classes9.dex */
public final class e7c {
    public static final <K, V, T> T a(Map<K, ? extends V> map, K k, String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "logTag");
        T t = (T) map.get(k);
        if (t == null) {
            t = null;
        }
        if (t != null) {
            return t;
        }
        kg8.K(str, "can not find key:" + k, null);
        return null;
    }

    public static final <K> String b(Map<K, ? extends Object> map, K k) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Object obj = map.get(k);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final void c(Map map, String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        int i = 1;
        if (map.containsKey(str)) {
            Integer num = (Integer) map.get(str);
            if (num != null) {
                i = 1 + num.intValue();
            }
            map.put(str, Integer.valueOf(i));
            return;
        }
        map.put(str, 1);
    }

    public static final void d(HashMap hashMap, String str, Function1 function1) {
        Intrinsics.checkNotNullParameter(hashMap, "<this>");
        Intrinsics.checkNotNullParameter(function1, "matchAction");
        if (((Boolean) function1.invoke(hashMap.get(str))).booleanValue()) {
            hashMap.put(str, null);
        }
    }

    public static final void e(LinkedHashMap linkedHashMap, String str, String str2) {
        boolean z;
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            linkedHashMap.put(str, str2);
        }
    }

    public static final void f(win win, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(win, "keys");
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!win.contains(((Map.Entry) it.next()).getKey())) {
                it.remove();
            }
        }
    }

    public static final String g(LinkedHashMap linkedHashMap) {
        boolean z;
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        Intrinsics.checkNotNullParameter(EventType.EventAssociationExtra.JOINT, "entryInSplit");
        Intrinsics.checkNotNullParameter("|", "entryBetweenSplit");
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            sb.append(entry.getKey());
            sb.append(EventType.EventAssociationExtra.JOINT);
            sb.append(entry.getValue());
            sb.append("|");
        }
        if (sb.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Intrinsics.checkNotNullExpressionValue(sb.deleteCharAt(StringsKt.getLastIndex(sb)), "deleteCharAt(...)");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "let(...)");
        return sb2;
    }
}
