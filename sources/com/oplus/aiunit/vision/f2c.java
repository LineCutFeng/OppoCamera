package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: LruCache.java */
/* loaded from: classes5.dex */
public class f2c<T, Y> {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f3937a = new LinkedHashMap(100, 0.75f, true);
    public final long b;
    public long c;

    /* compiled from: LruCache.java */
    /* loaded from: classes5.dex */
    public static final class a<Y> {

        /* renamed from: a  reason: collision with root package name */
        public final Y f3938a;
        public final int b;

        public a(Y y, int i) {
            this.f3938a = y;
            this.b = i;
        }
    }

    public f2c(long j) {
        this.b = j;
    }

    @Nullable
    public final synchronized Y a(@NonNull T t) {
        Y y;
        a aVar = (a) this.f3937a.get(t);
        if (aVar != null) {
            y = aVar.f3938a;
        } else {
            y = null;
        }
        return y;
    }

    public int b(@Nullable Y y) {
        return 1;
    }

    @Nullable
    public final synchronized Y d(@NonNull T t, @Nullable Y y) {
        a aVar;
        int b = b(y);
        long j = (long) b;
        Y y2 = null;
        if (j >= this.b) {
            c(t, y);
            return null;
        }
        if (y != null) {
            this.c += j;
        }
        LinkedHashMap linkedHashMap = this.f3937a;
        if (y == null) {
            aVar = null;
        } else {
            aVar = new a(y, b);
        }
        a aVar2 = (a) linkedHashMap.put(t, aVar);
        if (aVar2 != null) {
            this.c -= (long) aVar2.b;
            if (!aVar2.f3938a.equals(y)) {
                c(t, aVar2.f3938a);
            }
        }
        e(this.b);
        if (aVar2 != null) {
            y2 = aVar2.f3938a;
        }
        return y2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: com.oplus.aiunit.vision.f2c<T, Y> */
    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void e(long j) {
        while (this.c > j) {
            Iterator it = this.f3937a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            a aVar = (a) entry.getValue();
            this.c -= (long) aVar.b;
            Object key = entry.getKey();
            it.remove();
            c(key, aVar.f3938a);
        }
    }

    public void c(@NonNull T t, @Nullable Y y) {
    }
}
