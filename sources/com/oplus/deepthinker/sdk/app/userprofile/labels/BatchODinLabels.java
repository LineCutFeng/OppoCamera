package com.oplus.deepthinker.sdk.app.userprofile.labels;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.q15;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BatchODinLabels.kt */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0017\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R(\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/userprofile/labels/BatchODinLabels;", "", "oDinLabelMap", "", "", "Lcom/oplus/deepthinker/sdk/app/userprofile/labels/ODinLabel;", "(Ljava/util/Map;)V", "getODinLabelMap", "()Ljava/util/Map;", "setODinLabelMap", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class BatchODinLabels {
    private Map<String, ODinLabel> oDinLabelMap;

    public BatchODinLabels(Map<String, ODinLabel> map) {
        this.oDinLabelMap = map;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.deepthinker.sdk.app.userprofile.labels.BatchODinLabels */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BatchODinLabels copy$default(BatchODinLabels batchODinLabels, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = batchODinLabels.oDinLabelMap;
        }
        return batchODinLabels.copy(map);
    }

    public final Map<String, ODinLabel> component1() {
        return this.oDinLabelMap;
    }

    public final BatchODinLabels copy(Map<String, ODinLabel> map) {
        return new BatchODinLabels(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof BatchODinLabels) && Intrinsics.areEqual(this.oDinLabelMap, ((BatchODinLabels) obj).oDinLabelMap)) {
            return true;
        }
        return false;
    }

    public final Map<String, ODinLabel> getODinLabelMap() {
        return this.oDinLabelMap;
    }

    public int hashCode() {
        Map<String, ODinLabel> map = this.oDinLabelMap;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final void setODinLabelMap(Map<String, ODinLabel> map) {
        this.oDinLabelMap = map;
    }

    public String toString() {
        return q15.b(new StringBuilder("BatchODinLabels(oDinLabelMap="), this.oDinLabelMap, ')');
    }
}
