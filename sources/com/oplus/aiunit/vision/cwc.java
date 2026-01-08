package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemoryCache.kt */
/* loaded from: classes9.dex */
public final class cwc<T> {

    /* renamed from: a  reason: collision with root package name */
    public final a<String, T> f3021a;

    /* compiled from: MemoryCache.kt */
    /* loaded from: classes9.dex */
    public static final class a<K, V> extends LinkedHashMap<K, V> {
        private final int maxSize;

        public a(int i) {
            super(i, 0.75f, true);
            this.maxSize = i;
        }

        @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
        public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
            return (Set<Map.Entry<K, V>>) getEntries();
        }

        public /* bridge */ Set<Map.Entry<Object, Object>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<Object> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<Object> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
        public final /* bridge */ Set<K> keySet() {
            return (Set<K>) getKeys();
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, V> entry) {
            if (size() > this.maxSize) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
        public final /* bridge */ Collection<V> values() {
            return (Collection<V>) getValues();
        }
    }

    public cwc(int i) {
        this.f3021a = new a<>(i);
    }

    public final T a(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return this.f3021a.get(str);
    }

    public final void b(Object obj, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.f3021a.put(str, obj);
    }
}
