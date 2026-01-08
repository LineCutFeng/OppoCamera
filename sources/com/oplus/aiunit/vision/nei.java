package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.nv2;
import com.oplus.gallery.framework.editingability.cache.CacheType;
import com.oplus.gallery.framework.editingability.cache.ICacheable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RamCacheImpl.kt */
@SourceDebugExtension({"SMAP\nRamCacheImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RamCacheImpl.kt\ncom/oplus/gallery/framework/editingability/cache/ramcache/RamCacheImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,148:1\n1#2:149\n215#3,2:150\n215#3,2:152\n215#3,2:154\n*S KotlinDebug\n*F\n+ 1 RamCacheImpl.kt\ncom/oplus/gallery/framework/editingability/cache/ramcache/RamCacheImpl\n*L\n81#1:150,2\n95#1:152,2\n114#1:154,2\n*E\n"})
/* loaded from: classes9.dex */
public final class nei implements o7a {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<sv2, Unit> f7572a;
    public final Function1<Long, Boolean> b;
    public final Function1<String, Unit> c;
    public int e;
    public int f;
    public int g;
    public final CacheType d = CacheType.RAM;
    public final LinkedHashMap h = new LinkedHashMap();

    /* compiled from: RamCacheImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;
        final /* synthetic */ boolean $recycleImmediately;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, boolean z) {
            super(0);
            this.$key = str;
            this.$recycleImmediately = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeContent, ram content(" + this.$key + ") recycleImmediately:" + this.$recycleImmediately;
        }
    }

    public nei(Function1 function1, nv2.a aVar, nv2.b bVar) {
        Intrinsics.checkNotNullParameter(function1, "onCacheSpaceInfo");
        Intrinsics.checkNotNullParameter(aVar, "isExpiredOrFull");
        this.f7572a = function1;
        this.b = aVar;
        this.c = bVar;
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final CacheType a() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final void b(String str, boolean z) {
        ICacheable iCacheable;
        Intrinsics.checkNotNullParameter(str, "key");
        if (bi8.t()) {
            f96.a(kg8.f6299a, "Cache#RamCacheImpl", new a(str, z));
        }
        synchronized (this.h) {
            qei qei = (qei) this.h.remove(str);
            if (!(qei == null || (iCacheable = qei.f8957a) == null)) {
                if (!z) {
                    iCacheable = null;
                }
                if (iCacheable != null) {
                    iCacheable.recycle();
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        j();
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final boolean c(String str) {
        ICacheable iCacheable;
        Intrinsics.checkNotNullParameter(str, "key");
        qei qei = (qei) this.h.get(str);
        if (qei == null || (iCacheable = qei.f8957a) == null || iCacheable.isRecycle()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final long d() {
        long j;
        synchronized (this.h) {
            j = 0;
            for (Map.Entry entry : this.h.entrySet()) {
                j += (long) ((qei) entry.getValue()).f8957a.getContentSize();
            }
        }
        return j;
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final int e() {
        int size;
        synchronized (this.h) {
            size = this.h.size();
        }
        return size;
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final void f() {
        synchronized (this.h) {
            for (Map.Entry entry : this.h.entrySet()) {
                ((qei) entry.getValue()).f8957a.recycle();
            }
            Unit unit = Unit.INSTANCE;
        }
        j();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.o7a
    public final int g(int i) {
        boolean z;
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        synchronized (this.h) {
            Iterator it = MapsKt.toSortedMap(this.h, new pei(this)).entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    f96.a(kg8.f6299a, "Cache#RamCacheImpl", new oei(intRef, longRef));
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                int i2 = 0;
                if (intRef.element < 1 || longRef.element < ((long) i)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && !this.b.invoke(Long.valueOf(((qei) entry.getValue()).b)).booleanValue()) {
                    break;
                }
                Function1<String, Unit> function1 = this.c;
                if (function1 != 0) {
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    function1.invoke(key);
                }
                intRef.element++;
                long j = longRef.element;
                qei qei = (qei) entry.getValue();
                if (qei != null) {
                    i2 = qei.c;
                }
                longRef.element = j + ((long) i2);
            }
            Unit unit = Unit.INSTANCE;
        }
        j();
        return intRef.element;
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final ICacheable h(String str) {
        ICacheable iCacheable;
        Intrinsics.checkNotNullParameter(str, "key");
        synchronized (this.h) {
            this.g++;
            qei qei = (qei) this.h.get(str);
            if (qei != null) {
                if (qei.f8957a.isRecycle()) {
                    this.f++;
                    b(str, true);
                } else {
                    this.e++;
                    qei.b = System.currentTimeMillis();
                    iCacheable = qei.f8957a;
                }
            }
            iCacheable = null;
        }
        return iCacheable;
    }

    @Override // com.oplus.aiunit.vision.o7a
    public final void i(String str, ICacheable iCacheable) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(iCacheable, "content");
        synchronized (this.h) {
            this.h.put(str, new qei(iCacheable, System.currentTimeMillis()));
            Unit unit = Unit.INSTANCE;
        }
        j();
    }

    public final void j() {
        this.f7572a.invoke(new sv2(this.d, d()));
    }

    public final String toString() {
        return "DiskCacheImpl(hitCount=" + this.e + ", hitBreakCacheCount=" + this.f + ", totalAccessCount=" + this.g + ", memoryCache=" + e() + ", )";
    }
}
