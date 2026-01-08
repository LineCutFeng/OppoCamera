package com.oplus.aiunit.vision;

import android.view.Choreographer;
import androidx.graphics.opengl.GLFrameBufferRenderer;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.photoeditor.editingvvm.preview.EditingSurfaceView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class krg implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6444a;
    public final /* synthetic */ Object b;

    public /* synthetic */ krg(Object obj, int i) {
        this.f6444a = i;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z;
        int i = this.f6444a;
        Object obj = this.b;
        switch (i) {
            case 0:
                PhotoPlaybackViewModel photoPlaybackViewModel = (PhotoPlaybackViewModel) obj;
                Intrinsics.checkNotNullParameter(photoPlaybackViewModel, "this$0");
                if (photoPlaybackViewModel.D.d.getNeedUpdatePlaybackInfo()) {
                    photoPlaybackViewModel.u();
                    photoPlaybackViewModel.i();
                    return;
                }
                return;
            default:
                EditingSurfaceView editingSurfaceView = (EditingSurfaceView) obj;
                int i2 = EditingSurfaceView.f;
                Intrinsics.checkNotNullParameter(editingSurfaceView, "this$0");
                if (editingSurfaceView.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    GLFrameBufferRenderer gLFrameBufferRenderer = editingSurfaceView.c;
                    if (gLFrameBufferRenderer != null) {
                        gLFrameBufferRenderer.render();
                        return;
                    }
                    return;
                }
                kg8.b("EditingSurfaceView", 3, "[frameCallback] view is invisible, ignore render message");
                return;
        }
    }
}
