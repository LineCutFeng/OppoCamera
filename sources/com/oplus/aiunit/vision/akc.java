package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;

/* compiled from: MediaExpandEntry.java */
/* loaded from: classes9.dex */
public final class akc {

    /* renamed from: a  reason: collision with root package name */
    public int f1965a;
    public String b;
    public long e;
    public long f;
    public long g;
    public long h;
    public String j;
    public int k;
    public String m;
    public String n;
    public String p;
    public double c = Double.NaN;
    public double d = Double.NaN;
    public int i = -1;
    public int l = -1;
    public boolean o = false;

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaExpandEntry{id: ");
        sb.append(this.f1965a);
        sb.append(", tagFlags: ");
        sb.append(this.e);
        sb.append(", extTagFlags: ");
        sb.append(this.f);
        sb.append(", datetaken: ");
        sb.append(this.g);
        sb.append(", orientation: ");
        sb.append(this.i);
        sb.append(", description: null, resolution: ");
        sb.append(this.j);
        sb.append(", mDuration: ");
        sb.append(this.k);
        sb.append(", mTitle: ");
        sb.append(this.m);
        sb.append(", mCodecType: ");
        return vdo.a(sb, this.n, "}");
    }
}
