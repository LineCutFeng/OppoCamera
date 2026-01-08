package com.oplus.aiunit.vision;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareSessionManagerImpl.kt */
/* loaded from: classes9.dex */
public final class u8k implements s8k {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f10699a = new ConcurrentHashMap();
    public final ReentrantReadWriteLock b = new ReentrantReadWriteLock();

    /* compiled from: ShareSessionManagerImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ o8k $session;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(o8k o8k) {
            super(0);
            this.$session = o8k;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[closeSession] close session, session:" + this.$session;
        }
    }

    /* compiled from: ShareSessionManagerImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ o8k $session;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(o8k o8k) {
            super(0);
            this.$session = o8k;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[closeSession] close share session failed, cause:share session is null, session:" + this.$session;
        }
    }

    /* compiled from: ShareSessionManagerImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $id;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.$id = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[findSession] find session failed,  cause:get share session is null, id:" + this.$id;
        }
    }

    public final void a(o8k o8k) {
        p8k p8k;
        Intrinsics.checkNotNullParameter(o8k, "session");
        ReentrantReadWriteLock.WriteLock writeLock = this.b.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            kg8.z("DataAbility.ShareSessionManagerImpl", null, new a(o8k));
            this.f10699a.remove(o8k.getId());
            if (o8k instanceof p8k) {
                p8k = (p8k) o8k;
            } else {
                p8k = null;
            }
            if (p8k == null) {
                kg8.z("DataAbility.ShareSessionManagerImpl", null, new b(o8k));
                return;
            }
            p8k.close();
            Unit unit = Unit.INSTANCE;
        } finally {
            writeLock.unlock();
        }
    }

    public final p8k b() {
        ReentrantReadWriteLock.WriteLock writeLock = this.b.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            String uuid = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
            p8k p8k = new p8k(uuid);
            kg8.z("DataAbility.ShareSessionManagerImpl", null, new v8k(uuid, p8k));
            this.f10699a.put(uuid, p8k);
            return p8k;
        } finally {
            writeLock.unlock();
        }
    }

    public final o8k c(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        ReentrantReadWriteLock.ReadLock readLock = this.b.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            o8k o8k = (o8k) this.f10699a.get(str);
            if (o8k != null) {
                return o8k;
            }
            kg8.z("DataAbility.ShareSessionManagerImpl", null, new c(str));
            return null;
        } finally {
            readLock.unlock();
        }
    }
}
