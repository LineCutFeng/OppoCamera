package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.a;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes.dex */
public abstract class u extends r implements Iterable<d> {

    /* renamed from: a  reason: collision with root package name */
    public Vector f842a = new Vector();
    public boolean b = false;

    public u() {
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof u)) {
            return false;
        }
        u uVar = (u) rVar;
        if (this.f842a.size() != uVar.f842a.size()) {
            return false;
        }
        Enumeration elements = this.f842a.elements();
        Enumeration elements2 = uVar.f842a.elements();
        while (elements.hasMoreElements()) {
            d dVar = (d) elements.nextElement();
            if (dVar == null) {
                dVar = t0.f840a;
            }
            d dVar2 = (d) elements2.nextElement();
            if (dVar2 == null) {
                dVar2 = t0.f840a;
            }
            r c = dVar.c();
            r c2 = dVar2.c();
            if (c != c2 && !c.equals(c2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return true;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final r g() {
        if (this.b) {
            b1 b1Var = new b1();
            b1Var.f842a = this.f842a;
            return b1Var;
        }
        Vector vector = new Vector();
        for (int i = 0; i != this.f842a.size(); i++) {
            vector.addElement(this.f842a.elementAt(i));
        }
        b1 b1Var2 = new b1();
        b1Var2.f842a = vector;
        b1Var2.i();
        return b1Var2;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final r h() {
        m1 m1Var = new m1();
        m1Var.f842a = this.f842a;
        return m1Var;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        Enumeration elements = this.f842a.elements();
        int size = this.f842a.size();
        while (elements.hasMoreElements()) {
            Object obj = (d) elements.nextElement();
            if (obj == null) {
                obj = t0.f840a;
            }
            size = (size * 17) ^ obj.hashCode();
        }
        return size;
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:57)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:15)
        */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0059, code lost:
        if ((r13 & 255) < (r14 & 255)) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0060, code lost:
        if (r11 == r7.length) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0062, code lost:
        r11 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0069  */
    public final void i() {
        /*
            r15 = this;
            java.lang.String r0 = "cannot encode object added to SET"
            java.lang.String r1 = "DER"
            boolean r2 = r15.b
            if (r2 != 0) goto L_0x0090
            r2 = 1
            r15.b = r2
            java.util.Vector r3 = r15.f842a
            int r3 = r3.size()
            if (r3 <= r2) goto L_0x0090
            java.util.Vector r3 = r15.f842a
            int r3 = r3.size()
            int r3 = r3 - r2
            r4 = r2
        L_0x001b:
            if (r4 == 0) goto L_0x0090
            java.util.Vector r4 = r15.f842a
            r5 = 0
            java.lang.Object r4 = r4.elementAt(r5)
            com.baidu.mapauto.auth.org.spongycastle.asn1.d r4 = (com.baidu.mapauto.auth.org.spongycastle.asn1.d) r4
            com.baidu.mapauto.auth.org.spongycastle.asn1.r r4 = r4.c()     // Catch: IOException -> 0x008a
            byte[] r4 = r4.a(r1)     // Catch: IOException -> 0x008a
            r7 = r4
            r4 = r5
            r6 = r4
            r8 = r6
        L_0x0032:
            if (r8 == r3) goto L_0x0087
            java.util.Vector r9 = r15.f842a
            int r10 = r8 + 1
            java.lang.Object r9 = r9.elementAt(r10)
            com.baidu.mapauto.auth.org.spongycastle.asn1.d r9 = (com.baidu.mapauto.auth.org.spongycastle.asn1.d) r9
            com.baidu.mapauto.auth.org.spongycastle.asn1.r r9 = r9.c()     // Catch: IOException -> 0x0081
            byte[] r9 = r9.a(r1)     // Catch: IOException -> 0x0081
            int r11 = r7.length
            int r12 = r9.length
            int r11 = java.lang.Math.min(r11, r12)
            r12 = r5
        L_0x004d:
            if (r12 == r11) goto L_0x005f
            byte r13 = r7[r12]
            byte r14 = r9[r12]
            if (r13 == r14) goto L_0x005c
            r11 = r13 & 255(0xff, float:3.57E-43)
            r12 = r14 & 255(0xff, float:3.57E-43)
            if (r11 >= r12) goto L_0x0064
            goto L_0x0062
        L_0x005c:
            int r12 = r12 + 1
            goto L_0x004d
        L_0x005f:
            int r12 = r7.length
            if (r11 != r12) goto L_0x0064
        L_0x0062:
            r11 = r2
            goto L_0x0065
        L_0x0064:
            r11 = r5
        L_0x0065:
            if (r11 == 0) goto L_0x0069
            r7 = r9
            goto L_0x007f
        L_0x0069:
            java.util.Vector r4 = r15.f842a
            java.lang.Object r4 = r4.elementAt(r8)
            java.util.Vector r6 = r15.f842a
            java.lang.Object r9 = r6.elementAt(r10)
            r6.setElementAt(r9, r8)
            java.util.Vector r6 = r15.f842a
            r6.setElementAt(r4, r10)
            r6 = r2
            r4 = r8
        L_0x007f:
            r8 = r10
            goto L_0x0032
        L_0x0081:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            r15.<init>(r0)
            throw r15
        L_0x0087:
            r3 = r4
            r4 = r6
            goto L_0x001b
        L_0x008a:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            r15.<init>(r0)
            throw r15
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapauto.auth.org.spongycastle.asn1.u.i():void");
    }

    @Override // java.lang.Iterable
    public final Iterator<d> iterator() {
        d[] dVarArr = new d[this.f842a.size()];
        for (int i = 0; i != this.f842a.size(); i++) {
            dVarArr[i] = (d) this.f842a.elementAt(i);
        }
        return new a.C0020a(dVarArr);
    }

    @Override // java.lang.Object
    public final String toString() {
        return this.f842a.toString();
    }

    public u(e eVar) {
        for (int i = 0; i != eVar.a(); i++) {
            this.f842a.addElement(eVar.a(i));
        }
    }
}
