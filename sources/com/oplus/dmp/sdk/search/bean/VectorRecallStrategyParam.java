package com.oplus.dmp.sdk.search.bean;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.j61;
import com.oplus.aiunit.vision.l65;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class VectorRecallStrategyParam {
    @SerializedName("fieldNames")
    private final List<String> mFieldNames;
    @SerializedName("limit")
    private final float mLimit;
    @SerializedName("topK")
    private final int mTopK;

    public VectorRecallStrategyParam() {
        this(null, 0, 0.0f, 7, null);
    }

    private final List<String> component1() {
        return this.mFieldNames;
    }

    private final int component2() {
        return this.mTopK;
    }

    private final float component3() {
        return this.mLimit;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.dmp.sdk.search.bean.VectorRecallStrategyParam */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VectorRecallStrategyParam copy$default(VectorRecallStrategyParam vectorRecallStrategyParam, List list, int i, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = vectorRecallStrategyParam.mFieldNames;
        }
        if ((i2 & 2) != 0) {
            i = vectorRecallStrategyParam.mTopK;
        }
        if ((i2 & 4) != 0) {
            f = vectorRecallStrategyParam.mLimit;
        }
        return vectorRecallStrategyParam.copy(list, i, f);
    }

    public final VectorRecallStrategyParam copy(List<String> list, int i, float f) {
        return new VectorRecallStrategyParam(list, i, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VectorRecallStrategyParam)) {
            return false;
        }
        VectorRecallStrategyParam vectorRecallStrategyParam = (VectorRecallStrategyParam) obj;
        if (Intrinsics.areEqual(this.mFieldNames, vectorRecallStrategyParam.mFieldNames) && this.mTopK == vectorRecallStrategyParam.mTopK && Float.compare(this.mLimit, vectorRecallStrategyParam.mLimit) == 0) {
            return true;
        }
        return false;
    }

    public final List<String> getFieldNames() {
        return this.mFieldNames;
    }

    public int hashCode() {
        int i;
        List<String> list = this.mFieldNames;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        return Float.hashCode(this.mLimit) + l65.a(this.mTopK, i * 31, 31);
    }

    public String toString() {
        List<String> list = this.mFieldNames;
        int i = this.mTopK;
        float f = this.mLimit;
        StringBuilder sb = new StringBuilder("VectorRecallStrategyParam(mFieldNames=");
        sb.append(list);
        sb.append(", mTopK=");
        sb.append(i);
        sb.append(", mLimit=");
        return j61.a(sb, f, ")");
    }

    public VectorRecallStrategyParam(List<String> list, int i, float f) {
        this.mFieldNames = list;
        this.mTopK = i;
        this.mLimit = f;
    }

    public /* synthetic */ VectorRecallStrategyParam(List list, int i, float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? -1.0f : f);
    }
}
