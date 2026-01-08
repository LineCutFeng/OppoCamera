package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FrameProviderManagerImpl.kt */
/* loaded from: classes8.dex */
public final class db8 extends Lambda implements Function0<String> {
    public static final db8 INSTANCE = new db8();

    public db8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[recycleFrameProvider] ignore, manager already released";
    }
}
