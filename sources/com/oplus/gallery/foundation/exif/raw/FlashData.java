package com.oplus.gallery.foundation.exif.raw;

/* loaded from: classes9.dex */
public final class FlashData {

    /* renamed from: a  reason: collision with root package name */
    public final int f13973a;

    /* loaded from: classes9.dex */
    public enum FlashState {
        AUTO,
        OFF,
        ON,
        UNKNOWN
    }

    /* loaded from: classes9.dex */
    public enum StrobeDetection {
        NO_STROBE,
        STROBE_NO_DETECTION,
        STROBE_DETECTION
    }

    public FlashData(int i) {
        this.f13973a = i;
    }
}
