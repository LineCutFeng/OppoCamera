package com.baidu.mapsdkplatform.comapi.commonutils.b;

import com.oplus.aiunit.vision.kj1;

/* compiled from: DownloadThreadInfo.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f903a;
    private int b;
    private int c;

    public a(int i, int i2, int i3) {
        this.f903a = i;
        this.b = i2;
        this.c = i3;
    }

    public int a() {
        return this.c;
    }

    public int b() {
        return this.b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DownloadThreadInfo{id=");
        sb.append(this.f903a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        return kj1.a(sb, this.c, '}');
    }

    public void a(int i) {
        this.c = i;
    }
}
