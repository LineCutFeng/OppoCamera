package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreloadTask.kt */
/* loaded from: classes10.dex */
public final class rmh extends Lambda implements Function0<String> {
    public static final rmh INSTANCE = new rmh();

    public rmh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadThumbnail, can't save bitmap because item path is null";
    }
}
