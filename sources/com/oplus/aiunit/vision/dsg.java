package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class dsg extends Lambda implements Function0<String> {
    public static final dsg INSTANCE = new dsg();

    public dsg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldReloadFocusVideoResource] player error not current playing, ignore.";
    }
}
