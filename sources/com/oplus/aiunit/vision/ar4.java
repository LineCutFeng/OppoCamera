package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ConfigTree.kt */
@SourceDebugExtension({"SMAP\nConfigTree.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigTree.kt\ncom/oplus/gallery/framework/abilities/config/nodes/ConfigTree\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,173:1\n1855#2,2:174\n1855#2,2:176\n1855#2,2:178\n1855#2,2:180\n*S KotlinDebug\n*F\n+ 1 ConfigTree.kt\ncom/oplus/gallery/framework/abilities/config/nodes/ConfigTree\n*L\n69#1:174,2\n107#1:176,2\n121#1:178,2\n141#1:180,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ar4 {
    public static Map<String, rq4> b = MapsKt.emptyMap();
    public static final LinkedHashMap c = new LinkedHashMap();

    /* renamed from: a  reason: collision with root package name */
    public List<rq4> f2040a;

    public static rq4 a(rq4 rq4, String str) {
        List<rq4> list = rq4.d;
        if (list == null) {
            return null;
        }
        for (rq4 rq42 : list) {
            if (Intrinsics.areEqual(str, rq42.f)) {
                return rq42;
            }
            rq4 a2 = a(rq42, str);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }
}
