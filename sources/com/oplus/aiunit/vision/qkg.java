package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class qkg extends Lambda implements Function0<String> {
    public static final qkg INSTANCE = new qkg();

    public qkg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateSeamlessTransitionIfNeeded:hasSeamlessTransition and no need waitForCameraAnimation";
    }
}
