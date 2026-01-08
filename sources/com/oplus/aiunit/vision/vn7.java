package com.oplus.aiunit.vision;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaceEntry.kt */
/* loaded from: classes8.dex */
public final class vn7 implements Comparable<vn7> {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public int f11341a;
    @JvmField
    public long b;
    @JvmField
    public int c;
    @JvmField
    public int d;
    @JvmField
    public int e;
    @JvmField
    public String f;
    @JvmField
    public float g;
    @JvmField
    public float h;
    @JvmField
    public float i;
    @JvmField
    public float j;
    @JvmField
    public float k;
    @JvmField
    public float l;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(vn7 vn7) {
        vn7 vn72 = vn7;
        Intrinsics.checkNotNullParameter(vn72, "faceEntry");
        return -((int) Math.signum((float) (this.c - vn72.c)));
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return super.hashCode();
    }
}
