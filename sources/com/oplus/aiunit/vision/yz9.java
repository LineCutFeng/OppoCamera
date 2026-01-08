package com.oplus.aiunit.vision;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: HostConfig.java */
/* loaded from: classes4.dex */
public final class yz9 {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f12777a;
    public final long b;
    public final long c;

    public yz9(Map<String, String> map, long j, long j2) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f12777a = concurrentHashMap;
        concurrentHashMap.putAll(map);
        this.b = j;
        this.c = j2;
    }

    public final String a(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = this.f12777a;
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            Locale locale = Locale.ROOT;
            if (((String) entry.getKey()).toUpperCase(locale).contains(str.toUpperCase(locale))) {
                return (String) entry.getValue();
            }
        }
        return (String) concurrentHashMap.get(str2);
    }
}
