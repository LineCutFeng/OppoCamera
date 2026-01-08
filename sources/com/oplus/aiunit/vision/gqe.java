package com.oplus.aiunit.vision;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PagingCacheManager.kt */
/* loaded from: classes9.dex */
public final class gqe<DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicLong f4702a = new AtomicLong(0);
    public final AtomicInteger b = new AtomicInteger(0);
    public final cqj<DATA> c = new cqj<>();
    public final ReentrantReadWriteLock d = new ReentrantReadWriteLock();

    /* compiled from: PagingCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clear] clear cache";
        }
    }

    /* compiled from: PagingCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $version;
        final /* synthetic */ gqe<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, gqe<DATA> gqe) {
            super(0);
            this.$version = j;
            this.this$0 = gqe;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[put] update version to " + this.$version + " from " + this.this$0.f4702a.get() + " & clear data";
        }
    }

    public final void a() {
        ReentrantReadWriteLock.WriteLock writeLock = this.d.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            roe roe = roe.b;
            roe.b("Paging.PagingCacheManager", null, a.INSTANCE);
            cqj<DATA> cqj = this.c;
            cqj.getClass();
            roe.b("Paging.SegmentCircularArray", null, ypj.INSTANCE);
            Collections.fill(cqj.c, null);
            cqj.b.clear();
            this.f4702a.set(0);
            this.b.set(0);
            Unit unit = Unit.INSTANCE;
        } finally {
            writeLock.unlock();
        }
    }

    public final void b(z55<DATA> z55) {
        Intrinsics.checkNotNullParameter(z55, "snapshot");
        ReentrantReadWriteLock.WriteLock writeLock = this.d.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            long j = z55.f12846a;
            AtomicLong atomicLong = this.f4702a;
            if (!(atomicLong.get() == j || atomicLong.get() == 0)) {
                roe.b.b("Paging.PagingCacheManager", null, new b(j, this));
                a();
                atomicLong.set(j);
            }
            this.b.set(z55.b);
            this.c.b(z55.d, z55.c);
            Unit unit = Unit.INSTANCE;
        } finally {
            writeLock.unlock();
        }
    }
}
