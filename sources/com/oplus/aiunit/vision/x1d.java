package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import java.util.ArrayDeque;

/* compiled from: ModelCache.java */
/* loaded from: classes5.dex */
public final class x1d<A, B> {

    /* renamed from: a  reason: collision with root package name */
    public final w1d f11934a = new w1d();

    /* compiled from: ModelCache.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static final class a<A> {
        public static final ArrayDeque d = new ArrayDeque(0);

        /* renamed from: a  reason: collision with root package name */
        public int f11935a;
        public int b;
        public A c;

        static {
            char[] cArr = l9n.f6675a;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        public static a a(Object obj) {
            a aVar;
            ArrayDeque arrayDeque = d;
            synchronized (arrayDeque) {
                aVar = (a) arrayDeque.poll();
            }
            if (aVar == null) {
                aVar = new a();
            }
            aVar.c = obj;
            aVar.b = 0;
            aVar.f11935a = 0;
            return aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.b == aVar.b && this.f11935a == aVar.f11935a && this.c.equals(aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + (((this.f11935a * 31) + this.b) * 31);
        }
    }
}
