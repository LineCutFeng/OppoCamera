package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetSource.kt */
/* loaded from: classes8.dex */
public final class x2f extends ymc {
    public x2f() {
        super("personPet");
        ArrayMap<fue, Integer> arrayMap = this.b;
        Intrinsics.checkNotNullExpressionValue(arrayMap, "mPathToKindMap");
        arrayMap.put(w1l.f11525a, 1);
        Intrinsics.checkNotNullExpressionValue(arrayMap, "mPathToKindMap");
        arrayMap.put(w1l.b, 2);
        ArrayMap<fue, Integer> arrayMap2 = this.c;
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(w1l.c, 3);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(w1l.d, 4);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(w1l.e, 5);
        g();
    }

    @Override // com.oplus.aiunit.vision.mda
    public final MediaObject a(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        int b = this.d.b(fue);
        if (b == 1) {
            return new cye(fue);
        }
        if (b == 2) {
            return new z0f(fue);
        }
        if (b == 3) {
            return new n0f(fue);
        }
        if (b == 4 || b == 5) {
            return new f2f(fue);
        }
        throw new IllegalArgumentException("createMediaObject path illegal!");
    }
}
