package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackSystem.kt */
/* loaded from: classes8.dex */
public final class ndh extends Lambda implements Function0<String> {
    public static final ndh INSTANCE = new ndh();

    public ndh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onUpdateEntities] Playback Manager not found, is it on purpose or just forget to register it?";
    }
}
