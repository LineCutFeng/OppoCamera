package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class pe9 extends Lambda implements Function0<String> {
    public static final pe9 INSTANCE = new pe9();

    public pe9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[decideMainAndSubImageData] originalBitmap is null, save will fail.";
    }
}
