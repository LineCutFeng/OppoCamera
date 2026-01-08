package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetsPrebuildViewModel.kt */
/* loaded from: classes8.dex */
public final class g91 extends Lambda implements Function0<String> {
    public static final g91 INSTANCE = new g91();

    public g91() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[transcodeVideo]: transformChannel create failed, is it on purpose or just forget to register it? ";
    }
}
