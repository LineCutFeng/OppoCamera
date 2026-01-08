package com.oplus.gallery.sharedalbumpage.push;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.q15;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import com.oplus.sharealbum.bean.User;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumMessage.kt */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\b\u0018\u0000 +2\u00020\u0001:\u0001,BC\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b)\u0010*J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003JE\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0011HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010 \u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001a¨\u0006-"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/push/SharedAlbumMessage;", "", "", "component1", "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;", "component2", "Lcom/oplus/sharealbum/bean/User;", "component3", "component4", "component5", "type", FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM, "operator", "inviter", SmartOpenProvider.COLUMN_ALBUM_NAME, "copy", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;", "getAlbum", "()Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;", "setAlbum", "(Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;)V", "Lcom/oplus/sharealbum/bean/User;", "getOperator", "()Lcom/oplus/sharealbum/bean/User;", "setOperator", "(Lcom/oplus/sharealbum/bean/User;)V", "getInviter", "setInviter", "getAlbumName", "setAlbumName", "<init>", "(Ljava/lang/String;Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;Lcom/oplus/sharealbum/bean/User;Lcom/oplus/sharealbum/bean/User;Ljava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumMessage {
    public static final a Companion = new a();
    public static final String TYPE_ACCEPT_INVITE = "0013";
    public static final String TYPE_ADD_INVITEE = "0011";
    public static final String TYPE_ADD_ITEM = "0032";
    public static final String TYPE_CANCEL_INVITE = "0017";
    public static final String TYPE_CHANGE_ATTRIBUTE = "0023";
    public static final String TYPE_CREATE_ALBUM = "0021";
    public static final String TYPE_DELETE_ALBUM = "0022";
    public static final String TYPE_DELETE_INVITEE = "0012";
    public static final String TYPE_DELETE_ITEM = "0033";
    public static final String TYPE_QUIT = "0015";
    public static final String TYPE_REFUSE_INVITE = "0014";
    public static final String TYPE_WECHAT_SHARE = "0016";
    @SerializedName("atlas")
    private SharedAlbumResponse album;
    @SerializedName("now")
    private String albumName;
    private User inviter;
    private User operator;
    private String type;

    /* compiled from: SharedAlbumMessage.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    public SharedAlbumMessage() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ SharedAlbumMessage copy$default(SharedAlbumMessage sharedAlbumMessage, String str, SharedAlbumResponse sharedAlbumResponse, User user, User user2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sharedAlbumMessage.type;
        }
        if ((i & 2) != 0) {
            sharedAlbumResponse = sharedAlbumMessage.album;
        }
        if ((i & 4) != 0) {
            user = sharedAlbumMessage.operator;
        }
        if ((i & 8) != 0) {
            user2 = sharedAlbumMessage.inviter;
        }
        if ((i & 16) != 0) {
            str2 = sharedAlbumMessage.albumName;
        }
        return sharedAlbumMessage.copy(str, sharedAlbumResponse, user, user2, str2);
    }

    public final String component1() {
        return this.type;
    }

    public final SharedAlbumResponse component2() {
        return this.album;
    }

    public final User component3() {
        return this.operator;
    }

    public final User component4() {
        return this.inviter;
    }

    public final String component5() {
        return this.albumName;
    }

    public final SharedAlbumMessage copy(String str, SharedAlbumResponse sharedAlbumResponse, User user, User user2, String str2) {
        return new SharedAlbumMessage(str, sharedAlbumResponse, user, user2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedAlbumMessage)) {
            return false;
        }
        SharedAlbumMessage sharedAlbumMessage = (SharedAlbumMessage) obj;
        if (Intrinsics.areEqual(this.type, sharedAlbumMessage.type) && Intrinsics.areEqual(this.album, sharedAlbumMessage.album) && Intrinsics.areEqual(this.operator, sharedAlbumMessage.operator) && Intrinsics.areEqual(this.inviter, sharedAlbumMessage.inviter) && Intrinsics.areEqual(this.albumName, sharedAlbumMessage.albumName)) {
            return true;
        }
        return false;
    }

    public final SharedAlbumResponse getAlbum() {
        return this.album;
    }

    public final String getAlbumName() {
        return this.albumName;
    }

    public final User getInviter() {
        return this.inviter;
    }

    public final User getOperator() {
        return this.operator;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        String str = this.type;
        int i5 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i6 = i * 31;
        SharedAlbumResponse sharedAlbumResponse = this.album;
        if (sharedAlbumResponse == null) {
            i2 = 0;
        } else {
            i2 = sharedAlbumResponse.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        User user = this.operator;
        if (user == null) {
            i3 = 0;
        } else {
            i3 = user.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        User user2 = this.inviter;
        if (user2 == null) {
            i4 = 0;
        } else {
            i4 = user2.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        String str2 = this.albumName;
        if (str2 != null) {
            i5 = str2.hashCode();
        }
        return i9 + i5;
    }

    public final void setAlbum(SharedAlbumResponse sharedAlbumResponse) {
        this.album = sharedAlbumResponse;
    }

    public final void setAlbumName(String str) {
        this.albumName = str;
    }

    public final void setInviter(User user) {
        this.inviter = user;
    }

    public final void setOperator(User user) {
        this.operator = user;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SharedAlbumMessage(type=");
        sb.append(this.type);
        sb.append(", album=");
        sb.append(this.album);
        sb.append(", operator=");
        sb.append(this.operator);
        sb.append(", inviter=");
        sb.append(this.inviter);
        sb.append(", albumName=");
        return q15.a(sb, this.albumName, ')');
    }

    public SharedAlbumMessage(String str, SharedAlbumResponse sharedAlbumResponse, User user, User user2, String str2) {
        this.type = str;
        this.album = sharedAlbumResponse;
        this.operator = user;
        this.inviter = user2;
        this.albumName = str2;
    }

    public /* synthetic */ SharedAlbumMessage(String str, SharedAlbumResponse sharedAlbumResponse, User user, User user2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : sharedAlbumResponse, (i & 4) != 0 ? null : user, (i & 8) != 0 ? null : user2, (i & 16) != 0 ? null : str2);
    }
}
