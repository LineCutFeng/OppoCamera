package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class xee extends Lambda implements Function0<String> {
    public static final xee INSTANCE = new xee();

    public xee() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[exitSubPage] pageLevel>1, no need deal watermark.";
    }
}
