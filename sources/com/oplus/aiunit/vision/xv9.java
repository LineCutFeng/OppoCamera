package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HealthDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class xv9 extends Lambda implements Function0<String> {
    public static final xv9 INSTANCE = new xv9();

    public xv9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadIfDataExists data list is empty";
    }
}
