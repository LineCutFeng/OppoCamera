package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackContract.kt */
/* loaded from: classes9.dex */
public final class cch extends Lambda implements Function0<String> {
    public static final cch INSTANCE = new cch();

    public cch() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updatePlaybackProgress] ignore, not a video";
    }
}
