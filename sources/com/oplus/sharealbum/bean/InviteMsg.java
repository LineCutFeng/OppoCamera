package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.gm5;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InviteMsg.kt */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b \b\b\u0018\u0000 62\u00020\u0001:\u00017BU\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b4\u00105J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\u000b\u001a\u00020\tHÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003JW\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\fHÆ\u0001J\t\u0010\u0016\u001a\u00020\tHÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010!\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\"\u0010\u0012\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010(\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\"\u0010\u0014\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00068"}, d2 = {"Lcom/oplus/sharealbum/bean/InviteMsg;", "", "", "toString", "Lcom/oplus/sharealbum/bean/User;", "component1", "component2", "component3", "component4", "", "component5", "component6", "", "component7", "inviter", "invitee", "albumId", SmartOpenProvider.COLUMN_ALBUM_NAME, "status", "oldVersion", "inviteTime", "copy", "hashCode", "other", "", "equals", "Lcom/oplus/sharealbum/bean/User;", "getInviter", "()Lcom/oplus/sharealbum/bean/User;", "setInviter", "(Lcom/oplus/sharealbum/bean/User;)V", "getInvitee", "setInvitee", "Ljava/lang/String;", "getAlbumId", "()Ljava/lang/String;", "setAlbumId", "(Ljava/lang/String;)V", "getAlbumName", "setAlbumName", "I", "getStatus", "()I", "setStatus", "(I)V", "getOldVersion", "setOldVersion", "J", "getInviteTime", "()J", "setInviteTime", "(J)V", "<init>", "(Lcom/oplus/sharealbum/bean/User;Lcom/oplus/sharealbum/bean/User;Ljava/lang/String;Ljava/lang/String;IIJ)V", "Companion", com.baidu.mapauto.auth.net.a.b, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class InviteMsg {
    public static final a Companion = new a();
    public static final int STATUS_INVITE_ACCEPT = 2;
    public static final int STATUS_INVITE_EXPIRED = 10;
    public static final int STATUS_INVITE_FULL = 5;
    public static final int STATUS_INVITE_INVALID = 4;
    public static final int STATUS_INVITE_REFUSE = 3;
    public static final int STATUS_INVITE_UNDETERMINED = 1;
    @SerializedName("atlasId")
    private String albumId;
    @SerializedName("atlasName")
    private String albumName;
    private long inviteTime;
    private User invitee;
    private User inviter;
    private int oldVersion;
    private int status;

    /* compiled from: InviteMsg.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    public InviteMsg() {
        this(null, null, null, null, 0, 0, 0, 127, null);
    }

    public static /* synthetic */ InviteMsg copy$default(InviteMsg inviteMsg, User user, User user2, String str, String str2, int i, int i2, long j, int i3, Object obj) {
        User user3;
        User user4;
        String str3;
        String str4;
        int i4;
        int i5;
        long j2;
        if ((i3 & 1) != 0) {
            user3 = inviteMsg.inviter;
        } else {
            user3 = user;
        }
        if ((i3 & 2) != 0) {
            user4 = inviteMsg.invitee;
        } else {
            user4 = user2;
        }
        if ((i3 & 4) != 0) {
            str3 = inviteMsg.albumId;
        } else {
            str3 = str;
        }
        if ((i3 & 8) != 0) {
            str4 = inviteMsg.albumName;
        } else {
            str4 = str2;
        }
        if ((i3 & 16) != 0) {
            i4 = inviteMsg.status;
        } else {
            i4 = i;
        }
        if ((i3 & 32) != 0) {
            i5 = inviteMsg.oldVersion;
        } else {
            i5 = i2;
        }
        if ((i3 & 64) != 0) {
            j2 = inviteMsg.inviteTime;
        } else {
            j2 = j;
        }
        return inviteMsg.copy(user3, user4, str3, str4, i4, i5, j2);
    }

    public final User component1() {
        return this.inviter;
    }

    public final User component2() {
        return this.invitee;
    }

    public final String component3() {
        return this.albumId;
    }

    public final String component4() {
        return this.albumName;
    }

    public final int component5() {
        return this.status;
    }

    public final int component6() {
        return this.oldVersion;
    }

    public final long component7() {
        return this.inviteTime;
    }

    public final InviteMsg copy(User user, User user2, String str, String str2, int i, int i2, long j) {
        return new InviteMsg(user, user2, str, str2, i, i2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InviteMsg)) {
            return false;
        }
        InviteMsg inviteMsg = (InviteMsg) obj;
        if (Intrinsics.areEqual(this.inviter, inviteMsg.inviter) && Intrinsics.areEqual(this.invitee, inviteMsg.invitee) && Intrinsics.areEqual(this.albumId, inviteMsg.albumId) && Intrinsics.areEqual(this.albumName, inviteMsg.albumName) && this.status == inviteMsg.status && this.oldVersion == inviteMsg.oldVersion && this.inviteTime == inviteMsg.inviteTime) {
            return true;
        }
        return false;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getAlbumName() {
        return this.albumName;
    }

    public final long getInviteTime() {
        return this.inviteTime;
    }

    public final User getInvitee() {
        return this.invitee;
    }

    public final User getInviter() {
        return this.inviter;
    }

    public final int getOldVersion() {
        return this.oldVersion;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        User user = this.inviter;
        int i4 = 0;
        if (user == null) {
            i = 0;
        } else {
            i = user.hashCode();
        }
        int i5 = i * 31;
        User user2 = this.invitee;
        if (user2 == null) {
            i2 = 0;
        } else {
            i2 = user2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        String str = this.albumId;
        if (str == null) {
            i3 = 0;
        } else {
            i3 = str.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        String str2 = this.albumName;
        if (str2 != null) {
            i4 = str2.hashCode();
        }
        return Long.hashCode(this.inviteTime) + l65.a(this.oldVersion, l65.a(this.status, (i7 + i4) * 31, 31), 31);
    }

    public final void setAlbumId(String str) {
        this.albumId = str;
    }

    public final void setAlbumName(String str) {
        this.albumName = str;
    }

    public final void setInviteTime(long j) {
        this.inviteTime = j;
    }

    public final void setInvitee(User user) {
        this.invitee = user;
    }

    public final void setInviter(User user) {
        this.inviter = user;
    }

    public final void setOldVersion(int i) {
        this.oldVersion = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("InviteMsg(inviter=");
        sb.append(this.inviter);
        sb.append(", invitee=");
        sb.append(this.invitee);
        sb.append(", albumId=");
        sb.append(this.albumId);
        sb.append(", albumName=");
        sb.append(gm5.f4648a.a(this.albumName));
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", inviteTime=");
        sb.append(this.inviteTime);
        sb.append(", oldVersion=");
        return kj1.a(sb, this.oldVersion, ')');
    }

    public InviteMsg(User user, User user2, String str, String str2, int i, int i2, long j) {
        this.inviter = user;
        this.invitee = user2;
        this.albumId = str;
        this.albumName = str2;
        this.status = i;
        this.oldVersion = i2;
        this.inviteTime = j;
    }

    public /* synthetic */ InviteMsg(User user, User user2, String str, String str2, int i, int i2, long j, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : user, (i3 & 2) != 0 ? null : user2, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? 0 : j);
    }
}
