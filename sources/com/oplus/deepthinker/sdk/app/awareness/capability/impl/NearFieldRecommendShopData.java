package com.oplus.deepthinker.sdk.app.awareness.capability.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NearFieldRecommendShopData.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\b\b\u0018\u0000 +2\u00020\u0001:\u0001,B-\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b(\u0010)B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b(\u0010*J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b \u0010\u001bR$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/NearFieldRecommendShopData;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "toString", "component1", "component2", "component3", "component4", "poiId", "shopName", "brandId", "brandName", "copy", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", "getPoiId", "()Ljava/lang/String;", "getShopName", "I", "getBrandId", "()I", "getBrandName", "Landroid/os/Bundle;", "extra", "Landroid/os/Bundle;", "getExtra", "()Landroid/os/Bundle;", "setExtra", "(Landroid/os/Bundle;)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class NearFieldRecommendShopData implements Parcelable {
    public static final a CREATOR = new a();
    private final int brandId;
    private final String brandName;
    private Bundle extra;
    private final String poiId;
    private final String shopName;

    /* compiled from: NearFieldRecommendShopData.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<NearFieldRecommendShopData> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final NearFieldRecommendShopData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NearFieldRecommendShopData(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final NearFieldRecommendShopData[] newArray(int i) {
            return new NearFieldRecommendShopData[i];
        }
    }

    public NearFieldRecommendShopData(String str, String str2, int i, String str3) {
        this.poiId = str;
        this.shopName = str2;
        this.brandId = i;
        this.brandName = str3;
    }

    public static /* synthetic */ NearFieldRecommendShopData copy$default(NearFieldRecommendShopData nearFieldRecommendShopData, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nearFieldRecommendShopData.poiId;
        }
        if ((i2 & 2) != 0) {
            str2 = nearFieldRecommendShopData.shopName;
        }
        if ((i2 & 4) != 0) {
            i = nearFieldRecommendShopData.brandId;
        }
        if ((i2 & 8) != 0) {
            str3 = nearFieldRecommendShopData.brandName;
        }
        return nearFieldRecommendShopData.copy(str, str2, i, str3);
    }

    public final String component1() {
        return this.poiId;
    }

    public final String component2() {
        return this.shopName;
    }

    public final int component3() {
        return this.brandId;
    }

    public final String component4() {
        return this.brandName;
    }

    public final NearFieldRecommendShopData copy(String str, String str2, int i, String str3) {
        return new NearFieldRecommendShopData(str, str2, i, str3);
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
        if (!(obj instanceof NearFieldRecommendShopData)) {
            return false;
        }
        NearFieldRecommendShopData nearFieldRecommendShopData = (NearFieldRecommendShopData) obj;
        if (Intrinsics.areEqual(this.poiId, nearFieldRecommendShopData.poiId) && Intrinsics.areEqual(this.shopName, nearFieldRecommendShopData.shopName) && this.brandId == nearFieldRecommendShopData.brandId && Intrinsics.areEqual(this.brandName, nearFieldRecommendShopData.brandName)) {
            return true;
        }
        return false;
    }

    public final int getBrandId() {
        return this.brandId;
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getShopName() {
        return this.shopName;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        String str = this.poiId;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        String str2 = this.shopName;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int a2 = l65.a(this.brandId, (i4 + i2) * 31, 31);
        String str3 = this.brandName;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return a2 + i3;
    }

    public final void setExtra(Bundle bundle) {
        this.extra = bundle;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("NearFieldRecommendShopData(poiId=");
        sb.append((Object) this.poiId);
        sb.append(", brandId=");
        return kj1.a(sb, this.brandId, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.poiId);
        parcel.writeString(this.shopName);
        parcel.writeInt(this.brandId);
        parcel.writeString(this.brandName);
        parcel.writeBundle(this.extra);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public NearFieldRecommendShopData(Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.extra = parcel.readBundle(NearFieldRecommendShopData.class.getClassLoader());
    }
}
