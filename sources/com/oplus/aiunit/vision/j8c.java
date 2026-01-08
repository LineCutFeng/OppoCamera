package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Paint;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;
import com.oplus.gallery.basebiz.R$color;

/* compiled from: MapTravelTabFragment.kt */
/* loaded from: classes8.dex */
public final class j8c implements COUISegmentButtonLayout.SegmentButtonDrawDelegate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MapTravelTabFragment f5800a;
    public final /* synthetic */ Context b;

    public j8c(MapTravelTabFragment mapTravelTabFragment, Context context) {
        this.f5800a = mapTravelTabFragment;
        this.b = context;
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonDrawDelegate
    public final Boolean needProxy() {
        return Boolean.TRUE;
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonDrawDelegate
    public final Paint setCustomBackrgoundPaint() {
        kg8.b("MapTravelTabFragment", 3, "setCustomBackrgoundPaint");
        int i = R$color.map_travel_tab_bg_color;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(this.b.getColor(i));
        return paint;
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonDrawDelegate
    public final Paint setCustomIndicatorPaint() {
        boolean z;
        int i = MapTravelTabFragment.C0;
        taa C3 = this.f5800a.C3();
        if (C3 != null) {
            z = C3.I1();
        } else {
            z = false;
        }
        u4c.a("setCustomIndicatorPaint ", z, "MapTravelTabFragment", 3);
        int i2 = R$color.base_blur_indicator_bg_color_immersive;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(this.b.getColor(i2));
        return paint;
    }
}
