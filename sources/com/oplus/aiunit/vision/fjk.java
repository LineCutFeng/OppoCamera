package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedThumbnailResourceKey.kt */
/* loaded from: classes9.dex */
public final class fjk extends sxi {

    /* renamed from: a  reason: collision with root package name */
    public final djk f4170a;

    public fjk(djk djk) {
        Intrinsics.checkNotNullParameter(djk, MapController.ITEM_LAYER_TAG);
        this.f4170a = djk;
    }

    public final String toString() {
        return q15.a(new StringBuilder("SharedThumbnailResourceKey(fileId="), this.f4170a.V, ')');
    }
}
