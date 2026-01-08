package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageExtendDataWriter.kt */
/* loaded from: classes10.dex */
public final class jr9 extends Lambda implements Function0<String> {
    public static final jr9 INSTANCE = new jr9();

    public jr9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[writeExtendData] skip commit editor , metadata is not equal ByteArray";
    }
}
