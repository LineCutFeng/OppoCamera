package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OneTouchShareViewModel.kt */
/* loaded from: classes10.dex */
public final class cce extends Lambda implements Function0<String> {
    public static final cce INSTANCE = new cce();

    public cce() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[enableOneTouchShare] Failed : OneTouchShare is not supported!";
    }
}
