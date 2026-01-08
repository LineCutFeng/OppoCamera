package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.common.Format;
import androidx.media3.common.ThumbRating;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class y48 implements Bundleable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12398a;

    public /* synthetic */ y48(int i) {
        this.f12398a = i;
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.f12398a) {
            case 0:
                return Format.fromBundle(bundle);
            default:
                return ThumbRating.b(bundle);
        }
    }
}
