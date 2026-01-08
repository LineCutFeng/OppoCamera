package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class h8g extends Lambda implements Function0<String> {
    public static final h8g INSTANCE = new h8g();

    public h8g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[makePositionStrategy] failed to get contentRect, black flash may happen!";
    }
}
