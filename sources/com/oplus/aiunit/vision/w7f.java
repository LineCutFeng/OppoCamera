package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSection.kt */
/* loaded from: classes9.dex */
public final class w7f extends Lambda implements Function0<String> {
    public static final w7f INSTANCE = new w7f();

    public w7f() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "ensureHdrModeOpened. current HDR mode, but screen not brightened. open hdr again.";
    }
}
