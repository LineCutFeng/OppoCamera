package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GallerySyncManager.kt */
/* loaded from: classes9.dex */
public final class iu8 extends Lambda implements Function0<String> {
    public static final iu8 INSTANCE = new iu8();

    public iu8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "triggerIncrSyncAndClearDataBySysRecordId inconsistent meta sync data has been reset";
    }
}
