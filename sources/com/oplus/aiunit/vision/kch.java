package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class kch implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlaybackDefaultUIController f6258a;
    public final /* synthetic */ PlaybackDefaultUIController.b b;

    public /* synthetic */ kch(PlaybackDefaultUIController playbackDefaultUIController, PlaybackDefaultUIController.b bVar) {
        this.f6258a = playbackDefaultUIController;
        this.b = bVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return PlaybackDefaultUIController.c.invoke$lambda$0(this.f6258a, this.b, view, motionEvent);
    }
}
