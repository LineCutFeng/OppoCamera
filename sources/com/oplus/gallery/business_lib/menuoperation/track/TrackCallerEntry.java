package com.oplus.gallery.business_lib.menuoperation.track;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackCallerEntry.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u0000 %2\u00020\u0001:\u0001&BA\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\"\u0010#B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010$J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\u0015\u001a\u00020\tHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001b\u001a\u0004\b \u0010\u001dR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b!\u0010\u001d¨\u0006'"}, d2 = {"Lcom/oplus/gallery/business_lib/menuoperation/track/TrackCallerEntry;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "component1", "component2", "component3", "component4", "component5", "page", "path", "trackAlbumPageInfo", "currentAlbumName", "albumsActionCurrentPage", "copy", "toString", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", "getPage", "()Ljava/lang/String;", "getPath", "getTrackAlbumPageInfo", "getCurrentAlbumName", "getAlbumsActionCurrentPage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class TrackCallerEntry implements Parcelable {
    public static final a CREATOR = new a();
    private final String albumsActionCurrentPage;
    private final String currentAlbumName;
    private final String page;
    private final String path;
    private final String trackAlbumPageInfo;

    /* compiled from: TrackCallerEntry.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Parcelable.Creator<TrackCallerEntry> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final TrackCallerEntry createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TrackCallerEntry(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final TrackCallerEntry[] newArray(int i) {
            return new TrackCallerEntry[i];
        }
    }

    public TrackCallerEntry(String str, String str2, String str3, String str4, String str5) {
        this.page = str;
        this.path = str2;
        this.trackAlbumPageInfo = str3;
        this.currentAlbumName = str4;
        this.albumsActionCurrentPage = str5;
    }

    public static /* synthetic */ TrackCallerEntry copy$default(TrackCallerEntry trackCallerEntry, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = trackCallerEntry.page;
        }
        if ((i & 2) != 0) {
            str2 = trackCallerEntry.path;
        }
        if ((i & 4) != 0) {
            str3 = trackCallerEntry.trackAlbumPageInfo;
        }
        if ((i & 8) != 0) {
            str4 = trackCallerEntry.currentAlbumName;
        }
        if ((i & 16) != 0) {
            str5 = trackCallerEntry.albumsActionCurrentPage;
        }
        return trackCallerEntry.copy(str, str2, str3, str4, str5);
    }

    public final String component1() {
        return this.page;
    }

    public final String component2() {
        return this.path;
    }

    public final String component3() {
        return this.trackAlbumPageInfo;
    }

    public final String component4() {
        return this.currentAlbumName;
    }

    public final String component5() {
        return this.albumsActionCurrentPage;
    }

    public final TrackCallerEntry copy(String str, String str2, String str3, String str4, String str5) {
        return new TrackCallerEntry(str, str2, str3, str4, str5);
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
        if (!(obj instanceof TrackCallerEntry)) {
            return false;
        }
        TrackCallerEntry trackCallerEntry = (TrackCallerEntry) obj;
        if (Intrinsics.areEqual(this.page, trackCallerEntry.page) && Intrinsics.areEqual(this.path, trackCallerEntry.path) && Intrinsics.areEqual(this.trackAlbumPageInfo, trackCallerEntry.trackAlbumPageInfo) && Intrinsics.areEqual(this.currentAlbumName, trackCallerEntry.currentAlbumName) && Intrinsics.areEqual(this.albumsActionCurrentPage, trackCallerEntry.albumsActionCurrentPage)) {
            return true;
        }
        return false;
    }

    public final String getAlbumsActionCurrentPage() {
        return this.albumsActionCurrentPage;
    }

    public final String getCurrentAlbumName() {
        return this.currentAlbumName;
    }

    public final String getPage() {
        return this.page;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getTrackAlbumPageInfo() {
        return this.trackAlbumPageInfo;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        String str = this.page;
        int i5 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i6 = i * 31;
        String str2 = this.path;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.trackAlbumPageInfo;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        String str4 = this.currentAlbumName;
        if (str4 == null) {
            i4 = 0;
        } else {
            i4 = str4.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        String str5 = this.albumsActionCurrentPage;
        if (str5 != null) {
            i5 = str5.hashCode();
        }
        return i9 + i5;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("TrackCallerEntry(page=");
        sb.append(this.page);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", trackAlbumPageInfo=");
        sb.append(this.trackAlbumPageInfo);
        sb.append(", currentAlbumName=");
        sb.append(this.currentAlbumName);
        sb.append(", albumsActionCurrentPage=");
        return q15.a(sb, this.albumsActionCurrentPage, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.page);
        parcel.writeString(this.path);
        parcel.writeString(this.trackAlbumPageInfo);
        parcel.writeString(this.currentAlbumName);
        parcel.writeString(this.albumsActionCurrentPage);
    }

    public /* synthetic */ TrackCallerEntry(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public TrackCallerEntry(Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
