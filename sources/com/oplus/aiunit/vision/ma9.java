package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class ma9 extends Lambda implements Function0<String> {
    public static final ma9 INSTANCE = new ma9();

    public ma9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startMultipleMainPreHandle] mainFrame faceDetect failed! mainBitmap is null!";
    }
}
