package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperationEndActionsHandler.kt */
/* loaded from: classes11.dex */
public final class fge extends Lambda implements Function0<String> {
    public static final fge INSTANCE = new fge();

    public fge() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addAction] action already exists, skip";
    }
}
