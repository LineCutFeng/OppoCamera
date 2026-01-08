package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveExtendDataTask.kt */
/* loaded from: classes10.dex */
public final class taj extends Lambda implements Function0<String> {
    public static final taj INSTANCE = new taj();

    public taj() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[writeHdrTransformDataIfNeed] skip commit editor , cause editor is null";
    }
}
