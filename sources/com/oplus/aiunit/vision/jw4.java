package com.oplus.aiunit.vision;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;

/* compiled from: CountOutputStream.java */
/* loaded from: classes.dex */
public final class jw4 extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final OutputStream f6070a;
    public int b = 0;

    public jw4(ByteArrayOutputStream byteArrayOutputStream) {
        this.f6070a = byteArrayOutputStream;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        this.f6070a.write(bArr, i, i2);
        this.b += i2;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f6070a.write(bArr);
        this.b += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.f6070a.write(i);
        this.b++;
    }
}
