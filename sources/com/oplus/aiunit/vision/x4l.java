package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: SpscLinkedArrayQueue.java */
/* loaded from: classes4.dex */
public final class x4l<T> implements sqk {
    public static final int i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object j = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final AtomicLong f11970a;
    public int b;
    public long c;
    public final int d;
    public AtomicReferenceArray<Object> e;
    public final int f;
    public AtomicReferenceArray<Object> g;
    public final AtomicLong h = new AtomicLong();

    public x4l(int i2) {
        AtomicLong atomicLong = new AtomicLong();
        this.f11970a = atomicLong;
        int numberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i2) - 1));
        int i3 = numberOfLeadingZeros - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(numberOfLeadingZeros + 1);
        this.e = atomicReferenceArray;
        this.d = i3;
        this.b = Math.min(numberOfLeadingZeros / 4, i);
        this.g = atomicReferenceArray;
        this.f = i3;
        this.c = (long) (i3 - 1);
        atomicLong.lazySet(0);
    }

    public final void a() {
        while (true) {
            if (d() == null && b()) {
                return;
            }
        }
    }

    public final boolean b() {
        if (this.f11970a.get() == this.h.get()) {
            return true;
        }
        return false;
    }

    public final boolean c(T t) {
        if (t != null) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.e;
            AtomicLong atomicLong = this.f11970a;
            long j2 = atomicLong.get();
            int i2 = this.d;
            int i3 = ((int) j2) & i2;
            if (j2 < this.c) {
                atomicReferenceArray.lazySet(i3, t);
                atomicLong.lazySet(j2 + 1);
                return true;
            }
            long j3 = ((long) this.b) + j2;
            if (atomicReferenceArray.get(((int) j3) & i2) == null) {
                this.c = j3 - 1;
                atomicReferenceArray.lazySet(i3, t);
                atomicLong.lazySet(j2 + 1);
                return true;
            }
            long j4 = j2 + 1;
            if (atomicReferenceArray.get(((int) j4) & i2) == null) {
                atomicReferenceArray.lazySet(i3, t);
                atomicLong.lazySet(j4);
                return true;
            }
            AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
            this.e = atomicReferenceArray2;
            this.c = (((long) i2) + j2) - 1;
            atomicReferenceArray2.lazySet(i3, t);
            atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i3, j);
            atomicLong.lazySet(j4);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    public final T d() {
        boolean z;
        AtomicReferenceArray<Object> atomicReferenceArray = this.g;
        AtomicLong atomicLong = this.h;
        long j2 = atomicLong.get();
        int i2 = ((int) j2) & this.f;
        T t = (T) atomicReferenceArray.get(i2);
        if (t == j) {
            z = true;
        } else {
            z = false;
        }
        if (t != null && !z) {
            atomicReferenceArray.lazySet(i2, null);
            atomicLong.lazySet(j2 + 1);
            return t;
        } else if (!z) {
            return null;
        } else {
            AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(atomicReferenceArray.length() - 1);
            this.g = atomicReferenceArray2;
            T t2 = (T) atomicReferenceArray2.get(i2);
            if (t2 != null) {
                atomicReferenceArray2.lazySet(i2, null);
                atomicLong.lazySet(j2 + 1);
            }
            return t2;
        }
    }
}
