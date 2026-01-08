package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.irl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryMemberListBean.kt */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/oplus/sharealbum/bean/QueryMemberResponse;", "", "members", "", "Lcom/oplus/sharealbum/bean/Member;", "(Ljava/util/List;)V", "getMembers", "()Ljava/util/List;", "setMembers", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class QueryMemberResponse {
    private List<Member> members;

    public QueryMemberResponse(List<Member> list) {
        this.members = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.sharealbum.bean.QueryMemberResponse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QueryMemberResponse copy$default(QueryMemberResponse queryMemberResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = queryMemberResponse.members;
        }
        return queryMemberResponse.copy(list);
    }

    public final List<Member> component1() {
        return this.members;
    }

    public final QueryMemberResponse copy(List<Member> list) {
        return new QueryMemberResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof QueryMemberResponse) && Intrinsics.areEqual(this.members, ((QueryMemberResponse) obj).members)) {
            return true;
        }
        return false;
    }

    public final List<Member> getMembers() {
        return this.members;
    }

    public int hashCode() {
        List<Member> list = this.members;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setMembers(List<Member> list) {
        this.members = list;
    }

    public String toString() {
        return irl.a(new StringBuilder("QueryMemberResponse(members="), this.members, ')');
    }
}
