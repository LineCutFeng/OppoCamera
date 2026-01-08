package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextUtil.java */
/* loaded from: classes11.dex */
public final class hyl implements d7a {
    public static boolean a(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.d7a
    public yde b(yde yde, yde yde2) {
        Intrinsics.checkNotNullParameter(yde, "oldRecord");
        Intrinsics.checkNotNullParameter(yde2, "newRecord");
        return yde2;
    }
}
