package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSaver.kt */
/* loaded from: classes9.dex */
public final class dd9 extends Lambda implements Function0<String> {
    public static final dd9 INSTANCE = new dd9();

    public dd9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createTempGpImageFileInCache] directory is not exist, created failed, skip create image.";
    }
}
