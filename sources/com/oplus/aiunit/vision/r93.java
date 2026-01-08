package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiffResult.kt */
/* loaded from: classes8.dex */
public class r93 {

    /* renamed from: a  reason: collision with root package name */
    public final String f9336a;
    public int b;
    public final int c;

    public r93(String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.f9336a = str;
        this.b = i;
        this.c = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{id: ");
        sb.append(this.f9336a);
        sb.append(" [");
        sb.append(this.b);
        sb.append("->");
        return cic.a(sb, this.c, "]}");
    }
}
