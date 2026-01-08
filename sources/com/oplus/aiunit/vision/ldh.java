package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackSystem.kt */
/* loaded from: classes8.dex */
public final class ldh extends Lambda implements Function0<String> {
    public static final ldh INSTANCE = new ldh();

    public ldh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onUpdateEntities] playbackCtrl is null, check the xml file have PlaybackCtrl tag!";
    }
}
