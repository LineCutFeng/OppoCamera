package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.meicam.sdk.NvsLiveWindow;
import com.oplus.gallery.framework.abilities.videoedit.data.VideoRatio;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class unn implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRatio f10903a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ vnn d;

    public /* synthetic */ unn(VideoRatio videoRatio, int i, int i2, vnn vnn) {
        this.f10903a = videoRatio;
        this.b = i;
        this.c = i2;
        this.d = vnn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RelativeLayout.LayoutParams layoutParams;
        VideoRatio videoRatio = this.f10903a;
        Intrinsics.checkNotNullParameter(videoRatio, "$ratio");
        vnn vnn = this.d;
        Intrinsics.checkNotNullParameter(vnn, "this$0");
        float[] calculateFitSize = VideoRatio.Companion.calculateFitSize(videoRatio, (float) this.b, (float) this.c);
        float f = calculateFitSize[0];
        float f2 = calculateFitSize[1];
        NvsLiveWindow v = vnn.b.v();
        if (f > 0.0f && f2 > 0.0f) {
            ViewGroup.LayoutParams layoutParams2 = v.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams == null) {
                layoutParams = new RelativeLayout.LayoutParams(0, 0);
            }
            layoutParams.width = (int) f;
            layoutParams.height = (int) f2;
            layoutParams.addRule(13);
            v.setLayoutParams(layoutParams);
        }
    }
}
