package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class wlf extends Lambda implements Function0<String> {
    public static final wlf INSTANCE = new wlf();

    public wlf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getCoverItems]failed to get cover items , cause data session is null";
    }
}
