package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveVideoEditUtils.kt */
/* loaded from: classes8.dex */
public final class h6e {
    @JvmStatic
    public static final tt7 b() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        File externalFilesDir = context.getExternalFilesDir("olive_save_tmp");
        if (externalFilesDir != null) {
            return new tt7(externalFilesDir);
        }
        return new tt7("/storage/emulated/0/Android/data/com.coloros.gallery3d/files/olive_save_tmp");
    }

    public void a(Set set, Set set2, Set set3) {
        Intrinsics.checkNotNullParameter(set, "allOf");
        Intrinsics.checkNotNullParameter(set2, "anyOf");
        Intrinsics.checkNotNullParameter(set3, "noneOf");
        cj.g("MissingQueryConditionChecker", null, new y0d(set, set2, set3));
    }
}
