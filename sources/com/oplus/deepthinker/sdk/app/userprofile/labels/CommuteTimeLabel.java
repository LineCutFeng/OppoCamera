package com.oplus.deepthinker.sdk.app.userprofile.labels;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.l65;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CommuteTimeLabel.kt */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/oplus/deepthinker/sdk/app/userprofile/labels/CommuteTimeLabel;", "", "generateTime", "", "clusterTag", "", "timeClusters", "", "Lcom/oplus/deepthinker/sdk/app/userprofile/labels/TimeCluster;", "(JILjava/util/List;)V", "getClusterTag", "()I", "setClusterTag", "(I)V", "getGenerateTime", "()J", "setGenerateTime", "(J)V", "getTimeClusters", "()Ljava/util/List;", "setTimeClusters", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CommuteTimeLabel {
    private int clusterTag;
    private long generateTime;
    private List<TimeCluster> timeClusters;

    public CommuteTimeLabel() {
        this(0, 0, null, 7, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.deepthinker.sdk.app.userprofile.labels.CommuteTimeLabel */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommuteTimeLabel copy$default(CommuteTimeLabel commuteTimeLabel, long j, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = commuteTimeLabel.generateTime;
        }
        if ((i2 & 2) != 0) {
            i = commuteTimeLabel.clusterTag;
        }
        if ((i2 & 4) != 0) {
            list = commuteTimeLabel.timeClusters;
        }
        return commuteTimeLabel.copy(j, i, list);
    }

    public final long component1() {
        return this.generateTime;
    }

    public final int component2() {
        return this.clusterTag;
    }

    public final List<TimeCluster> component3() {
        return this.timeClusters;
    }

    public final CommuteTimeLabel copy(long j, int i, List<TimeCluster> list) {
        Intrinsics.checkNotNullParameter(list, "timeClusters");
        return new CommuteTimeLabel(j, i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommuteTimeLabel)) {
            return false;
        }
        CommuteTimeLabel commuteTimeLabel = (CommuteTimeLabel) obj;
        if (this.generateTime == commuteTimeLabel.generateTime && this.clusterTag == commuteTimeLabel.clusterTag && Intrinsics.areEqual(this.timeClusters, commuteTimeLabel.timeClusters)) {
            return true;
        }
        return false;
    }

    public final int getClusterTag() {
        return this.clusterTag;
    }

    public final long getGenerateTime() {
        return this.generateTime;
    }

    public final List<TimeCluster> getTimeClusters() {
        return this.timeClusters;
    }

    public int hashCode() {
        return this.timeClusters.hashCode() + l65.a(this.clusterTag, Long.hashCode(this.generateTime) * 31, 31);
    }

    public final void setClusterTag(int i) {
        this.clusterTag = i;
    }

    public final void setGenerateTime(long j) {
        this.generateTime = j;
    }

    public final void setTimeClusters(List<TimeCluster> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.timeClusters = list;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CommuteTimeLabel(generateTime=");
        sb.append(this.generateTime);
        sb.append(", clusterTag=");
        sb.append(this.clusterTag);
        sb.append(", timeClusters=");
        return irl.a(sb, this.timeClusters, ')');
    }

    public CommuteTimeLabel(long j, int i, List<TimeCluster> list) {
        Intrinsics.checkNotNullParameter(list, "timeClusters");
        this.generateTime = j;
        this.clusterTag = i;
        this.timeClusters = list;
    }

    public /* synthetic */ CommuteTimeLabel(long j, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : j, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
