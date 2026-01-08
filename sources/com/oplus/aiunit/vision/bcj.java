package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveOliveFileTask.kt */
/* loaded from: classes11.dex */
public final class bcj extends Lambda implements Function0<String> {
    public static final bcj INSTANCE = new bcj();

    public bcj() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[writeHdrTransformDataIfNeed] skip commit editor , cause editor is null";
    }
}
