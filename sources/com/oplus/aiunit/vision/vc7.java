package com.oplus.aiunit.vision;

/* compiled from: ExceptionBean.java */
/* loaded from: classes11.dex */
public final class vc7 extends imm {
    public long d;
    public String e;
    public int f;

    @Override // com.oplus.aiunit.vision.imm
    public final int b() {
        return 1004;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("exception is :");
        sb.append(this.e);
        sb.append("\ncount is :");
        sb.append(this.f);
        sb.append("\ntime is :");
        return tmc.a(sb, this.d, "\n");
    }
}
