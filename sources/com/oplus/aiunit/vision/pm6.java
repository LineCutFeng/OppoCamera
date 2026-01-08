package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicTrackMenuBeatLayoutBinding;
import com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorMusicTrackBeatUIController.kt */
/* loaded from: classes11.dex */
public final class pm6 extends Lambda implements Function0<View.OnLayoutChangeListener> {
    final /* synthetic */ EditorMusicTrackBeatUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pm6(EditorMusicTrackBeatUIController editorMusicTrackBeatUIController) {
        super(0);
        this.this$0 = editorMusicTrackBeatUIController;
    }

    public static final void invoke$lambda$2(EditorMusicTrackBeatUIController editorMusicTrackBeatUIController, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(editorMusicTrackBeatUIController, "this$0");
        int width = (view.getWidth() / 2) + i;
        VideoeditorMusicTrackMenuBeatLayoutBinding videoeditorMusicTrackMenuBeatLayoutBinding = editorMusicTrackBeatUIController.O;
        if (videoeditorMusicTrackMenuBeatLayoutBinding != null) {
            videoeditorMusicTrackMenuBeatLayoutBinding.e.setPadding(width, 0, width, 0);
            videoeditorMusicTrackMenuBeatLayoutBinding.f15643a.post(new k8d(4, editorMusicTrackBeatUIController, videoeditorMusicTrackMenuBeatLayoutBinding));
        }
    }

    public static final void invoke$lambda$2$lambda$1$lambda$0(EditorMusicTrackBeatUIController editorMusicTrackBeatUIController, VideoeditorMusicTrackMenuBeatLayoutBinding videoeditorMusicTrackMenuBeatLayoutBinding) {
        Intrinsics.checkNotNullParameter(editorMusicTrackBeatUIController, "this$0");
        Intrinsics.checkNotNullParameter(videoeditorMusicTrackMenuBeatLayoutBinding, "$this_run");
        editorMusicTrackBeatUIController.p0(videoeditorMusicTrackMenuBeatLayoutBinding.b.getCurPoint());
    }

    @Override // kotlin.jvm.functions.Function0
    public final View.OnLayoutChangeListener invoke() {
        return new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.om6
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                pm6.invoke$lambda$2(EditorMusicTrackBeatUIController.this, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
    }
}
