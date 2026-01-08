package com.oplus.gallery.videoeditorpage.widget;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.pdf;

/* compiled from: EditTimelineView.java */
/* loaded from: classes11.dex */
public final class a implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public int f15906a = 0;
    public final Handler b = new Handler(new pdf(this, 1));
    public final /* synthetic */ EditTimelineView c;

    public a(EditTimelineView editTimelineView) {
        this.c = editTimelineView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = EditTimelineView.e0;
        EditTimelineView editTimelineView = this.c;
        editTimelineView.getClass();
        Handler handler = this.b;
        handler.removeMessages(RequestParamConstant.ERROR_CODE_CLIENT_UN_KNOWN_ERROR);
        if (motionEvent.getAction() == 0) {
            editTimelineView.g.setScrollEnabled(true);
            editTimelineView.k = true;
        } else if (motionEvent.getAction() == 2) {
            editTimelineView.k = true;
        } else if (motionEvent.getAction() == 1) {
            this.f15906a = 0;
            handler.sendMessageDelayed(handler.obtainMessage(RequestParamConstant.ERROR_CODE_CLIENT_UN_KNOWN_ERROR, view), 0);
        }
        return false;
    }
}
