package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class s9o extends Lambda implements Function0<String> {
    public static final s9o INSTANCE = new s9o();

    public s9o() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "saveBitmapToCache. ICachingAbility is null when save cache.";
    }
}
