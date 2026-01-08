package com.coloros.contacts.common;

import android.os.Parcelable;
import com.oplus.aiunit.vision.a58;

/* loaded from: classes5.dex */
public interface ItemType extends Parcelable {
    public static final int OPPO_SINGLE_CONTACT = 0;
    public static final int OPPO_SINGLE_GROUP = 1;

    a58 getFormatInformation();

    int getType();

    void setFormatInformation(a58 a58);

    @Override // java.lang.Object
    String toString();
}
