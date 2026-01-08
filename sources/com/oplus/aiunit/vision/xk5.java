package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.ev2;
import com.oplus.gallery.framework.editingability.cache.CacheType;
import com.oplus.gallery.framework.editingability.cache.ICacheable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DiskCacheImpl.kt */
@SourceDebugExtension({"SMAP\nDiskCacheImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskCacheImpl.kt\ncom/oplus/gallery/framework/editingability/cache/diskcache/DiskCacheImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,206:1\n1#2:207\n215#3,2:208\n215#3,2:210\n13309#4,2:212\n*S KotlinDebug\n*F\n+ 1 DiskCacheImpl.kt\ncom/oplus/gallery/framework/editingability/cache/diskcache/DiskCacheImpl\n*L\n117#1:208,2\n132#1:210,2\n154#1:212,2\n*E\n"})
/* loaded from: classes9.dex */
public final class xk5 implements o7a {
    public static final String k;

    /* renamed from: a  reason: collision with root package name */
    public final Function1<sv2, Unit> f12153a;
    public final Function1<Long, Boolean> b;
    public final Function1<String, Unit> c;
    public int e;
    public int f;
    public int g;
    public final CacheType d = CacheType.DISK;
    public final Lazy h = LazyKt.lazy(wk5.INSTANCE);
    public final Lazy i = LazyKt.lazy(yk5.INSTANCE);
    public final Lazy j = LazyKt.lazy(new vk5(this));

    /* compiled from: DiskCacheImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$key = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("getContent, not found file for key:"), this.$key, " by file not exist!");
        }
    }

    /* compiled from: DiskCacheImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.$key = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getContent, not found cache for key:" + this.$key;
        }
    }

    /* compiled from: DiskCacheImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "putContent, failed by file not exist or file length is 0 ! ";
        }
    }

    /* compiled from: DiskCacheImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;
        final /* synthetic */ boolean $recycleImmediately;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, boolean z) {
            super(0);
            this.$key = str;
            this.$recycleImmediately = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeContent, disk content(" + this.$key + ") recycleImmediately:" + this.$recycleImmediately;
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        sb.append(context.getFilesDir().getAbsolutePath());
        k = vdo.a(sb, tt7.c, "editor/mediacache");
    }

    public xk5(Function1 function1, ev2.a aVar, ev2.b bVar) {
        Intrinsics.checkNotNullParameter(function1, "onCacheSpaceInfo");
        Intrinsics.checkNotNullParameter(aVar, "isExpiredOrFull");
        Intrinsics.checkNotNullParameter(bVar, "onTrimmed");
        this.f12153a = function1;
        this.b = aVar;
        this.c = bVar;
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final CacheType a() {
        return this.d;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.o7a
    public final void b(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (bi8.t()) {
            f96.a(kg8.f6299a, "Cache#DiskCacheImpl", new d(str, z));
        }
        ReentrantReadWriteLock.WriteLock writeLock = k().writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            kl5 remove = j().remove(str);
            if (remove != null) {
                if (!z) {
                    remove = null;
                }
                if (remove != null) {
                    pv7.l(remove.c);
                }
            }
            writeLock.unlock();
            l();
        } catch (Throwable th) {
            writeLock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final boolean c(String str) {
        boolean z;
        String str2;
        Intrinsics.checkNotNullParameter(str, "key");
        ReentrantReadWriteLock.ReadLock readLock = k().readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            kl5 kl5 = j().get(str);
            if (kl5 == null || (str2 = kl5.c) == null) {
                z = false;
            } else {
                z = new tt7(str2).e();
            }
            return z;
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final long d() {
        ReentrantReadWriteLock.ReadLock readLock = k().readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            tt7[] u = new tt7((String) this.j.getValue()).u();
            long j = 0;
            if (u != null) {
                Intrinsics.checkNotNull(u);
                for (tt7 tt7 : u) {
                    j += tt7.t();
                }
            }
            return j;
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final int e() {
        ReentrantReadWriteLock.ReadLock readLock = k().readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            return j().size();
        } finally {
            readLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.o7a
    public final void f() {
        ReentrantReadWriteLock.WriteLock writeLock = k().writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            for (Map.Entry<String, kl5> entry : j().entrySet()) {
                entry.getValue().f6368a.recycle();
            }
            j().clear();
            pv7.q(new tt7((String) this.j.getValue()));
            writeLock.unlock();
            l();
        } catch (Throwable th) {
            writeLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.o7a
    public final int g(int i) {
        boolean z;
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        ReentrantReadWriteLock.WriteLock writeLock = k().writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            Iterator it = MapsKt.toSortedMap(j(), new al5(this)).entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    f96.a(kg8.f6299a, "Cache#DiskCacheImpl", new zk5(intRef, intRef2));
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                int i2 = 0;
                if (intRef.element < 1 || intRef2.element < i) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && !this.b.invoke(Long.valueOf(((kl5) entry.getValue()).b)).booleanValue()) {
                    break;
                }
                Function1<String, Unit> function1 = this.c;
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                function1.invoke(key);
                Object key2 = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                b((String) key2, true);
                intRef.element++;
                int i3 = intRef2.element;
                kl5 kl5 = (kl5) entry.getValue();
                if (kl5 != null) {
                    i2 = kl5.d;
                }
                intRef2.element = i3 + i2;
            }
            Unit unit = Unit.INSTANCE;
            writeLock.unlock();
            l();
            return intRef.element;
        } catch (Throwable th) {
            writeLock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final ICacheable h(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        ReentrantReadWriteLock.ReadLock readLock = k().readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            this.g++;
            kl5 kl5 = j().get(str);
            ICacheable iCacheable = null;
            boolean z = false;
            if (kl5 == null) {
                f96.b(kg8.f6299a, "Cache#DiskCacheImpl", new b(str));
            } else {
                String str2 = kl5.c;
                if (!new tt7(str2).e()) {
                    str2 = null;
                }
                if (str2 != null) {
                    ICacheable iCacheable2 = kl5.f6368a;
                    if (!iCacheable2.loadContentFromFile(str2)) {
                        iCacheable2 = null;
                    }
                    if (iCacheable2 != null) {
                        if (!(!iCacheable2.isRecycle())) {
                            iCacheable2 = null;
                        }
                        if (iCacheable2 != null) {
                            kl5.b = System.currentTimeMillis();
                            this.e++;
                            iCacheable = iCacheable2;
                        }
                    }
                    this.f++;
                    z = true;
                } else {
                    f96.b(kg8.f6299a, "Cache#DiskCacheImpl", new a(str));
                }
            }
            if (z) {
                b(str, true);
            }
            return iCacheable;
        } finally {
            readLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0057 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:3:0x001b, B:5:0x0042, B:15:0x0057, B:17:0x006e, B:18:0x0077), top: B:24:0x001b }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x006e A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:3:0x001b, B:5:0x0042, B:15:0x0057, B:17:0x006e, B:18:0x0077), top: B:24:0x001b }] */
    @Override // com.oplus.aiunit.vision.o7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(java.lang.String r8, com.oplus.gallery.framework.editingability.cache.ICacheable r9) {
        /*
            r7 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r7.k()
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()
            java.lang.String r1 = "writeLock(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r0.lock()
            kotlin.Lazy r1 = r7.j     // Catch: all -> 0x0080
            java.lang.Object r1 = r1.getValue()     // Catch: all -> 0x0080
            java.lang.String r1 = (java.lang.String) r1     // Catch: all -> 0x0080
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x0080
            r2.<init>()     // Catch: all -> 0x0080
            r2.append(r1)     // Catch: all -> 0x0080
            java.lang.String r1 = com.oplus.aiunit.vision.tt7.c     // Catch: all -> 0x0080
            r2.append(r1)     // Catch: all -> 0x0080
            r2.append(r8)     // Catch: all -> 0x0080
            java.lang.String r1 = r2.toString()     // Catch: all -> 0x0080
            com.oplus.aiunit.vision.tt7 r2 = new com.oplus.aiunit.vision.tt7     // Catch: all -> 0x0080
            r2.<init>(r1)     // Catch: all -> 0x0080
            boolean r3 = r2.e()     // Catch: all -> 0x0080
            if (r3 == 0) goto L_0x004f
            long r3 = r2.t()     // Catch: all -> 0x0080
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L_0x004d
            goto L_0x004f
        L_0x004d:
            r3 = 0
            goto L_0x0050
        L_0x004f:
            r3 = 1
        L_0x0050:
            r4 = 0
            if (r3 == 0) goto L_0x0054
            goto L_0x0055
        L_0x0054:
            r2 = r4
        L_0x0055:
            if (r2 == 0) goto L_0x006c
            r9.saveContentToFile(r1)     // Catch: all -> 0x0080
            java.util.Map r2 = r7.j()     // Catch: all -> 0x0080
            com.oplus.aiunit.vision.kl5 r3 = new com.oplus.aiunit.vision.kl5     // Catch: all -> 0x0080
            long r4 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0080
            r3.<init>(r9, r4, r1)     // Catch: all -> 0x0080
            r2.put(r8, r3)     // Catch: all -> 0x0080
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0080
        L_0x006c:
            if (r4 != 0) goto L_0x0077
            com.oplus.aiunit.vision.kg8 r8 = com.oplus.aiunit.vision.kg8.f6299a     // Catch: all -> 0x0080
            java.lang.String r9 = "Cache#DiskCacheImpl"
            com.oplus.aiunit.vision.xk5$c r1 = com.oplus.aiunit.vision.xk5.c.INSTANCE     // Catch: all -> 0x0080
            com.oplus.aiunit.vision.f96.b(r8, r9, r1)     // Catch: all -> 0x0080
        L_0x0077:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0080
            r0.unlock()
            r7.l()
            return
        L_0x0080:
            r7 = move-exception
            r0.unlock()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xk5.i(java.lang.String, com.oplus.gallery.framework.editingability.cache.ICacheable):void");
    }

    public final Map<String, kl5> j() {
        return (Map) this.h.getValue();
    }

    public final ReentrantReadWriteLock k() {
        return (ReentrantReadWriteLock) this.i.getValue();
    }

    public final void l() {
        this.f12153a.invoke(new sv2(this.d, d()));
    }

    public final String toString() {
        return "DiskCacheImpl(hitCount=" + this.e + ", hitBreakCacheCount=" + this.f + ", totalAccessCount=" + this.g + ", diskCacheSize=" + j().size() + ", )";
    }
}
