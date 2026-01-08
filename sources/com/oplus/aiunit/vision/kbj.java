package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveFileTaskFactory.kt */
/* loaded from: classes10.dex */
public final class kbj extends Lambda implements Function0<String> {
    public static final kbj INSTANCE = new kbj();

    public kbj() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<createOLiveSaveFileTask> bitmap is empty! return null task, need use default saveFileTask!";
    }
}
