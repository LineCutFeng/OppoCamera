package com.oplus.gallery.business_lib.safebox;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.qka;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SafeBoxImageInfo.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\b&\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b+\u0010,B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b+\u0010-J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\fJ\u0006\u0010\u0018\u001a\u00020\u0007J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\u0006\u0010\u001b\u001a\u00020\u0007J\b\u0010\u001c\u001a\u00020\u0019H\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010 \u001a\u00020\u0013H\u0016J\n\u0010!\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\"\u001a\u00020\u0007H\u0016J\u0018\u0010%\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0007H\u0016J\b\u0010&\u001a\u00020\fH\u0016R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010'R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010'R\u0016\u0010(\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010*R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010*R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010*R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010*¨\u0006."}, d2 = {"Lcom/oplus/gallery/business_lib/safebox/SafeBoxImageInfo;", "Landroid/os/Parcelable;", "Lcom/oplus/aiunit/vision/qka;", "Landroid/os/Parcel;", MapBundleKey.MapObjKey.OBJ_SRC, "", "readFromParcel", "", "matched", "setMatched", Downloads.Impl.COLUMN_DELETED, "setDeleted", "", "path", "setPath", "md5", "setMd5", "gid", "setGid", "", SearchProtocol.QUERY_LENGTH, "setFileLength", "source", "setSource", "getMatched", "", "isMatched", "getDeleted", "isDeleted", "getPath", "getMd5", "getGid", "getFileLength", "getSource", "describeContents", "dest", Downloads.Impl.COLUMN_FLAGS, "writeToParcel", "toString", "I", "fileLength", "J", "Ljava/lang/String;", "<init>", "()V", "(Landroid/os/Parcel;)V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class SafeBoxImageInfo implements Parcelable, qka {
    private int deleted;
    private long fileLength;
    private String gid;
    private int matched;
    private String md5;
    private String path;
    private String source;

    public SafeBoxImageInfo() {
    }

    private final void readFromParcel(Parcel parcel) {
        this.matched = parcel.readInt();
        this.deleted = parcel.readInt();
        this.path = parcel.readString();
        this.md5 = parcel.readString();
        this.gid = parcel.readString();
        this.fileLength = parcel.readLong();
        this.source = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getDeleted() {
        return this.deleted;
    }

    public long getFileLength() {
        return this.fileLength;
    }

    @Override // com.oplus.aiunit.vision.qka
    public String getGid() {
        return this.gid;
    }

    public final int getMatched() {
        return this.matched;
    }

    @Override // com.oplus.aiunit.vision.qka
    public String getMd5() {
        return this.md5;
    }

    public String getPath() {
        return this.path;
    }

    public String getSource() {
        return this.source;
    }

    @Override // com.oplus.aiunit.vision.qka
    public boolean isDeleted() {
        if (this.deleted == 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.qka
    public boolean isMatched() {
        if (this.matched == 1) {
            return true;
        }
        return false;
    }

    public final void setDeleted(int i) {
        this.deleted = i;
    }

    public final void setFileLength(long j) {
        this.fileLength = j;
    }

    public final void setGid(String str) {
        Intrinsics.checkNotNullParameter(str, "gid");
        this.gid = str;
    }

    public final void setMatched(int i) {
        this.matched = i;
    }

    public final void setMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "md5");
        this.md5 = str;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        this.path = str;
    }

    public final void setSource(String str) {
        Intrinsics.checkNotNullParameter(str, "source");
        this.source = str;
    }

    @Override // java.lang.Object
    public String toString() {
        return "match=" + this.matched + ", delete=" + this.deleted + ", md5=" + this.md5 + ", gid=" + this.gid + ", file length=" + this.fileLength;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeInt(this.matched);
        parcel.writeInt(this.deleted);
        parcel.writeString(this.path);
        parcel.writeString(this.md5);
        parcel.writeString(this.gid);
        parcel.writeLong(this.fileLength);
        parcel.writeString(this.source);
    }

    public SafeBoxImageInfo(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, MapBundleKey.MapObjKey.OBJ_SRC);
        readFromParcel(parcel);
    }
}
