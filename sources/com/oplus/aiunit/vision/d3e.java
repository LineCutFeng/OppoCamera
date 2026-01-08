package com.oplus.aiunit.vision;

import android.media.MediaPlayer;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class d3e implements MediaPlayer.OnErrorListener {
    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        String str = OliveSlowMotionRecommendDialog.j;
        kg8.s("OliveSlowMotionRecommendDialog", 3, null, new g3e(i, i2), 4);
        return true;
    }
}
