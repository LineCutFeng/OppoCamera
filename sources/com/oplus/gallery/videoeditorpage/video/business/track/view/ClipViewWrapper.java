package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.cz0;
import com.oplus.aiunit.vision.e6a;
import com.oplus.aiunit.vision.g6a;
import com.oplus.aiunit.vision.gbf;
import com.oplus.aiunit.vision.h6a;
import com.oplus.aiunit.vision.h9e;
import com.oplus.aiunit.vision.i9e;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.ju6;
import com.oplus.aiunit.vision.jy0;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.rae;
import com.oplus.aiunit.vision.ref;
import com.oplus.aiunit.vision.u9e;
import com.oplus.aiunit.vision.wc3;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class ClipViewWrapper extends FrameLayout implements View.OnTouchListener {
    public static final int H = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.clip_horizontal_padding);
    public static final int O = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_21);
    public static final int P = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_16);
    public long B;
    public boolean C;
    public float d;
    public float e;
    public float f;
    public h6a l;
    public int m;
    public int n;
    public ImageView o;
    public ImageView p;
    public ClipView q;
    public EditorTransitionButton r;
    public EditorTransitionButton s;
    public h9e t;
    public i9e u;
    public u9e v;
    public rae w;
    public nc3 x;
    public int y;
    public int z;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f15806a = ResourceUtils.e(getContext());
    public final ImageView b = new ImageView(getContext());
    public final ImageView c = new ImageView(getContext());
    public float g = 9.223372E18f;
    public ClipSelectType h = ClipSelectType.NONE;
    public boolean i = false;
    public boolean j = false;
    public boolean k = true;
    public int A = 26;
    public ju6.a D = new ju6.a();
    public boolean E = false;
    public final a F = new a();
    public final b G = new b();

    /* loaded from: classes11.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ClipViewWrapper clipViewWrapper = ClipViewWrapper.this;
            if (!clipViewWrapper.j && clipViewWrapper.g(0.0f, 0.0f)) {
                clipViewWrapper.dispatchTouchEvent(MotionEvent.obtain(0, 0, 3, 0.0f, 0.0f, 0));
            } else if ((clipViewWrapper.A & 8) == 8 && ((float) SystemClock.elapsedRealtime()) - clipViewWrapper.g > 500.0f && clipViewWrapper.D.f && !clipViewWrapper.i) {
                b bVar = clipViewWrapper.G;
                if (bVar != null) {
                    bVar.a();
                }
                clipViewWrapper.i = true;
                i9e i9e = clipViewWrapper.u;
                if (i9e != null) {
                    ((igm) i9e).w(clipViewWrapper, ClipSelectType.NONE);
                }
            }
        }
    }

    /* loaded from: classes11.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public final Rect f15808a = new Rect();
        public final boolean b;

        public b() {
            this.b = ClipViewWrapper.this.D.i;
        }

        public final void a() {
            ClipViewWrapper clipViewWrapper = ClipViewWrapper.this;
            ViewParent parent = clipViewWrapper.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
                int left = clipViewWrapper.getLeft();
                Rect rect = this.f15808a;
                rect.left = left;
                rect.top = clipViewWrapper.getTop();
                rect.right = clipViewWrapper.getRight();
                rect.bottom = clipViewWrapper.getBottom();
                clipViewWrapper.bringToFront();
                u9e u9e = clipViewWrapper.v;
                if (u9e != null) {
                    u9e.d(clipViewWrapper.x);
                }
                c(4);
                clipViewWrapper.setAlpha(0.5f);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:29:0x010f, code lost:
            if ((r14.b() + r14.e) < (r15.b() + r10)) goto L_0x0117;
         */
        /* JADX WARNING: Removed duplicated region for block: B:104:0x0180 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x0154  */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x016c  */
        /* JADX WARNING: Removed duplicated region for block: B:88:0x024d  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b(float r23, float r24) {
            /*
            // Method dump skipped, instructions count: 673
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper.b.b(float, float):void");
        }

        public final void c(int i) {
            if (this.b) {
                ClipViewWrapper clipViewWrapper = ClipViewWrapper.this;
                View[] viewArr = {clipViewWrapper.o, clipViewWrapper.p, clipViewWrapper.b, clipViewWrapper.c};
                for (int i2 = 0; i2 < 4; i2++) {
                    View view = viewArr[i2];
                    if (view != null) {
                        view.setVisibility(i);
                    }
                }
            }
        }
    }

    public ClipViewWrapper(@NonNull Context context) {
        super(context);
        a();
    }

    private void setBorder(@NonNull ImageView imageView) {
        int i;
        if (imageView == this.c) {
            i = R$drawable.videoeditor_clip_strong_select_border;
        } else {
            i = R$drawable.videoeditor_clip_weak_select_border;
        }
        imageView.setImageResource(i);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        int i2 = ClipView.f;
        int i3 = H;
        layoutParams.setMarginStart(i3 + i2);
        layoutParams.setMarginEnd(i3 + i2);
        addView(imageView, layoutParams);
        imageView.setVisibility(8);
    }

    private void setBorderLayoutParams(ImageView imageView) {
        if (imageView != null && this.z == 0) {
            ((FrameLayout.LayoutParams) imageView.getLayoutParams()).setMarginStart(H);
        }
    }

    public final void a() {
        ClipView clipView = new ClipView(getContext());
        this.q = clipView;
        clipView.setOnTouchListener(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        int i = H;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(i);
        addView(this.q, layoutParams);
        ImageView imageView = new ImageView(getContext());
        this.o = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.o.setId(100);
        this.o.setOnTouchListener(this);
        int i2 = P;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, -1);
        layoutParams2.gravity = GravityCompat.START;
        addView(this.o, layoutParams2);
        this.o.setVisibility(8);
        setBorder(this.c);
        setBorder(this.b);
        ImageView imageView2 = new ImageView(getContext());
        this.p = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        this.p.setId(101);
        this.p.setOnTouchListener(this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i2, -1);
        layoutParams3.gravity = GravityCompat.END;
        addView(this.p, layoutParams3);
        this.p.setVisibility(8);
        setTranslationZ(10.0f);
    }

    public final void b() {
        this.q.postInvalidateOnAnimation();
    }

    public final void c() {
        int i;
        int i2;
        if (this.x != null) {
            ImageView imageView = this.o;
            boolean z = this.f15806a;
            if (z) {
                i = R$drawable.videoeditor_clip_right_handle;
            } else {
                i = R$drawable.videoeditor_clip_left_handle;
            }
            imageView.setImageResource(i);
            ImageView imageView2 = this.p;
            if (z) {
                i2 = R$drawable.videoeditor_clip_left_handle;
            } else {
                i2 = R$drawable.videoeditor_clip_right_handle;
            }
            imageView2.setImageResource(i2);
            if (this.x.f()) {
                int i3 = this.z;
                int i4 = H;
                int i5 = O;
                if (i3 != 0) {
                    if (this.r == null) {
                        EditorTransitionButton editorTransitionButton = new EditorTransitionButton(getContext());
                        this.r = editorTransitionButton;
                        editorTransitionButton.setOnClickListener(new gbf(this, 4));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i5, i5);
                        layoutParams.setMarginStart(i4 - (i5 >> 1));
                        layoutParams.topMargin = (wc3.a(true) - i5) >> 1;
                        addView(this.r, layoutParams);
                    }
                    int i6 = R$drawable.videoeditor_transition_normal;
                    Integer num = (Integer) this.x.j;
                    if (num != null && (num.intValue() & 1) == 1) {
                        i6 = R$drawable.videoeditor_transition_added;
                    }
                    this.r.setImageResource(i6);
                } else {
                    View view = this.r;
                    if (view != null) {
                        removeView(view);
                        this.r.setOnClickListener(null);
                        this.r = null;
                    }
                }
                if (this.E) {
                    View view2 = this.s;
                    if (view2 != null) {
                        removeView(view2);
                        this.s.setOnClickListener(null);
                        this.s = null;
                    }
                } else {
                    if (this.s == null) {
                        EditorTransitionButton editorTransitionButton2 = new EditorTransitionButton(getContext());
                        this.s = editorTransitionButton2;
                        editorTransitionButton2.setOnClickListener(new ref(this, 4));
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i5, i5);
                        layoutParams2.gravity = GravityCompat.END;
                        layoutParams2.setMarginEnd(i4 - (i5 >> 1));
                        layoutParams2.topMargin = (wc3.a(true) - i5) >> 1;
                        addView(this.s, layoutParams2);
                    }
                    int i7 = R$drawable.videoeditor_transition_normal;
                    Integer num2 = (Integer) this.x.j;
                    if (num2 != null && (num2.intValue() & 2) == 2) {
                        i7 = R$drawable.videoeditor_transition_added;
                    }
                    this.s.setImageResource(i7);
                }
            }
            this.x.o = -1;
            e();
            b();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x006c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r6 = this;
            boolean r0 = r6.isSelected()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0010
            com.oplus.aiunit.vision.ju6$a r0 = r6.D
            boolean r0 = r0.f6052a
            if (r0 == 0) goto L_0x0010
            r0 = r1
            goto L_0x0011
        L_0x0010:
            r0 = r2
        L_0x0011:
            android.widget.ImageView r3 = r6.o
            r4 = 8
            if (r3 == 0) goto L_0x001f
            if (r0 == 0) goto L_0x001b
            r5 = r2
            goto L_0x001c
        L_0x001b:
            r5 = r4
        L_0x001c:
            r3.setVisibility(r5)
        L_0x001f:
            android.widget.ImageView r3 = r6.p
            if (r3 == 0) goto L_0x002b
            if (r0 == 0) goto L_0x0027
            r0 = r2
            goto L_0x0028
        L_0x0027:
            r0 = r4
        L_0x0028:
            r3.setVisibility(r0)
        L_0x002b:
            r6.e()
            boolean r0 = r6.isSelected()
            if (r0 == 0) goto L_0x0040
            com.oplus.aiunit.vision.ju6$a r0 = r6.D
            boolean r3 = r0.d
            if (r3 == 0) goto L_0x0040
            boolean r0 = r0.f6052a
            if (r0 == 0) goto L_0x0040
            r0 = r1
            goto L_0x0041
        L_0x0040:
            r0 = r2
        L_0x0041:
            if (r0 == 0) goto L_0x0045
            r0 = r2
            goto L_0x0046
        L_0x0045:
            r0 = r4
        L_0x0046:
            android.widget.ImageView r3 = r6.c
            r3.setVisibility(r0)
            com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType r0 = r6.h
            com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType r3 = com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType.WEAK
            if (r0 != r3) goto L_0x005e
            int r0 = r6.A
            r3 = 4
            r0 = r0 & r3
            if (r0 != r3) goto L_0x0059
            r0 = r1
            goto L_0x005a
        L_0x0059:
            r0 = r2
        L_0x005a:
            if (r0 == 0) goto L_0x005e
            r0 = r1
            goto L_0x005f
        L_0x005e:
            r0 = r2
        L_0x005f:
            if (r0 == 0) goto L_0x0068
            com.oplus.aiunit.vision.ju6$a r0 = r6.D
            boolean r0 = r0.d
            if (r0 == 0) goto L_0x0068
            goto L_0x0069
        L_0x0068:
            r1 = r2
        L_0x0069:
            if (r1 == 0) goto L_0x006c
            goto L_0x006d
        L_0x006c:
            r2 = r4
        L_0x006d:
            android.widget.ImageView r0 = r6.b
            r0.setVisibility(r2)
            r6.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper.d():void");
    }

    public final void e() {
        boolean z;
        boolean z2;
        int i;
        boolean z3 = true;
        int i2 = 0;
        if (isSelected() || !this.D.b) {
            z = false;
        } else {
            z = true;
        }
        if (this.D.j != EditorTrackScene.TRANSITION) {
            z3 = z;
        }
        if (this.r != null) {
            if (getClipInTrackIndex() == 0) {
                z2 = false;
            } else {
                z2 = z3;
            }
            EditorTransitionButton editorTransitionButton = this.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            editorTransitionButton.setVisibility(i);
        }
        EditorTransitionButton editorTransitionButton2 = this.s;
        if (editorTransitionButton2 != null) {
            if (this.E) {
                z3 = false;
            }
            if (!z3) {
                i2 = 8;
            }
            editorTransitionButton2.setVisibility(i2);
        }
    }

    public final void f(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3) {
        int i4 = H;
        int i5 = i + (i4 << 1);
        this.m = i5;
        int i6 = i2 - i4;
        this.n = i6;
        marginLayoutParams.width = i5;
        marginLayoutParams.setMarginStart(i6);
        marginLayoutParams.topMargin = i3;
    }

    public final boolean g(float f, float f2) {
        igm igm;
        e6a e6a;
        if ((this.A & 32) != 32 || ((float) SystemClock.elapsedRealtime()) - this.g <= 500.0f || Math.abs(f) >= 10.0f || Math.abs(f2) >= 10.0f) {
            return false;
        }
        i9e i9e = this.u;
        if (!(i9e == null || (e6a = (igm = (igm) i9e).d) == null)) {
            getRelativeData();
            e6a.G();
            igm.b.setIsClipLongPress(true);
        }
        this.j = true;
        return true;
    }

    public ju6.a getClipConfig() {
        return this.D;
    }

    public int getClipInTrackIndex() {
        return this.z;
    }

    public g6a getClipViewDraw() {
        return this.q.getClipViewDraw();
    }

    public int getContentMarginLeft() {
        return ((ViewGroup.MarginLayoutParams) getLayoutParams()).getMarginStart() + H;
    }

    public int getContentWidth() {
        return ((ViewGroup.MarginLayoutParams) getLayoutParams()).width - (H << 1);
    }

    public long getInPoint() {
        return this.x.e;
    }

    public nc3 getRelativeData() {
        return this.x;
    }

    public long getSelectKeyframeInPoint() {
        return this.B;
    }

    public ClipSelectType getSelectType() {
        return this.h;
    }

    public int getTrackIndex() {
        return this.y;
    }

    public final void h(int i, boolean z) {
        boolean z2;
        int i2 = this.z;
        if (i == i2) {
            z2 = z;
            z = !z;
        } else {
            z2 = false;
            if (i - i2 == 1) {
                z2 = !z;
                z = false;
            } else if (i2 - i != 1) {
                z = false;
            }
        }
        EditorTransitionButton editorTransitionButton = this.r;
        if (editorTransitionButton != null) {
            editorTransitionButton.setSelected(z);
        }
        EditorTransitionButton editorTransitionButton2 = this.s;
        if (editorTransitionButton2 != null) {
            editorTransitionButton2.setSelected(z2);
        }
    }

    @Override // android.view.View
    public final boolean isSelected() {
        boolean z;
        if (this.h != ClipSelectType.STRONG) {
            return false;
        }
        if ((this.A & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap = cz0.f3051a;
        List<jy0> remove = cz0.n.remove(Integer.valueOf(hashCode()));
        if (remove != null) {
            Iterator<jy0> it = remove.iterator();
            if (!it.hasNext()) {
                remove.clear();
            } else {
                Handler handler = cz0.o;
                it.next().getClass();
                handler.removeCallbacks(null);
                throw null;
            }
        }
        if (getClipViewDraw() != null) {
            getClipViewDraw().a();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARNING: Removed duplicated region for block: B:304:0x05b0  */
    /* JADX WARNING: Removed duplicated region for block: B:309:0x05dc  */
    /* JADX WARNING: Removed duplicated region for block: B:310:0x05e1  */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x05e9  */
    /* JADX WARNING: Removed duplicated region for block: B:318:0x0606  */
    /* JADX WARNING: Removed duplicated region for block: B:321:0x0663  */
    /* JADX WARNING: Removed duplicated region for block: B:324:0x0681  */
    /* JADX WARNING: Removed duplicated region for block: B:325:0x0683  */
    /* JADX WARNING: Removed duplicated region for block: B:328:0x069a  */
    @Override // android.view.View.OnTouchListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouch(android.view.View r25, android.view.MotionEvent r26) {
        /*
        // Method dump skipped, instructions count: 1972
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void setAddClipView(boolean z) {
        this.C = z;
    }

    public void setClipInTrackIndex(int i) {
        this.z = i;
        setBorderLayoutParams(this.b);
        setBorderLayoutParams(this.c);
    }

    public void setClipViewDraw(g6a g6a) {
        ClipView clipView = this.q;
        clipView.b = g6a;
        clipView.d = this;
    }

    public void setClipViewParent(h6a h6a) {
        this.l = h6a;
    }

    public void setEditMode(int i) {
        this.A = i;
    }

    public void setIsLastClip(boolean z) {
        this.E = z;
    }

    public void setOnClipAdjustListener(h9e h9e) {
        this.t = h9e;
    }

    public void setOnDragDropListener(u9e u9e) {
        this.v = u9e;
    }

    public void setOnMainTrackIconClickListener(rae rae) {
        this.w = rae;
    }

    public void setOnSelectListener(i9e i9e) {
        if ((this.A & 2) == 2) {
            this.u = i9e;
        }
    }

    public void setSelectKeyframeInPoint(long j) {
        this.B = j;
    }

    public void setTrackIndex(int i) {
        this.y = i;
    }

    public ClipViewWrapper(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public ClipViewWrapper(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
