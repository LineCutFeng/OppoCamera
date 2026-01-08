package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageExportViewModel.kt */
/* loaded from: classes8.dex */
public final class q94 extends Lambda implements Function0<String> {
    public static final q94 INSTANCE = new q94();

    public q94() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[preloadThumbnail] resourceKey is null. decode failed. black flash may happen in photo page.";
    }
}
