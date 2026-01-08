package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SetupSystem.kt */
/* loaded from: classes8.dex */
public final class b4k extends Lambda implements Function0<String> {
    public static final b4k INSTANCE = new b4k();

    public b4k() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onUpdateEntities] SpawnSystem config requirement is not ready, invalidate empty frame";
    }
}
