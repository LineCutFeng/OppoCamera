package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import com.oplus.aiunit.vision.lj3;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class rlc implements Bundleable.Creator, lj3.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9528a;

    public /* synthetic */ rlc(int i) {
        this.f9528a = i;
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.f9528a) {
            case 0:
                return MediaItem.ClippingConfiguration.lambda$static$0(bundle);
            default:
                return Timeline.Window.fromBundle(bundle);
        }
    }
}
