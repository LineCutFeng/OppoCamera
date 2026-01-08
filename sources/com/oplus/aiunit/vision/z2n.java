package com.oplus.aiunit.vision;

/* compiled from: UIItem.java */
/* loaded from: classes11.dex */
public final class z2n<K> {

    /* renamed from: a  reason: collision with root package name */
    public float f12823a;
    public float b;
    public final K c;
    public final uan d;
    public final uan e;
    public final uan f;
    public final uan g;
    public final cpm h;

    public z2n() {
        this(null);
    }

    public final String toString() {
        return "UIItem{mTarget=" + this.c + ", size=( " + this.f12823a + "," + this.b + "), startPos =:" + this.e + ", startVel =:" + this.g + "}@" + hashCode();
    }

    public z2n(K k) {
        this.f12823a = 0.0f;
        this.b = 0.0f;
        this.d = new uan(0.0f, 0.0f);
        this.e = new uan(0.0f, 0.0f);
        this.f = new uan(1.0f, 1.0f);
        this.g = new uan(0.0f, 0.0f);
        this.h = new cpm();
        this.c = k;
    }
}
