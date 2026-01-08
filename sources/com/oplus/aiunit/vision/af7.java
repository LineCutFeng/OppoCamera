package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExpandParseManager.kt */
/* loaded from: classes9.dex */
public final class af7 extends Lambda implements Function0<String> {
    public static final af7 INSTANCE = new af7();

    public af7() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "shouldContinueParse, interrupt by all media in cur batch parse failed!";
    }
}
