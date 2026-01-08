package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RenderingSystem.kt */
/* loaded from: classes8.dex */
public final class xsi extends Lambda implements Function0<String> {
    public static final xsi INSTANCE = new xsi();

    public xsi() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onUpdateEntities] Rendering Manager not found, is it on purpose or just forget to register it?";
    }
}
