package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CacheModuleManager.kt */
@SourceDebugExtension({"SMAP\nCacheModuleManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheModuleManager.kt\ncom/oplus/gallery/framework/abilities/caching/module/CacheModuleManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
/* loaded from: classes9.dex */
public final class xu2 {

    /* renamed from: a  reason: collision with root package name */
    public final String f12272a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final ReentrantReadWriteLock.ReadLock c;
    public final ReentrantReadWriteLock.ReadLock d;

    public xu2(String str) {
        Intrinsics.checkNotNullParameter(str, "cacheDir");
        this.f12272a = str;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        this.c = readLock;
        ReentrantReadWriteLock.ReadLock readLock2 = reentrantReadWriteLock.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock2, "readLock(...)");
        this.d = readLock2;
    }

    public final uu2 a(String str) {
        Intrinsics.checkNotNullParameter(str, "module");
        ReentrantReadWriteLock.ReadLock readLock = this.c;
        readLock.lock();
        try {
            return (uu2) this.b.get(str);
        } finally {
            readLock.unlock();
        }
    }
}
