package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumGroupSortSource.kt */
/* loaded from: classes8.dex */
public final class jg0 extends ymc {
    public jg0() {
        super("group");
        ArrayMap<fue, Integer> arrayMap = this.b;
        Intrinsics.checkNotNullExpressionValue(arrayMap, "mPathToKindMap");
        arrayMap.put(q1l.f8779a, 1);
        g();
    }

    @Override // com.oplus.aiunit.vision.mda
    public final MediaObject a(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        if (this.d.b(fue) == 1) {
            return new gg0(fue);
        }
        throw new IllegalArgumentException("createMediaObject path illegal!");
    }
}
