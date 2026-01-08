package com.heytap.accessory.nfc.sdk.ipc.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NfcEventParcelize implements Parcelable {
    public static final Parcelable.Creator<NfcEventParcelize> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f1490a;
    private final int b;
    private final int c;
    private final int d;

    /* loaded from: classes6.dex */
    public static final class a implements Parcelable.Creator<NfcEventParcelize> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final NfcEventParcelize createFromParcel(Parcel parcel) {
            return new NfcEventParcelize(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final NfcEventParcelize[] newArray(int i) {
            return new NfcEventParcelize[i];
        }
    }

    public NfcEventParcelize(String str, int i, int i2, int i3) {
        this.f1490a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public static /* synthetic */ NfcEventParcelize copy$default(NfcEventParcelize nfcEventParcelize, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = nfcEventParcelize.f1490a;
        }
        if ((i4 & 2) != 0) {
            i = nfcEventParcelize.b;
        }
        if ((i4 & 4) != 0) {
            i2 = nfcEventParcelize.c;
        }
        if ((i4 & 8) != 0) {
            i3 = nfcEventParcelize.d;
        }
        return nfcEventParcelize.copy(str, i, i2, i3);
    }

    public final String component1() {
        return this.f1490a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    public final NfcEventParcelize copy(String str, int i, int i2, int i3) {
        return new NfcEventParcelize(str, i, i2, i3);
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
        if (!(obj instanceof NfcEventParcelize)) {
            return false;
        }
        NfcEventParcelize nfcEventParcelize = (NfcEventParcelize) obj;
        if (Intrinsics.areEqual(this.f1490a, nfcEventParcelize.f1490a) && this.b == nfcEventParcelize.b && this.c == nfcEventParcelize.c && this.d == nfcEventParcelize.d) {
            return true;
        }
        return false;
    }

    public final int getAction() {
        return this.b;
    }

    public final int getCount() {
        return this.d;
    }

    public final String getPackageName() {
        return this.f1490a;
    }

    public final int getType() {
        return this.c;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, this.f1490a.hashCode() * 31, 31), 31);
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("NfcEventParcelize(packageName=");
        sb.append(this.f1490a);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", count=");
        return kj1.a(sb, this.d, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1490a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }

    public /* synthetic */ NfcEventParcelize(String str, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
