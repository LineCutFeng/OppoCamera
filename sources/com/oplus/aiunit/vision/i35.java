package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.trigger.DataOperationProcessorType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class i35 extends fl implements a8a {
    public final w55 b = new w55();
    public final u8k c = new u8k();
    public final i35 d = this;
    public final AtomicBoolean e = new AtomicBoolean(false);

    /* compiled from: DataAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onUnload] data and share session manager close";
        }
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.e.set(false);
    }

    @Override // com.oplus.aiunit.vision.a8a
    public final u8k W() {
        if (this.e.get()) {
            return null;
        }
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.a8a
    public final void f6(c8a c8a) {
        Intrinsics.checkNotNullParameter(c8a, "observer");
        ConcurrentHashMap<DataOperationProcessorType, ksd> concurrentHashMap = u35.f10630a;
        u35.c(DataOperationProcessorType.LOCAL_MEDIA_DIFF, c8a, false);
    }

    @Override // com.oplus.aiunit.vision.a8a
    public final w55 getData() {
        if (this.e.get()) {
            return null;
        }
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.d;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        p8k p8k;
        p55 p55;
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        if (this.e.compareAndSet(false, true)) {
            kg8.z("DataAbility.DataAbilityImpl", null, a.INSTANCE);
            w55 w55 = this.b;
            ReentrantLock reentrantLock = w55.c;
            reentrantLock.lock();
            ConcurrentHashMap concurrentHashMap = w55.f11562a;
            try {
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof p55) {
                        p55 = (p55) value;
                    } else {
                        p55 = null;
                    }
                    if (p55 == null) {
                        kg8.z("DataAbility.DataSessionManagerImpl", null, new v55(entry));
                    } else {
                        p55.g();
                    }
                }
                concurrentHashMap.clear();
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
                u8k u8k = this.c;
                ReentrantReadWriteLock.WriteLock writeLock = u8k.b.writeLock();
                Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
                writeLock.lock();
                ConcurrentHashMap concurrentHashMap2 = u8k.f10699a;
                try {
                    for (Map.Entry entry2 : concurrentHashMap2.entrySet()) {
                        Object value2 = entry2.getValue();
                        if (value2 instanceof p8k) {
                            p8k = (p8k) value2;
                        } else {
                            p8k = null;
                        }
                        if (p8k == null) {
                            kg8.z("DataAbility.ShareSessionManagerImpl", null, new t8k(entry2));
                        } else {
                            p8k.close();
                        }
                    }
                    concurrentHashMap2.clear();
                    Unit unit2 = Unit.INSTANCE;
                } finally {
                    writeLock.unlock();
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.a8a
    public final void v4(c8a c8a) {
        Intrinsics.checkNotNullParameter(c8a, "observer");
        ConcurrentHashMap<DataOperationProcessorType, ksd> concurrentHashMap = u35.f10630a;
        u35.b(DataOperationProcessorType.LOCAL_MEDIA_DIFF, c8a, false);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
