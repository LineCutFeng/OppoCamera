package com.oplus.aiunit.vision;

import android.util.SparseArray;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ae8 {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f1895a;
    public final SparseArray b;

    public ae8(float[] fArr, SparseArray sparseArray) {
        Intrinsics.checkNotNullParameter(fArr, "embedding");
        Intrinsics.checkNotNullParameter(sparseArray, "sparse");
        this.f1895a = fArr;
        this.b = sparseArray;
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
        if (!Intrinsics.areEqual(ae8.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ai.slp.aiunit.EmbeddingData");
        ae8 ae8 = (ae8) obj;
        if (Arrays.equals(this.f1895a, ae8.f1895a) && Intrinsics.areEqual(this.b, ae8.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Arrays.hashCode(this.f1895a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmbeddingData(embedding=");
        zd8.a(this.f1895a, sb, ", sparse=");
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }
}
