package com.oplus.deepthinker.sdk.app.awareness.capability.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.m8j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NearFieldEvent.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\b\b\u0018\u0000 72\u00020\u0001:\u00018BS\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b4\u00105B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b4\u00106J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\tHÆ\u0003Je\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\u001c\u001a\u00020\u0004HÖ\u0001J\u0013\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003R\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010!\u001a\u0004\b$\u0010#R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010%\u001a\u0004\b(\u0010'R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b)\u0010'R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010%\u001a\u0004\b*\u0010'R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b+\u0010'R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b,\u0010'R$\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00069"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/NearFieldEvent;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "type", "state", "name", "poiId", "categoryId", "categoryName", "longitude", "latitude", "copy", "hashCode", "", "other", "", "equals", "I", "getType", "()I", "getState", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getPoiId", "getCategoryId", "getCategoryName", "getLongitude", "getLatitude", "Landroid/os/Bundle;", "extra", "Landroid/os/Bundle;", "getExtra", "()Landroid/os/Bundle;", "setExtra", "(Landroid/os/Bundle;)V", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class NearFieldEvent implements Parcelable {
    public static final String BUNDLE_KEY_BRAND_ID = "brand_id";
    public static final String BUNDLE_KEY_BRAND_NAME = "brand_name";
    public static final String BUNDLE_KEY_CATEGORY_LIST = "category_list";
    public static final String BUNDLE_KEY_CITY = "city";
    public static final String BUNDLE_KEY_FLOOR = "floor";
    public static final String BUNDLE_KEY_NEAR_FIELD_EVENT = "near_field_event";
    public static final String BUNDLE_KEY_PROVINCE = "province";
    public static final String BUNDLE_KEY_RECOMMEND_SHOP_LIST = "recommend_shop_list";
    public static final String BUNDLE_KEY_TAG_LIST = "tag_list";
    public static final a CREATOR = new a();
    public static final String TAG = "NearFieldEvent";
    private final String categoryId;
    private final String categoryName;
    private Bundle extra;
    private final String latitude;
    private final String longitude;
    private final String name;
    private final String poiId;
    private final int state;
    private final int type;

    /* compiled from: NearFieldEvent.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<NearFieldEvent> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final NearFieldEvent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NearFieldEvent(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final NearFieldEvent[] newArray(int i) {
            return new NearFieldEvent[i];
        }
    }

    public NearFieldEvent(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6) {
        this.type = i;
        this.state = i2;
        this.name = str;
        this.poiId = str2;
        this.categoryId = str3;
        this.categoryName = str4;
        this.longitude = str5;
        this.latitude = str6;
    }

    public static /* synthetic */ NearFieldEvent copy$default(NearFieldEvent nearFieldEvent, int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, int i3, Object obj) {
        int i4;
        int i5;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        if ((i3 & 1) != 0) {
            i4 = nearFieldEvent.type;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i5 = nearFieldEvent.state;
        } else {
            i5 = i2;
        }
        if ((i3 & 4) != 0) {
            str7 = nearFieldEvent.name;
        } else {
            str7 = str;
        }
        if ((i3 & 8) != 0) {
            str8 = nearFieldEvent.poiId;
        } else {
            str8 = str2;
        }
        if ((i3 & 16) != 0) {
            str9 = nearFieldEvent.categoryId;
        } else {
            str9 = str3;
        }
        if ((i3 & 32) != 0) {
            str10 = nearFieldEvent.categoryName;
        } else {
            str10 = str4;
        }
        if ((i3 & 64) != 0) {
            str11 = nearFieldEvent.longitude;
        } else {
            str11 = str5;
        }
        if ((i3 & 128) != 0) {
            str12 = nearFieldEvent.latitude;
        } else {
            str12 = str6;
        }
        return nearFieldEvent.copy(i4, i5, str7, str8, str9, str10, str11, str12);
    }

    public final int component1() {
        return this.type;
    }

    public final int component2() {
        return this.state;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.poiId;
    }

    public final String component5() {
        return this.categoryId;
    }

    public final String component6() {
        return this.categoryName;
    }

    public final String component7() {
        return this.longitude;
    }

    public final String component8() {
        return this.latitude;
    }

    public final NearFieldEvent copy(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6) {
        return new NearFieldEvent(i, i2, str, str2, str3, str4, str5, str6);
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
        if (!(obj instanceof NearFieldEvent)) {
            return false;
        }
        NearFieldEvent nearFieldEvent = (NearFieldEvent) obj;
        if (this.type == nearFieldEvent.type && this.state == nearFieldEvent.state && Intrinsics.areEqual(this.name, nearFieldEvent.name) && Intrinsics.areEqual(this.poiId, nearFieldEvent.poiId) && Intrinsics.areEqual(this.categoryId, nearFieldEvent.categoryId) && Intrinsics.areEqual(this.categoryName, nearFieldEvent.categoryName) && Intrinsics.areEqual(this.longitude, nearFieldEvent.longitude) && Intrinsics.areEqual(this.latitude, nearFieldEvent.latitude)) {
            return true;
        }
        return false;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final String getLatitude() {
        return this.latitude;
    }

    public final String getLongitude() {
        return this.longitude;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final int getState() {
        return this.state;
    }

    public final int getType() {
        return this.type;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int a2 = l65.a(this.state, Integer.hashCode(this.type) * 31, 31);
        String str = this.name;
        int i6 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i7 = (a2 + i) * 31;
        String str2 = this.poiId;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i8 = (i7 + i2) * 31;
        String str3 = this.categoryId;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i9 = (i8 + i3) * 31;
        String str4 = this.categoryName;
        if (str4 == null) {
            i4 = 0;
        } else {
            i4 = str4.hashCode();
        }
        int i10 = (i9 + i4) * 31;
        String str5 = this.longitude;
        if (str5 == null) {
            i5 = 0;
        } else {
            i5 = str5.hashCode();
        }
        int i11 = (i10 + i5) * 31;
        String str6 = this.latitude;
        if (str6 != null) {
            i6 = str6.hashCode();
        }
        return i11 + i6;
    }

    public final void setExtra(Bundle bundle) {
        this.extra = bundle;
    }

    @Override // java.lang.Object
    public String toString() {
        return "NearFieldEvent(type=" + this.type + ", state=" + this.state + ", poiId=" + ((Object) this.poiId) + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.type);
        parcel.writeInt(this.state);
        parcel.writeString(this.name);
        parcel.writeString(this.poiId);
        parcel.writeString(this.categoryId);
        parcel.writeString(this.categoryName);
        parcel.writeString(this.longitude);
        parcel.writeString(this.latitude);
        parcel.writeBundle(this.extra);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public NearFieldEvent(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        try {
            this.extra = parcel.readBundle(NearFieldEvent.class.getClassLoader());
        } catch (IllegalStateException e) {
            m8j.g(TAG, Intrinsics.stringPlus("readBundle warning, ", e));
        }
    }
}
