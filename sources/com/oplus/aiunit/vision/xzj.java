package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionPlayerWrapper.kt */
/* loaded from: classes10.dex */
public final class xzj extends Lambda implements Function0<String> {
    public static final xzj INSTANCE = new xzj();

    public xzj() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onSuccess] player is released,should release controller";
    }
}
