package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import com.oplus.gallery.videoeditorpage.widget.VideoTimeAnimFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class lbm implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6701a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ lbm(FrameLayout frameLayout, int i) {
        this.f6701a = i;
        this.b = frameLayout;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.f6701a;
        FrameLayout frameLayout = this.b;
        switch (i) {
            case 0:
                TimelineFrameLayout.c((TimelineFrameLayout) frameLayout, motionEvent);
                return true;
            default:
                VideoTimeAnimFrameLayout videoTimeAnimFrameLayout = (VideoTimeAnimFrameLayout) frameLayout;
                int i2 = VideoTimeAnimFrameLayout.d;
                Intrinsics.checkNotNullParameter(videoTimeAnimFrameLayout, "this$0");
                xs7 xs7 = videoTimeAnimFrameLayout.f15903a;
                if (xs7 == null) {
                    return false;
                }
                Intrinsics.checkNotNull(motionEvent);
                bt7.c(xs7, motionEvent);
                return false;
        }
    }
}
