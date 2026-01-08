package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: QuickImageMapManager.kt */
/* loaded from: classes8.dex */
public final class adi extends Lambda implements Function0<String> {
    public static final adi INSTANCE = new adi();

    public adi() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<migrateSrcFileToDstFile> directory is not exist, created failed, skip create image.";
    }
}
