package com.baidu.bbalbscesium.o;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private long f544a;

    public b() {
        this(0);
    }

    public long a() {
        return this.f544a;
    }

    public void b(long j) {
        this.f544a = j;
    }

    public b(long j) {
        this.f544a = j;
    }

    public long a(long j) {
        return this.f544a & j;
    }

    public boolean a(long j, long j2) {
        long j3 = this.f544a;
        long j4 = (j & j2) | ((~j2) & j3);
        this.f544a = j4;
        return (j4 ^ j3) != 0;
    }
}
