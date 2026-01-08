package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class ewg extends Lambda implements Function0<String> {
    public static final ewg INSTANCE = new ewg();

    public ewg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setAlternativeThumbnailToSlotIfNeed] no need to prevent black flashing, skip.";
    }
}
