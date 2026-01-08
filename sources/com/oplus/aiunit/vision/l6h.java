package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.collection.ArrayMap;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.timeline.PickedDayAlbum;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedSource.kt */
/* loaded from: classes8.dex */
public final class l6h extends ymc {
    public l6h() {
        super("picked");
        ArrayMap<fue, Integer> arrayMap = this.c;
        Intrinsics.checkNotNullExpressionValue(arrayMap, "mAllChildPathToKindMap");
        arrayMap.put(a5h.u0, 1);
        Intrinsics.checkNotNullExpressionValue(arrayMap, "mAllChildPathToKindMap");
        arrayMap.put(u5h.r0, 2);
        ArrayMap<fue, Integer> arrayMap2 = this.b;
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mPathToKindMap");
        arrayMap2.put(y1l.b, 3);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mPathToKindMap");
        arrayMap2.put(y1l.f12362a, 4);
        g();
    }

    @Override // com.oplus.aiunit.vision.mda
    public final MediaObject a(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        int b = this.d.b(fue);
        Context context = this.f12615a;
        if (b == 1) {
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            return new a5h(context, fue);
        } else if (b == 2) {
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            return new u5h(context, fue);
        } else if (b == 3) {
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            return new PickedDayAlbum(context, fue);
        } else if (b == 4) {
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            return new u6h(context, fue);
        } else {
            throw new IllegalArgumentException("createMediaObject path illegal!");
        }
    }

    @Override // com.oplus.aiunit.vision.ymc
    public final boolean d(fue fue) {
        if (this.d.b(fue) == 3) {
            return true;
        }
        return false;
    }
}
