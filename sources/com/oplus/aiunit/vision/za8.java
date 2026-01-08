package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.asset.FrameProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FrameProviderManager.kt */
/* loaded from: classes9.dex */
public final class za8 extends Lambda implements Function1<sg1, List<FrameProvider>> {
    public static final za8 INSTANCE = new za8();

    public za8() {
        super(1);
    }

    public final List<FrameProvider> invoke(sg1 sg1) {
        Intrinsics.checkNotNullParameter(sg1, "it");
        return new ArrayList();
    }
}
