package com.oplus.contacts.common;

import android.os.Parcelable;
import com.oplus.aiunit.vision.z48;

/* loaded from: classes7.dex */
public interface ItemType extends Parcelable {
    public static final int OPLUS_SINGLE_CONTACT = 0;
    public static final int OPLUS_SINGLE_GROUP = 1;

    z48 getFormatInformation();

    int getType();

    void setFormatInformation(z48 z48);

    @Override // java.lang.Object
    String toString();
}
