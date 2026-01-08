package com.oplus.deepthinker.sdk.app.awareness.capability.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProvinceCityEvent.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u0000 !2\u00020\u0001:\u0001\"B#\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001e\u0010\u001fB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010 J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\nHÆ\u0001J\t\u0010\u0011\u001a\u00020\nHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001d\u0010\u001c¨\u0006#"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/ProvinceCityEvent;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "component1", "", "component2", "component3", "type", EventType.CityFenceExtra.BUNDLE_KEY_NEW, EventType.CityFenceExtra.BUNDLE_KEY_OLD, "copy", "toString", "hashCode", "", "other", "", "equals", "I", "getType", "()I", "Ljava/lang/String;", "getNew", "()Ljava/lang/String;", "getOld", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class ProvinceCityEvent implements Parcelable {
    public static final String BUNDLE_KEY_PROVINCE_CITY_EVENT = "province_city_event";
    public static final a CREATOR = new a();

    /* renamed from: new  reason: not valid java name */
    private final String f1new;
    private final String old;
    private final int type;

    /* compiled from: ProvinceCityEvent.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<ProvinceCityEvent> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ProvinceCityEvent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProvinceCityEvent(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ProvinceCityEvent[] newArray(int i) {
            return new ProvinceCityEvent[i];
        }
    }

    public ProvinceCityEvent(int i, String str, String str2) {
        this.type = i;
        this.f1new = str;
        this.old = str2;
    }

    public static /* synthetic */ ProvinceCityEvent copy$default(ProvinceCityEvent provinceCityEvent, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = provinceCityEvent.type;
        }
        if ((i2 & 2) != 0) {
            str = provinceCityEvent.f1new;
        }
        if ((i2 & 4) != 0) {
            str2 = provinceCityEvent.old;
        }
        return provinceCityEvent.copy(i, str, str2);
    }

    public final int component1() {
        return this.type;
    }

    public final String component2() {
        return this.f1new;
    }

    public final String component3() {
        return this.old;
    }

    public final ProvinceCityEvent copy(int i, String str, String str2) {
        return new ProvinceCityEvent(i, str, str2);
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
        if (!(obj instanceof ProvinceCityEvent)) {
            return false;
        }
        ProvinceCityEvent provinceCityEvent = (ProvinceCityEvent) obj;
        if (this.type == provinceCityEvent.type && Intrinsics.areEqual(this.f1new, provinceCityEvent.f1new) && Intrinsics.areEqual(this.old, provinceCityEvent.old)) {
            return true;
        }
        return false;
    }

    public final String getNew() {
        return this.f1new;
    }

    public final String getOld() {
        return this.old;
    }

    public final int getType() {
        return this.type;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.type) * 31;
        String str = this.f1new;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        String str2 = this.old;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    @Override // java.lang.Object
    public String toString() {
        return "ProvinceCityEvent(type=" + this.type + ", new=" + ((Object) this.f1new) + ", old=" + ((Object) this.old) + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.type);
        parcel.writeString(this.f1new);
        parcel.writeString(this.old);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public ProvinceCityEvent(Parcel parcel) {
        this(parcel.readInt(), parcel.readString(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
