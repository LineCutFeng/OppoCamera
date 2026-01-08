package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* loaded from: classes.dex */
public final class b0 extends n {
    public n[] b;

    /* loaded from: classes.dex */
    public class a implements Enumeration {

        /* renamed from: a  reason: collision with root package name */
        public int f806a = 0;

        public a() {
        }

        @Override // java.util.Enumeration
        public final boolean hasMoreElements() {
            if (this.f806a < b0.this.b.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.Enumeration
        public final Object nextElement() {
            n[] nVarArr = b0.this.b;
            int i = this.f806a;
            this.f806a = i + 1;
            return nVarArr[i];
        }
    }

    public b0(byte[] bArr) {
        super(bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        pVar.a(36);
        pVar.a(128);
        Enumeration j = j();
        while (j.hasMoreElements()) {
            pVar.a((d) j.nextElement());
        }
        pVar.a(0);
        pVar.a(0);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        Enumeration j = j();
        int i = 0;
        while (j.hasMoreElements()) {
            i += ((d) j.nextElement()).c().e();
        }
        return i + 2 + 2;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return true;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.n
    public final byte[] i() {
        return this.f828a;
    }

    public final Enumeration j() {
        int i;
        if (this.b != null) {
            return new a();
        }
        Vector vector = new Vector();
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f828a;
            if (i2 >= bArr.length) {
                return vector.elements();
            }
            int i3 = i2 + 1000;
            if (i3 > bArr.length) {
                i = bArr.length;
            } else {
                i = i3;
            }
            int i4 = i - i2;
            byte[] bArr2 = new byte[i4];
            System.arraycopy(bArr, i2, bArr2, 0, i4);
            vector.addElement(new v0(bArr2));
            i2 = i3;
        }
    }

    public b0(n[] nVarArr) {
        super(a(nVarArr));
        this.b = nVarArr;
    }

    public static byte[] a(n[] nVarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i != nVarArr.length; i++) {
            try {
                byteArrayOutputStream.write(((v0) nVarArr[i]).f828a);
            } catch (IOException e) {
                StringBuilder a2 = b.a("exception converting octets ");
                a2.append(e.toString());
                throw new IllegalArgumentException(a2.toString());
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException(nVarArr[i].getClass().getName().concat(" found in input should only contain DEROctetString"));
            }
        }
        return byteArrayOutputStream.toByteArray();
    }
}
