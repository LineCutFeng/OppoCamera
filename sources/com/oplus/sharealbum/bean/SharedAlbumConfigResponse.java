package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.u8b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: SharedAlbumConfigResponse.kt */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\b\u0018\u0000 /2\u00020\u0001:\u00010BM\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b-\u0010.J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\t\u001a\u00020\u0002HÆ\u0003J\t\u0010\n\u001a\u00020\u0002HÆ\u0003JO\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\"\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b)\u0010\u001b\"\u0004\b*\u0010\u001dR\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010\u001d¨\u00061"}, d2 = {"Lcom/oplus/sharealbum/bean/SharedAlbumConfigResponse;", "", "", "component1", "component2", "component3", "component4", "", "component5", "component6", "component7", "maxAlbumCount", "maxInviteCount", "maxInviteOneDayCount", "maxUploadCount", "maxUploadSizeMB", "maxMemberCount", "maxAlbumMediaItemCount", "copy", "", "toString", "hashCode", "other", "", "equals", "I", "getMaxAlbumCount", "()I", "setMaxAlbumCount", "(I)V", "getMaxInviteCount", "setMaxInviteCount", "getMaxInviteOneDayCount", "setMaxInviteOneDayCount", "getMaxUploadCount", "setMaxUploadCount", "J", "getMaxUploadSizeMB", "()J", "setMaxUploadSizeMB", "(J)V", "getMaxMemberCount", "setMaxMemberCount", "getMaxAlbumMediaItemCount", "setMaxAlbumMediaItemCount", "<init>", "(IIIIJII)V", "Companion", com.baidu.mapauto.auth.net.a.b, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class SharedAlbumConfigResponse {
    public static final a Companion = new a();
    private static final int DEFAULT_MAX_ALBUM_COUNT = 200;
    private static final int DEFAULT_MAX_ALBUM_MEDIA_ITEM_COUNT = 10000;
    private static final int DEFAULT_MAX_INVITE_COUNT = 15;
    private static final int DEFAULT_MAX_INVITE_ONE_DAY_COUNT = 200;
    private static final int DEFAULT_MAX_MEMBER_COUNT = 20;
    private static final int DEFAULT_UPLOAD_COUNT = 100;
    private static final long DEFAULT_UPLOAD_FILE_SIZE = 1024;
    @SerializedName("maxAtlas")
    private int maxAlbumCount;
    @SerializedName("maxItem")
    private int maxAlbumMediaItemCount;
    @SerializedName("maxInvite")
    private int maxInviteCount;
    @SerializedName("maxInviteOneDay")
    private int maxInviteOneDayCount;
    @SerializedName("maxMember")
    private int maxMemberCount;
    @SerializedName("upload")
    private int maxUploadCount;
    @SerializedName("uploadSize")
    private long maxUploadSizeMB;

    /* compiled from: SharedAlbumConfigResponse.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    public SharedAlbumConfigResponse() {
        this(0, 0, 0, 0, 0, 0, 0, 127, null);
    }

    public static /* synthetic */ SharedAlbumConfigResponse copy$default(SharedAlbumConfigResponse sharedAlbumConfigResponse, int i, int i2, int i3, int i4, long j, int i5, int i6, int i7, Object obj) {
        int i8;
        int i9;
        int i10;
        int i11;
        long j2;
        int i12;
        int i13;
        if ((i7 & 1) != 0) {
            i8 = sharedAlbumConfigResponse.maxAlbumCount;
        } else {
            i8 = i;
        }
        if ((i7 & 2) != 0) {
            i9 = sharedAlbumConfigResponse.maxInviteCount;
        } else {
            i9 = i2;
        }
        if ((i7 & 4) != 0) {
            i10 = sharedAlbumConfigResponse.maxInviteOneDayCount;
        } else {
            i10 = i3;
        }
        if ((i7 & 8) != 0) {
            i11 = sharedAlbumConfigResponse.maxUploadCount;
        } else {
            i11 = i4;
        }
        if ((i7 & 16) != 0) {
            j2 = sharedAlbumConfigResponse.maxUploadSizeMB;
        } else {
            j2 = j;
        }
        if ((i7 & 32) != 0) {
            i12 = sharedAlbumConfigResponse.maxMemberCount;
        } else {
            i12 = i5;
        }
        if ((i7 & 64) != 0) {
            i13 = sharedAlbumConfigResponse.maxAlbumMediaItemCount;
        } else {
            i13 = i6;
        }
        return sharedAlbumConfigResponse.copy(i8, i9, i10, i11, j2, i12, i13);
    }

    public final int component1() {
        return this.maxAlbumCount;
    }

    public final int component2() {
        return this.maxInviteCount;
    }

    public final int component3() {
        return this.maxInviteOneDayCount;
    }

    public final int component4() {
        return this.maxUploadCount;
    }

    public final long component5() {
        return this.maxUploadSizeMB;
    }

    public final int component6() {
        return this.maxMemberCount;
    }

    public final int component7() {
        return this.maxAlbumMediaItemCount;
    }

    public final SharedAlbumConfigResponse copy(int i, int i2, int i3, int i4, long j, int i5, int i6) {
        return new SharedAlbumConfigResponse(i, i2, i3, i4, j, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedAlbumConfigResponse)) {
            return false;
        }
        SharedAlbumConfigResponse sharedAlbumConfigResponse = (SharedAlbumConfigResponse) obj;
        if (this.maxAlbumCount == sharedAlbumConfigResponse.maxAlbumCount && this.maxInviteCount == sharedAlbumConfigResponse.maxInviteCount && this.maxInviteOneDayCount == sharedAlbumConfigResponse.maxInviteOneDayCount && this.maxUploadCount == sharedAlbumConfigResponse.maxUploadCount && this.maxUploadSizeMB == sharedAlbumConfigResponse.maxUploadSizeMB && this.maxMemberCount == sharedAlbumConfigResponse.maxMemberCount && this.maxAlbumMediaItemCount == sharedAlbumConfigResponse.maxAlbumMediaItemCount) {
            return true;
        }
        return false;
    }

    public final int getMaxAlbumCount() {
        return this.maxAlbumCount;
    }

    public final int getMaxAlbumMediaItemCount() {
        return this.maxAlbumMediaItemCount;
    }

    public final int getMaxInviteCount() {
        return this.maxInviteCount;
    }

    public final int getMaxInviteOneDayCount() {
        return this.maxInviteOneDayCount;
    }

    public final int getMaxMemberCount() {
        return this.maxMemberCount;
    }

    public final int getMaxUploadCount() {
        return this.maxUploadCount;
    }

    public final long getMaxUploadSizeMB() {
        return this.maxUploadSizeMB;
    }

    public int hashCode() {
        return Integer.hashCode(this.maxAlbumMediaItemCount) + l65.a(this.maxMemberCount, u8b.a(this.maxUploadSizeMB, l65.a(this.maxUploadCount, l65.a(this.maxInviteOneDayCount, l65.a(this.maxInviteCount, Integer.hashCode(this.maxAlbumCount) * 31, 31), 31), 31), 31), 31);
    }

    public final void setMaxAlbumCount(int i) {
        this.maxAlbumCount = i;
    }

    public final void setMaxAlbumMediaItemCount(int i) {
        this.maxAlbumMediaItemCount = i;
    }

    public final void setMaxInviteCount(int i) {
        this.maxInviteCount = i;
    }

    public final void setMaxInviteOneDayCount(int i) {
        this.maxInviteOneDayCount = i;
    }

    public final void setMaxMemberCount(int i) {
        this.maxMemberCount = i;
    }

    public final void setMaxUploadCount(int i) {
        this.maxUploadCount = i;
    }

    public final void setMaxUploadSizeMB(long j) {
        this.maxUploadSizeMB = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SharedAlbumConfigResponse(maxAlbumCount=");
        sb.append(this.maxAlbumCount);
        sb.append(", maxInviteCount=");
        sb.append(this.maxInviteCount);
        sb.append(", maxInviteOneDayCount=");
        sb.append(this.maxInviteOneDayCount);
        sb.append(", maxUploadCount=");
        sb.append(this.maxUploadCount);
        sb.append(", maxUploadSizeMB=");
        sb.append(this.maxUploadSizeMB);
        sb.append(", maxMemberCount=");
        sb.append(this.maxMemberCount);
        sb.append(", maxAlbumMediaItemCount=");
        return kj1.a(sb, this.maxAlbumMediaItemCount, ')');
    }

    public SharedAlbumConfigResponse(int i, int i2, int i3, int i4, long j, int i5, int i6) {
        this.maxAlbumCount = i;
        this.maxInviteCount = i2;
        this.maxInviteOneDayCount = i3;
        this.maxUploadCount = i4;
        this.maxUploadSizeMB = j;
        this.maxMemberCount = i5;
        this.maxAlbumMediaItemCount = i6;
    }

    public /* synthetic */ SharedAlbumConfigResponse(int i, int i2, int i3, int i4, long j, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 200 : i, (i7 & 2) != 0 ? 15 : i2, (i7 & 4) != 0 ? 200 : i3, (i7 & 8) != 0 ? 100 : i4, (i7 & 16) != 0 ? 1024 : j, (i7 & 32) != 0 ? 20 : i5, (i7 & 64) != 0 ? 10000 : i6);
    }
}
