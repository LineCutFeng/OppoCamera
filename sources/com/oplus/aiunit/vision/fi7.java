package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportFastCShotImageManager.kt */
/* loaded from: classes8.dex */
public final class fi7 extends Lambda implements Function0<String> {
    public static final fi7 INSTANCE = new fi7();

    public fi7() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<migrateExifData> failed because of targetFd is null!";
    }
}
