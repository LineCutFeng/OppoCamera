package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class bdg extends Lambda implements Function0<String> {
    public static final bdg INSTANCE = new bdg();

    public bdg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[subscribeLiveDataFromViewModel] menuInflate need postpone. photoMenu.invalidateMenu cancel! ";
    }
}
