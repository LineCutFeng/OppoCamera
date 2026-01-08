package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class plf extends Lambda implements Function0<String> {
    public static final plf INSTANCE = new plf();

    public plf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[dispatchFocusHintIfNeed] skip dispatch focusHint , cause dataSet is null";
    }
}
