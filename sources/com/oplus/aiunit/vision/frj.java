package com.oplus.aiunit.vision;

import android.graphics.Paint;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.gallery.videoeditorpage.R$color;

/* compiled from: SelectResolutionDialog.kt */
/* loaded from: classes11.dex */
public final class frj implements COUISegmentButtonLayout.SegmentButtonDrawDelegate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ brj f4257a;

    public frj(brj brj) {
        this.f4257a = brj;
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonDrawDelegate
    public final Boolean needProxy() {
        return Boolean.TRUE;
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonDrawDelegate
    public final Paint setCustomBackrgoundPaint() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.f4257a.f2486a.getResources().getColor(R$color.videoeditor_save_type_segment_button_background_color, null));
        return paint;
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonDrawDelegate
    public final Paint setCustomIndicatorPaint() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(e0m.b(this.f4257a.f2486a));
        return paint;
    }
}
