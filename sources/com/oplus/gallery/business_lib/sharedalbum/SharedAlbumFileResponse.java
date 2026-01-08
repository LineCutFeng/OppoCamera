package com.oplus.gallery.business_lib.sharedalbum;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumFileResponse.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\b\u0018\u0000 +2\u00020\u0001:\u0001,B?\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\t\u001a\u00020\u0007HÆ\u0003JM\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0007HÆ\u0001J\t\u0010\u0011\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0017\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&¨\u0006-"}, d2 = {"Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumFileResponse;", "Ljava/io/Serializable;", "", "component1", "component2", "component3", "component4", "", "component5", "component6", "userId", "fileId", "filePath", "globalId", "type", "orientation", "copy", "toString", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", "getUserId", "()Ljava/lang/String;", "setUserId", "(Ljava/lang/String;)V", "getFileId", "setFileId", "getFilePath", "setFilePath", "getGlobalId", "setGlobalId", "I", "getType", "()I", "setType", "(I)V", "getOrientation", "setOrientation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SharedAlbumFileResponse implements Serializable {
    public static final a Companion = new a();
    public static final int TYPE_IMAGE = 101;
    public static final int TYPE_VIDEO = 103;
    private static final long serialVersionUID = 1;
    private String fileId;
    private String filePath;
    private String globalId;
    private int orientation;
    private int type;
    private String userId;

    /* compiled from: SharedAlbumFileResponse.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    public SharedAlbumFileResponse(String str, String str2, String str3, String str4, int i, int i2) {
        this.userId = str;
        this.fileId = str2;
        this.filePath = str3;
        this.globalId = str4;
        this.type = i;
        this.orientation = i2;
    }

    public static /* synthetic */ SharedAlbumFileResponse copy$default(SharedAlbumFileResponse sharedAlbumFileResponse, String str, String str2, String str3, String str4, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sharedAlbumFileResponse.userId;
        }
        if ((i3 & 2) != 0) {
            str2 = sharedAlbumFileResponse.fileId;
        }
        if ((i3 & 4) != 0) {
            str3 = sharedAlbumFileResponse.filePath;
        }
        if ((i3 & 8) != 0) {
            str4 = sharedAlbumFileResponse.globalId;
        }
        if ((i3 & 16) != 0) {
            i = sharedAlbumFileResponse.type;
        }
        if ((i3 & 32) != 0) {
            i2 = sharedAlbumFileResponse.orientation;
        }
        return sharedAlbumFileResponse.copy(str, str2, str3, str4, i, i2);
    }

    public final String component1() {
        return this.userId;
    }

    public final String component2() {
        return this.fileId;
    }

    public final String component3() {
        return this.filePath;
    }

    public final String component4() {
        return this.globalId;
    }

    public final int component5() {
        return this.type;
    }

    public final int component6() {
        return this.orientation;
    }

    public final SharedAlbumFileResponse copy(String str, String str2, String str3, String str4, int i, int i2) {
        return new SharedAlbumFileResponse(str, str2, str3, str4, i, i2);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedAlbumFileResponse)) {
            return false;
        }
        SharedAlbumFileResponse sharedAlbumFileResponse = (SharedAlbumFileResponse) obj;
        if (Intrinsics.areEqual(this.userId, sharedAlbumFileResponse.userId) && Intrinsics.areEqual(this.fileId, sharedAlbumFileResponse.fileId) && Intrinsics.areEqual(this.filePath, sharedAlbumFileResponse.filePath) && Intrinsics.areEqual(this.globalId, sharedAlbumFileResponse.globalId) && this.type == sharedAlbumFileResponse.type && this.orientation == sharedAlbumFileResponse.orientation) {
            return true;
        }
        return false;
    }

    public final String getFileId() {
        return this.fileId;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getGlobalId() {
        return this.globalId;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUserId() {
        return this.userId;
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
        String str2 = this.fileId;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.filePath;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        String str4 = this.globalId;
        if (str4 != null) {
            i4 = str4.hashCode();
        }
        return Integer.hashCode(this.orientation) + l65.a(this.type, (i7 + i4) * 31, 31);
    }

    public final void setFileId(String str) {
        this.fileId = str;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setGlobalId(String str) {
        this.globalId = str;
    }

    public final void setOrientation(int i) {
        this.orientation = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("SharedAlbumFileResponse(userId=");
        sb.append(this.userId);
        sb.append(", fileId=");
        sb.append(this.fileId);
        sb.append(", filePath=");
        sb.append(this.filePath);
        sb.append(", globalId=");
        sb.append(this.globalId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", orientation=");
        return kj1.a(sb, this.orientation, ')');
    }
}
