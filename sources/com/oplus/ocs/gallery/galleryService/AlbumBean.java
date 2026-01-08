package com.oplus.ocs.gallery.galleryService;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumBean.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0013\u0018\u0000 *2\u00020\u0001:\u0001+B\t\b\u0016¢\u0006\u0004\b&\u0010'B\u0011\b\u0016\u0012\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\b&\u0010)J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010 \u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010\u0011\u001a\u0004\b!\u0010\u0013\"\u0004\b\"\u0010\u0015R\"\u0010#\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010\n\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u000e¨\u0006,"}, d2 = {"Lcom/oplus/ocs/gallery/galleryService/AlbumBean;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "dest", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "type", "I", "getType", "()I", "setType", "(I)V", "", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "key", "getKey", "setKey", "", "coverId", "J", "getCoverId", "()J", "setCoverId", "(J)V", "coverUri", "getCoverUri", "setCoverUri", GalleryOpenProvider.COLUMN_COUNT, "getCount", "setCount", "<init>", "()V", "parcel", "(Landroid/os/Parcel;)V", "Companion", "b", "openabilitypage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class AlbumBean implements Parcelable {
    private int count;
    private long coverId;
    private String coverUri;
    private String key;
    private String name;
    private int type;
    public static final b Companion = new b();
    @JvmField
    public static final Parcelable.Creator<AlbumBean> CREATOR = new a();

    /* compiled from: AlbumBean.kt */
    /* loaded from: classes11.dex */
    public static final class a implements Parcelable.Creator<AlbumBean> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AlbumBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new AlbumBean(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AlbumBean[] newArray(int i) {
            return new AlbumBean[i];
        }
    }

    /* compiled from: AlbumBean.kt */
    /* loaded from: classes11.dex */
    public static final class b {
    }

    public AlbumBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getCount() {
        return this.count;
    }

    public final long getCoverId() {
        return this.coverId;
    }

    public final String getCoverUri() {
        return this.coverUri;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getName() {
        return this.name;
    }

    public final int getType() {
        return this.type;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setCoverId(long j) {
        this.coverId = j;
    }

    public final void setCoverUri(String str) {
        this.coverUri = str;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeInt(this.type);
        parcel.writeString(this.name);
        parcel.writeString(this.key);
        parcel.writeLong(this.coverId);
        parcel.writeString(this.coverUri);
        parcel.writeInt(this.count);
    }

    public AlbumBean(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.type = parcel.readInt();
        this.name = parcel.readString();
        this.key = parcel.readString();
        this.coverId = parcel.readLong();
        this.coverUri = parcel.readString();
        this.count = parcel.readInt();
    }
}
