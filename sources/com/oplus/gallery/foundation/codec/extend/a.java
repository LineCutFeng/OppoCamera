package com.oplus.gallery.foundation.codec.extend;

import com.oplus.gallery.foundation.codec.extend.HdrTransformDataStruct;
import kotlin.Lazy;

/* compiled from: HdrTransformDataStruct.kt */
/* loaded from: classes9.dex */
public final class a {
    public static final HdrTransformData a(HdrTransformDataStruct hdrTransformDataStruct) {
        HdrTransformData e;
        if (hdrTransformDataStruct != null && (e = hdrTransformDataStruct.a()) != null) {
            return e;
        }
        Lazy<int[]> lazy = HdrTransformDataStruct.r;
        return HdrTransformDataStruct.c.a();
    }
}
