package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataFilterStorage.kt */
/* loaded from: classes8.dex */
public final class b45 {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<String, HashMap<DataFilterType$DataFilterProperty, Set<Integer>>> f2212a = new HashMap<>();

    @JvmStatic
    public static final HashMap a(String str) {
        Intrinsics.checkNotNullParameter(str, "albumPath");
        HashMap hashMap = new HashMap();
        HashMap<String, HashMap<DataFilterType$DataFilterProperty, Set<Integer>>> hashMap2 = f2212a;
        synchronized (hashMap2) {
            HashMap<DataFilterType$DataFilterProperty, Set<Integer>> hashMap3 = hashMap2.get(str);
            if (hashMap3 != null) {
                Intrinsics.checkNotNull(hashMap3);
                for (Map.Entry<DataFilterType$DataFilterProperty, Set<Integer>> entry : hashMap3.entrySet()) {
                    if (!entry.getValue().isEmpty()) {
                        hashMap.put(entry.getKey(), new HashSet(entry.getValue()));
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        return hashMap;
    }
}
