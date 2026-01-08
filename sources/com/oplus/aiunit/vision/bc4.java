package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class bc4 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2303a;

    public /* synthetic */ bc4(int i) {
        this.f2303a = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f2303a) {
            case 0:
                return true;
            default:
                int i = WatermarkMasterSection.F0;
                return true;
        }
    }
}
