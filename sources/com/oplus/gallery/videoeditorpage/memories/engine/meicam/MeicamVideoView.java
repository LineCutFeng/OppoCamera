package com.oplus.gallery.videoeditorpage.memories.engine.meicam;

import android.content.Context;
import android.util.AttributeSet;
import com.meicam.sdk.NvsLiveWindow;

/* loaded from: classes11.dex */
public class MeicamVideoView extends NvsLiveWindow {
    public MeicamVideoView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            onSizeChanged(i, i2, i3, i4);
        }
    }

    public MeicamVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MeicamVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
