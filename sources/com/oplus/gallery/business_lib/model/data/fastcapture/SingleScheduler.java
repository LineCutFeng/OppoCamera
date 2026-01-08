package com.oplus.gallery.business_lib.model.data.fastcapture;

import com.oplus.aiunit.vision.lg2;
import com.oplus.gallery.business_lib.model.data.fastcapture.SingleScheduler;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleScheduler.kt */
/* loaded from: classes8.dex */
public final class SingleScheduler<K> {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13581a;

    /* compiled from: SingleScheduler.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final T f13582a;
        public boolean b;

        public a() {
            throw null;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Integer */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Integer num) {
            this.f13582a = num;
            this.b = false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13582a, aVar.f13582a) && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            T t = this.f13582a;
            if (t == null) {
                i = 0;
            } else {
                i = t.hashCode();
            }
            return Boolean.hashCode(this.b) + (i * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ScheduleRecord(key=");
            sb.append(this.f13582a);
            sb.append(", isExecuted=");
            return lg2.c(sb, this.b, ')');
        }
    }

    public SingleScheduler() {
        this(0);
    }

    public SingleScheduler(int i) {
        this.f13581a = LazyKt.lazy(new Function0(64) { // from class: com.oplus.gallery.business_lib.model.data.fastcapture.SingleScheduler$records$2
            final /* synthetic */ int $capacity;

            {
                this.$capacity = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                final int i2 = this.$capacity;
                return new LinkedHashMap<K, SingleScheduler.a<K>>() { // from class: com.oplus.gallery.business_lib.model.data.fastcapture.SingleScheduler$records$2.1
                    public /* bridge */ boolean containsValue(SingleScheduler.a<Object> aVar) {
                        return super.containsValue((Object) aVar);
                    }

                    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Set<java.util.Map$Entry<java.lang.Object, com.oplus.gallery.business_lib.model.data.fastcapture.SingleScheduler$a<java.lang.Object>>>, java.util.Set<java.util.Map$Entry<K, com.oplus.gallery.business_lib.model.data.fastcapture.SingleScheduler$a<K>>> */
                    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
                    public final /* bridge */ Set<Map.Entry<K, SingleScheduler.a<K>>> entrySet() {
                        return getEntries();
                    }

                    public /* bridge */ Set<Map.Entry<Object, SingleScheduler.a<Object>>> getEntries() {
                        return super.entrySet();
                    }

                    public /* bridge */ Set<Object> getKeys() {
                        return super.keySet();
                    }

                    public /* bridge */ int getSize() {
                        return super.size();
                    }

                    public /* bridge */ Collection<SingleScheduler.a<Object>> getValues() {
                        return super.values();
                    }

                    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Set<java.lang.Object>, java.util.Set<K> */
                    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
                    public final /* bridge */ Set<K> keySet() {
                        return getKeys();
                    }

                    public /* bridge */ boolean remove(Object obj, SingleScheduler.a<Object> aVar) {
                        return super.remove(obj, (Object) aVar);
                    }

                    @Override // java.util.LinkedHashMap
                    public boolean removeEldestEntry(Map.Entry<K, SingleScheduler.a<K>> entry) {
                        Intrinsics.checkNotNullParameter(entry, "eldest");
                        if (size() > i2) {
                            return true;
                        }
                        return false;
                    }

                    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
                    public final /* bridge */ int size() {
                        return getSize();
                    }

                    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Collection<com.oplus.gallery.business_lib.model.data.fastcapture.SingleScheduler$a<java.lang.Object>>, java.util.Collection<com.oplus.gallery.business_lib.model.data.fastcapture.SingleScheduler$a<K>> */
                    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
                    public final /* bridge */ Collection<SingleScheduler.a<K>> values() {
                        return getValues();
                    }

                    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
                    public final /* bridge */ boolean containsValue(Object obj) {
                        if (!(obj instanceof SingleScheduler.a)) {
                            return false;
                        }
                        return containsValue((SingleScheduler.a) obj);
                    }

                    @Override // java.util.Map, java.util.HashMap
                    public final /* bridge */ boolean remove(Object obj, Object obj2) {
                        if (obj != null && (obj2 instanceof SingleScheduler.a)) {
                            return remove(obj, (SingleScheduler.a) obj2);
                        }
                        return false;
                    }
                };
            }
        });
    }
}
