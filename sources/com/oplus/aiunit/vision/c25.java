package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class c25 {

    /* renamed from: a  reason: collision with root package name */
    public static final int f2623a = a(4, 2);
    public static final int b = a(5, 1);

    static {
        a(0, 1);
        a(0, 2);
        a(0, 3);
        a(0, 4);
        a(1, 1);
        a(4, 1);
        a(4, 3);
        a(4, 4);
        a(5, 2);
        a(5, 3);
        a(5, 4);
        a(6, 1);
        a(6, 2);
        a(6, 3);
        a(6, 4);
    }

    public static final int a(int i, int i2) {
        if (i2 <= 0 || i2 >= 512) {
            throw new UnsupportedOperationException("Channels count should be 1..511");
        } else if (i >= 0 && i < 8) {
            return (i & 7) + ((i2 - 1) << 3);
        } else {
            throw new UnsupportedOperationException("Data type depth should be 0..7");
        }
    }
}
