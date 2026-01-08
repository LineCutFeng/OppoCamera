package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PageNavigatorImpl.kt */
/* loaded from: classes9.dex */
public final class upe extends Lambda implements Function0<String> {
    public static final upe INSTANCE = new upe();

    public upe() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "back: Stack is empty, unable to back anymore.";
    }
}
