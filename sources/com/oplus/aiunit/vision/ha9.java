package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class ha9 extends Lambda implements Function0<String> {
    public static final ha9 INSTANCE = new ha9();

    public ha9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[mainFramePreHandle] mainFrame faceDetect failed! faceCluster will fail!";
    }
}
