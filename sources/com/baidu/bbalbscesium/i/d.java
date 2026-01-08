package com.baidu.bbalbscesium.i;

import java.util.Arrays;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f496a = false;

    public static void a(byte[] bArr, byte[] bArr2, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("start should be more than zero!");
        } else if (bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("dst array should not be null or empty");
        } else if (bArr2 == null || bArr2.length == 0) {
            throw new IllegalArgumentException("src array should not be null or empty");
        } else if (bArr.length >= bArr2.length) {
            if (bArr.length >= bArr2.length + i) {
                System.arraycopy(bArr2, 0, bArr, i, bArr2.length);
                return;
            }
            throw new IllegalArgumentException("start should be less than:" + (bArr.length - bArr2.length));
        } else {
            throw new IllegalArgumentException("dst array length should be longer than:" + bArr2.length);
        }
    }

    public static byte[] a(byte[] bArr, int i) {
        if (bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("original array should not be null or empty");
        } else if (i >= 0) {
            return Arrays.copyOf(bArr, i);
        } else {
            throw new IllegalArgumentException("length should be more than zero!");
        }
    }
}
