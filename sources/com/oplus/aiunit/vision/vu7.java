package com.oplus.aiunit.vision;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: FileExtensionUtils.kt */
/* loaded from: classes9.dex */
public final class vu7 {
    @JvmStatic
    public static final boolean a(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        return StringsKt__StringsJVMKt.endsWith$default(str, "heic", false, 2, null);
    }

    @JvmStatic
    public static final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        return StringsKt__StringsJVMKt.endsWith$default(str, "jpg", false, 2, null);
    }
}
