package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageController.kt */
/* loaded from: classes10.dex */
public final class np9 extends Lambda implements Function0<String> {
    public static final np9 INSTANCE = new np9();

    public np9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onAttach] surfaceControl is null. need check rootView class type";
    }
}
