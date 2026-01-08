package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pdi;
import java.util.HashSet;
import java.util.LinkedList;

/* compiled from: AnalyzeContext.java */
/* loaded from: classes8.dex */
public final class bt0 {
    public int c;
    public int d;
    public int e;
    public String i;
    public boolean j = false;

    /* renamed from: a  reason: collision with root package name */
    public char[] f2508a = new char[4096];
    public int[] b = new int[4096];
    public final HashSet f = new HashSet();
    public pdi g = new pdi();
    public final LinkedList<kmb> h = new LinkedList<>();

    public final void a(kmb kmb) {
        kmb kmb2;
        String valueOf = String.valueOf(this.f2508a, kmb.b, kmb.c);
        if (valueOf == null) {
            kmb.d = "";
            kmb.c = 0;
        } else {
            kmb.d = valueOf;
            kmb.c = valueOf.length();
        }
        pdi pdi = this.g;
        pdi.getClass();
        pdi.a aVar = new pdi.a(kmb);
        int i = pdi.c;
        if (i == 0) {
            pdi.f8447a = aVar;
            pdi.b = aVar;
            pdi.c = i + 1;
        } else if (pdi.b.c.compareTo(kmb) != 0) {
            if (pdi.b.c.compareTo(kmb) < 0) {
                pdi.a aVar2 = pdi.b;
                aVar2.b = aVar;
                aVar.f8448a = aVar2;
                pdi.b = aVar;
                pdi.c++;
            } else if (pdi.f8447a.c.compareTo(kmb) > 0) {
                pdi.a aVar3 = pdi.f8447a;
                aVar3.f8448a = aVar;
                aVar.b = aVar3;
                pdi.f8447a = aVar;
                pdi.c++;
            } else {
                pdi.a aVar4 = pdi.b;
                while (true) {
                    kmb2 = aVar.c;
                    if (aVar4 == null || aVar4.c.compareTo(kmb2) <= 0) {
                        break;
                    }
                    aVar4 = aVar4.f8448a;
                }
                if (aVar4.c.compareTo(kmb2) != 0 && aVar4.c.compareTo(kmb2) < 0) {
                    aVar.f8448a = aVar4;
                    aVar.b = aVar4.b;
                    aVar4.b.f8448a = aVar;
                    aVar4.b = aVar;
                    pdi.c++;
                }
            }
        }
    }

    public final void b() {
        this.f.clear();
        this.g = new pdi();
        this.e = 0;
        this.c = 0;
        this.b = new int[4096];
        this.d = 0;
        this.h.clear();
        this.f2508a = new char[4096];
        this.j = false;
    }
}
