package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$styleable;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class EditTimelineTrailView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public ITimeline f15809a;
    public long b;

    public EditTimelineTrailView(Context context) {
        super(context);
        new ArrayList();
        getResources().getDimensionPixelSize(R$dimen.editor_select_editor_item_line_height);
    }

    private int getSequenceWidth() {
        xmm xmm = xmm.f12190a;
        long j = this.b;
        Context context = zt4.f13129a;
        xmm.getClass();
        return (int) xmm.g(j, context);
    }

    public void setTimeLine(ITimeline iTimeline) {
        this.f15809a = iTimeline;
        if (iTimeline != null) {
            this.b = iTimeline.getDuration();
        }
    }

    public EditTimelineTrailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new ArrayList();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.EditTimelineTrailView);
        try {
            obtainStyledAttributes.getDimensionPixelSize(R$styleable.EditTimelineTrailView_item_edit_line_height, 0);
            obtainStyledAttributes.getDimensionPixelSize(R$styleable.EditTimelineTrailView_item_edit_select_layout_margin_top, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public void setPixelPerMicrosecond(double d) {
    }
}
