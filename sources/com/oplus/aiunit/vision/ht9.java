package com.oplus.aiunit.vision;

/* compiled from: HdrTransformInitParameter.java */
/* loaded from: classes11.dex */
public final class ht9 extends nq1 {
    public int b = 0;
    public int c = -1;
    public int d = -1;
    public int e = 0;
    public int f = 0;

    public ht9() {
        super(2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HdrTransformInitParameter{mRenderMode: ");
        sb.append(this.b);
        sb.append(", mTmcMode: ");
        sb.append(this.c);
        sb.append(", mCameraMode: ");
        sb.append(this.d);
        sb.append(", mTransformMode: ");
        sb.append(this.e);
        sb.append(", mProcessFlags: ");
        return kj1.a(sb, this.f, '}');
    }
}
