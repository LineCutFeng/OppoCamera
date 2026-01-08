package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class llf extends Lambda implements Function0<String> {
    public static final llf INSTANCE = new llf();

    public llf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[dispatchFocusHintIfNeed] skip dispatch focusHint , cause filePath is null";
    }
}
