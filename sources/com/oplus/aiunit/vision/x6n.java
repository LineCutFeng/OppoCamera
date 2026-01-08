package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UploaderWrapper.kt */
/* loaded from: classes10.dex */
public final class x6n {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<rm4, bpa> f11997a = new HashMap<>();

    @JvmStatic
    public static final bpa a(rm4 rm4, dsa dsa) {
        Intrinsics.checkNotNullParameter(rm4, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dsa, "imageData");
        if (!dsa.f3397a || !ps7.i()) {
            return new u52();
        }
        HashMap<rm4, bpa> hashMap = f11997a;
        bpa bpa = hashMap.get(rm4);
        if (bpa != null) {
            return bpa;
        }
        cao cao = new cao();
        hashMap.put(rm4, cao);
        return cao;
    }
}
