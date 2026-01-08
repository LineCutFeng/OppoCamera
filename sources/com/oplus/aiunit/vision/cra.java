package com.oplus.aiunit.vision;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: IdentityCache.java */
/* loaded from: classes8.dex */
public final class cra<K, V> {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<K, a<K, V>> f2960a = new HashMap<>();
    public final ReferenceQueue<V> b = new ReferenceQueue<>();

    /* compiled from: IdentityCache.java */
    /* loaded from: classes8.dex */
    public static class a<K, V> extends WeakReference<V> {

        /* renamed from: a  reason: collision with root package name */
        public final K f2961a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Object obj, fue fue, ReferenceQueue referenceQueue) {
            super(fue, referenceQueue);
            this.f2961a = obj;
        }
    }

    public final void a() {
        ReferenceQueue<V> referenceQueue = this.b;
        for (a aVar = (a) referenceQueue.poll(); aVar != null; aVar = (a) referenceQueue.poll()) {
            HashMap<K, a<K, V>> hashMap = this.f2960a;
            K k = aVar.f2961a;
            a<K, V> aVar2 = hashMap.get(k);
            if (aVar2 == null || aVar2.get() == null) {
                hashMap.remove(k);
            }
        }
    }
}
