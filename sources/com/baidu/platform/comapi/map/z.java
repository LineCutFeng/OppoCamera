package com.baidu.platform.comapi.map;

import com.oplus.aiunit.vision.p15;

/* compiled from: Style.java */
/* loaded from: classes.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    private int f1151a;
    private int b;
    private int c;
    private int d;

    public static int c(int i) {
        return ((i & 16711680) >> 16) | (-16777216 & i) | ((i & 255) << 16) | (65280 & i);
    }

    public z a(int i) {
        this.f1151a = i;
        return this;
    }

    public z b(int i) {
        this.b = i;
        return this;
    }

    public int d() {
        return this.b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Style: color:");
        sb.append(Integer.toHexString(this.f1151a));
        sb.append(" width:");
        sb.append(this.b);
        sb.append(" fillcolor:");
        return p15.a(this.c, sb);
    }

    public int a() {
        return this.f1151a;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }
}
