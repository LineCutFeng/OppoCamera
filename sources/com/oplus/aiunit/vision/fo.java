package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsOptions.kt */
/* loaded from: classes9.dex */
public abstract class fo {
    public fo() {
        StorageQuality storageQuality = StorageQuality.NOT_CARE;
        j93 j93 = j93.f5809a;
        yu2.c cVar = yu2.c.b;
        Intrinsics.checkNotNullParameter(storageQuality, "inStorageQuality");
        Intrinsics.checkNotNullParameter(j93, "inCropParams");
        Intrinsics.checkNotNullParameter(cVar, "inCacheOperation");
    }
}
