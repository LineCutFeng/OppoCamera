package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreloadTask.kt */
/* loaded from: classes10.dex */
public final class smh extends Lambda implements Function0<String> {
    public static final smh INSTANCE = new smh();

    public smh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadThumbnail, save thumbnail error because mediaItem is invalid";
    }
}
