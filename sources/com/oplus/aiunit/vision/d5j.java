package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.gallery.framework.abilities.videoedit.data.VideoRatio;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class d5j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRatio f3121a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e5j d;

    public /* synthetic */ d5j(VideoRatio videoRatio, int i, int i2, e5j e5j) {
        this.f3121a = videoRatio;
        this.b = i;
        this.c = i2;
        this.d = e5j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RelativeLayout.LayoutParams layoutParams;
        VideoRatio videoRatio = this.f3121a;
        Intrinsics.checkNotNullParameter(videoRatio, "$ratio");
        e5j e5j = this.d;
        Intrinsics.checkNotNullParameter(e5j, "this$0");
        float[] calculateFitSize = VideoRatio.Companion.calculateFitSize(videoRatio, (float) this.b, (float) this.c);
        float f = calculateFitSize[0];
        float f2 = calculateFitSize[1];
        ViewGroup liveWindow = ((EditorPreviewView) e5j.d.getValue()).getLiveWindow();
        if (f > 0.0f && f2 > 0.0f) {
            ViewGroup.LayoutParams layoutParams2 = liveWindow.getLayoutParams();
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
            liveWindow.setLayoutParams(layoutParams);
        }
    }
}
