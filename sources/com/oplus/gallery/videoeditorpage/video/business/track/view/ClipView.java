package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.g6a;
import com.oplus.aiunit.vision.ogj;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;

/* loaded from: classes11.dex */
public class ClipView extends View {
    public static final int f = ogj.a(1);
    public static final int g = ogj.a(2);
    public g6a b;
    public Path c;
    public ClipViewWrapper d;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f15805a = ResourceUtils.e(getContext());
    public int e = g;

    public ClipView(Context context) {
        super(context);
        if (this.c == null) {
            this.c = new Path();
        }
    }

    @Nullable
    public g6a getClipViewDraw() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        boolean z;
        float f2;
        float f3;
        ClipViewWrapper clipViewWrapper;
        int i;
        super.onDraw(canvas);
        this.c.reset();
        ClipViewWrapper clipViewWrapper2 = this.d;
        int i2 = 0;
        if (clipViewWrapper2 == null || clipViewWrapper2.getClipInTrackIndex() != 0) {
            z = false;
        } else {
            z = true;
        }
        Path path = this.c;
        int i3 = f;
        boolean z2 = this.f15805a;
        if (z2) {
            f2 = (float) i3;
        } else {
            if (z) {
                i = 0;
            } else {
                i = i3;
            }
            f2 = (float) i;
        }
        if (z2) {
            int width = getWidth();
            if (!z) {
                i2 = i3;
            }
            f3 = (float) (width - i2);
        } else {
            f3 = (float) (getWidth() - i3);
        }
        int i4 = this.e;
        path.addRoundRect(f2, 0.0f, f3, (float) getHeight(), (float) i4, (float) i4, Path.Direction.CW);
        canvas.clipPath(this.c);
        g6a g6a = this.b;
        if (g6a != null && (clipViewWrapper = this.d) != null) {
            g6a.c(canvas, clipViewWrapper);
        }
    }

    public void setCorner(int i) {
        this.e = i;
    }

    public ClipView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        if (this.c == null) {
            this.c = new Path();
        }
    }

    public ClipView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (this.c == null) {
            this.c = new Path();
        }
    }
}
