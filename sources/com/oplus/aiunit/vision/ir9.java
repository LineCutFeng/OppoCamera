package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageExtendDataWriter.kt */
/* loaded from: classes10.dex */
public final class ir9 extends Lambda implements Function0<String> {
    public static final ir9 INSTANCE = new ir9();

    public ir9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[writeExtendData] skip commit editor , cause editor is null";
    }
}
