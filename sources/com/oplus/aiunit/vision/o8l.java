package com.oplus.aiunit.vision;

import java.util.Map;

/* compiled from: StatusCode.java */
/* loaded from: classes4.dex */
public final class o8l {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<Integer, String> f7939a = Map.ofEntries(Map.entry(0, "Return notion segment"), Map.entry(1, "Return full notion"), Map.entry(2, "Server busy"), Map.entry(3, "Roam finished whether success or failed"), Map.entry(5, "OCar is connected"), Map.entry(4, "OCar is not connected"), Map.entry(6, "User canceled navigation flow"), Map.entry(99, "Roam to car success"), Map.entry(-99, "Roam to car failed"), Map.entry(20, "Travel engine feature not enabled"), Map.entry(-1000, "service unavailable"), Map.entry(-1001, "remote call exception"), Map.entry(-1002, "Travel engine feature unavailable"), Map.entry(-1004, "OCar service unavailable"));

    public static String a(int i) {
        return f7939a.get(Integer.valueOf(i));
    }
}
