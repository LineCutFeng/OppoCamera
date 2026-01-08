package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class eze extends Lambda implements Function0<PathInterpolator> {
    public static final eze INSTANCE = new eze();

    public eze() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final PathInterpolator invoke() {
        return new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    }
}
