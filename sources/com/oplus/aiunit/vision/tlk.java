package com.oplus.aiunit.vision;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.oplus.gallery.business_lib.ui.dialog.SpringFestivalWatermarkGuideFragment;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class tlk implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10408a;
    public final /* synthetic */ LifecycleOwner b;

    public /* synthetic */ tlk(LifecycleOwner lifecycleOwner, int i) {
        this.f10408a = i;
        this.b = lifecycleOwner;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        int i = this.f10408a;
        LifecycleOwner lifecycleOwner = this.b;
        switch (i) {
            case 0:
                SidePaneFragment sidePaneFragment = (SidePaneFragment) lifecycleOwner;
                int i2 = SidePaneFragment.X0;
                Intrinsics.checkNotNullParameter(sidePaneFragment, "this$0");
                if (!e8k.g()) {
                    sidePaneFragment.exitSelectionMode();
                    return;
                }
                return;
            case 1:
                SpringFestivalWatermarkGuideFragment springFestivalWatermarkGuideFragment = (SpringFestivalWatermarkGuideFragment) lifecycleOwner;
                int i3 = SpringFestivalWatermarkGuideFragment.G;
                Intrinsics.checkNotNullParameter(springFestivalWatermarkGuideFragment, "this$0");
                if (!e8k.g() && (onClickListener = springFestivalWatermarkGuideFragment.D) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                AIGraffitiSection aIGraffitiSection = (AIGraffitiSection) lifecycleOwner;
                doj doj = AIGraffitiSection.e0;
                Intrinsics.checkNotNullParameter(aIGraffitiSection, "this$0");
                aIGraffitiSection.Q = true;
                aIGraffitiSection.F0();
                aIGraffitiSection.C0();
                han.e(aIGraffitiSection.j, "AIGraffitiVM/CancelAIGraffiti", new Object[0]);
                return;
            default:
                EditorMusicTrackBeatUIController editorMusicTrackBeatUIController = (EditorMusicTrackBeatUIController) lifecycleOwner;
                Intrinsics.checkNotNullParameter(editorMusicTrackBeatUIController, "this$0");
                EditorMusicTrackBeatUIController.a aVar = editorMusicTrackBeatUIController.C;
                if (aVar != null) {
                    aVar.B(0, true);
                    return;
                }
                return;
        }
    }
}
