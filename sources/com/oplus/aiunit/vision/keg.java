package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuShareActionRule.kt */
/* loaded from: classes8.dex */
public final class keg extends Lambda implements Function0<String> {
    public static final keg INSTANCE = new keg();

    public keg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shareMultiplePhoto] selectionPath is null. skip.";
    }
}
