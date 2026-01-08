package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopupWindowExt.kt */
/* loaded from: classes9.dex */
public final class ljh extends Lambda implements Function0<String> {
    public static final ljh INSTANCE = new ljh();

    public ljh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "the context is not activity or activity is invalid，add PopupWindow failed";
    }
}
