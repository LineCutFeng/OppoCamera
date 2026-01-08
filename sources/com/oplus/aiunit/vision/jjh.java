package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopupWindowExt.kt */
/* loaded from: classes9.dex */
public final class jjh extends Lambda implements Function0<String> {
    public static final jjh INSTANCE = new jjh();

    public jjh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "activity is not active，add PopupWindow failed";
    }
}
