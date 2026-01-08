package com.baidu.bbalbscesium.k.d;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private c f533a;

    private a() {
    }

    public static a a() {
        a aVar = new a();
        c cVar = new c();
        aVar.f533a = cVar;
        cVar.b(c.p);
        return aVar;
    }

    public void a(int i, d dVar) {
        this.f533a.a(i, dVar, b.f534a);
    }

    public final byte[] a(byte[] bArr) {
        if (bArr != null) {
            return this.f533a.a(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("Null input buffer");
    }
}
