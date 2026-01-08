package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamContextAliveCounter.kt */
/* loaded from: classes10.dex */
public final class spc extends Lambda implements Function0<String> {
    public static final spc INSTANCE = new spc();

    public spc() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[useContext] nvsContext is null";
    }
}
