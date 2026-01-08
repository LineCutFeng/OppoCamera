package com.ai.slp.data;

import android.util.SparseArray;
import com.oplus.aiunit.vision.zd8;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J1\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/ai/slp/data/VectorData;", "", "id", "", "embeddingData", "", "sparseArray", "Landroid/util/SparseArray;", "", "(J[FLandroid/util/SparseArray;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "clipsdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class VectorData {
    @JvmField
    public float[] embeddingData;
    @JvmField
    public long id;
    @JvmField
    public SparseArray<Float> sparseArray;

    public VectorData(long j, float[] fArr, SparseArray<Float> sparseArray) {
        this.id = j;
        this.embeddingData = fArr;
        this.sparseArray = sparseArray;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ai.slp.data.VectorData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VectorData copy$default(VectorData vectorData, long j, float[] fArr, SparseArray sparseArray, int i, Object obj) {
        if ((i & 1) != 0) {
            j = vectorData.id;
        }
        if ((i & 2) != 0) {
            fArr = vectorData.embeddingData;
        }
        if ((i & 4) != 0) {
            sparseArray = vectorData.sparseArray;
        }
        return vectorData.copy(j, fArr, sparseArray);
    }

    public final long component1() {
        return this.id;
    }

    public final float[] component2() {
        return this.embeddingData;
    }

    public final SparseArray<Float> component3() {
        return this.sparseArray;
    }

    public final VectorData copy(long j, float[] fArr, SparseArray<Float> sparseArray) {
        return new VectorData(j, fArr, sparseArray);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(VectorData.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ai.slp.data.VectorData");
        VectorData vectorData = (VectorData) obj;
        if (this.id != vectorData.id) {
            return false;
        }
        float[] fArr = this.embeddingData;
        if (fArr != null) {
            float[] fArr2 = vectorData.embeddingData;
            if (fArr2 == null || !Arrays.equals(fArr, fArr2)) {
                return false;
            }
        } else if (vectorData.embeddingData != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.sparseArray, vectorData.sparseArray)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i;
        int hashCode = Long.hashCode(this.id) * 31;
        float[] fArr = this.embeddingData;
        int i2 = 0;
        if (fArr != null) {
            i = Arrays.hashCode(fArr);
        } else {
            i = 0;
        }
        int i3 = (hashCode + i) * 31;
        SparseArray<Float> sparseArray = this.sparseArray;
        if (sparseArray != null) {
            i2 = sparseArray.hashCode();
        }
        return i3 + i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VectorData(id=");
        sb.append(this.id);
        sb.append(", embeddingData=");
        zd8.a(this.embeddingData, sb, ", sparseArray=");
        sb.append(this.sparseArray);
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ VectorData(long j, float[] fArr, SparseArray sparseArray, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : fArr, (i & 4) != 0 ? null : sparseArray);
    }
}
