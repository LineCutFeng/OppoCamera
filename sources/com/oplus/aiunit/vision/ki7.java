package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.meicam.sdk.NvsLiveWindow;
import com.oplus.gallery.framework.abilities.videoedit.data.VideoRatio;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class ki7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRatio f6331a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ li7 d;

    public /* synthetic */ ki7(VideoRatio videoRatio, int i, int i2, li7 li7) {
        this.f6331a = videoRatio;
        this.b = i;
        this.c = i2;
        this.d = li7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RelativeLayout.LayoutParams layoutParams;
        VideoRatio videoRatio = this.f6331a;
        Intrinsics.checkNotNullParameter(videoRatio, "$ratio");
        li7 li7 = this.d;
        Intrinsics.checkNotNullParameter(li7, "this$0");
        float[] calculateFitSize = VideoRatio.Companion.calculateFitSize(videoRatio, (float) this.b, (float) this.c);
        float f = calculateFitSize[0];
        float f2 = calculateFitSize[1];
        NvsLiveWindow v = li7.b.v();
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
