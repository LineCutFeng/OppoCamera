package com.oplus.travelengine.common.entity;

import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.location.CoordinateType;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.nl;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

/* compiled from: ImNaviMessageDetails.kt */
@Parcelize
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jx\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00105J\t\u00106\u001a\u000207HÖ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u000207HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001J\u0019\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u000207HÖ\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u0013R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010\u0013¨\u0006C"}, d2 = {"Lcom/oplus/travelengine/common/entity/ImNaviMessageDetails;", "Landroid/os/Parcelable;", "packageName", "", "latitude", "", "longitude", "poiAddress", "coordinateType", GalleryOpenProvider.COLUMN_ADDRESS, "icon", "Landroid/graphics/drawable/Icon;", "nick", "mapBitmap", "Landroid/graphics/Bitmap;", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Icon;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getAddress", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "getCoordinateType", "setCoordinateType", "getIcon", "()Landroid/graphics/drawable/Icon;", "setIcon", "(Landroid/graphics/drawable/Icon;)V", "getLatitude", "()Ljava/lang/Double;", "setLatitude", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getLongitude", "setLongitude", "getMapBitmap", "()Landroid/graphics/Bitmap;", "setMapBitmap", "(Landroid/graphics/Bitmap;)V", "getNick", "setNick", "getPackageName", "setPackageName", "getPoiAddress", "setPoiAddress", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Icon;Ljava/lang/String;Landroid/graphics/Bitmap;)Lcom/oplus/travelengine/common/entity/ImNaviMessageDetails;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ImNaviMessageDetails implements Parcelable {
    public static final Parcelable.Creator<ImNaviMessageDetails> CREATOR = new a();
    private String address;
    private String coordinateType;
    private Icon icon;
    private Double latitude;
    private Double longitude;
    private Bitmap mapBitmap;
    private String nick;
    private String packageName;
    private String poiAddress;

    /* compiled from: ImNaviMessageDetails.kt */
    /* loaded from: classes4.dex */
    public static final class a implements Parcelable.Creator<ImNaviMessageDetails> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ImNaviMessageDetails createFromParcel(Parcel parcel) {
            Double d;
            Double d2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                d = null;
            } else {
                d = Double.valueOf(parcel.readDouble());
            }
            if (parcel.readInt() == 0) {
                d2 = null;
            } else {
                d2 = Double.valueOf(parcel.readDouble());
            }
            return new ImNaviMessageDetails(readString, d, d2, parcel.readString(), parcel.readString(), parcel.readString(), (Icon) parcel.readParcelable(ImNaviMessageDetails.class.getClassLoader()), parcel.readString(), (Bitmap) parcel.readParcelable(ImNaviMessageDetails.class.getClassLoader()));
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ImNaviMessageDetails[] newArray(int i) {
            return new ImNaviMessageDetails[i];
        }
    }

    public ImNaviMessageDetails() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public final String component1() {
        return this.packageName;
    }

    public final Double component2() {
        return this.latitude;
    }

    public final Double component3() {
        return this.longitude;
    }

    public final String component4() {
        return this.poiAddress;
    }

    public final String component5() {
        return this.coordinateType;
    }

    public final String component6() {
        return this.address;
    }

    public final Icon component7() {
        return this.icon;
    }

    public final String component8() {
        return this.nick;
    }

    public final Bitmap component9() {
        return this.mapBitmap;
    }

    public final ImNaviMessageDetails copy(String str, Double d, Double d2, String str2, String str3, String str4, Icon icon, String str5, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(str3, "coordinateType");
        return new ImNaviMessageDetails(str, d, d2, str2, str3, str4, icon, str5, bitmap);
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
        if (!(obj instanceof ImNaviMessageDetails)) {
            return false;
        }
        ImNaviMessageDetails imNaviMessageDetails = (ImNaviMessageDetails) obj;
        if (Intrinsics.areEqual(this.packageName, imNaviMessageDetails.packageName) && Intrinsics.areEqual((Object) this.latitude, (Object) imNaviMessageDetails.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) imNaviMessageDetails.longitude) && Intrinsics.areEqual(this.poiAddress, imNaviMessageDetails.poiAddress) && Intrinsics.areEqual(this.coordinateType, imNaviMessageDetails.coordinateType) && Intrinsics.areEqual(this.address, imNaviMessageDetails.address) && Intrinsics.areEqual(this.icon, imNaviMessageDetails.icon) && Intrinsics.areEqual(this.nick, imNaviMessageDetails.nick) && Intrinsics.areEqual(this.mapBitmap, imNaviMessageDetails.mapBitmap)) {
            return true;
        }
        return false;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getCoordinateType() {
        return this.coordinateType;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final Bitmap getMapBitmap() {
        return this.mapBitmap;
    }

    public final String getNick() {
        return this.nick;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPoiAddress() {
        return this.poiAddress;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str = this.packageName;
        int i8 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i9 = i * 31;
        Double d = this.latitude;
        if (d == null) {
            i2 = 0;
        } else {
            i2 = d.hashCode();
        }
        int i10 = (i9 + i2) * 31;
        Double d2 = this.longitude;
        if (d2 == null) {
            i3 = 0;
        } else {
            i3 = d2.hashCode();
        }
        int i11 = (i10 + i3) * 31;
        String str2 = this.poiAddress;
        if (str2 == null) {
            i4 = 0;
        } else {
            i4 = str2.hashCode();
        }
        int b = nl.b(this.coordinateType, (i11 + i4) * 31, 31);
        String str3 = this.address;
        if (str3 == null) {
            i5 = 0;
        } else {
            i5 = str3.hashCode();
        }
        int i12 = (b + i5) * 31;
        Icon icon = this.icon;
        if (icon == null) {
            i6 = 0;
        } else {
            i6 = icon.hashCode();
        }
        int i13 = (i12 + i6) * 31;
        String str4 = this.nick;
        if (str4 == null) {
            i7 = 0;
        } else {
            i7 = str4.hashCode();
        }
        int i14 = (i13 + i7) * 31;
        Bitmap bitmap = this.mapBitmap;
        if (bitmap != null) {
            i8 = bitmap.hashCode();
        }
        return i14 + i8;
    }

    public final void setAddress(String str) {
        this.address = str;
    }

    public final void setCoordinateType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coordinateType = str;
    }

    public final void setIcon(Icon icon) {
        this.icon = icon;
    }

    public final void setLatitude(Double d) {
        this.latitude = d;
    }

    public final void setLongitude(Double d) {
        this.longitude = d;
    }

    public final void setMapBitmap(Bitmap bitmap) {
        this.mapBitmap = bitmap;
    }

    public final void setNick(String str) {
        this.nick = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPoiAddress(String str) {
        this.poiAddress = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("ImNaviMessageDetails(packageName=");
        sb.append(this.packageName);
        sb.append(", latitude=");
        sb.append(this.latitude);
        sb.append(", longitude=");
        sb.append(this.longitude);
        sb.append(", poiAddress=");
        sb.append(this.poiAddress);
        sb.append(", coordinateType=");
        sb.append(this.coordinateType);
        sb.append(", address=");
        sb.append(this.address);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", nick=");
        sb.append(this.nick);
        sb.append(", mapBitmap=");
        return lg2.b(sb, this.mapBitmap, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.packageName);
        Double d = this.latitude;
        if (d == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d.doubleValue());
        }
        Double d2 = this.longitude;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d2.doubleValue());
        }
        parcel.writeString(this.poiAddress);
        parcel.writeString(this.coordinateType);
        parcel.writeString(this.address);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.nick);
        parcel.writeParcelable(this.mapBitmap, i);
    }

    public ImNaviMessageDetails(String str, Double d, Double d2, String str2, String str3, String str4, Icon icon, String str5, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(str3, "coordinateType");
        this.packageName = str;
        this.latitude = d;
        this.longitude = d2;
        this.poiAddress = str2;
        this.coordinateType = str3;
        this.address = str4;
        this.icon = icon;
        this.nick = str5;
        this.mapBitmap = bitmap;
    }

    public /* synthetic */ ImNaviMessageDetails(String str, Double d, Double d2, String str2, String str3, String str4, Icon icon, String str5, Bitmap bitmap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : d, (i & 4) != 0 ? null : d2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? CoordinateType.GCJ02 : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : icon, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : bitmap);
    }
}
