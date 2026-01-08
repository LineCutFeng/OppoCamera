package com.oplus.aiunit.vision;

import android.os.Parcel;
import androidx.media3.session.IMediaController;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class lda {
    public static IMediaController a(Parcel parcel, String str) {
        parcel.enforceInterface(str);
        return IMediaController.Stub.asInterface(parcel.readStrongBinder());
    }

    public static String b(String str, String str2) {
        return str + str2;
    }
}
