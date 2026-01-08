package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController;
import com.oplus.gallery.photo_page.viewmodel.cloudsync.PlayerStateOnNetwork;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class nch implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlaybackDefaultUIController f7540a;

    public /* synthetic */ nch(PlaybackDefaultUIController playbackDefaultUIController) {
        this.f7540a = playbackDefaultUIController;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        PlaybackDefaultUIController.h.invoke$lambda$0(this.f7540a, (PlayerStateOnNetwork) obj);
    }
}
