package com.oplus.deepthinker.sdk.app.userprofile.labels;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.irl;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResidenceInfo.kt */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/userprofile/labels/ResidenceInfo;", "", "generateTime", "", "locationClusterInfo", "", "Lcom/oplus/deepthinker/sdk/app/userprofile/labels/LocationClusterInfo;", "(JLjava/util/List;)V", "getGenerateTime", "()J", "setGenerateTime", "(J)V", "getLocationClusterInfo", "()Ljava/util/List;", "setLocationClusterInfo", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ResidenceInfo {
    private long generateTime;
    private List<LocationClusterInfo> locationClusterInfo;

    public ResidenceInfo() {
        this(0, null, 3, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.deepthinker.sdk.app.userprofile.labels.ResidenceInfo */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResidenceInfo copy$default(ResidenceInfo residenceInfo, long j, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = residenceInfo.generateTime;
        }
        if ((i & 2) != 0) {
            list = residenceInfo.locationClusterInfo;
        }
        return residenceInfo.copy(j, list);
    }

    public final long component1() {
        return this.generateTime;
    }

    public final List<LocationClusterInfo> component2() {
        return this.locationClusterInfo;
    }

    public final ResidenceInfo copy(long j, List<LocationClusterInfo> list) {
        Intrinsics.checkNotNullParameter(list, "locationClusterInfo");
        return new ResidenceInfo(j, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResidenceInfo)) {
            return false;
        }
        ResidenceInfo residenceInfo = (ResidenceInfo) obj;
        if (this.generateTime == residenceInfo.generateTime && Intrinsics.areEqual(this.locationClusterInfo, residenceInfo.locationClusterInfo)) {
            return true;
        }
        return false;
    }

    public final long getGenerateTime() {
        return this.generateTime;
    }

    public final List<LocationClusterInfo> getLocationClusterInfo() {
        return this.locationClusterInfo;
    }

    public int hashCode() {
        return this.locationClusterInfo.hashCode() + (Long.hashCode(this.generateTime) * 31);
    }

    public final void setGenerateTime(long j) {
        this.generateTime = j;
    }

    public final void setLocationClusterInfo(List<LocationClusterInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.locationClusterInfo = list;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ResidenceInfo(generateTime=");
        sb.append(this.generateTime);
        sb.append(", locationClusterInfo=");
        return irl.a(sb, this.locationClusterInfo, ')');
    }

    public ResidenceInfo(long j, List<LocationClusterInfo> list) {
        Intrinsics.checkNotNullParameter(list, "locationClusterInfo");
        this.generateTime = j;
        this.locationClusterInfo = list;
    }

    public /* synthetic */ ResidenceInfo(long j, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0 : j, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
