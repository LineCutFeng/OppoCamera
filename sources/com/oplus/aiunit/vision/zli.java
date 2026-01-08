package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.collection.ArrayMap;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecycleSource.kt */
/* loaded from: classes8.dex */
public final class zli extends ymc {
    public zli() {
        super("recycle");
        ArrayMap<fue, Integer> arrayMap = this.b;
        Intrinsics.checkNotNullExpressionValue(arrayMap, "mPathToKindMap");
        arrayMap.put(z1l.f12809a, 1);
        ArrayMap<fue, Integer> arrayMap2 = this.c;
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(z1l.b, 2);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(z1l.c, 3);
        g();
    }

    @Override // com.oplus.aiunit.vision.mda
    public final MediaObject a(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        int b = this.d.b(fue);
        Context context = this.f12615a;
        if (b == 1) {
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            return new kji(context, fue);
        } else if (b == 2) {
            return new uvb(context, fue, true);
        } else {
            if (b == 3) {
                return new lxb(context, fue, true);
            }
            throw new IllegalArgumentException("createMediaObject path illegal!");
        }
    }
}
