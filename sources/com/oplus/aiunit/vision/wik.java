package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.collection.ArrayMap;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedSource.kt */
/* loaded from: classes8.dex */
public final class wik extends ymc {
    public wik() {
        super("Shared");
        ArrayMap<fue, Integer> arrayMap = this.b;
        Intrinsics.checkNotNullExpressionValue(arrayMap, "mPathToKindMap");
        arrayMap.put(a2l.f1766a, 0);
        ArrayMap<fue, Integer> arrayMap2 = this.c;
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(a2l.b, 1);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(a2l.d, 2);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(a2l.e, 3);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(a2l.c, 4);
        g();
    }

    @Override // com.oplus.aiunit.vision.mda
    public final MediaObject a(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        int b = this.d.b(fue);
        if (b == 0) {
            return new efk(fue);
        }
        if (b == 1) {
            Context context = this.f12615a;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            return new kbk(context, fue);
        } else if (b == 2 || b == 3) {
            return new nik(fue);
        } else {
            if (b == 4) {
                return new djk(fue);
            }
            throw new IllegalArgumentException("bad path: " + fue);
        }
    }
}
