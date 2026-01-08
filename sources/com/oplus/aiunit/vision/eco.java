package com.oplus.aiunit.vision;

import com.oplus.gallery.olivesdk.view.OliveState;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public abstract class eco {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f3639a = new LinkedHashSet();
    public OliveState b;

    public eco(OliveState oliveState) {
        Intrinsics.checkNotNullParameter(oliveState, "initState");
        this.b = oliveState;
    }
}
