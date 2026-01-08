package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import com.heytap.cloudkit.libpay.coui.panel.CloudBottomSheetDialog;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class td3 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10292a;

    public /* synthetic */ td3(int i) {
        this.f10292a = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f10292a) {
            case 0:
                int i = CloudBottomSheetDialog.d;
                return true;
            default:
                view.getParent().requestDisallowInterceptTouchEvent(true);
                if (1 == motionEvent.getActionMasked()) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
                return false;
        }
    }
}
