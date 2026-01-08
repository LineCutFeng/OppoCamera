package com.oplus.aiunit.vision;

/* compiled from: IntArray.java */
/* loaded from: classes9.dex */
public final class a3b {

    /* renamed from: a  reason: collision with root package name */
    public int[] f1771a = new int[8];
    public int b = 0;

    public final void a(int i) {
        int[] iArr = this.f1771a;
        int length = iArr.length;
        int i2 = this.b;
        if (length == i2) {
            int[] iArr2 = new int[i2 + i2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f1771a = iArr2;
        }
        int[] iArr3 = this.f1771a;
        int i3 = this.b;
        this.b = i3 + 1;
        iArr3[i3] = i;
    }
}
