package com.heytap.accessory.nfc.sdk.ipc.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.nl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NfcActionParcelize implements Parcelable {
    public static final Parcelable.Creator<NfcActionParcelize> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f1487a;
    private final int b;
    private final String c;
    private final String d;
    private final boolean e;

    /* loaded from: classes6.dex */
    public static final class a implements Parcelable.Creator<NfcActionParcelize> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final NfcActionParcelize createFromParcel(Parcel parcel) {
            boolean z;
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new NfcActionParcelize(readString, readInt, readString2, readString3, z);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final NfcActionParcelize[] newArray(int i) {
            return new NfcActionParcelize[i];
        }
    }

    public NfcActionParcelize(String str, int i, String str2, String str3, boolean z) {
        this.f1487a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = z;
    }

    public static /* synthetic */ NfcActionParcelize copy$default(NfcActionParcelize nfcActionParcelize, String str, int i, String str2, String str3, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nfcActionParcelize.f1487a;
        }
        if ((i2 & 2) != 0) {
            i = nfcActionParcelize.b;
        }
        if ((i2 & 4) != 0) {
            str2 = nfcActionParcelize.c;
        }
        if ((i2 & 8) != 0) {
            str3 = nfcActionParcelize.d;
        }
        if ((i2 & 16) != 0) {
            z = nfcActionParcelize.e;
        }
        return nfcActionParcelize.copy(str, i, str2, str3, z);
    }

    public final String component1() {
        return this.f1487a;
    }

    public final int component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final String component4() {
        return this.d;
    }

    public final boolean component5() {
        return this.e;
    }

    public final NfcActionParcelize copy(String str, int i, String str2, String str3, boolean z) {
        return new NfcActionParcelize(str, i, str2, str3, z);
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
        if (!(obj instanceof NfcActionParcelize)) {
            return false;
        }
        NfcActionParcelize nfcActionParcelize = (NfcActionParcelize) obj;
        if (Intrinsics.areEqual(this.f1487a, nfcActionParcelize.f1487a) && this.b == nfcActionParcelize.b && Intrinsics.areEqual(this.c, nfcActionParcelize.c) && Intrinsics.areEqual(this.d, nfcActionParcelize.d) && this.e == nfcActionParcelize.e) {
            return true;
        }
        return false;
    }

    public final int getAction() {
        return this.b;
    }

    public final String getLocalDeviceId() {
        return this.c;
    }

    public final String getPackageName() {
        return this.f1487a;
    }

    public final String getRemoteDeviceId() {
        return this.d;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Boolean.hashCode(this.e) + nl.b(this.d, nl.b(this.c, l65.a(this.b, this.f1487a.hashCode() * 31, 31), 31), 31);
    }

    public final boolean isExecute() {
        return this.e;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("NfcActionParcelize(packageName=");
        sb.append(this.f1487a);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", localDeviceId=");
        sb.append(this.c);
        sb.append(", remoteDeviceId=");
        sb.append(this.d);
        sb.append(", isExecute=");
        return lg2.c(sb, this.e, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1487a);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeInt(this.e ? 1 : 0);
    }

    public /* synthetic */ NfcActionParcelize(String str, int i, String str2, String str3, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? false : z);
    }
}
