package com.airbnb.lottie.model.content;

import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.yv0;

/* loaded from: classes.dex */
public final class Mask {

    /* renamed from: a  reason: collision with root package name */
    public final MaskMode f460a;
    public final hw0 b;
    public final yv0 c;
    public final boolean d;

    /* loaded from: classes.dex */
    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(MaskMode maskMode, hw0 hw0, yv0 yv0, boolean z) {
        this.f460a = maskMode;
        this.b = hw0;
        this.c = yv0;
        this.d = z;
    }
}
