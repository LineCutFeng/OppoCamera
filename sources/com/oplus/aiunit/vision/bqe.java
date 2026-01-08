package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.tbl.exoplayer2.Bundleable;
import com.oplus.tbl.exoplayer2.ColorInfo;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class bqe implements bkl, Bundleable.Creator {
    @Override // com.oplus.tbl.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        return ColorInfo.fromBundle(bundle);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return "onPause() called without context.";
    }
}
