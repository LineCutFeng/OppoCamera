package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelSource.kt */
/* loaded from: classes8.dex */
public final class g1n extends ymc {

    /* compiled from: TravelSource.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createMediaObject, path is not match";
        }
    }

    public g1n() {
        super("travel");
        ArrayMap<fue, Integer> arrayMap = this.b;
        Intrinsics.checkNotNullExpressionValue(arrayMap, "mPathToKindMap");
        arrayMap.put(c2l.f2626a, 1);
        ArrayMap<fue, Integer> arrayMap2 = this.c;
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(c2l.b, 2);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(c2l.c, 3);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(c2l.d, 4);
        Intrinsics.checkNotNullExpressionValue(arrayMap2, "mAllChildPathToKindMap");
        arrayMap2.put(c2l.e, 5);
        g();
    }

    @Override // com.oplus.aiunit.vision.mda
    public final MediaObject a(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        int b = this.d.b(fue);
        if (b == 1) {
            return new hwm(fue);
        }
        if (b == 2) {
            return new h1n(fue);
        }
        if (b == 3) {
            return new wvm(fue);
        }
        if (b == 4 || b == 5) {
            return new a0n(fue);
        }
        kg8.s("TravelSource", 3, null, a.INSTANCE, 4);
        throw new IllegalArgumentException("createMediaObject path illegal");
    }
}
