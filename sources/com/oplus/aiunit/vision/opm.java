package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.AbstractMap;
import java.util.HashMap;

/* compiled from: TransformCallback.kt */
/* loaded from: classes9.dex */
public interface opm {
    void a(HashMap hashMap, AbstractMap abstractMap);

    void b(boolean z);

    void c(OplusEnvironment.StorageType storageType);

    void onError(int i);

    void onProgress(int i);

    void onStart();
}
