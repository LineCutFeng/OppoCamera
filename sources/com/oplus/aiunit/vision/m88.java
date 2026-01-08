package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class m88 extends Lambda implements Function0<ConcurrentHashMap<Integer, d>> {
    public static final m88 INSTANCE = new m88();

    public m88() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ConcurrentHashMap<Integer, d> invoke() {
        return new ConcurrentHashMap<>();
    }
}
