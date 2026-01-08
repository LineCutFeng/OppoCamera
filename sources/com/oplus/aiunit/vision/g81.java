package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.h81;
import com.oplus.aiunit.vision.ks;
import com.oplus.gallery.cobox.systemdependencies.asset.AssetsCtrl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AssetsCtrlImpl.kt */
@SourceDebugExtension({"SMAP\nAssetsCtrlImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetsCtrlImpl.kt\ncom/oplus/gallery/cobox/systemdependencies/asset/impl/AssetsCtrlImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1726#2,3:76\n1603#2,9:80\n1855#2:89\n1856#2:91\n1612#2:92\n350#2,7:93\n1#3:79\n1#3:90\n*S KotlinDebug\n*F\n+ 1 AssetsCtrlImpl.kt\ncom/oplus/gallery/cobox/systemdependencies/asset/impl/AssetsCtrlImpl\n*L\n26#1:76,3\n32#1:80,9\n32#1:89\n32#1:91\n32#1:92\n44#1:93,7\n32#1:90\n*E\n"})
/* loaded from: classes8.dex */
public final class g81 extends h81 implements AssetsCtrl {
    @Override // com.oplus.gallery.cobox.systemdependencies.asset.AssetsCtrl
    public final a c(int i, AssetsCtrl.LinkAssetType linkAssetType) {
        Intrinsics.checkNotNullParameter(linkAssetType, "linkAssetType");
        return new a(this, i, linkAssetType);
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x004f A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.h81
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g() {
        /*
            r7 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r7.b
            r0.lock()
            java.util.ArrayList r1 = r7.d
            boolean r2 = r1.isEmpty()     // Catch: all -> 0x005a
            r3 = 1
            if (r2 != 0) goto L_0x0056
            boolean r2 = r1 instanceof java.util.Collection     // Catch: all -> 0x005a
            r4 = 0
            if (r2 == 0) goto L_0x001a
            boolean r2 = r1.isEmpty()     // Catch: all -> 0x005a
            if (r2 == 0) goto L_0x001a
            goto L_0x0051
        L_0x001a:
            java.util.Iterator r1 = r1.iterator()     // Catch: all -> 0x005a
        L_0x001e:
            boolean r2 = r1.hasNext()     // Catch: all -> 0x005a
            if (r2 == 0) goto L_0x0051
            java.lang.Object r2 = r1.next()     // Catch: all -> 0x005a
            com.oplus.aiunit.vision.h81$a r2 = (com.oplus.aiunit.vision.h81.a) r2     // Catch: all -> 0x005a
            boolean r5 = r2.e     // Catch: all -> 0x005a
            if (r5 != 0) goto L_0x004c
            com.oplus.aiunit.vision.h81$c r5 = r7.f4950a     // Catch: all -> 0x005a
            r5.getClass()     // Catch: all -> 0x005a
            java.lang.String r6 = "asset"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r6)     // Catch: all -> 0x005a
            kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.b71, java.lang.Boolean> r5 = r5.c     // Catch: all -> 0x005a
            if (r5 == 0) goto L_0x0047
            java.lang.Object r2 = r5.invoke(r2)     // Catch: all -> 0x005a
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: all -> 0x005a
            boolean r2 = r2.booleanValue()     // Catch: all -> 0x005a
            goto L_0x0048
        L_0x0047:
            r2 = r4
        L_0x0048:
            if (r2 == 0) goto L_0x004c
            r2 = r3
            goto L_0x004d
        L_0x004c:
            r2 = r4
        L_0x004d:
            if (r2 != 0) goto L_0x001e
            r7 = r4
            goto L_0x0052
        L_0x0051:
            r7 = r3
        L_0x0052:
            if (r7 == 0) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r3 = r4
        L_0x0056:
            r0.unlock()
            return r3
        L_0x005a:
            r7 = move-exception
            r0.unlock()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g81.g():boolean");
    }

    public final int h(b71 b71) {
        b71 b712;
        Intrinsics.checkNotNullParameter(b71, "asset");
        ReentrantReadWriteLock.ReadLock readLock = this.b;
        readLock.lock();
        try {
            Iterator it = this.d.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                b71 f = ((h81.a) it.next()).f();
                if (f != null) {
                    b712 = c71.c(f);
                } else {
                    b712 = null;
                }
                if (Intrinsics.areEqual(b712, c71.c(b71))) {
                    break;
                }
                i++;
            }
            return i;
        } finally {
            readLock.unlock();
        }
    }

    public final ArrayList i() {
        ReentrantReadWriteLock.ReadLock readLock = this.b;
        readLock.lock();
        try {
            ArrayList arrayList = this.d;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                b71 f = ((h81.a) it.next()).f();
                if (f != null) {
                    arrayList2.add(f);
                }
            }
            return arrayList2;
        } finally {
            readLock.unlock();
        }
    }

    public final boolean j() {
        b71 b71;
        boolean z;
        com.oplus.gallery.cobox.systemdependencies.asset.a options;
        ReentrantReadWriteLock.ReadLock readLock = this.b;
        readLock.lock();
        try {
            ArrayList arrayList = this.d;
            boolean z2 = true;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    b71 f = ((h81.a) it.next()).f();
                    xhc xhc = null;
                    if (f != null) {
                        b71 = c71.c(f);
                    } else {
                        b71 = null;
                    }
                    if (b71 instanceof xhc) {
                        xhc = (xhc) b71;
                    }
                    if (xhc == null || (options = xhc.getOptions()) == null || !options.b()) {
                        z = false;
                        continue;
                    } else {
                        z = true;
                        continue;
                    }
                    if (!z) {
                        z2 = false;
                        break;
                    }
                }
            }
            return z2;
        } finally {
            readLock.unlock();
        }
    }

    /* compiled from: AssetsCtrlImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a implements ks {

        /* renamed from: a  reason: collision with root package name */
        public final com.oplus.gallery.cobox.systemdependencies.asset.b f4454a;
        public final int b;
        public final AssetsCtrl.LinkAssetType c;

        /* compiled from: AssetsCtrlImpl.kt */
        /* renamed from: com.oplus.aiunit.vision.g81$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0200a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f4455a;

            static {
                int[] iArr = new int[AssetsCtrl.LinkAssetType.values().length];
                try {
                    iArr[AssetsCtrl.LinkAssetType.Source.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AssetsCtrl.LinkAssetType.Overlay.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f4455a = iArr;
            }
        }

        /* compiled from: AssetsCtrlImpl.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Throwable $error;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Throwable th) {
                super(0);
                this.$error = th;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return hbd.a("[asset] failed to access asset, error=", this.$error);
            }
        }

        public a(com.oplus.gallery.cobox.systemdependencies.asset.b bVar, int i, AssetsCtrl.LinkAssetType linkAssetType) {
            Intrinsics.checkNotNullParameter(linkAssetType, "linkAssetType");
            this.f4454a = bVar;
            this.b = i;
            this.c = linkAssetType;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f4454a, aVar.f4454a) && this.b == aVar.b && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.ks
        public final b71 f() {
            Object obj;
            b71 b71;
            b71 b712;
            h81.a aVar;
            try {
                Result.Companion companion = Result.Companion;
                com.oplus.gallery.cobox.systemdependencies.asset.b bVar = this.f4454a;
                if (bVar != null) {
                    aVar = bVar.a(this.b);
                } else {
                    aVar = null;
                }
                obj = Result.m99constructorimpl(aVar);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                cj.g("LinkedAsset", r2, new b(r2));
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            b71 b713 = (b71) obj;
            if (b713 == null) {
                return null;
            }
            if (b713 instanceof ks) {
                b71 = ((ks) b713).f();
            } else {
                b71 = b713;
            }
            int i = C0200a.f4455a[this.c.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                } else if (!(b71 instanceof alb)) {
                    return null;
                } else {
                    b712 = ((alb) b71).b;
                }
            } else if (!(b71 instanceof alb)) {
                return b713;
            } else {
                b712 = ((alb) b71).f1976a;
            }
            return b712;
        }

        @Override // com.oplus.aiunit.vision.b71
        public final qyc getMetadata() {
            return ks.a.a(this);
        }

        public final int hashCode() {
            int i;
            com.oplus.gallery.cobox.systemdependencies.asset.b bVar = this.f4454a;
            if (bVar == null) {
                i = 0;
            } else {
                i = bVar.hashCode();
            }
            return this.c.hashCode() + l65.a(this.b, i * 31, 31);
        }

        public final String toString() {
            return "LinkedAsset(assets=" + this.f4454a + ", index=" + this.b + ", linkAssetType=" + this.c + ")";
        }

        @Override // com.oplus.aiunit.vision.b71
        public final void destroy() {
        }
    }
}
