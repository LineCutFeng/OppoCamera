package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddInviteeBean.kt */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/oplus/sharealbum/bean/AddInviteeRequest;", "Lcom/oplus/sharealbum/bean/SharedAlbumRequest;", "albumId", "", "phones", "", "(Ljava/lang/String;Ljava/util/Set;)V", "getAlbumId", "()Ljava/lang/String;", "setAlbumId", "(Ljava/lang/String;)V", "getPhones", "()Ljava/util/Set;", "setPhones", "(Ljava/util/Set;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AddInviteeRequest extends SharedAlbumRequest {
    @SerializedName("atlasId")
    private String albumId;
    private Set<String> phones;

    public AddInviteeRequest(String str, Set<String> set) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(set, "phones");
        this.albumId = str;
        this.phones = set;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.sharealbum.bean.AddInviteeRequest */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddInviteeRequest copy$default(AddInviteeRequest addInviteeRequest, String str, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            str = addInviteeRequest.albumId;
        }
        if ((i & 2) != 0) {
            set = addInviteeRequest.phones;
        }
        return addInviteeRequest.copy(str, set);
    }

    public final String component1() {
        return this.albumId;
    }

    public final Set<String> component2() {
        return this.phones;
    }

    public final AddInviteeRequest copy(String str, Set<String> set) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(set, "phones");
        return new AddInviteeRequest(str, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddInviteeRequest)) {
            return false;
        }
        AddInviteeRequest addInviteeRequest = (AddInviteeRequest) obj;
        if (Intrinsics.areEqual(this.albumId, addInviteeRequest.albumId) && Intrinsics.areEqual(this.phones, addInviteeRequest.phones)) {
            return true;
        }
        return false;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final Set<String> getPhones() {
        return this.phones;
    }

    public int hashCode() {
        return this.phones.hashCode() + (this.albumId.hashCode() * 31);
    }

    public final void setAlbumId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.albumId = str;
    }

    public final void setPhones(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.phones = set;
    }

    public String toString() {
        return "AddInviteeRequest(albumId=" + this.albumId + ", phones=" + this.phones + ')';
    }
}
