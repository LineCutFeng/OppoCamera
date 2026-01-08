package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;

/* compiled from: NodeLayoutParam.kt */
/* loaded from: classes8.dex */
public final class okd {

    /* renamed from: a  reason: collision with root package name */
    public int f8095a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public is1 q;

    public final void a(int i) {
        this.f8095a = i;
        is1 is1 = this.q;
        if (is1 != null) {
            is1.f5616a = i;
        }
    }

    public final void b(int i) {
        this.j = i;
        this.i = (this.h + i) - 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[TimeNode: index=");
        sb.append(this.f8095a);
        sb.append(", rect=[");
        sb.append(this.b);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.c);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.e);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.g);
        sb.append("], firstItem=");
        sb.append(this.h);
        sb.append(", itemCount=");
        sb.append(this.j);
        sb.append(", firstBlock=");
        sb.append(this.k);
        sb.append(", blockCount=");
        sb.append(this.m);
        sb.append(", firstRow=");
        sb.append(this.n);
        sb.append(", rowCount=");
        return kj1.a(sb, this.p, ']');
    }
}
