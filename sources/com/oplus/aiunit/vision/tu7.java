package com.oplus.aiunit.vision;

import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FileExt.kt */
/* loaded from: classes8.dex */
public final class tu7 extends Lambda implements Function1<File, Boolean> {
    public static final tu7 INSTANCE = new tu7();

    public tu7() {
        super(1);
    }

    public final Boolean invoke(File file) {
        Intrinsics.checkNotNullParameter(file, "it");
        return Boolean.valueOf(file.isFile());
    }
}
