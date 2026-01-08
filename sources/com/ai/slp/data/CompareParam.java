package com.ai.slp.data;

import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.ym4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/ai/slp/data/CompareParam;", "", "embeddingWeight", "", "sparseWeight", EventType.EventAssociationExtra.THRESHOLD, "(FFF)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "clipsdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CompareParam {
    @JvmField
    public final float embeddingWeight;
    @JvmField
    public final float sparseWeight;
    @JvmField
    public final float threshold;

    public CompareParam(float f, float f2, float f3) {
        this.embeddingWeight = f;
        this.sparseWeight = f2;
        this.threshold = f3;
    }

    public static /* synthetic */ CompareParam copy$default(CompareParam compareParam, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = compareParam.embeddingWeight;
        }
        if ((i & 2) != 0) {
            f2 = compareParam.sparseWeight;
        }
        if ((i & 4) != 0) {
            f3 = compareParam.threshold;
        }
        return compareParam.copy(f, f2, f3);
    }

    public final float component1() {
        return this.embeddingWeight;
    }

    public final float component2() {
        return this.sparseWeight;
    }

    public final float component3() {
        return this.threshold;
    }

    public final CompareParam copy(float f, float f2, float f3) {
        return new CompareParam(f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompareParam)) {
            return false;
        }
        CompareParam compareParam = (CompareParam) obj;
        if (Float.compare(this.embeddingWeight, compareParam.embeddingWeight) == 0 && Float.compare(this.sparseWeight, compareParam.sparseWeight) == 0 && Float.compare(this.threshold, compareParam.threshold) == 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Float.hashCode(this.threshold) + ym4.a(this.sparseWeight, Float.hashCode(this.embeddingWeight) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CompareParam(embeddingWeight=");
        sb.append(this.embeddingWeight);
        sb.append(", sparseWeight=");
        sb.append(this.sparseWeight);
        sb.append(", threshold=");
        return tue.b(sb, this.threshold, ')');
    }
}
