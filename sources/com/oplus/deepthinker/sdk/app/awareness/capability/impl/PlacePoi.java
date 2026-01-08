package com.oplus.deepthinker.sdk.app.awareness.capability.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PlacePoi.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0019\b\b\u0018\u0000 +2\u00020\u0001:\u0001,B3\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0018\u001a\u00020\u0004\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u0012\u0006\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b(\u0010)B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b(\u0010*J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\u000bHÆ\u0003J\t\u0010\u0015\u001a\u00020\u0014HÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u0014HÆ\u0001R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0019\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\u0019\u0010$R\u0017\u0010\u001a\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/PlacePoi;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "other", "", "equals", "hashCode", "", "toString", "component1", "component2", "component3", "component4", "", "component5", "name", "poiUid", "type", "isInArea", "distance", "copy", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getPoiUid", "I", "getType", "()I", "Z", "()Z", "D", "getDistance", "()D", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZD)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class PlacePoi implements Parcelable {
    public static final int BASE_HASH_NUM = 17;
    public static final a CREATOR = new a();
    public static final int HASH_MULTIPLIER = 31;
    private final double distance;
    private final boolean isInArea;
    private final String name;
    private final String poiUid;
    private final int type;

    /* compiled from: PlacePoi.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<PlacePoi> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PlacePoi createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PlacePoi(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PlacePoi[] newArray(int i) {
            return new PlacePoi[i];
        }
    }

    public PlacePoi(String str, String str2, int i, boolean z, double d) {
        this.name = str;
        this.poiUid = str2;
        this.type = i;
        this.isInArea = z;
        this.distance = d;
    }

    public static /* synthetic */ PlacePoi copy$default(PlacePoi placePoi, String str, String str2, int i, boolean z, double d, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = placePoi.name;
        }
        if ((i2 & 2) != 0) {
            str2 = placePoi.poiUid;
        }
        if ((i2 & 4) != 0) {
            i = placePoi.type;
        }
        if ((i2 & 8) != 0) {
            z = placePoi.isInArea;
        }
        if ((i2 & 16) != 0) {
            d = placePoi.distance;
        }
        return placePoi.copy(str, str2, i, z, d);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.poiUid;
    }

    public final int component3() {
        return this.type;
    }

    public final boolean component4() {
        return this.isInArea;
    }

    public final double component5() {
        return this.distance;
    }

    public final PlacePoi copy(String str, String str2, int i, boolean z, double d) {
        return new PlacePoi(str, str2, i, z, d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (!(obj instanceof PlacePoi)) {
            return false;
        }
        if (this != obj) {
            PlacePoi placePoi = (PlacePoi) obj;
            if (!Intrinsics.areEqual(this.poiUid, placePoi.poiUid) || !Intrinsics.areEqual(this.name, placePoi.name)) {
                return false;
            }
        }
        return true;
    }

    public final double getDistance() {
        return this.distance;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPoiUid() {
        return this.poiUid;
    }

    public final int getType() {
        return this.type;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        String str = this.name;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (527 + i) * 31;
        String str2 = this.poiUid;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    public final boolean isInArea() {
        return this.isInArea;
    }

    @Override // java.lang.Object
    public String toString() {
        return super.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.name);
        parcel.writeString(this.poiUid);
        parcel.writeInt(this.type);
        parcel.writeByte(this.isInArea ? (byte) 1 : 0);
        parcel.writeDouble(this.distance);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PlacePoi(Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readByte() != 0, parcel.readDouble());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
