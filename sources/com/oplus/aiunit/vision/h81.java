package com.oplus.aiunit.vision;

import android.net.Uri;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.ks;
import com.oplus.gallery.cobox.systemdependencies.asset.AssetsCtrl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AssetsImpl.kt */
@SourceDebugExtension({"SMAP\nAssetsImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetsImpl.kt\ncom/oplus/gallery/cobox/systemdependencies/asset/impl/AssetsImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,324:1\n350#2,7:325\n1855#2,2:333\n1855#2,2:335\n1855#2,2:337\n1726#2,3:339\n1#3:332\n*S KotlinDebug\n*F\n+ 1 AssetsImpl.kt\ncom/oplus/gallery/cobox/systemdependencies/asset/impl/AssetsImpl\n*L\n44#1:325,7\n179#1:333,2\n212#1:335,2\n222#1:337,2\n251#1:339,3\n*E\n"})
/* loaded from: classes8.dex */
public class h81 implements com.oplus.gallery.cobox.systemdependencies.asset.b {
    public static final sqa e = new sqa(0);
    public final ReentrantReadWriteLock.ReadLock b;
    public final ReentrantReadWriteLock.WriteLock c;

    /* renamed from: a  reason: collision with root package name */
    public final c f4950a = new c(null);
    public final ArrayList d = new ArrayList();

    /* compiled from: AssetsImpl.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void a(Function1<? super b71, Unit> function1);

        void b(Function0<Unit> function0);

        void c(Function4<? super String, ? super c81, ? super com.oplus.gallery.cobox.systemdependencies.asset.a, ? super Function3<? super String, ? super b71, ? super Boolean, Unit>, Unit> function4);

        void d(Function2<? super b71, ? super Function1<? super b71, Unit>, Unit> function2);

        void e(Function1<? super b71, Boolean> function1);

        void f(Function1<? super b71, Unit> function1);

        void g(Function1<? super String, Unit> function1);

        void h(Function2<? super b71, ? super b71, Unit> function2);

        void i(Function1<? super b71, Unit> function1);

        void j(Function0<Unit> function0);

        void k(Function1<? super b71, Unit> function1);
    }

    /* compiled from: AssetsImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c implements b {

        /* renamed from: a  reason: collision with root package name */
        public Function4<? super String, ? super c81, ? super com.oplus.gallery.cobox.systemdependencies.asset.a, ? super Function3<? super String, ? super b71, ? super Boolean, Unit>, Unit> f4952a;
        public Function1<? super b71, Unit> b;
        public Function1<? super b71, Boolean> c;
        public Function2<? super b71, ? super Function1<? super b71, Unit>, Unit> d;
        public Function1<? super String, Unit> e;
        public Function1<? super b71, Unit> f;
        public Function1<? super b71, Unit> g;
        public Function1<? super b71, Unit> h;
        public Function2<? super b71, ? super b71, Unit> i;
        public Function0<Unit> j;
        public Function0<Unit> k;

        public c() {
            this(null);
        }

        @Override // com.oplus.aiunit.vision.h81.b
        public final void a(Function1<? super b71, Unit> function1) {
            this.b = function1;
        }

        @Override // com.oplus.aiunit.vision.h81.b
        public final void b(Function0<Unit> function0) {
            this.j = function0;
        }

        @Override // com.oplus.aiunit.vision.h81.b
        public final void c(Function4<? super String, ? super c81, ? super com.oplus.gallery.cobox.systemdependencies.asset.a, ? super Function3<? super String, ? super b71, ? super Boolean, Unit>, Unit> function4) {
            this.f4952a = function4;
        }

        @Override // com.oplus.aiunit.vision.h81.b
        public final void d(Function2<? super b71, ? super Function1<? super b71, Unit>, Unit> function2) {
            this.d = function2;
        }

        @Override // com.oplus.aiunit.vision.h81.b
        public final void e(Function1<? super b71, Boolean> function1) {
            this.c = function1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f4952a, cVar.f4952a) && Intrinsics.areEqual(this.b, cVar.b) && Intrinsics.areEqual(this.c, cVar.c) && Intrinsics.areEqual(this.d, cVar.d) && Intrinsics.areEqual(this.e, cVar.e) && Intrinsics.areEqual(this.f, cVar.f) && Intrinsics.areEqual(this.g, cVar.g) && Intrinsics.areEqual(this.h, cVar.h) && Intrinsics.areEqual(this.i, cVar.i) && Intrinsics.areEqual(this.j, cVar.j) && Intrinsics.areEqual(this.k, cVar.k)) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.h81.b
        public final void f(Function1<? super b71, Unit> function1) {
            this.g = function1;
        }

        @Override // com.oplus.aiunit.vision.h81.b
        public final void g(Function1<? super String, Unit> function1) {
            this.e = function1;
        }

        @Override // com.oplus.aiunit.vision.h81.b
        public final void h(Function2<? super b71, ? super b71, Unit> function2) {
            this.i = function2;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            int i10;
            Function4<? super String, ? super c81, ? super com.oplus.gallery.cobox.systemdependencies.asset.a, ? super Function3<? super String, ? super b71, ? super Boolean, Unit>, Unit> function4 = this.f4952a;
            int i11 = 0;
            if (function4 == null) {
                i = 0;
            } else {
                i = function4.hashCode();
            }
            int i12 = i * 31;
            Function1<? super b71, Unit> function1 = this.b;
            if (function1 == null) {
                i2 = 0;
            } else {
                i2 = function1.hashCode();
            }
            int i13 = (i12 + i2) * 31;
            Function1<? super b71, Boolean> function12 = this.c;
            if (function12 == null) {
                i3 = 0;
            } else {
                i3 = function12.hashCode();
            }
            int i14 = (i13 + i3) * 31;
            Function2<? super b71, ? super Function1<? super b71, Unit>, Unit> function2 = this.d;
            if (function2 == null) {
                i4 = 0;
            } else {
                i4 = function2.hashCode();
            }
            int i15 = (i14 + i4) * 31;
            Function1<? super String, Unit> function13 = this.e;
            if (function13 == null) {
                i5 = 0;
            } else {
                i5 = function13.hashCode();
            }
            int i16 = (i15 + i5) * 31;
            Function1<? super b71, Unit> function14 = this.f;
            if (function14 == null) {
                i6 = 0;
            } else {
                i6 = function14.hashCode();
            }
            int i17 = (i16 + i6) * 31;
            Function1<? super b71, Unit> function15 = this.g;
            if (function15 == null) {
                i7 = 0;
            } else {
                i7 = function15.hashCode();
            }
            int i18 = (i17 + i7) * 31;
            Function1<? super b71, Unit> function16 = this.h;
            if (function16 == null) {
                i8 = 0;
            } else {
                i8 = function16.hashCode();
            }
            int i19 = (i18 + i8) * 31;
            Function2<? super b71, ? super b71, Unit> function22 = this.i;
            if (function22 == null) {
                i9 = 0;
            } else {
                i9 = function22.hashCode();
            }
            int i20 = (i19 + i9) * 31;
            Function0<Unit> function0 = this.j;
            if (function0 == null) {
                i10 = 0;
            } else {
                i10 = function0.hashCode();
            }
            int i21 = (i20 + i10) * 31;
            Function0<Unit> function02 = this.k;
            if (function02 != null) {
                i11 = function02.hashCode();
            }
            return i21 + i11;
        }

        @Override // com.oplus.aiunit.vision.h81.b
        public final void i(Function1<? super b71, Unit> function1) {
            this.f = function1;
        }

        @Override // com.oplus.aiunit.vision.h81.b
        public final void j(Function0<Unit> function0) {
            this.k = function0;
        }

        @Override // com.oplus.aiunit.vision.h81.b
        public final void k(Function1<? super b71, Unit> function1) {
            this.h = function1;
        }

        public final void l(String str, d81 d81, com.oplus.gallery.cobox.systemdependencies.asset.a aVar, Function3 function3) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(d81, "source");
            Intrinsics.checkNotNullParameter(aVar, "options");
            Intrinsics.checkNotNullParameter(function3, "reply");
            Function4<? super String, ? super c81, ? super com.oplus.gallery.cobox.systemdependencies.asset.a, ? super Function3<? super String, ? super b71, ? super Boolean, Unit>, Unit> function4 = this.f4952a;
            if (function4 != null) {
                function4.invoke(str, d81, aVar, function3);
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void m(b71 b71) {
            Intrinsics.checkNotNullParameter(b71, "asset");
            Function1<? super b71, Unit> function1 = this.f;
            if (function1 != null) {
                function1.invoke(b71);
                Unit unit = Unit.INSTANCE;
            }
        }

        public final String toString() {
            Function4<? super String, ? super c81, ? super com.oplus.gallery.cobox.systemdependencies.asset.a, ? super Function3<? super String, ? super b71, ? super Boolean, Unit>, Unit> function4 = this.f4952a;
            Function1<? super b71, Unit> function1 = this.b;
            Function1<? super b71, Boolean> function12 = this.c;
            Function2<? super b71, ? super Function1<? super b71, Unit>, Unit> function2 = this.d;
            Function1<? super String, Unit> function13 = this.e;
            Function1<? super b71, Unit> function14 = this.f;
            Function1<? super b71, Unit> function15 = this.g;
            Function1<? super b71, Unit> function16 = this.h;
            Function2<? super b71, ? super b71, Unit> function22 = this.i;
            Function0<Unit> function0 = this.j;
            Function0<Unit> function02 = this.k;
            return "EventPortImpl(onBuildingAsset=" + function4 + ", onAssetReady=" + function1 + ", onCheckAssetReady=" + function12 + ", onListenAssetReady=" + function2 + ", onCancelBuildingAsset=" + function13 + ", onDestroyingAsset=" + function14 + ", onAssetImported=" + function15 + ", onAssetRemoved=" + function16 + ", onAssetReplaced=" + function22 + ", onAssetEmpty=" + function0 + ", onAssetsAllReady=" + function02 + ")";
        }

        public c(Object obj) {
            this.f4952a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = null;
            this.j = null;
            this.k = null;
        }
    }

    public h81() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        this.b = readLock;
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        this.c = writeLock;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.asset.b
    public final a a(int i) {
        ReentrantReadWriteLock.ReadLock readLock = this.b;
        readLock.lock();
        try {
            e(i, "getAsset");
            return (a) this.d.get(i);
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.asset.b
    public final int b(d81 d81, com.oplus.gallery.cobox.systemdependencies.asset.a aVar, Function0 function0) {
        boolean z;
        Intrinsics.checkNotNullParameter(d81, "source");
        Intrinsics.checkNotNullParameter(aVar, "options");
        Intrinsics.checkNotNullParameter(function0, "onAssetReady");
        ReentrantReadWriteLock.WriteLock writeLock = this.c;
        writeLock.lock();
        ArrayList arrayList = this.d;
        try {
            Iterator it = arrayList.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                a aVar2 = (a) it.next();
                if (!Intrinsics.areEqual(aVar2.f4951a, d81) || !Intrinsics.areEqual(aVar2.b, aVar)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                return i;
            }
            a aVar3 = new a(d81, aVar, arrayList.size());
            arrayList.add(aVar3);
            writeLock.unlock();
            this.f4950a.l(aVar3.f, d81, aVar, new i81(this, aVar3, function0));
            return aVar3.c;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.asset.b
    public final int d(Uri uri, r71 r71) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(r71, "options");
        Intrinsics.checkNotNullParameter(uri, MapBundleKey.MapObjKey.OBJ_SRC);
        return ((AssetsCtrl) this).b(new d81(uri, null, null, null), r71, com.oplus.gallery.cobox.systemdependencies.asset.c.INSTANCE);
    }

    public final void e(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "callerName");
        ReentrantReadWriteLock.ReadLock readLock = this.b;
        readLock.lock();
        try {
            if (i < getCount()) {
                Unit unit = Unit.INSTANCE;
                return;
            }
            int count = getCount();
            throw new IndexOutOfBoundsException("[" + str + "] index(" + i + ") out of range([0, " + count + ")), ARE U PAI WEN ZI???");
        } finally {
            readLock.unlock();
        }
    }

    public final void f() {
        c cVar;
        ReentrantReadWriteLock.WriteLock writeLock = this.c;
        writeLock.lock();
        ArrayList arrayList = this.d;
        try {
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).d = true;
                }
                List list = CollectionsKt.toList(arrayList);
                arrayList.clear();
                writeLock.unlock();
                Iterator it2 = list.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    cVar = this.f4950a;
                    if (!hasNext) {
                        break;
                    }
                    a aVar = (a) it2.next();
                    String str = aVar.f;
                    cVar.getClass();
                    Intrinsics.checkNotNullParameter(str, "key");
                    Function1<? super String, Unit> function1 = cVar.e;
                    if (function1 != null) {
                        function1.invoke(str);
                        Unit unit = Unit.INSTANCE;
                    }
                    Intrinsics.checkNotNullParameter(aVar, "asset");
                    Function1<? super b71, Unit> function12 = cVar.h;
                    if (function12 != null) {
                        function12.invoke(aVar);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    writeLock.lock();
                    try {
                        b71 andSet = aVar.g.getAndSet(null);
                        if (andSet != null) {
                            Intrinsics.checkNotNull(andSet);
                            cVar.m(andSet);
                        }
                    } finally {
                    }
                }
                Function0<Unit> function0 = cVar.j;
                if (function0 != null) {
                    function0.invoke();
                    Unit unit3 = Unit.INSTANCE;
                }
            }
        } finally {
        }
    }

    public boolean g() {
        throw null;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.asset.b
    public final int getCount() {
        return this.d.size();
    }

    /* compiled from: AssetsImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a implements ks {

        /* renamed from: a  reason: collision with root package name */
        public c81 f4951a;
        public com.oplus.gallery.cobox.systemdependencies.asset.a b;
        public final int c;
        public boolean d = false;
        public boolean e = false;
        public final String f = aw.a("AssetsImpl-", h81.e.f10039a.getAndIncrement());
        public final AtomicReference<b71> g = new AtomicReference<>();

        public a(d81 d81, com.oplus.gallery.cobox.systemdependencies.asset.a aVar, int i) {
            Intrinsics.checkNotNullParameter(d81, "assetSource");
            Intrinsics.checkNotNullParameter(aVar, "options");
            this.f4951a = d81;
            this.b = aVar;
            this.c = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f4951a, aVar.f4951a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.ks
        public final b71 f() {
            return this.g.get();
        }

        @Override // com.oplus.aiunit.vision.b71
        public final qyc getMetadata() {
            return ks.a.a(this);
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return Boolean.hashCode(this.e) + rd5.a(this.d, l65.a(this.c, (hashCode + (this.f4951a.hashCode() * 31)) * 31, 31), 31);
        }

        public final String toString() {
            c81 c81 = this.f4951a;
            com.oplus.gallery.cobox.systemdependencies.asset.a aVar = this.b;
            boolean z = this.d;
            boolean z2 = this.e;
            StringBuilder sb = new StringBuilder("AssetRecord(assetSource=");
            sb.append(c81);
            sb.append(", options=");
            sb.append(aVar);
            sb.append(", index=");
            sb.append(this.c);
            sb.append(", isDestroyed=");
            sb.append(z);
            sb.append(", isReplacing=");
            return c21.b(sb, z2, ")");
        }

        @Override // com.oplus.aiunit.vision.b71
        public final void destroy() {
        }
    }
}
