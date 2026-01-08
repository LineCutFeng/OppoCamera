package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.lu4.b;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Coordinator.kt */
@SourceDebugExtension({"SMAP\nCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Coordinator.kt\ncom/oplus/gallery/business/coordinate/Coordinator\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,218:1\n13309#2:219\n13310#2:229\n13309#2,2:230\n13309#2,2:232\n13309#2,2:234\n13309#2,2:236\n13309#2,2:238\n1282#2,2:244\n1855#3:220\n1856#3:228\n1855#3,2:240\n1855#3,2:242\n372#4,7:221\n*S KotlinDebug\n*F\n+ 1 Coordinator.kt\ncom/oplus/gallery/business/coordinate/Coordinator\n*L\n104#1:219\n104#1:229\n119#1:230,2\n122#1:232,2\n125#1:234,2\n134#1:236,2\n138#1:238,2\n206#1:244,2\n105#1:220\n105#1:228\n166#1:240,2\n180#1:242,2\n107#1:221,7\n*E\n"})
/* loaded from: classes8.dex */
public abstract class lu4<CS extends b> {

    /* renamed from: a  reason: collision with root package name */
    public final cu4<CS>[] f6921a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public CS d;

    /* compiled from: Coordinator.kt */
    /* loaded from: classes8.dex */
    public static class a {
    }

    /* compiled from: Coordinator.kt */
    /* loaded from: classes8.dex */
    public static class b {
    }

    public lu4(cu4<CS>... cu4Arr) {
        Intrinsics.checkNotNullParameter(cu4Arr, "contracts");
        this.f6921a = cu4Arr;
        for (cu4<CS> cu4 : cu4Arr) {
            for (String str : cu4.b()) {
                LinkedHashMap linkedHashMap = this.c;
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    obj = new LinkedHashSet();
                    linkedHashMap.put(str, obj);
                }
                ((Set) obj).add(cu4.f2990a);
            }
        }
    }

    public final <T> T a(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        T t = (T) this.b.get(str);
        if (t == null) {
            return null;
        }
        return t;
    }
}
