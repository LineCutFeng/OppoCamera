package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EntityConfigScope.kt */
/* loaded from: classes8.dex */
public final class y44 {

    /* renamed from: a  reason: collision with root package name */
    public final String f12396a;
    public String b;
    public final Set<String> c;
    public final Map<co4<?>, nn4<?>> d;

    public y44(String str, String str2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "parent");
        Intrinsics.checkNotNullParameter(linkedHashSet, "children");
        Intrinsics.checkNotNullParameter(linkedHashMap, "components");
        this.f12396a = str;
        this.b = str2;
        this.c = linkedHashSet;
        this.d = linkedHashMap;
    }
}
