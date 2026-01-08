package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FrameProviderManagerImpl.kt */
/* loaded from: classes8.dex */
public final class gb8 extends Lambda implements Function0<String> {
    public static final gb8 INSTANCE = new gb8();

    public gb8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[recycleFrameProvider] frameProvider is null or not FrameProviderCtrl";
    }
}
