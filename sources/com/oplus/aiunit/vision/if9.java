package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class if9 extends Lambda implements Function0<String> {
    public static final if9 INSTANCE = new if9();

    public if9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setupBitmapOperationCache] dataSourceUri is null. wont cache anything!";
    }
}
