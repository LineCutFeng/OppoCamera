package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecoveryIOSGalleryDataHelper.kt */
/* loaded from: classes9.dex */
public final class pii extends Lambda implements Function0<String> {
    public static final pii INSTANCE = new pii();

    public pii() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "restoreOnMediaSync, restore is not exists or is not a dir";
    }
}
