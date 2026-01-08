package com.oplus.aiunit.vision;

import androidx.webkit.ProxyConfig;
import java.util.HashMap;
import java.util.List;

/* compiled from: PathMatcher.java */
/* loaded from: classes8.dex */
public final class rue {

    /* renamed from: a  reason: collision with root package name */
    public final ThreadLocal<List<String>> f9633a = ThreadLocal.withInitial(new n95());
    public final a b = new a();

    /* compiled from: PathMatcher.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public HashMap<String, a> f9634a;
        public int b = -1;

        public final a a(String str) {
            HashMap<String, a> hashMap = this.f9634a;
            if (hashMap == null) {
                this.f9634a = new HashMap<>();
            } else {
                a aVar = hashMap.get(str);
                if (aVar != null) {
                    return aVar;
                }
            }
            a aVar2 = new a();
            this.f9634a.put(str, aVar2);
            return aVar2;
        }
    }

    public final void a(int i, fue fue) {
        String[] k = fue.k();
        a aVar = this.b;
        for (String str : k) {
            aVar = aVar.a(str);
        }
        aVar.b = i;
    }

    public final int b(fue fue) {
        a aVar;
        if (fue == null) {
            return -1;
        }
        String[] k = fue.k();
        ThreadLocal<List<String>> threadLocal = this.f9633a;
        threadLocal.remove();
        List<String> list = threadLocal.get();
        if (list == null) {
            return -1;
        }
        list.clear();
        a aVar2 = this.b;
        for (String str : k) {
            HashMap<String, a> hashMap = aVar2.f9634a;
            a aVar3 = null;
            if (hashMap == null) {
                aVar = null;
            } else {
                aVar = hashMap.get(str);
            }
            if (aVar == null) {
                HashMap<String, a> hashMap2 = aVar2.f9634a;
                if (hashMap2 != null) {
                    aVar3 = hashMap2.get(ProxyConfig.MATCH_ALL_SCHEMES);
                }
                if (aVar3 == null) {
                    return -1;
                }
                list.add(str);
                aVar2 = aVar3;
            } else {
                aVar2 = aVar;
            }
        }
        return aVar2.b;
    }
}
