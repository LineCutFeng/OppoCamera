package com.oplus.gallery.business_lib.sharedalbum;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.gm5;
import com.oplus.aiunit.vision.vdo;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumUserResponse.kt */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\b\u0018\u0000  2\u00020\u0001:\u0001!B7\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003J9\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017¨\u0006\""}, d2 = {"Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumUserResponse;", "Ljava/io/Serializable;", "", "toString", "component1", "component2", "component3", "component4", "userId", "userName", "phone", "image", "copy", "", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", "getUserId", "()Ljava/lang/String;", "setUserId", "(Ljava/lang/String;)V", "getUserName", "setUserName", "getPhone", "setPhone", "getImage", "setImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SharedAlbumUserResponse implements Serializable {
    public static final a Companion = new a();
    private static final long serialVersionUID = 1;
    private String image;
    private String phone;
    private String userId;
    private String userName;

    /* compiled from: SharedAlbumUserResponse.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    public SharedAlbumUserResponse() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ SharedAlbumUserResponse copy$default(SharedAlbumUserResponse sharedAlbumUserResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sharedAlbumUserResponse.userId;
        }
        if ((i & 2) != 0) {
            str2 = sharedAlbumUserResponse.userName;
        }
        if ((i & 4) != 0) {
            str3 = sharedAlbumUserResponse.phone;
        }
        if ((i & 8) != 0) {
            str4 = sharedAlbumUserResponse.image;
        }
        return sharedAlbumUserResponse.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.userId;
    }

    public final String component2() {
        return this.userName;
    }

    public final String component3() {
        return this.phone;
    }

    public final String component4() {
        return this.image;
    }

    public final SharedAlbumUserResponse copy(String str, String str2, String str3, String str4) {
        return new SharedAlbumUserResponse(str, str2, str3, str4);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedAlbumUserResponse)) {
            return false;
        }
        SharedAlbumUserResponse sharedAlbumUserResponse = (SharedAlbumUserResponse) obj;
        if (Intrinsics.areEqual(this.userId, sharedAlbumUserResponse.userId) && Intrinsics.areEqual(this.userName, sharedAlbumUserResponse.userName) && Intrinsics.areEqual(this.phone, sharedAlbumUserResponse.phone) && Intrinsics.areEqual(this.image, sharedAlbumUserResponse.image)) {
            return true;
        }
        return false;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.userId;
        int i4 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i5 = i * 31;
        String str2 = this.userName;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.phone;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        String str4 = this.image;
        if (str4 != null) {
            i4 = str4.hashCode();
        }
        return i7 + i4;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final void setPhone(String str) {
        this.phone = str;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("SharedAlbumUserResponse{userId='");
        sb.append(this.userId);
        sb.append("', userName='");
        sb.append(gm5.f4648a.a(this.userName));
        sb.append("', phone='");
        sb.append(this.phone);
        sb.append("', image='");
        return vdo.a(sb, this.image, "'}");
    }

    public SharedAlbumUserResponse(String str, String str2, String str3, String str4) {
        this.userId = str;
        this.userName = str2;
        this.phone = str3;
        this.image = str4;
    }

    public /* synthetic */ SharedAlbumUserResponse(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
