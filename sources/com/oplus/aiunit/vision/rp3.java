package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudPortraitGenerator.kt */
/* loaded from: classes10.dex */
public final class rp3 extends Lambda implements Function0<String> {
    public static final rp3 INSTANCE = new rp3();

    public rp3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestCloud] requestToken failed! token isNullOrEmpty!";
    }
}
