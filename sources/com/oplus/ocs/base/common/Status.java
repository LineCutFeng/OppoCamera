package com.oplus.ocs.base.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.bse;
import com.oplus.aiunit.vision.hfo;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.xfo;
import com.oplus.ocs.base.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* loaded from: classes11.dex */
public class Status extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new xfo();

    /* renamed from: a  reason: collision with root package name */
    private int f15960a;
    private int b;
    private String c;
    private PendingIntent d;

    public Status(int i, int i2, String str, PendingIntent pendingIntent) {
        this.f15960a = i;
        this.b = i2;
        this.c = str;
        this.d = pendingIntent;
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        if (this.f15960a != status.f15960a || this.b != status.b) {
            return false;
        }
        String str = this.c;
        String str2 = status.c;
        if (str == str2 || (str != null && str.equals(str2))) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        PendingIntent pendingIntent = this.d;
        PendingIntent pendingIntent2 = status.d;
        if (pendingIntent == pendingIntent2 || (pendingIntent != null && pendingIntent.equals(pendingIntent2))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f15960a), Integer.valueOf(this.b), this.c, this.d});
    }

    @Override // java.lang.Object
    public final String toString() {
        hfo hfo = new hfo(this);
        String str = this.c;
        if (str == null) {
            str = bse.e(this.b);
        }
        hfo.a(str, "statusCode");
        hfo.a(this.d, "resolution");
        return hfo.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(-45243);
        parcel.writeInt(0);
        int dataPosition = parcel.dataPosition();
        int i2 = this.b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        int i3 = this.f15960a;
        parcel.writeInt(263144);
        parcel.writeInt(i3);
        String str = this.c;
        if (str != null) {
            parcel.writeInt(-65534);
            parcel.writeInt(0);
            int dataPosition2 = parcel.dataPosition();
            parcel.writeString(str);
            hma.b(parcel, dataPosition2);
        }
        PendingIntent pendingIntent = this.d;
        if (pendingIntent != null) {
            parcel.writeInt(-65533);
            parcel.writeInt(0);
            int dataPosition3 = parcel.dataPosition();
            pendingIntent.writeToParcel(parcel, i);
            hma.b(parcel, dataPosition3);
        }
        hma.b(parcel, dataPosition);
    }
}
