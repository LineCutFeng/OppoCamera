package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackSystem.kt */
/* loaded from: classes8.dex */
public final class kdh extends Lambda implements Function0<String> {
    public static final kdh INSTANCE = new kdh();

    public kdh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onUpdateEntities] all asset is not ready, return try again!";
    }
}
