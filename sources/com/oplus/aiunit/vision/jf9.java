package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class jf9 extends Lambda implements Function0<String> {
    public static final jf9 INSTANCE = new jf9();

    public jf9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setupBitmapOperationCache] groupPhotoAbility is null. wont cache anything!";
    }
}
