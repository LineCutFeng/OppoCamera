package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: CollectionUtils.java */
/* loaded from: classes11.dex */
public final class tj4 {
    public static <K, V> HashMap<K, ArrayList<V>> a(HashMap<K, ArrayList<V>> hashMap) {
        HashMap<K, ArrayList<V>> hashMap2 = new HashMap<>();
        for (Map.Entry<K, ArrayList<V>> entry : hashMap.entrySet()) {
            hashMap2.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }
        return hashMap2;
    }

    public static <T> boolean b(List<T> list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        return false;
    }
}
