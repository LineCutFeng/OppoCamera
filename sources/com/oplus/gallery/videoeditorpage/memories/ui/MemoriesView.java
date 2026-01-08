package com.oplus.gallery.videoeditorpage.memories.ui;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.eqb;
import com.oplus.aiunit.vision.hbb;
import com.oplus.aiunit.vision.il2;
import com.oplus.aiunit.vision.jbb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.lw5;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.tvc;
import com.oplus.aiunit.vision.uqd;
import com.oplus.aiunit.vision.uvc;
import com.oplus.aiunit.vision.vvc;
import com.oplus.aiunit.vision.wvc;
import com.oplus.aiunit.vision.xvc;
import com.oplus.aiunit.vision.ydn;
import com.oplus.aiunit.vision.yvc;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;

/* loaded from: classes11.dex */
public class MemoriesView extends RelativeLayout {
    public static final PathInterpolator w = new PathInterpolator(0.17f, 0.17f, 0.1f, 1.0f);
    public static final PathInterpolator x = new PathInterpolator(0.17f, 0.17f, 0.1f, 1.0f);
    public static final PathInterpolator y = new PathInterpolator(0.17f, 0.17f, 0.1f, 1.0f);
    public static final PathInterpolator z = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public ViewGroup f15686a;
    public FrameLayout b;
    public View c;
    public ControlBarView d;
    public LinearLayout e;
    public View f;
    public View g;
    public View h;
    public AnimatorSet i;
    public State j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public final BaseActivity u;
    public boolean v;

    /* loaded from: classes11.dex */
    public enum State {
        NORMAL,
        EDIT
    }

    public MemoriesView(Context context) {
        this(context, null);
    }

    public final void a(State state) {
        boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        long j;
        float f5;
        float f6;
        float f7;
        float f8;
        long j2;
        float f9;
        float f10;
        ValueAnimator valueAnimator;
        long j3;
        float f11;
        float f12;
        kg8.e("MemoriesView", "changeState -- mState = " + this.j + ", state = " + state, null);
        if (this.j != state) {
            this.j = state;
            if (this.i != null) {
                kg8.K("MemoriesView", "changeState --- isAnimating = " + this.i.isRunning(), null);
                this.i.cancel();
                this.i = null;
            }
            this.i = new AnimatorSet();
            if (state == State.EDIT) {
                z2 = true;
            } else {
                z2 = false;
            }
            float[] fArr = new float[2];
            if (z2) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            fArr[0] = f;
            if (z2) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            fArr[1] = f2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
            ofFloat.setDuration(420L);
            ofFloat.setInterpolator(y);
            ofFloat.addListener(new tvc(this, z2));
            ofFloat.addUpdateListener(new eqb(this, 2));
            float[] fArr2 = new float[2];
            if (z2) {
                f3 = 0.0f;
            } else {
                f3 = 1.0f;
            }
            fArr2[0] = f3;
            if (z2) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            fArr2[1] = f4;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr2);
            ofFloat2.setDuration(420L);
            ofFloat2.setInterpolator(w);
            if (z2) {
                j = 10;
            } else {
                j = 0;
            }
            ofFloat2.setStartDelay(j);
            ofFloat2.addListener(new uvc(this, z2));
            ofFloat2.addUpdateListener(new il2(this, 3));
            float[] fArr3 = new float[2];
            if (z2) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            fArr3[0] = f5;
            if (z2) {
                f6 = 0.0f;
            } else {
                f6 = 1.0f;
            }
            fArr3[1] = f6;
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr3);
            ofFloat3.setDuration(150L);
            PathInterpolator pathInterpolator = z;
            ofFloat3.setInterpolator(pathInterpolator);
            ofFloat3.addListener(new vvc(this, z2));
            ofFloat3.addUpdateListener(new hbb(this, 1));
            this.f = findViewById(R$id.title_bar_container);
            float[] fArr4 = new float[2];
            if (z2) {
                f7 = 0.0f;
            } else {
                f7 = 1.0f;
            }
            fArr4[0] = f7;
            if (z2) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            fArr4[1] = f8;
            ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr4);
            if (z2) {
                j2 = 300;
            } else {
                j2 = 150;
            }
            ofFloat4.setDuration(j2);
            PathInterpolator pathInterpolator2 = x;
            ofFloat4.setInterpolator(pathInterpolator2);
            ofFloat4.addListener(new xvc(this, z2));
            ofFloat4.addUpdateListener(new jbb(this, 2));
            this.g = findViewById(R$id.toolbar_container);
            float[] fArr5 = new float[2];
            if (z2) {
                f9 = 0.0f;
            } else {
                f9 = 1.0f;
            }
            fArr5[0] = f9;
            if (z2) {
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            fArr5[1] = f10;
            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr5);
            if (z2) {
                valueAnimator = ofFloat2;
                j3 = 300;
            } else {
                valueAnimator = ofFloat2;
                j3 = 150;
            }
            ofFloat5.setDuration(j3);
            ofFloat5.setInterpolator(pathInterpolator2);
            ofFloat5.addListener(new yvc(this, z2));
            ofFloat5.addUpdateListener(new lw5(this, 1));
            float[] fArr6 = new float[2];
            if (z2) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            fArr6[0] = f11;
            if (z2) {
                f12 = 0.0f;
            } else {
                f12 = 1.0f;
            }
            fArr6[1] = f12;
            ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr6);
            ofFloat6.setDuration(150L);
            ofFloat6.setInterpolator(pathInterpolator);
            ofFloat6.addListener(new wvc(this, z2));
            ofFloat6.addUpdateListener(new uqd(this, 1));
            this.i.playTogether(ofFloat, valueAnimator, ofFloat3, ofFloat4, ofFloat5, ofFloat6);
            this.i.setStartDelay((long) 0);
            this.i.start();
        }
    }

    public final void b(int i) {
        if (this.t != i || this.v) {
            this.v = false;
            this.t = i;
            int paddingBottom = this.d.getPaddingBottom();
            int i2 = this.t;
            if (paddingBottom != i2) {
                this.d.setPadding(0, 0, 0, i2);
            }
            int i3 = this.m + this.t;
            if (this.h.getLayoutParams().height != i3) {
                this.h.getLayoutParams().height = i3;
            }
            f(0.0f, false);
        }
    }

    public final boolean c() {
        if (this.j == State.NORMAL) {
            return true;
        }
        return false;
    }

    public final void d() {
        BaseActivity baseActivity = this.u;
        int a2 = ogj.a(ydn.g(ogj.q(baseActivity.k().f14055a.f14056a.intValue())));
        this.c.getLayoutParams().width = a2 - baseActivity.F(false);
        this.c.requestLayout();
    }

    public final void e(float f, boolean z2) {
        FrameLayout frameLayout = this.b;
        if (frameLayout == null) {
            kg8.n("MemoriesView", "updateTimeSeekBar, mTimeSeekBar = " + this.b);
            return;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
            kg8.n("MemoriesView", "updateTimeSeekBar, layoutParams class error " + layoutParams);
            return;
        }
        if (!z2) {
            if (c()) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
        }
        BaseActivity baseActivity = this.u;
        AppUiResponder.b k = baseActivity.k();
        int d = ydn.d(k);
        int k1 = baseActivity.k1(false) + d;
        int O0 = baseActivity.O0(false) + d;
        int i = this.p + this.n;
        if (kw6.t(k)) {
            i = this.p;
            k1 = baseActivity.k1(false) + d + this.o;
        }
        layoutParams.width = -1;
        ((FrameLayout.LayoutParams) layoutParams).bottomMargin = (int) (((float) i) * f);
        FrameLayout frameLayout2 = this.b;
        frameLayout2.setPadding((int) (((float) O0) * f), 0, (int) (((float) k1) * f), 0);
        this.b.requestLayout();
    }

    public final void f(float f, boolean z2) {
        boolean z3;
        ViewGroup viewGroup = this.f15686a;
        if (viewGroup == null) {
            kg8.n("MemoriesView", "updateVideoViewPosition, mGalleryVideoView is null.");
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (!(layoutParams instanceof RelativeLayout.LayoutParams)) {
            kg8.n("MemoriesView", "updateVideoViewPosition, layoutParams class error " + layoutParams);
            return;
        }
        float f2 = 0.0f;
        if (!z2) {
            if (c()) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
        }
        boolean t = kw6.t(this.u.k());
        int i = ydn.f12519a;
        int i2 = ydn.b;
        int i3 = this.q;
        int i4 = this.t;
        int i5 = this.s + i4;
        if (t) {
            i2 += this.o;
            i3 = this.r;
            i5 = i4 + this.p;
        }
        if (((double) f) > 1.0E-6d) {
            f2 = f;
        }
        int i6 = (int) (((float) i) * f2);
        int i7 = (int) (((float) i3) * f2);
        int i8 = (int) (((float) i2) * f2);
        int i9 = (int) (((float) i5) * f2);
        if (this.f15686a.getPaddingLeft() == i6 && this.f15686a.getPaddingTop() == i7 && this.f15686a.getPaddingRight() == i8 && this.f15686a.getPaddingBottom() == i9) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            this.f15686a.setPadding(i6, i7, i8, i9);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f15686a = (ViewGroup) findViewById(R$id.engine_view);
        this.b = (FrameLayout) findViewById(R$id.time_seek_bar);
        this.c = findViewById(R$id.time_seek_bar_content);
        this.e = (LinearLayout) findViewById(R$id.action_bar);
        this.h = findViewById(R$id.bottom_area_view);
        this.f = findViewById(R$id.title_bar_container);
        this.g = findViewById(R$id.toolbar_container);
        ControlBarView controlBarView = (ControlBarView) findViewById(R$id.control_bar);
        this.d = controlBarView;
        controlBarView.setEditorVideoView(this.f15686a);
        this.d.setTimeSeekBar(this.b);
        this.k = getResources().getDimensionPixelSize(R$dimen.memories_editor_action_bar_padding_start);
        this.l = getResources().getDimensionPixelSize(R$dimen.memories_editor_action_bar_with_status_bar_height);
        this.m = getResources().getDimensionPixelSize(R$dimen.memories_editor_time_seek_bar_layout_height);
        this.n = getResources().getDimensionPixelSize(R$dimen.memories_editor_toolbar_height);
        this.o = getResources().getDimensionPixelSize(R$dimen.video_editor_toolbar_width_landscape);
        this.p = getResources().getDimensionPixelSize(R$dimen.video_editor_titlebar_height);
        this.r = getResources().getDimensionPixelSize(R$dimen.video_editor_preview_safe_area_size_landscape);
        this.q = getResources().getDimensionPixelSize(R$dimen.video_editor_preview_safe_area_size);
        this.s = getResources().getDimensionPixelSize(R$dimen.video_editor_bottom_container_bar_height);
    }

    public MemoriesView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MemoriesView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        this.j = State.NORMAL;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.v = true;
        this.u = (BaseActivity) context;
    }
}
