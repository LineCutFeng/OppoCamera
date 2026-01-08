package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Member.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u001d\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001f\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/oplus/sharealbum/bean/Member;", "", "Lcom/oplus/sharealbum/bean/User;", "component1", "", "component2", "user", "role", "copy", "", "toString", "hashCode", "other", "", "equals", "Lcom/oplus/sharealbum/bean/User;", "getUser", "()Lcom/oplus/sharealbum/bean/User;", "setUser", "(Lcom/oplus/sharealbum/bean/User;)V", "I", "getRole", "()I", "setRole", "(I)V", "<init>", "(Lcom/oplus/sharealbum/bean/User;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class Member {
    public static final a Companion = new a();
    public static final int TYPE_ROLE_MEMBER = 2;
    public static final int TYPE_ROLE_OWNER = 1;
    private int role;
    private User user;

    /* compiled from: Member.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    public Member() {
        this(null, 0, 3, null);
    }

    public static /* synthetic */ Member copy$default(Member member, User user, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            user = member.user;
        }
        if ((i2 & 2) != 0) {
            i = member.role;
        }
        return member.copy(user, i);
    }

    public final User component1() {
        return this.user;
    }

    public final int component2() {
        return this.role;
    }

    public final Member copy(User user, int i) {
        return new Member(user, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Member)) {
            return false;
        }
        Member member = (Member) obj;
        if (Intrinsics.areEqual(this.user, member.user) && this.role == member.role) {
            return true;
        }
        return false;
    }

    public final int getRole() {
        return this.role;
    }

    public final User getUser() {
        return this.user;
    }

    public int hashCode() {
        int i;
        User user = this.user;
        if (user == null) {
            i = 0;
        } else {
            i = user.hashCode();
        }
        return Integer.hashCode(this.role) + (i * 31);
    }

    public final void setRole(int i) {
        this.role = i;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Member(user=");
        sb.append(this.user);
        sb.append(", role=");
        return kj1.a(sb, this.role, ')');
    }

    public Member(User user, int i) {
        this.user = user;
        this.role = i;
    }

    public /* synthetic */ Member(User user, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : user, (i2 & 2) != 0 ? 2 : i);
    }
}
