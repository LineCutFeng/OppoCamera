package com.oplus.anim.model.content;

import com.oplus.aiunit.vision.gw0;
import com.oplus.aiunit.vision.xv0;

/* loaded from: classes7.dex */
public final class Mask {

    /* renamed from: a  reason: collision with root package name */
    public final MaskMode f13214a;
    public final gw0 b;
    public final xv0 c;
    public final boolean d;

    /* loaded from: classes7.dex */
    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(MaskMode maskMode, gw0 gw0, xv0 xv0, boolean z) {
        this.f13214a = maskMode;
        this.b = gw0;
        this.c = xv0;
        this.d = z;
    }
}
