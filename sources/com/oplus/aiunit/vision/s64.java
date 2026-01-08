package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CodecPool.kt */
@SourceDebugExtension({"SMAP\nCodecPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodecPool.kt\ncom/oplus/gallery/framework/editingability/codec/CodecPool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n1#2:149\n1855#3,2:150\n*S KotlinDebug\n*F\n+ 1 CodecPool.kt\ncom/oplus/gallery/framework/editingability/codec/CodecPool\n*L\n95#1:150,2\n*E\n"})
/* loaded from: classes9.dex */
public final class s64<T> {

    /* renamed from: a  reason: collision with root package name */
    public final String f9772a;
    public final g3a<T> b;
    public final int c;
    public final ConcurrentHashMap<String, List<a<T>>> d;
    public final ConcurrentHashMap<T, String> e;

    /* compiled from: CodecPool.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final r64 f9773a;
        public final T b;
        public boolean c = false;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        public a(r64 r64, Object obj) {
            Intrinsics.checkNotNullParameter(r64, "codecInfo");
            this.f9773a = r64;
            this.b = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f9773a, aVar.f9773a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f9773a.hashCode() * 31;
            T t = this.b;
            if (t == null) {
                i = 0;
            } else {
                i = t.hashCode();
            }
            return Boolean.hashCode(this.c) + ((hashCode + i) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CodecRecord(codecInfo=");
            sb.append(this.f9773a);
            sb.append(", codec=");
            sb.append(this.b);
            sb.append(", isIdle=");
            return lg2.c(sb, this.c, ')');
        }
    }

    /* compiled from: CodecPool.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<String, List<a<T>>> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final List<a<T>> invoke(String str) {
            return vk4.b(str, "it");
        }
    }

    public s64() {
        throw null;
    }

    public s64(String str, wm1 wm1) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(wm1, "allocator");
        this.f9772a = str;
        this.b = wm1;
        this.c = 0;
        this.d = new ConcurrentHashMap<>();
        this.e = new ConcurrentHashMap<>();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0060, code lost:
        if (r1 == null) goto L_0x0062;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized T a(com.oplus.aiunit.vision.r64 r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            java.lang.String r0 = "info"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)     // Catch: all -> 0x0078
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<com.oplus.aiunit.vision.s64$a<T>>> r0 = r8.d     // Catch: all -> 0x0078
            java.lang.String r1 = r9.b     // Catch: all -> 0x0078
            com.oplus.aiunit.vision.s64$b r2 = com.oplus.aiunit.vision.s64.b.INSTANCE     // Catch: all -> 0x0078
            com.oplus.aiunit.vision.xo7 r3 = new com.oplus.aiunit.vision.xo7     // Catch: all -> 0x0078
            r4 = 1
            r3.<init>(r2, r4)     // Catch: all -> 0x0078
            java.lang.Object r0 = r0.computeIfAbsent(r1, r3)     // Catch: all -> 0x0078
            java.lang.String r1 = "computeIfAbsent(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)     // Catch: all -> 0x0078
            java.util.List r0 = (java.util.List) r0     // Catch: all -> 0x0078
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: all -> 0x0078
            java.util.Iterator r1 = r1.iterator()     // Catch: all -> 0x0078
        L_0x0024:
            boolean r2 = r1.hasNext()     // Catch: all -> 0x0078
            r3 = 0
            if (r2 == 0) goto L_0x0052
            java.lang.Object r2 = r1.next()     // Catch: all -> 0x0078
            r5 = r2
            com.oplus.aiunit.vision.s64$a r5 = (com.oplus.aiunit.vision.s64.a) r5     // Catch: all -> 0x0078
            r5.getClass()     // Catch: all -> 0x0078
            java.lang.String r6 = "info"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r6)     // Catch: all -> 0x0078
            com.oplus.aiunit.vision.r64 r5 = r5.f9773a     // Catch: all -> 0x0078
            java.lang.String r6 = r5.b     // Catch: all -> 0x0078
            java.lang.String r7 = r9.b     // Catch: all -> 0x0078
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)     // Catch: all -> 0x0078
            if (r6 == 0) goto L_0x004e
            boolean r5 = r5.f9294a     // Catch: all -> 0x0078
            boolean r6 = r9.f9294a     // Catch: all -> 0x0078
            if (r5 != r6) goto L_0x004e
            r5 = r4
            goto L_0x004f
        L_0x004e:
            r5 = r3
        L_0x004f:
            if (r5 == 0) goto L_0x0024
            goto L_0x0053
        L_0x0052:
            r2 = 0
        L_0x0053:
            com.oplus.aiunit.vision.s64$a r2 = (com.oplus.aiunit.vision.s64.a) r2     // Catch: all -> 0x0078
            if (r2 == 0) goto L_0x0062
            r2.c = r3     // Catch: all -> 0x0078
            T r1 = r2.b     // Catch: all -> 0x0078
            com.oplus.aiunit.vision.g3a<T> r2 = r8.b     // Catch: all -> 0x0078
            r2.a(r1)     // Catch: all -> 0x0078
            if (r1 != 0) goto L_0x0076
        L_0x0062:
            com.oplus.aiunit.vision.g3a<T> r1 = r8.b     // Catch: all -> 0x0078
            java.lang.Object r1 = r1.b(r9)     // Catch: all -> 0x0078
            com.oplus.aiunit.vision.s64$a r2 = new com.oplus.aiunit.vision.s64$a     // Catch: all -> 0x0078
            com.oplus.aiunit.vision.g3a<T> r3 = r8.b     // Catch: all -> 0x0078
            java.lang.Object r3 = r3.b(r9)     // Catch: all -> 0x0078
            r2.<init>(r9, r3)     // Catch: all -> 0x0078
            r0.add(r2)     // Catch: all -> 0x0078
        L_0x0076:
            monitor-exit(r8)
            return r1
        L_0x0078:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s64.a(com.oplus.aiunit.vision.r64):java.lang.Object");
    }

    public final synchronized void b() {
        Set<T> keySet = this.e.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
        for (T t : keySet) {
            this.b.release(t);
        }
        this.d.clear();
        this.e.clear();
    }

    public final a c(i8a i8a, String str) {
        List<a<T>> list = this.d.get(str);
        a aVar = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            if (Intrinsics.areEqual(((a) next).b, i8a)) {
                aVar = next;
                break;
            }
        }
        return aVar;
    }

    public final void d(i8a i8a) {
        Unit unit;
        String str = this.e.get(i8a);
        String str2 = this.f9772a;
        g3a<T> g3a = this.b;
        if (str != null) {
            a c = c(i8a, str);
            if (c != null) {
                g3a.a(c.b);
                c.c = true;
                return;
            }
            f96.a(kg8.f6299a, str2, new t64(i8a));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            f96.a(kg8.f6299a, str2, new u64(i8a));
        }
        f96.f(kg8.f6299a, str2, v64.INSTANCE);
        g3a.release(i8a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002a, code lost:
        if (r0 == null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0038, code lost:
        if (r0 == null) goto L_0x003a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(com.oplus.aiunit.vision.i8a r5) {
        /*
            r4 = this;
            java.util.concurrent.ConcurrentHashMap<T, java.lang.String> r0 = r4.e
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)
            java.lang.Object r0 = r0.remove(r5)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f9772a
            if (r0 == 0) goto L_0x003a
            com.oplus.aiunit.vision.s64$a r2 = r4.c(r5, r0)
            if (r2 == 0) goto L_0x002c
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<com.oplus.aiunit.vision.s64$a<T>>> r3 = r4.d
            java.lang.Object r0 = r3.get(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L_0x0029
            boolean r0 = r0.remove(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L_0x002a
        L_0x0029:
            r0 = 0
        L_0x002a:
            if (r0 != 0) goto L_0x0038
        L_0x002c:
            com.oplus.aiunit.vision.kg8 r0 = com.oplus.aiunit.vision.kg8.f6299a
            com.oplus.aiunit.vision.w64 r2 = new com.oplus.aiunit.vision.w64
            r2.<init>(r5)
            com.oplus.aiunit.vision.f96.a(r0, r1, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x0038:
            if (r0 != 0) goto L_0x0046
        L_0x003a:
            com.oplus.aiunit.vision.kg8 r0 = com.oplus.aiunit.vision.kg8.f6299a
            com.oplus.aiunit.vision.x64 r2 = new com.oplus.aiunit.vision.x64
            r2.<init>(r5)
            com.oplus.aiunit.vision.f96.a(r0, r1, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x0046:
            com.oplus.aiunit.vision.g3a<T> r4 = r4.b
            r4.release(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s64.e(com.oplus.aiunit.vision.i8a):void");
    }
}
