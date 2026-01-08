package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonSource.kt */
/* loaded from: classes8.dex */
public final class a3f extends ymc {
    public a3f() {
        super("person");
        ArrayMap<fue, Integer> arrayMap = this.b;
        Intrinsics.checkNotNullExpressionValue(arrayMap, "mPathToKindMap");
        arrayMap.put(v1l.f11070a, 1);
        Intrinsics.checkNotNullExpressionValue(arrayMap, "mPathToKindMap");
        arrayMap.put(v1l.b, 2);
        Intrinsics.checkNotNullExpressionValue(arrayMap, "mPathToKindMap");
        arrayMap.put(v1l.c, 3);
        ArrayMap<fue, Integer> arrayMap2 = this.c;
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(v1l.d, 4);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(v1l.e, 5);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(v1l.f, 6);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(v1l.g, 7);
        g();
    }

    @Override // com.oplus.aiunit.vision.mda
    public final MediaObject a(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        switch (this.d.b(fue)) {
            case 1:
                return new hxe(fue);
            case 2:
                return new fle(fue);
            case 3:
                return new if7(fue);
            case 4:
                return new uwe(fue);
            case 5:
                return new wxe(fue);
            case 6:
            case 7:
                return new co7(fue);
            default:
                throw new IllegalArgumentException("createMediaObject path illegal!");
        }
    }
}
