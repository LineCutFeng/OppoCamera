package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline;

import com.oplus.aiunit.vision.bq4;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SingleThreadBlockingPipeline.kt */
/* loaded from: classes10.dex */
public final class g extends Lambda implements Function0<Boolean> {
    public static final g INSTANCE = new g();

    public g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.d("feature_is_support_ultra_hdr", false, false));
    }
}
