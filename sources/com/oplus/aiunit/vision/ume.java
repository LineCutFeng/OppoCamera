package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class ume extends Lambda implements Function0<String> {
    public static final ume INSTANCE = new ume();

    public ume() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getRealFilterType] type or key is null/empty!";
    }
}
