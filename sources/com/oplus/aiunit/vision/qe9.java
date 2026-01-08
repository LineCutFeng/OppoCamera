package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class qe9 extends Lambda implements Function0<String> {
    public static final qe9 INSTANCE = new qe9();

    public qe9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[decideMainAndSubImageData] originalBitmap is null, save will fail.";
    }
}
