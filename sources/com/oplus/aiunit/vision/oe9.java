package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class oe9 extends Lambda implements Function0<String> {
    public static final oe9 INSTANCE = new oe9();

    public oe9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[decideMainAndSubImageData] deUltraEffectBitmap not exist in cache. sth wrong may occur during saving.";
    }
}
