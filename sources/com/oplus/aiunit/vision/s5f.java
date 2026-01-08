package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PetSource.kt */
/* loaded from: classes8.dex */
public final class s5f extends ymc {
    public s5f() {
        super("pet");
        ArrayMap<fue, Integer> arrayMap = this.b;
        Intrinsics.checkNotNullExpressionValue(arrayMap, "mPathToKindMap");
        arrayMap.put(x1l.f11938a, 1);
        ArrayMap<fue, Integer> arrayMap2 = this.c;
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(x1l.b, 2);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(x1l.c, 3);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(x1l.d, 4);
        g();
    }

    @Override // com.oplus.aiunit.vision.mda
    public final MediaObject a(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        int b = this.d.b(fue);
        if (b == 2) {
            return new l3f(fue);
        }
        if (b == 3 || b == 4) {
            return new h4f(fue);
        }
        throw new IllegalArgumentException("createMediaObject path illegal!");
    }
}
