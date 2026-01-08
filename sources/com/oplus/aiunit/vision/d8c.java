package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class d8c implements View.OnTouchListener {
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = MapTravelTabFragment.C0;
        if (motionEvent.getAction() != 0) {
            return false;
        }
        view.setTag(Boolean.valueOf(view.isSelected()));
        return false;
    }
}
