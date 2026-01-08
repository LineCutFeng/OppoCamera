package com.oplus.aiunit.vision;

/* compiled from: MemoriesConfigInfo.java */
/* loaded from: classes8.dex */
public final class mtc {

    /* renamed from: a  reason: collision with root package name */
    public final String f7326a;
    public final int b;
    public final int c;
    public final int d;

    public mtc(String str, int i, int i2, int i3) {
        this.f7326a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MemoriesConfigInfo{mMemoriesClass=");
        sb.append(this.f7326a);
        sb.append(", mMemoriesGroupType=");
        sb.append(this.b);
        sb.append(", mHighPriority=");
        sb.append(this.c);
        sb.append(", mNormalPriority=");
        return kj1.a(sb, this.d, '}');
    }
}
