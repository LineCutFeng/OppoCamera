package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewMaskContract.kt */
/* loaded from: classes9.dex */
public final class duh extends Lambda implements Function0<String> {
    public static final duh INSTANCE = new duh();

    public duh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCoordinateEvent] FocusHintEvent received , skip appear mask cause drawable is null";
    }
}
