package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoParser.kt */
/* loaded from: classes11.dex */
public final class ghn extends Lambda implements Function0<String> {
    public static final ghn INSTANCE = new ghn();

    public ghn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[parseByFilePath] srcFilePath is empty";
    }
}
