package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.DownloadState;
import com.oplus.gallery.photoeditor.widget.EditorDownloadProgressButton;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class bm6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2428a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bm6(int i, int i2, Object obj, Object obj2) {
        this.f2428a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2428a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                fm6 fm6 = (fm6) obj2;
                EditorDownloadProgressButton editorDownloadProgressButton = fm6.F;
                int i3 = R$string.picture3d_auto;
                Resources resources = fm6.q;
                editorDownloadProgressButton.setText(resources.getString(i3));
                fm6.F.setState(DownloadState.STATE_DOWNLOAD_WAIT);
                fm6.F.setCompoundDrawables((Drawable) obj, null, null, null);
                fm6.F.setCompoundDrawablePadding(fm6.c.getResources().getDimensionPixelSize(R$dimen.picture3d_mosaic_download_btn_drawable_padding));
                if (i2 == 115) {
                    fm6.F.setAlpha(resources.getFloat(com.oplus.gallery.basebiz.R$dimen.base_editor_menu_state_disable_alpha));
                    fm6.F.setEnabled(false);
                    return;
                }
                fm6.F.setAlpha(resources.getFloat(com.oplus.gallery.basebiz.R$dimen.base_editor_menu_state_default_alpha));
                fm6.F.setEnabled(true);
                return;
            default:
                TrackLayout trackLayout = (TrackLayout) obj2;
                ScrollMode scrollMode = (ScrollMode) obj;
                int i4 = TrackLayout.P;
                trackLayout.getClass();
                if (scrollMode != ScrollMode.NONE) {
                    trackLayout.c.e(i2, scrollMode);
                }
                trackLayout.E = false;
                return;
        }
    }
}
