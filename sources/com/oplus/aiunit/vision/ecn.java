package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.gallery.videoeditorpage.video.business.track.view.VideoClipExtractView;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class ecn implements NvsIconGenerator.IconCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoClipExtractView f3638a;

    public /* synthetic */ ecn(VideoClipExtractView videoClipExtractView) {
        this.f3638a = videoClipExtractView;
    }

    @Override // com.meicam.sdk.NvsIconGenerator.IconCallback
    public final void onIconReady(Bitmap bitmap, long j, long j2) {
        VideoClipExtractView.c.invoke$lambda$2$lambda$1(this.f3638a, bitmap, j, j2);
    }
}
