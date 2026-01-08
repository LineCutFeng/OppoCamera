package com.oplus.encryption;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.cx7;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

/* compiled from: EncryptionFolderInfo.kt */
@Parcelize
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001bHÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006'"}, d2 = {"Lcom/oplus/encryption/EncryptionFolderInfo;", "Landroid/os/Parcelable;", "folderName", "", "imageList", "", "path", "createFrom", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getCreateFrom", "()Ljava/lang/String;", "setCreateFrom", "(Ljava/lang/String;)V", "getFolderName", "setFolderName", "getImageList", "()Ljava/util/List;", "setImageList", "(Ljava/util/List;)V", "getPath", "setPath", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EncryptionFolderInfo implements Parcelable {
    public static final Parcelable.Creator<EncryptionFolderInfo> CREATOR = new a();
    private String createFrom;
    private String folderName;
    private List<String> imageList;
    private String path;

    /* compiled from: EncryptionFolderInfo.kt */
    /* loaded from: classes5.dex */
    public static final class a implements Parcelable.Creator<EncryptionFolderInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final EncryptionFolderInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EncryptionFolderInfo(parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readString());
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final EncryptionFolderInfo[] newArray(int i) {
            return new EncryptionFolderInfo[i];
        }
    }

    public EncryptionFolderInfo() {
        this(null, null, null, null, 15, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.encryption.EncryptionFolderInfo */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EncryptionFolderInfo copy$default(EncryptionFolderInfo encryptionFolderInfo, String str, List list, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = encryptionFolderInfo.folderName;
        }
        if ((i & 2) != 0) {
            list = encryptionFolderInfo.imageList;
        }
        if ((i & 4) != 0) {
            str2 = encryptionFolderInfo.path;
        }
        if ((i & 8) != 0) {
            str3 = encryptionFolderInfo.createFrom;
        }
        return encryptionFolderInfo.copy(str, list, str2, str3);
    }

    public final String component1() {
        return this.folderName;
    }

    public final List<String> component2() {
        return this.imageList;
    }

    public final String component3() {
        return this.path;
    }

    public final String component4() {
        return this.createFrom;
    }

    public final EncryptionFolderInfo copy(String str, List<String> list, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "folderName");
        Intrinsics.checkNotNullParameter(str2, "path");
        Intrinsics.checkNotNullParameter(str3, "createFrom");
        return new EncryptionFolderInfo(str, list, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncryptionFolderInfo)) {
            return false;
        }
        EncryptionFolderInfo encryptionFolderInfo = (EncryptionFolderInfo) obj;
        if (Intrinsics.areEqual(this.folderName, encryptionFolderInfo.folderName) && Intrinsics.areEqual(this.imageList, encryptionFolderInfo.imageList) && Intrinsics.areEqual(this.path, encryptionFolderInfo.path) && Intrinsics.areEqual(this.createFrom, encryptionFolderInfo.createFrom)) {
            return true;
        }
        return false;
    }

    public final String getCreateFrom() {
        return this.createFrom;
    }

    public final String getFolderName() {
        return this.folderName;
    }

    public final List<String> getImageList() {
        return this.imageList;
    }

    public final String getPath() {
        return this.path;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int hashCode = this.folderName.hashCode() * 31;
        List<String> list = this.imageList;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        return this.createFrom.hashCode() + nl.b(this.path, (hashCode + i) * 31, 31);
    }

    public final void setCreateFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createFrom = str;
    }

    public final void setFolderName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.folderName = str;
    }

    public final void setImageList(List<String> list) {
        this.imageList = list;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("EncryptionFolderInfo(folderName=");
        sb.append(this.folderName);
        sb.append(", imageList=");
        sb.append(this.imageList);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", createFrom=");
        return q15.a(sb, this.createFrom, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.folderName);
        parcel.writeStringList(this.imageList);
        parcel.writeString(this.path);
        parcel.writeString(this.createFrom);
    }

    public EncryptionFolderInfo(String str, List<String> list, String str2, String str3) {
        cx7.a(str, "folderName", str2, "path", str3, "createFrom");
        this.folderName = str;
        this.imageList = list;
        this.path = str2;
        this.createFrom = str3;
    }

    public /* synthetic */ EncryptionFolderInfo(String str, List list, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "system_album" : str3);
    }
}
