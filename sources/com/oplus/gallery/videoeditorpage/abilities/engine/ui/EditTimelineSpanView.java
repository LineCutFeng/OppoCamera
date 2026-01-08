package com.oplus.gallery.videoeditorpage.abilities.engine.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.ogj;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.widget.EditTimelineView;

/* loaded from: classes11.dex */
public class EditTimelineSpanView extends RelativeLayout {
    public static final /* synthetic */ int s = 0;

    /* renamed from: a  reason: collision with root package name */
    public float f15612a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public final int g;
    public final ImageView h;
    public final ImageView i;
    public final View j;
    public final View k;
    public int l;
    public int m;
    public int n;
    public int o;
    public b p;
    public boolean q;
    @SuppressLint({"HandlerLeak"})
    public final a r;

    /* loaded from: classes11.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i;
            super.handleMessage(message);
            int i2 = message.what;
            boolean z = true;
            EditTimelineSpanView editTimelineSpanView = EditTimelineSpanView.this;
            if (i2 == 544) {
                int i3 = EditTimelineSpanView.s;
                int i4 = editTimelineSpanView.l;
                if (i4 <= 0) {
                    z = false;
                }
                if (!z) {
                    editTimelineSpanView.r.removeCallbacksAndMessages(null);
                } else {
                    if (10 > i4) {
                        i = -i4;
                    } else {
                        i = -10;
                    }
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) editTimelineSpanView.getLayoutParams();
                    layoutParams.width -= i;
                    layoutParams.setMargins(editTimelineSpanView.e, 0, 0, 0);
                    editTimelineSpanView.setLayoutParams(layoutParams);
                    b bVar = editTimelineSpanView.p;
                    if (bVar != null) {
                        ((EditTimelineView.c) bVar).a(i, 0, false, false, true, false);
                    }
                }
                sendEmptyMessageDelayed(544, 50);
            } else if (i2 == 545) {
                int i5 = EditTimelineSpanView.s;
                editTimelineSpanView.a(10, true);
                sendEmptyMessageDelayed(545, 50);
            }
        }
    }

    /* loaded from: classes11.dex */
    public interface b {
    }

    public EditTimelineSpanView(Context context) {
        super(context);
        this.f15612a = 0.0f;
        this.b = false;
        this.c = false;
        this.d = 0;
        this.e = 0;
        this.f = 23;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.q = true;
        this.r = new a();
        View inflate = LayoutInflater.from(context).inflate(R$layout.engin_timeline_span_view, this);
        this.g = ogj.g / 2;
        this.h = (ImageView) inflate.findViewById(R$id.edit_timeline_view_leftHandle);
        this.i = (ImageView) inflate.findViewById(R$id.edit_timeline_view_rightHandle);
        this.j = inflate.findViewById(R$id.edit_timeline_view_span_color_content);
        this.k = inflate.findViewById(R$id.edit_timeline_view_cover);
    }

    private void setColorChangeReminder(boolean z) {
        View view = this.j;
        if (z) {
            view.setBackgroundColor(getResources().getColor(R$color.engine_caption_span_shadow_color));
        } else {
            view.setBackgroundColor(getResources().getColor(R$color.engine_caption_span_shadow_color_transparent));
        }
    }

    private void setViewBackground(boolean z) {
        View view = this.j;
        View view2 = this.k;
        ImageView imageView = this.i;
        ImageView imageView2 = this.h;
        if (z) {
            imageView2.setBackgroundResource(R$drawable.engine_preview_thumbnail_left_hand);
            imageView.setBackgroundResource(R$drawable.engine_preview_thumbnail_right_hand);
            view2.setBackgroundResource(R$drawable.edit_drawable_corner_white);
            view.setBackgroundColor(getResources().getColor(R$color.engine_caption_span_shadow_color_transparent));
            return;
        }
        imageView2.setBackgroundResource(R$drawable.engine_preview_thumbnail_left_hand_gray);
        imageView.setBackgroundResource(R$drawable.engine_preview_thumbnail_right_hand_gray);
        view2.setBackgroundResource(R$drawable.edit_drawable_corner_gray);
        view.setBackgroundColor(0);
    }

    public final void a(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (z) {
            boolean z2 = true;
            if (i <= 0 ? i >= 0 || this.n <= 0 : this.o <= 0) {
                z2 = false;
            }
            if (!z2) {
                this.r.removeCallbacksAndMessages(null);
                return;
            }
        }
        if (i <= 0 || i <= (i4 = this.o)) {
            if (i < 0 && (-i) > (i3 = this.n)) {
                i = -i3;
            }
            i2 = i;
        } else {
            i2 = i4;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        layoutParams.width += i2;
        b bVar = this.p;
        if (bVar != null) {
            EditTimelineView.this.f.scrollBy(i2, 0);
        }
        setLayoutParams(layoutParams);
        b bVar2 = this.p;
        if (bVar2 != null) {
            ((EditTimelineView.c) bVar2).b(false, false, i2, this.c, true);
        }
    }

    public final void b() {
        b bVar;
        b bVar2;
        this.r.removeCallbacksAndMessages(null);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        if (this.f == 22 && (bVar2 = this.p) != null) {
            ((EditTimelineView.c) bVar2).a(0, 0, false, true, false, false);
            setColorChangeReminder(false);
        }
        if (this.f == 24 && (bVar = this.p) != null) {
            ((EditTimelineView.c) bVar).b(false, true, 0, false, false);
            setColorChangeReminder(false);
        }
        this.f = 23;
    }

    public int getDragDirection() {
        return this.f;
    }

    public ImageView getLeftHandView() {
        return this.h;
    }

    public int getLeftHandX() {
        int[] iArr = new int[2];
        this.h.getLocationOnScreen(iArr);
        return iArr[0];
    }

    public ImageView getRightHandView() {
        return this.i;
    }

    public int getRightHandX() {
        int[] iArr = new int[2];
        this.i.getLocationOnScreen(iArr);
        return iArr[0];
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:106:0x01c2, code lost:
        if (r10.hasMessages(545) != false) goto L_0x0327;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a0, code lost:
        if (r10.hasMessages(544) != false) goto L_0x017c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x018f, code lost:
        r2 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0182  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r24) {
        /*
        // Method dump skipped, instructions count: 810
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.engine.ui.EditTimelineSpanView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAllowTrim(boolean z) {
        this.q = z;
        setViewBackground(z);
    }

    public void setHandleWidth(int i) {
        this.d = i;
    }

    public void setLayoutWidth(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            setLayoutParams(layoutParams);
        }
    }

    public void setMaxLeftToLeft(int i) {
        this.l = i;
    }

    public void setMaxLeftToRight(int i) {
        this.m = i;
    }

    public void setMaxRightToLeft(int i) {
        this.n = i;
    }

    public void setMaxRightToRight(int i) {
        this.o = i;
    }

    public void setOnChangeListener(b bVar) {
        this.p = bVar;
    }

    public EditTimelineSpanView(Context context, int i) {
        this(context);
        this.q = true;
        setViewBackground(true);
    }
}
