package com.oplus.aiunit.vision;

import android.view.View;
import com.coloros.gallery3d.app.sidepane.SidePaneEventType;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.coui.appcompat.snackbar.COUINotificationSnackBar;
import com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class slk implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9980a;
    public final /* synthetic */ Object b;

    public /* synthetic */ slk(Object obj, int i) {
        this.f9980a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z = false;
        int i = this.f9980a;
        Object obj = this.b;
        switch (i) {
            case 0:
                SidePaneFragment sidePaneFragment = (SidePaneFragment) obj;
                int i2 = SidePaneFragment.X0;
                Intrinsics.checkNotNullParameter(sidePaneFragment, "this$0");
                fma Z2 = sidePaneFragment.Z2();
                if (Z2 != null) {
                    z = Z2.h();
                }
                if (!z && !e8k.g()) {
                    jma jma = sidePaneFragment.C0;
                    if (jma != null) {
                        jma.c(SidePaneEventType.EXIT_EDIT_MODE, null);
                    }
                    sidePaneFragment.D3();
                    return;
                }
                return;
            case 1:
                COUINotificationSnackBar.b((COUINotificationSnackBar) obj, view);
                return;
            default:
                EditorMusicTrackBeatUIController editorMusicTrackBeatUIController = (EditorMusicTrackBeatUIController) obj;
                Intrinsics.checkNotNullParameter(editorMusicTrackBeatUIController, "this$0");
                int i3 = !editorMusicTrackBeatUIController.g.getTitleView().isSelected();
                EditorMusicTrackBeatUIController.a aVar = editorMusicTrackBeatUIController.C;
                if (aVar != null) {
                    aVar.B(i3, false);
                    return;
                }
                return;
        }
    }
}
