package com.oplus.aiunit.vision;

/* compiled from: PageVisitBean.java */
/* loaded from: classes11.dex */
public final class dqe extends imm {
    public String d;
    public long e;
    public String f;

    @Override // com.oplus.aiunit.vision.imm
    public final int b() {
        return 1003;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("time is :");
        sb.append(this.d);
        sb.append("\nduration is :");
        sb.append(this.e);
        sb.append("\nactivities is :");
        return vdo.a(sb, this.f, "\n");
    }
}
