package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Pattern;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RouterCenter.kt */
/* loaded from: classes10.dex */
public final class t6j {

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantReadWriteLock f10230a = new ReentrantReadWriteLock();
    public final Map<Class<?>, c> b = MapsKt.mapOf(TuplesKt.to(x6j.class, new b()), TuplesKt.to(w6j.class, new a()));

    /* compiled from: RouterCenter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends c {
        @Override // com.oplus.aiunit.vision.t6j.c
        public final v6j a(pkh pkh) {
            Intrinsics.checkNotNullParameter(pkh, "postCard");
            return this.f10231a.get(pkh.f8540a);
        }

        @Override // com.oplus.aiunit.vision.t6j.c
        public final void b(String str, v6j v6j) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(v6j, "routerMeta");
            this.f10231a.put(str, v6j);
        }
    }

    /* compiled from: RouterCenter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends c {
        public final HashMap<String, Pattern> b = new HashMap<>();

        @Override // com.oplus.aiunit.vision.t6j.c
        public final v6j a(pkh pkh) {
            Intrinsics.checkNotNullParameter(pkh, "postCard");
            for (Map.Entry<String, Pattern> entry : this.b.entrySet()) {
                String key = entry.getKey();
                if (entry.getValue().matcher(pkh.f8540a).matches()) {
                    return this.f10231a.get(key);
                }
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.t6j.c
        public final void b(String str, v6j v6j) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(v6j, "routerMeta");
            this.f10231a.put(str, v6j);
            HashMap<String, Pattern> hashMap = this.b;
            Pattern compile = Pattern.compile(str);
            Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
            hashMap.put(str, compile);
        }
    }

    /* compiled from: RouterCenter.kt */
    /* loaded from: classes10.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        public final HashMap<String, v6j> f10231a = new HashMap<>();

        public abstract v6j a(pkh pkh);

        public abstract void b(String str, v6j v6j);
    }

    public final void a(v6j v6j) {
        int i;
        Intrinsics.checkNotNullParameter(w6j.class, "clazz");
        Intrinsics.checkNotNullParameter(v6j, "routerMeta");
        ReentrantReadWriteLock reentrantReadWriteLock = this.f10230a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            c cVar = this.b.get(w6j.class);
            if (cVar != null) {
                cVar.b(v6j.f11113a, v6j);
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    public final v6j b(pkh pkh) {
        Intrinsics.checkNotNullParameter(pkh, "postCard");
        ReentrantReadWriteLock.ReadLock readLock = this.f10230a.readLock();
        readLock.lock();
        try {
            String scheme = Uri.parse(pkh.f8540a).getScheme();
            v6j v6j = null;
            if (scheme != null) {
                int hashCode = scheme.hashCode();
                Map<Class<?>, c> map = this.b;
                if (hashCode != -1257271682) {
                    if (hashCode == -925132983 && scheme.equals("router")) {
                        c cVar = map.get(w6j.class);
                        if (cVar != null) {
                            v6j = cVar.a(pkh);
                        }
                        return v6j;
                    }
                } else if (scheme.equals("routerRegex")) {
                    c cVar2 = map.get(x6j.class);
                    if (cVar2 != null) {
                        v6j = cVar2.a(pkh);
                    }
                    return v6j;
                }
            }
            kg8.o("Router", "getPage: router name <" + pkh.f8540a + "> mast start router or routerRegex", null);
            return v6j;
        } finally {
            readLock.unlock();
        }
    }
}
