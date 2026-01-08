package com.oplus.ocs.gallery.galleryService;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendAlbumBean.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0013\u0018\u0000 02\u00020\u0001:\u00011B\t\b\u0016¢\u0006\u0004\b,\u0010-B\u0011\b\u0016\u0012\u0006\u0010.\u001a\u00020\u0002¢\u0006\u0004\b,\u0010/J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR$\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010&\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010\u000b\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010\u000fR$\u0010)\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010\u000b\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010\u000f¨\u00062"}, d2 = {"Lcom/oplus/ocs/gallery/galleryService/RecommendAlbumBean;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "dest", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", SmartOpenProvider.COLUMN_ALBUM_ID, "Ljava/lang/String;", "getAlbumID", "()Ljava/lang/String;", "setAlbumID", "(Ljava/lang/String;)V", SmartOpenProvider.COLUMN_ALBUM_NAME, "getAlbumName", "setAlbumName", SmartOpenProvider.COLUMN_ALBUM_COUNT, "I", "getAlbumCapacity", "()I", "setAlbumCapacity", "(I)V", "categoryID", "getCategoryID", "setCategoryID", "categoryName", "getCategoryName", "setCategoryName", "", SmartOpenProvider.COLUMN_ALBUM_COVER_ID, "J", "getCoverID", "()J", "setCoverID", "(J)V", SmartOpenProvider.COLUMN_ALBUM_COVER_DATA, "getCoverData", "setCoverData", "albumTag", "getAlbumTag", "setAlbumTag", "<init>", "()V", "parcel", "(Landroid/os/Parcel;)V", "Companion", "b", "openabilitypage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class RecommendAlbumBean implements Parcelable {
    private int albumCapacity;
    private String albumID;
    private String albumName;
    private String albumTag;
    private String categoryID;
    private String categoryName;
    private String coverData;
    private long coverID;
    public static final b Companion = new b();
    @JvmField
    public static final Parcelable.Creator<RecommendAlbumBean> CREATOR = new a();

    /* compiled from: RecommendAlbumBean.kt */
    /* loaded from: classes11.dex */
    public static final class a implements Parcelable.Creator<RecommendAlbumBean> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final RecommendAlbumBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new RecommendAlbumBean(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final RecommendAlbumBean[] newArray(int i) {
            return new RecommendAlbumBean[i];
        }
    }

    /* compiled from: RecommendAlbumBean.kt */
    /* loaded from: classes11.dex */
    public static final class b {
    }

    public RecommendAlbumBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getAlbumCapacity() {
        return this.albumCapacity;
    }

    public final String getAlbumID() {
        return this.albumID;
    }

    public final String getAlbumName() {
        return this.albumName;
    }

    public final String getAlbumTag() {
        return this.albumTag;
    }

    public final String getCategoryID() {
        return this.categoryID;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final String getCoverData() {
        return this.coverData;
    }

    public final long getCoverID() {
        return this.coverID;
    }

    public final void setAlbumCapacity(int i) {
        this.albumCapacity = i;
    }

    public final void setAlbumID(String str) {
        this.albumID = str;
    }

    public final void setAlbumName(String str) {
        this.albumName = str;
    }

    public final void setAlbumTag(String str) {
        this.albumTag = str;
    }

    public final void setCategoryID(String str) {
        this.categoryID = str;
    }

    public final void setCategoryName(String str) {
        this.categoryName = str;
    }

    public final void setCoverData(String str) {
        this.coverData = str;
    }

    public final void setCoverID(long j) {
        this.coverID = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeString(this.albumID);
        parcel.writeString(this.albumName);
        parcel.writeInt(this.albumCapacity);
        parcel.writeString(this.categoryID);
        parcel.writeString(this.categoryName);
        parcel.writeLong(this.coverID);
        parcel.writeString(this.coverData);
        parcel.writeString(this.albumTag);
    }

    public RecommendAlbumBean(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.albumID = parcel.readString();
        this.albumName = parcel.readString();
        this.albumCapacity = parcel.readInt();
        this.categoryID = parcel.readString();
        this.categoryName = parcel.readString();
        this.coverID = parcel.readLong();
        this.coverData = parcel.readString();
        this.albumTag = parcel.readString();
    }
}
