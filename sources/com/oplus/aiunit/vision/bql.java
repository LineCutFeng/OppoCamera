package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import com.coloros.gallery3d.app.tab.TabFragment;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class bql implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2472a;

    public /* synthetic */ bql(int i) {
        this.f2472a = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f2472a) {
            case 0:
                int i = TabFragment.f1;
                if (motionEvent.getAction() == 0) {
                    view.setTag(Boolean.valueOf(view.isSelected()));
                }
                return false;
            default:
                view.getParent().requestDisallowInterceptTouchEvent(true);
                if (1 == motionEvent.getActionMasked()) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
                return false;
        }
    }
}
