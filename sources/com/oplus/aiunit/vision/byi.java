package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResourceSaveOptions.kt */
/* loaded from: classes9.dex */
public final class byi extends fo {

    /* renamed from: a  reason: collision with root package name */
    public List<Integer> f2589a;

    public byi(tjd tjd, yu2.j jVar, int i) {
        List<Integer> list;
        StorageQuality storageQuality = null;
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        } else {
            list = null;
        }
        storageQuality = (i & 2) != 0 ? StorageQuality.NOT_CARE : storageQuality;
        sy4 sy4 = (i & 8) != 0 ? j93.f5809a : tjd;
        yu2 yu2 = (i & 16) != 0 ? yu2.c.b : jVar;
        Intrinsics.checkNotNullParameter(list, "thumbnailList");
        Intrinsics.checkNotNullParameter(storageQuality, "inStorageQuality");
        Intrinsics.checkNotNullParameter(sy4, "inCropParams");
        Intrinsics.checkNotNullParameter(yu2, "inCacheOperation");
        this.f2589a = list;
    }
}
