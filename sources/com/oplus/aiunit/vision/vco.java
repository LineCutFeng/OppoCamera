package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.appaac.haptic.sync.b;

/* loaded from: classes.dex */
public final class vco implements Parcelable.Creator<b> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final b createFromParcel(Parcel parcel) {
        return new b(parcel);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final b[] newArray(int i) {
        return new b[i];
    }
}
