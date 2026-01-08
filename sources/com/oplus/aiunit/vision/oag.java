package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuGooglePassScanActionRule.kt */
/* loaded from: classes8.dex */
public final class oag extends Lambda implements Function0<String> {
    public static final oag INSTANCE = new oag();

    public oag() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[detectImmediately]. exec,thread:" + Thread.currentThread().getName();
    }
}
