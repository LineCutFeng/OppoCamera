package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.q15;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddInviteeBean.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B?\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003JK\u0010\u0019\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/oplus/sharealbum/bean/AddInviteeResponse;", "", "fails", "", "", "invalids", "members", "self", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;)V", "getFails", "()Ljava/util/Set;", "setFails", "(Ljava/util/Set;)V", "getInvalids", "setInvalids", "getMembers", "setMembers", "getSelf", "()Ljava/lang/String;", "setSelf", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AddInviteeResponse {
    private Set<String> fails;
    private Set<String> invalids;
    private Set<String> members;
    private String self;

    public AddInviteeResponse(Set<String> set, Set<String> set2, Set<String> set3, String str) {
        this.fails = set;
        this.invalids = set2;
        this.members = set3;
        this.self = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.sharealbum.bean.AddInviteeResponse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddInviteeResponse copy$default(AddInviteeResponse addInviteeResponse, Set set, Set set2, Set set3, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            set = addInviteeResponse.fails;
        }
        if ((i & 2) != 0) {
            set2 = addInviteeResponse.invalids;
        }
        if ((i & 4) != 0) {
            set3 = addInviteeResponse.members;
        }
        if ((i & 8) != 0) {
            str = addInviteeResponse.self;
        }
        return addInviteeResponse.copy(set, set2, set3, str);
    }

    public final Set<String> component1() {
        return this.fails;
    }

    public final Set<String> component2() {
        return this.invalids;
    }

    public final Set<String> component3() {
        return this.members;
    }

    public final String component4() {
        return this.self;
    }

    public final AddInviteeResponse copy(Set<String> set, Set<String> set2, Set<String> set3, String str) {
        return new AddInviteeResponse(set, set2, set3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddInviteeResponse)) {
            return false;
        }
        AddInviteeResponse addInviteeResponse = (AddInviteeResponse) obj;
        if (Intrinsics.areEqual(this.fails, addInviteeResponse.fails) && Intrinsics.areEqual(this.invalids, addInviteeResponse.invalids) && Intrinsics.areEqual(this.members, addInviteeResponse.members) && Intrinsics.areEqual(this.self, addInviteeResponse.self)) {
            return true;
        }
        return false;
    }

    public final Set<String> getFails() {
        return this.fails;
    }

    public final Set<String> getInvalids() {
        return this.invalids;
    }

    public final Set<String> getMembers() {
        return this.members;
    }

    public final String getSelf() {
        return this.self;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        Set<String> set = this.fails;
        int i4 = 0;
        if (set == null) {
            i = 0;
        } else {
            i = set.hashCode();
        }
        int i5 = i * 31;
        Set<String> set2 = this.invalids;
        if (set2 == null) {
            i2 = 0;
        } else {
            i2 = set2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        Set<String> set3 = this.members;
        if (set3 == null) {
            i3 = 0;
        } else {
            i3 = set3.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        String str = this.self;
        if (str != null) {
            i4 = str.hashCode();
        }
        return i7 + i4;
    }

    public final void setFails(Set<String> set) {
        this.fails = set;
    }

    public final void setInvalids(Set<String> set) {
        this.invalids = set;
    }

    public final void setMembers(Set<String> set) {
        this.members = set;
    }

    public final void setSelf(String str) {
        this.self = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AddInviteeResponse(fails=");
        sb.append(this.fails);
        sb.append(", invalids=");
        sb.append(this.invalids);
        sb.append(", members=");
        sb.append(this.members);
        sb.append(", self=");
        return q15.a(sb, this.self, ')');
    }
}
