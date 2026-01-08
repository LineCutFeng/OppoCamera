package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryActivityResponse.kt */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003HÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR&\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/oplus/sharealbum/bean/QueryActivityResponse;", "", "msgs", "", "Lcom/oplus/sharealbum/bean/InviteMsg;", "albumIds", "", "", "activities", "Lcom/oplus/sharealbum/bean/ActivityItem;", "(Ljava/util/List;Ljava/util/Set;Ljava/util/List;)V", "getActivities", "()Ljava/util/List;", "setActivities", "(Ljava/util/List;)V", "getAlbumIds", "()Ljava/util/Set;", "setAlbumIds", "(Ljava/util/Set;)V", "getMsgs", "setMsgs", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class QueryActivityResponse {
    private List<ActivityItem> activities;
    @SerializedName("atlasIds")
    private Set<String> albumIds;
    private List<InviteMsg> msgs;

    public QueryActivityResponse(List<InviteMsg> list, Set<String> set, List<ActivityItem> list2) {
        this.msgs = list;
        this.albumIds = set;
        this.activities = list2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.sharealbum.bean.QueryActivityResponse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QueryActivityResponse copy$default(QueryActivityResponse queryActivityResponse, List list, Set set, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = queryActivityResponse.msgs;
        }
        if ((i & 2) != 0) {
            set = queryActivityResponse.albumIds;
        }
        if ((i & 4) != 0) {
            list2 = queryActivityResponse.activities;
        }
        return queryActivityResponse.copy(list, set, list2);
    }

    public final List<InviteMsg> component1() {
        return this.msgs;
    }

    public final Set<String> component2() {
        return this.albumIds;
    }

    public final List<ActivityItem> component3() {
        return this.activities;
    }

    public final QueryActivityResponse copy(List<InviteMsg> list, Set<String> set, List<ActivityItem> list2) {
        return new QueryActivityResponse(list, set, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryActivityResponse)) {
            return false;
        }
        QueryActivityResponse queryActivityResponse = (QueryActivityResponse) obj;
        if (Intrinsics.areEqual(this.msgs, queryActivityResponse.msgs) && Intrinsics.areEqual(this.albumIds, queryActivityResponse.albumIds) && Intrinsics.areEqual(this.activities, queryActivityResponse.activities)) {
            return true;
        }
        return false;
    }

    public final List<ActivityItem> getActivities() {
        return this.activities;
    }

    public final Set<String> getAlbumIds() {
        return this.albumIds;
    }

    public final List<InviteMsg> getMsgs() {
        return this.msgs;
    }

    public int hashCode() {
        int i;
        int i2;
        List<InviteMsg> list = this.msgs;
        int i3 = 0;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i4 = i * 31;
        Set<String> set = this.albumIds;
        if (set == null) {
            i2 = 0;
        } else {
            i2 = set.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        List<ActivityItem> list2 = this.activities;
        if (list2 != null) {
            i3 = list2.hashCode();
        }
        return i5 + i3;
    }

    public final void setActivities(List<ActivityItem> list) {
        this.activities = list;
    }

    public final void setAlbumIds(Set<String> set) {
        this.albumIds = set;
    }

    public final void setMsgs(List<InviteMsg> list) {
        this.msgs = list;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QueryActivityResponse(msgs=");
        sb.append(this.msgs);
        sb.append(", albumIds=");
        sb.append(this.albumIds);
        sb.append(", activities=");
        return irl.a(sb, this.activities, ')');
    }
}
