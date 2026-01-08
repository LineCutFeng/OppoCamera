package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$string;

/* loaded from: classes11.dex */
public class TimelineView extends View {
    public static final long k = (long) ogj.a(1);
    public Paint d;
    public float e;
    public float f;
    public float g;
    public int h;
    public float i;

    /* renamed from: a  reason: collision with root package name */
    public final Typeface f15815a = Typeface.create(zt4.f13129a.getResources().getString(R$string.videoeditor_font_family_oppo_sans_4_0_sc), 0);
    public final boolean b = ResourceUtils.e(getContext());
    public final Rect c = new Rect();
    public int j = 0;

    public TimelineView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        this.g = getContext().getResources().getDimension(R$dimen.text_size_8);
        this.h = getContext().getResources().getColor(R$color.videoeditor_track_timeline_text_color, null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0091, code lost:
        if (r1 > 0.1f) goto L_0x006d;
     */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDraw(@androidx.annotation.NonNull android.graphics.Canvas r14) {
        /*
        // Method dump skipped, instructions count: 338
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.track.view.TimelineView.onDraw(android.graphics.Canvas):void");
    }

    public void setMaxScrollSize(int i) {
        this.j = i;
    }

    public TimelineView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public TimelineView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
