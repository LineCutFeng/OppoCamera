package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;

/* compiled from: ICloudResponseCallback.java */
/* loaded from: classes6.dex */
public interface r6a<T> {
    void onError(@NonNull CloudKitError cloudKitError);

    void onSuccess(@NonNull T t);
}
