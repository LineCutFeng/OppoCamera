package com.oplus.aiunit.vision;

import com.oplus.gallery.olivesdk.view.OliveState;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class hbo extends eco {
    public final LinkedHashMap c = new LinkedHashMap();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hbo(OliveState oliveState) {
        super(oliveState);
        Intrinsics.checkNotNullParameter(oliveState, "initState");
    }

    public final void a(pco pco) {
        Intrinsics.checkNotNullParameter(pco, "stateProcess");
        this.c.put(Integer.valueOf(Arrays.hashCode(new Enum[]{pco.f8438a, pco.c})), pco);
    }
}
