package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveViewModel.kt */
/* loaded from: classes8.dex */
public final class uhg extends Lambda implements Function0<String> {
    public static final uhg INSTANCE = new uhg();

    public uhg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startPlayOLive] currentOLiveStateOperator is null, unable to support play.";
    }
}
