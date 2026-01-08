package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuActionRule.kt */
/* loaded from: classes8.dex */
public final class h3g extends Lambda implements Function0<String> {
    public static final h3g INSTANCE = new h3g();

    public h3g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[execute] skip execute action rule , cause mediaItem is null";
    }
}
