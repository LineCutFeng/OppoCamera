package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.meicam.sdk.NvsThumbnailView;

/* loaded from: classes11.dex */
public class ThumbnailView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public NvsThumbnailView f15604a;

    public ThumbnailView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f15604a = new NvsThumbnailView(context);
        addView(this.f15604a, new RelativeLayout.LayoutParams(-1, -1));
    }

    public String getMediaFilePath() {
        return this.f15604a.getMediaFilePath();
    }

    public void setMediaFilePath(String str) {
        this.f15604a.setMediaFilePath(str);
    }

    public ThumbnailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public ThumbnailView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }
}
