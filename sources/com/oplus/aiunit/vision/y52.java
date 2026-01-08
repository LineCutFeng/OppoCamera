package com.oplus.aiunit.vision;

import com.allawn.cryptography.exception.BizDataNotFoundException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: BizCertMemoryDataSource.java */
/* loaded from: classes.dex */
public final class y52 {

    /* renamed from: a  reason: collision with root package name */
    public final Object f12408a = new Object();
    public final Object b = new Object();
    public final Object c = new Object();
    public final Object d = new Object();
    public final ConcurrentHashMap e;
    public final ConcurrentHashMap f;
    public final ConcurrentHashMap g;
    public long h;
    public long i;

    public y52(Set<String> set) {
        AtomicLong atomicLong = qfj.f8975a;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (set != null && !set.isEmpty()) {
            for (String str : set) {
                if (str != null) {
                    concurrentHashMap.put(str, new n6n());
                }
            }
        }
        this.e = concurrentHashMap;
        this.f = new ConcurrentHashMap();
        this.g = new ConcurrentHashMap();
    }

    public final synchronized z52 a(String str) {
        return (z52) this.g.get(str);
    }

    public final dvb b(String str) {
        synchronized (this.d) {
            if (!this.f.containsKey(str)) {
                return null;
            }
            return (dvb) this.f.get(str);
        }
    }

    public final n6n c(String str) {
        n6n n6n;
        synchronized (this.c) {
            if (this.e.containsKey(str)) {
                n6n = (n6n) this.e.get(str);
            } else {
                throw new BizDataNotFoundException("please specify the correct biz name but not " + str);
            }
        }
        return n6n;
    }
}
