package com.oplus.aiunit.vision;

import android.view.PixelCopy;
import com.oplus.gallery.basebiz.widget.MagnifierView;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class y2c implements PixelCopy.OnPixelCopyFinishedListener {
    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        int i2 = MagnifierView.r;
        if (i != 0) {
            z2c.a("copySurfaceViewPixel error, code:", i, "MagnifierView", null);
        }
    }
}
