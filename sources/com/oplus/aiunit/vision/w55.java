package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataSessionManagerImpl.kt */
/* loaded from: classes9.dex */
public final class w55 implements u55 {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f11562a = new ConcurrentHashMap();
    public final e45 b = new e45();
    public final ReentrantLock c = new ReentrantLock();

    /* compiled from: DataSessionManagerImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ n55<DATA> $session;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(n55<DATA> n55) {
            super(0);
            this.$session = n55;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[closeSession] close session, session:" + this.$session;
        }
    }

    /* compiled from: DataSessionManagerImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ n55<DATA> $session;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(n55<DATA> n55) {
            super(0);
            this.$session = n55;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[closeSession] close data session failed, session:" + this.$session;
        }
    }

    public final <DATA> void a(n55<DATA> n55) {
        p55 p55;
        Intrinsics.checkNotNullParameter(n55, "session");
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            kg8.z("DataAbility.DataSessionManagerImpl", null, new a(n55));
            this.f11562a.remove(n55.getId());
            if (n55 instanceof p55) {
                p55 = (p55) n55;
            } else {
                p55 = null;
            }
            if (p55 == null) {
                kg8.z("DataAbility.DataSessionManagerImpl", null, new b(n55));
                return;
            }
            p55.g();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final p55 b(f45 f45) {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.b.getClass();
            Intrinsics.checkNotNullParameter(f45, "dataKey");
            com.oplus.gallery.framework.abilities.data.model.a c = y45.c(f45.b, f45.f3957a);
            pb5 pb5 = new pb5(c);
            m45 m45 = new m45(f45, c, pb5);
            kg8.z("DataAbility.DataGateWayFactory", null, new d45(f45, m45, c, pb5));
            p55 p55 = new p55(m45);
            this.f11562a.put(f45, p55);
            kg8.z("DataAbility.DataSessionManagerImpl", null, new x55(f45, m45, p55));
            return p55;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final <DATA> n55<DATA> c(f45 f45) {
        n55<DATA> n55;
        Intrinsics.checkNotNullParameter(f45, "dataKey");
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            Object obj = this.f11562a.get(f45);
            if (obj == null) {
                return b(f45);
            }
            if (obj instanceof n55) {
                n55 = (n55) obj;
            } else {
                n55 = null;
            }
            if (n55 != null) {
                return n55;
            }
            return b(f45);
        } finally {
            reentrantLock.unlock();
        }
    }
}
