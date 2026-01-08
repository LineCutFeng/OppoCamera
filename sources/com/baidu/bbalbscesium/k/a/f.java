package com.baidu.bbalbscesium.k.a;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    final b f526a;
    final int b;
    byte[] c;

    public f(b bVar) {
        this.f526a = bVar;
        this.b = bVar.a();
    }

    public final int a() {
        return this.b;
    }

    public abstract void a(boolean z, String str, byte[] bArr, byte[] bArr2);

    public abstract void a(byte[] bArr, int i, int i2, byte[] bArr2, int i3);

    public final b b() {
        return this.f526a;
    }

    public abstract String c();

    public abstract void c(byte[] bArr, int i, int i2, byte[] bArr2, int i3);

    public void d(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        c(bArr, i, i2, bArr2, i3);
    }

    public abstract void e();

    public abstract void f();

    public abstract void g();

    public void b(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        a(bArr, i, i2, bArr2, i3);
    }

    public final byte[] d() {
        return this.c;
    }
}
