package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmField;

/* compiled from: KeywordCache.kt */
/* loaded from: classes9.dex */
public final class mfb {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public volatile List<Integer> f7161a;
    @JvmField
    public volatile List<Integer> b;
    @JvmField
    public volatile List<String[]> c;
    @JvmField
    public volatile Set<String> d;
    @JvmField
    public volatile Set<String> e;
    @JvmField
    public volatile List<String[]> f;
    @JvmField
    public ConcurrentHashMap<Integer, String> g;
    @JvmField
    public ConcurrentHashMap<Integer, List<String>> h;
    @JvmField
    public ConcurrentHashMap<Integer, HashSet<Integer>> i;
    @JvmField
    public ConcurrentHashMap<String, q65> j;
    @JvmField
    public volatile List<of0> k;
    @JvmField
    public volatile List<tsc> l;
    public volatile boolean m;

    public final boolean a(int i) {
        List<Integer> list = this.f7161a;
        if (list == null) {
            return false;
        }
        for (Integer num : list) {
            if (num.intValue() == i) {
                return true;
            }
        }
        return false;
    }

    public final ArrayList b(int i) {
        List<Integer> list = this.f7161a;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            int intValue = num.intValue();
            if (intValue == i || intValue / 10 == i || intValue / 100 == i || intValue / 1000 == i) {
                arrayList.add(Integer.valueOf(intValue));
            }
        }
        return arrayList;
    }
}
