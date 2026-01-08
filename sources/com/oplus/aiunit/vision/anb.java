package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LiftShiftProductTracker.kt */
/* loaded from: classes8.dex */
public final class anb extends Lambda implements Function0<String> {
    public static final anb INSTANCE = new anb();

    public anb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getPhotoLabels] sceneNameList is null or empty! return EMPTY_STRING!";
    }
}
