package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentViewModel.kt */
/* loaded from: classes8.dex */
public final class yoh extends Lambda implements Function0<String> {
    public static final yoh INSTANCE = new yoh();

    public yoh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkFocusSlotIfNeeded] skip, latestFocusViewData is still not ready";
    }
}
