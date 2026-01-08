package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.mu7;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReportActivityReadLastBean.kt */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/oplus/sharealbum/bean/ReportActivityReadLastRequest;", "Lcom/oplus/sharealbum/bean/SharedAlbumRequest;", "albumIds", "", "", "last", "", "(Ljava/util/Set;J)V", "getAlbumIds", "()Ljava/util/Set;", "setAlbumIds", "(Ljava/util/Set;)V", "getLast", "()J", "setLast", "(J)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ReportActivityReadLastRequest extends SharedAlbumRequest {
    @SerializedName("atlasIds")
    private Set<String> albumIds;
    private long last;

    public /* synthetic */ ReportActivityReadLastRequest(Set set, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i & 2) != 0 ? 0 : j);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.sharealbum.bean.ReportActivityReadLastRequest */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReportActivityReadLastRequest copy$default(ReportActivityReadLastRequest reportActivityReadLastRequest, Set set, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            set = reportActivityReadLastRequest.albumIds;
        }
        if ((i & 2) != 0) {
            j = reportActivityReadLastRequest.last;
        }
        return reportActivityReadLastRequest.copy(set, j);
    }

    public final Set<String> component1() {
        return this.albumIds;
    }

    public final long component2() {
        return this.last;
    }

    public final ReportActivityReadLastRequest copy(Set<String> set, long j) {
        Intrinsics.checkNotNullParameter(set, "albumIds");
        return new ReportActivityReadLastRequest(set, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportActivityReadLastRequest)) {
            return false;
        }
        ReportActivityReadLastRequest reportActivityReadLastRequest = (ReportActivityReadLastRequest) obj;
        if (Intrinsics.areEqual(this.albumIds, reportActivityReadLastRequest.albumIds) && this.last == reportActivityReadLastRequest.last) {
            return true;
        }
        return false;
    }

    public final Set<String> getAlbumIds() {
        return this.albumIds;
    }

    public final long getLast() {
        return this.last;
    }

    public int hashCode() {
        return Long.hashCode(this.last) + (this.albumIds.hashCode() * 31);
    }

    public final void setAlbumIds(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.albumIds = set;
    }

    public final void setLast(long j) {
        this.last = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ReportActivityReadLastRequest(albumIds=");
        sb.append(this.albumIds);
        sb.append(", last=");
        return mu7.a(sb, this.last, ')');
    }

    public ReportActivityReadLastRequest(Set<String> set, long j) {
        Intrinsics.checkNotNullParameter(set, "albumIds");
        this.albumIds = set;
        this.last = j;
    }
}
