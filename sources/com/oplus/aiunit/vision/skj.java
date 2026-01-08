package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class skj {

    /* renamed from: a  reason: collision with root package name */
    public final int f9970a;
    public final long[] b;
    public final float[] c;
    public final float[] d;

    public skj(int i, long[] jArr, float[] fArr, float[] fArr2) {
        Intrinsics.checkNotNullParameter(jArr, "idArray");
        Intrinsics.checkNotNullParameter(fArr, "scoreArray");
        Intrinsics.checkNotNullParameter(fArr2, "textEmbedding");
        this.f9970a = i;
        this.b = jArr;
        this.c = fArr;
        this.d = fArr2;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(skj.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ai.slp.engine.SearchResult");
        skj skj = (skj) obj;
        if (this.f9970a == skj.f9970a && Arrays.equals(this.b, skj.b) && Arrays.equals(this.c, skj.c) && Arrays.equals(this.d, skj.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.b);
        return Arrays.hashCode(this.d) + ij8.a(this.c, (hashCode + (this.f9970a * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResult(code=");
        sb.append(this.f9970a);
        sb.append(", idArray=");
        sb.append(Arrays.toString(this.b));
        sb.append(", scoreArray=");
        zd8.a(this.c, sb, ", textEmbedding=");
        sb.append(Arrays.toString(this.d));
        sb.append(')');
        return sb.toString();
    }
}
