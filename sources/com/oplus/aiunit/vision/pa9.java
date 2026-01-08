package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class pa9 extends Lambda implements Function0<String> {
    public static final pa9 INSTANCE = new pa9();

    public pa9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startMultipleMainPreHandle] mainFrame faceDetect failed! faceCluster will fail!";
    }
}
