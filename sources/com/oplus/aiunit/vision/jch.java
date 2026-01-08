package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class jch implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5839a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jch(Object obj, int i) {
        this.f5839a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f5839a;
        boolean z = true;
        Object obj = this.b;
        switch (i) {
            case 0:
                PlaybackDefaultUIController playbackDefaultUIController = (PlaybackDefaultUIController) obj;
                Intrinsics.checkNotNullParameter(playbackDefaultUIController, "this$0");
                playbackDefaultUIController.f = true;
                qch playbackInfo = playbackDefaultUIController.j().getPlaybackInfo();
                if (playbackInfo == null || !playbackInfo.f) {
                    z = false;
                }
                PhotoPlaybackSection.a j = playbackDefaultUIController.j();
                if (z) {
                    j.a();
                    return;
                } else {
                    j.b();
                    return;
                }
            default:
                EditorSpeederUIController editorSpeederUIController = (EditorSpeederUIController) obj;
                Intrinsics.checkNotNullParameter(editorSpeederUIController, "this$0");
                editorSpeederUIController.q0().I(true);
                return;
        }
    }
}
