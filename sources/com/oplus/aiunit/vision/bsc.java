package com.oplus.aiunit.vision;

import androidx.collection.LruCache;
import com.oplus.aiunit.vision.uv2;
import com.oplus.gallery.business_lib.cache.CacheType;
import java.util.Base64;
import java.util.EnumMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MemCacheManager.kt */
@SourceDebugExtension({"SMAP\nMemCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemCacheManager.kt\ncom/oplus/gallery/framework/abilities/caching/memcache/MemCacheManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,238:1\n1#2:239\n372#3,7:240\n372#3,7:247\n478#3,7:254\n1855#4,2:261\n*S KotlinDebug\n*F\n+ 1 MemCacheManager.kt\ncom/oplus/gallery/framework/abilities/caching/memcache/MemCacheManager\n*L\n104#1:240,7\n132#1:247,7\n145#1:254,7\n146#1:261,2\n*E\n"})
/* loaded from: classes9.dex */
public final class bsc {

    /* renamed from: a  reason: collision with root package name */
    public final d f2497a;
    public final b b;
    public final c c;
    public final EnumMap d;
    public final ReentrantReadWriteLock e;

    /* compiled from: MemCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends LruCache<String, Object> {

        /* renamed from: a  reason: collision with root package name */
        public final int f2498a;
        public final CacheType b;
        public final d c;
        public final e d;
        public final int e;
        public int f = 0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, CacheType cacheType, d dVar, int i2) {
            super(i);
            k3c k3c = new k3c();
            Intrinsics.checkNotNullParameter(cacheType, "cacheType");
            Intrinsics.checkNotNullParameter(dVar, "onCacheRemovedListener");
            Intrinsics.checkNotNullParameter(k3c, "sizeEvaluator");
            this.f2498a = i;
            this.b = cacheType;
            this.c = dVar;
            this.d = k3c;
            this.e = i2;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [boolean, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // androidx.collection.LruCache
        public final void entryRemoved(boolean z, String str, Object obj, Object obj2) {
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "key");
            Intrinsics.checkNotNullParameter(obj, "oldValue");
            kg8.i("MemCacheManager", new asc(z, str2), 2);
            super.entryRemoved(z, str2, obj, obj2);
            if (obj != obj2) {
                this.c.a(obj, str2);
            }
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f2498a == (aVar = (a) obj).f2498a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && this.e == aVar.e && this.f == aVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            int hashCode2 = this.c.hashCode();
            int hashCode3 = this.d.hashCode();
            return Integer.hashCode(this.f) + l65.a(this.e, (hashCode3 + ((hashCode2 + ((hashCode + (Integer.hashCode(this.f2498a) * 31)) * 31)) * 31)) * 31, 31);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // androidx.collection.LruCache
        public final int sizeOf(String str, Object obj) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(obj, "value");
            ((k3c) this.d).getClass();
            Intrinsics.checkNotNullParameter(obj, "it");
            return 1;
        }
    }

    /* compiled from: MemCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f2499a;
        public final int b;

        public b() {
            this(0);
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f2499a == (bVar = (b) obj).f2499a && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f2499a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CacheSizeLimit(screenNailMaxCacheSize=");
            sb.append(this.f2499a);
            sb.append(", defMaxCacheSize=");
            return kj1.a(sb, this.b, ')');
        }

        public b(int i) {
            this.f2499a = 3;
            this.b = Integer.MAX_VALUE;
        }
    }

    /* compiled from: MemCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f2500a;
        public final int b;

        public c() {
            this(0);
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f2500a == (cVar = (c) obj).f2500a && this.b == cVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f2500a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MemorySizeLimit(screenNailMaxMemorySize=");
            sb.append(this.f2500a);
            sb.append(", defMaxMemorySize=");
            return kj1.a(sb, this.b, ')');
        }

        public c(int i) {
            this.f2500a = Integer.MAX_VALUE;
            this.b = Integer.MAX_VALUE;
        }
    }

    /* compiled from: MemCacheManager.kt */
    /* loaded from: classes9.dex */
    public interface d {
        void a(Object obj, String str);
    }

    /* compiled from: MemCacheManager.kt */
    /* loaded from: classes9.dex */
    public interface e {
    }

    /* compiled from: MemCacheManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class f {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2501a;

        static {
            int[] iArr = new int[CacheType.values().length];
            try {
                iArr[CacheType.SCREEN_NAIL_BLOB_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f2501a = iArr;
        }
    }

    public bsc(uv2.c cVar, int i) {
        b bVar;
        d zrc = (i & 1) != 0 ? new zrc() : cVar;
        c cVar2 = null;
        if ((i & 2) != 0) {
            bVar = new b(0);
        } else {
            bVar = null;
        }
        cVar2 = (i & 4) != 0 ? new c(0) : cVar2;
        Intrinsics.checkNotNullParameter(zrc, "onCacheRemovedListener");
        Intrinsics.checkNotNullParameter(bVar, "cacheSizeLimit");
        Intrinsics.checkNotNullParameter(cVar2, "memorySizeLimit");
        this.f2497a = zrc;
        this.b = bVar;
        this.c = cVar2;
        this.d = new EnumMap(CacheType.class);
        this.e = new ReentrantReadWriteLock();
    }

    public static String b(gic gic) {
        String encodeToString = Base64.getEncoder().encodeToString(gic.c());
        Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(...)");
        return encodeToString;
    }

    public final a a(CacheType cacheType) {
        int i = f.f2501a[cacheType.ordinal()];
        d dVar = this.f2497a;
        c cVar = this.c;
        b bVar = this.b;
        if (i == 1) {
            return new a(bVar.f2499a, cacheType, dVar, cVar.f2500a);
        }
        return new a(bVar.b, cacheType, dVar, cVar.b);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T> boolean c(com.oplus.aiunit.vision.gic r4, T r5, boolean r6) {
        /*
            r3 = this;
            r0 = 0
            if (r6 == 0) goto L_0x0044
            com.oplus.gallery.business_lib.cache.CacheType r6 = r4.a()
            java.util.EnumMap r3 = r3.d
            java.lang.Object r6 = r3.get(r6)
            com.oplus.aiunit.vision.bsc$a r6 = (com.oplus.aiunit.vision.bsc.a) r6
            r1 = 1
            if (r6 != 0) goto L_0x0013
            goto L_0x001d
        L_0x0013:
            int r2 = r6.size()
            int r6 = r6.f2498a
            if (r2 < r6) goto L_0x001d
            r6 = r1
            goto L_0x001e
        L_0x001d:
            r6 = r0
        L_0x001e:
            if (r6 != 0) goto L_0x0043
            com.oplus.gallery.business_lib.cache.CacheType r4 = r4.a()
            java.lang.Object r3 = r3.get(r4)
            com.oplus.aiunit.vision.bsc$a r3 = (com.oplus.aiunit.vision.bsc.a) r3
            if (r3 != 0) goto L_0x002d
            goto L_0x0040
        L_0x002d:
            boolean r4 = r5 instanceof android.graphics.Bitmap
            if (r4 == 0) goto L_0x0040
            int r4 = r3.f
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            int r5 = r5.getByteCount()
            int r5 = r5 + r4
            int r3 = r3.e
            if (r5 <= r3) goto L_0x0040
            r3 = r1
            goto L_0x0041
        L_0x0040:
            r3 = r0
        L_0x0041:
            if (r3 == 0) goto L_0x0044
        L_0x0043:
            r0 = r1
        L_0x0044:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bsc.c(com.oplus.aiunit.vision.gic, java.lang.Object, boolean):boolean");
    }
}
