package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiSection.kt */
/* loaded from: classes10.dex */
public final class zc extends Lambda implements Function0<String> {
    public static final zc INSTANCE = new zc();

    public zc() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initPaintView] originBitmapWidth or originBitmapHeight is 0";
    }
}
