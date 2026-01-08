package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AihdReadUtil.kt */
/* loaded from: classes10.dex */
public final class ka0 extends Lambda implements Function0<Boolean> {
    public static final ka0 INSTANCE = new ka0();

    public ka0() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_ai_face_hd", false, 6));
    }
}
