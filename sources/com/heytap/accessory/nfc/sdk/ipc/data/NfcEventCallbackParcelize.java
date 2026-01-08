package com.heytap.accessory.nfc.sdk.ipc.data;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.kjd;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.rd5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NfcEventCallbackParcelize implements Parcelable {
    public static final Parcelable.Creator<NfcEventCallbackParcelize> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final int f1489a;
    private final boolean b;
    private final int c;
    private final Bundle d;

    /* loaded from: classes6.dex */
    public static final class a implements Parcelable.Creator<NfcEventCallbackParcelize> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final NfcEventCallbackParcelize createFromParcel(Parcel parcel) {
            boolean z;
            int readInt = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new NfcEventCallbackParcelize(readInt, z, parcel.readInt(), parcel.readBundle(NfcEventCallbackParcelize.class.getClassLoader()));
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final NfcEventCallbackParcelize[] newArray(int i) {
            return new NfcEventCallbackParcelize[i];
        }
    }

    public NfcEventCallbackParcelize(int i, boolean z, int i2, Bundle bundle) {
        this.f1489a = i;
        this.b = z;
        this.c = i2;
        this.d = bundle;
    }

    public static /* synthetic */ NfcEventCallbackParcelize copy$default(NfcEventCallbackParcelize nfcEventCallbackParcelize, int i, boolean z, int i2, Bundle bundle, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = nfcEventCallbackParcelize.f1489a;
        }
        if ((i3 & 2) != 0) {
            z = nfcEventCallbackParcelize.b;
        }
        if ((i3 & 4) != 0) {
            i2 = nfcEventCallbackParcelize.c;
        }
        if ((i3 & 8) != 0) {
            bundle = nfcEventCallbackParcelize.d;
        }
        return nfcEventCallbackParcelize.copy(i, z, i2, bundle);
    }

    public final int component1() {
        return this.f1489a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final Bundle component4() {
        return this.d;
    }

    public final NfcEventCallbackParcelize copy(int i, boolean z, int i2, Bundle bundle) {
        return new NfcEventCallbackParcelize(i, z, i2, bundle);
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
        if (!(obj instanceof NfcEventCallbackParcelize)) {
            return false;
        }
        NfcEventCallbackParcelize nfcEventCallbackParcelize = (NfcEventCallbackParcelize) obj;
        if (this.f1489a == nfcEventCallbackParcelize.f1489a && this.b == nfcEventCallbackParcelize.b && this.c == nfcEventCallbackParcelize.c && Intrinsics.areEqual(this.d, nfcEventCallbackParcelize.d)) {
            return true;
        }
        return false;
    }

    public final Bundle getBundle() {
        return this.d;
    }

    public final int getErrorCode() {
        return this.c;
    }

    public final boolean getResult() {
        return this.b;
    }

    public final int getType() {
        return this.f1489a;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return this.d.hashCode() + l65.a(this.c, rd5.a(this.b, Integer.hashCode(this.f1489a) * 31, 31), 31);
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("NfcEventCallbackParcelize(type=");
        sb.append(this.f1489a);
        sb.append(", result=");
        sb.append(this.b);
        sb.append(", errorCode=");
        sb.append(this.c);
        sb.append(", bundle=");
        return kjd.a(sb, this.d, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1489a);
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.c);
        parcel.writeBundle(this.d);
    }

    public /* synthetic */ NfcEventCallbackParcelize(int i, boolean z, int i2, Bundle bundle, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z, i2, (i3 & 8) != 0 ? new Bundle() : bundle);
    }
}
