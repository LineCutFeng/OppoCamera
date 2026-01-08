package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import com.coui.appcompat.poplist.COUIPopupWindow;
import com.oplus.aiunit.vision.ld6;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.ui.rotateclip.RotateClipFrameView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import java.util.Locale;
import kotlin.collections.CollectionsKt;

/* compiled from: EditorRotateClipUIController.java */
/* loaded from: classes10.dex */
public final class oq6 extends pe6 implements View.OnClickListener {
    public static final float[] W = {0.0f, -1.0f, 1.0f, 1.3333334f, 0.75f, 1.7777778f, 0.5625f, 2.4f};
    public EditorMenuItemView E;
    public View F;
    public ImageView G;
    public ImageView H;
    public COUIPopupWindow O;
    public EditorLinearListView P;
    public nq6 Q;
    public RotateClipFrameView R;
    public int U;
    public int A = 0;
    public int B = 0;
    public boolean C = false;
    public boolean D = false;
    public float T = 0.0f;
    public int V = 0;
    public final a S = new a();

    /* compiled from: EditorRotateClipUIController.java */
    /* loaded from: classes10.dex */
    public class a implements RotateClipFrameView.c, RotateClipFrameView.a, RotateClipFrameView.b {

        /* renamed from: a  reason: collision with root package name */
        public float f8166a = 1.0f;
        public boolean b = true;

        public a() {
        }

        public final synchronized void a() {
            kg8.e("EditorRotateClipUIController", "[notifyScaleDirty]", null);
            this.b = true;
        }

        public final void b(RectF rectF) {
            kg8.e("EditorRotateClipUIController", "onClipOperateUpdate", null);
            oq6 oq6 = oq6.this;
            cy8 A0 = oq6.A0();
            if (A0 != null) {
                A0.P(rectF.left, rectF.top, rectF.right, rectF.bottom);
                A0.L();
            }
            oq6.E0();
            oq6.S.a();
        }
    }

    public oq6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.picture3d_editor_id_rotate), Integer.valueOf(R$id.picture3d_editor_id_mirror), Integer.valueOf(R$id.ratio_value), Integer.valueOf(R$id.picture3d_editor_id_ratio), Integer.valueOf(R$id.rotate_rule_scroll_view)});
    }

    public final cy8 A0() {
        return this.p.b.O;
    }

    public final void B0(float f, boolean z) {
        float f2;
        float f3;
        RuleScrollerView ruleScrollerView = this.n;
        if (ruleScrollerView != null) {
            ruleScrollerView.p();
        }
        if (this.R != null) {
            if (Float.compare(f, -1.0f) == 0) {
                cy8 A0 = A0();
                if (A0 == null) {
                    f2 = 0.0f;
                } else {
                    f2 = A0.b();
                }
                cy8 A02 = A0();
                if (A02 == null) {
                    f3 = 0.0f;
                } else {
                    f3 = A02.a();
                }
                if (f3 != 0.0f) {
                    if (z) {
                        float clipRatioData = this.R.getClipRatioData();
                        if (Float.compare(clipRatioData, 0.0f) != 0) {
                            this.R.setFrameRatio(1.0f / clipRatioData);
                        }
                    } else {
                        this.R.setFrameRatio(f2 / f3);
                    }
                } else {
                    return;
                }
            } else {
                this.R.setFrameRatio(f);
            }
            E0();
            this.S.a();
        }
    }

    public final void C0(int i) {
        String str;
        this.E.setCenterText(String.format(Locale.ENGLISH, "%d°", Integer.valueOf(i)));
        EditorMenuItemView editorMenuItemView = this.E;
        if (i < 0) {
            str = null;
        } else {
            str = "°";
        }
        editorMenuItemView.setSymbolText(str);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void D(boolean z) {
        COUIPopupWindow cOUIPopupWindow = this.O;
        if (cOUIPopupWindow != null && cOUIPopupWindow.isShowing()) {
            this.O.dismiss();
            D0();
        }
    }

    public final void D0() {
        int i;
        int i2;
        int i3;
        if (this.O == null) {
            EditorLinearListView editorLinearListView = (EditorLinearListView) this.e.inflate(R$layout.picture3d_editor_rotate_clip_ratio_menu_layout, (ViewGroup) null);
            this.P = editorLinearListView;
            editorLinearListView.setItemChangeAnimationEnable(true);
            Context context = this.c;
            COUIPopupWindow cOUIPopupWindow = new COUIPopupWindow(context);
            this.O = cOUIPopupWindow;
            cOUIPopupWindow.setBackgroundDrawable(null);
            this.O.setContentView(this.P);
            nq6 nq6 = new nq6(context, kw6.s(context, R$array.picture3d_editor_array_rotate_clip_ratio_id_array, R$array.picture3d_editor_array_rotate_clip_ratio_text_array));
            this.Q = nq6;
            nq6.L(0);
            nq6 nq62 = this.Q;
            nq62.l = false;
            nq62.f = this;
            nq62.f13607a = true;
            this.V = context.getResources().getDimensionPixelSize(R$dimen.picture3d_photo_editor_clip_ratio_menu_pop_window_width);
            this.P.setAdapter(this.Q);
            this.O.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.oplus.aiunit.vision.gq6
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    oq6 oq6 = oq6.this;
                    oq6.F.setSelected(false);
                    oq6.R.setCanShowResetText(true);
                }
            });
            this.O.setWindowLayoutType(1002);
            this.O.setFocusable(false);
            this.O.setOutsideTouchable(false);
            this.O.setWidth(-2);
            this.O.setHeight(-2);
        }
        COUIPopupWindow cOUIPopupWindow2 = this.O;
        if (cOUIPopupWindow2 != null) {
            if (cOUIPopupWindow2.isShowing()) {
                z0();
                return;
            }
            View decorView = this.p.d.r0().getWindow().getDecorView();
            this.P.setOrientation(kw6.i(L()));
            boolean t = kw6.t(L());
            ViewGroup viewGroup = this.f;
            Resources resources = this.q;
            if (t) {
                i = resources.getDimensionPixelSize(R$dimen.picture3d_rotate_clip_ratio_menu_margin_toolbar_right_landscape) + (viewGroup.getWidth() - this.g.getRight());
                i2 = resources.getDimensionPixelSize(R$dimen.picture3d_rotate_clip_ratio_menu_margin_right) + this.g.getPaddingTop() + this.F.getTop();
                this.O.setWidth(-2);
                this.P.setBackground(resources.getDrawable(R$drawable.picture3d_edit_ratio_list_background_landscape, null));
                i3 = 53;
            } else {
                int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.picture3d_rotate_clip_ratio_menu_margin_right);
                i2 = (viewGroup.getHeight() - this.g.getTop()) - resources.getDimensionPixelSize(R$dimen.picture3d_rotate_clip_ratio_menu_item_height);
                this.O.setWidth(Math.min(L().f14055a.f14056a.intValue() - (dimensionPixelSize * 2), this.V));
                this.P.setBackground(resources.getDrawable(R$drawable.picture3d_edit_ratio_list_background, null));
                i = dimensionPixelSize;
                i3 = 85;
            }
            this.O.showAtLocation(decorView, i3, i, i2);
            this.R.setCanShowResetText(false);
            this.F.setSelected(true);
        }
    }

    public final void E0() {
        kg8.d("EditorRotateClipUIController", "updateRestoreState");
        this.f.post(new s3o(this, 11));
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        COUIPopupWindow cOUIPopupWindow = this.O;
        if (cOUIPopupWindow != null) {
            cOUIPopupWindow.dismiss();
            this.O = null;
            this.P = null;
        }
        this.j.setClickable(false);
        this.h.setClickable(false);
        int i = R$id.right_safe_area;
        ViewGroup viewGroup = this.f;
        viewGroup.findViewById(i).setClickable(false);
        this.j.setOnTouchListener(null);
        RotateClipFrameView rotateClipFrameView = this.R;
        if (!(viewGroup == null || rotateClipFrameView == null)) {
            ld6.d(rotateClipFrameView, false, 20, new ld6.b(rotateClipFrameView) { // from class: com.oplus.aiunit.vision.oe6
                public final /* synthetic */ View b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.ld6.b
                public final void onAnimationEnd() {
                    ViewGroup viewGroup2 = pe6.this.f;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(this.b);
                    }
                }
            });
        }
        super.G();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_editor_text_rotate_clip;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        return R$dimen.picture3d_rotate_clip_container_bar_height;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        return R$dimen.picture3d_editor_rotate_clip_toolbar_width_landscape;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_rotate_clip_toolbar_landscape;
        }
        return R$layout.picture3d_editor_rotate_clip_toolbar;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final boolean X() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        this.j.setClickable(true);
        this.h.setClickable(true);
        this.f.findViewById(R$id.right_safe_area).setClickable(true);
        RotateClipFrameView rotateClipFrameView = new RotateClipFrameView(this.c, new l5j(wp4.d.e, wp4.d.d, wp4.d.f, new hq6(), new iq6()));
        this.R = rotateClipFrameView;
        rotateClipFrameView.setForceDarkAllowed(false);
        cy8 A0 = A0();
        if (A0 != null) {
            this.R.setGestureAnimator(A0);
        } else {
            kg8.I("EditorRotateClipUIController", "addClipFrameView, gestureAnimator is null");
        }
        RotateClipFrameView rotateClipFrameView2 = this.R;
        a aVar = this.S;
        rotateClipFrameView2.setRestoreStateListener(aVar);
        this.R.setClipOperationListener(aVar);
        this.R.setOnMaskColorChangeListener(aVar);
        E0();
        x(this.R, true, true);
        this.g.bringToFront();
        this.h.bringToFront();
        this.R.setSimpleGestureListener(new mq6(this));
        View findViewById = this.g.findViewById(R$id.picture3d_editor_id_mirror);
        findViewById.setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById.findViewById(R$id.mirror_image);
        this.G = imageView;
        imageView.setBackground(new jsh());
        View findViewById2 = this.g.findViewById(R$id.picture3d_editor_id_rotate);
        findViewById2.setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById2.findViewById(R$id.rotate_image);
        this.H = imageView2;
        imageView2.setBackground(new jsh());
        View findViewById3 = this.g.findViewById(R$id.picture3d_editor_id_ratio);
        this.F = findViewById3;
        findViewById3.setOnClickListener(this);
        this.F.findViewById(R$id.ratio_image).setBackground(new jsh());
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) this.g.findViewById(R$id.ratio_value);
        this.E = editorMenuItemView;
        editorMenuItemView.setNormalDrawFlag(25);
        this.E.setDrawBackgroundColor(true);
        C0(0);
        this.j.setOnTouchListener(new kq6(this));
        RuleScrollerView ruleScrollerView = (RuleScrollerView) this.g.findViewById(R$id.rotate_rule_scroll_view);
        this.n = ruleScrollerView;
        ruleScrollerView.setStartValue(-45);
        this.n.setEndValue(45);
        this.n.setCurrentValue(0);
        this.n.setOnSelectValueChangeListener(new lq6(this));
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void f0(boolean z) {
        RotateClipFrameView rotateClipFrameView;
        super.f0(z);
        if (!z && (rotateClipFrameView = this.R) != null) {
            rotateClipFrameView.setVisibility(8);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, Object obj) {
        int id = view.getId();
        if (id == R$id.picture3d_editor_id_rotate_free) {
            B0(0.0f, false);
        } else if (id == R$id.picture3d_editor_id_rotate_ratio_original) {
            B0(-1.0f, false);
        } else if (id == R$id.picture3d_editor_id_rotate_ratio_movie) {
            B0(2.4f, false);
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_1x1) {
            B0(1.0f, false);
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_4x3) {
            B0(1.3333334f, false);
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_3x4) {
            B0(0.75f, false);
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_16x9) {
            B0(1.7777778f, false);
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_9x16) {
            B0(0.5625f, false);
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_3x2) {
            B0(1.5f, false);
        } else if (id == R$id.picture3d_editor_id_ratio_ratio_2x3) {
            B0(0.6666667f, false);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void l0() {
        int i;
        int i2;
        kg8.e("EditorRotateClipUIController", "restore.", null);
        z0();
        a aVar = this.S;
        aVar.getClass();
        kg8.e("EditorRotateClipUIController", "onRevertClicked", null);
        oq6 oq6 = oq6.this;
        RotateClipFrameView rotateClipFrameView = oq6.R;
        if (rotateClipFrameView != null) {
            rotateClipFrameView.setChangeMaskClip(true);
        }
        RuleScrollerView ruleScrollerView = oq6.n;
        if (ruleScrollerView != null) {
            ruleScrollerView.p();
        }
        cy8 A0 = oq6.A0();
        if (A0 != null) {
            boolean z = oq6.D;
            Context context = oq6.c;
            if (z) {
                ImageView imageView = oq6.G;
                if (oq6.A % 2 == 0) {
                    i2 = R$drawable.picture3d_editor_ic_mirror_first;
                } else {
                    i2 = R$drawable.picture3d_editor_ic_mirror_second;
                }
                if (imageView != null) {
                    Drawable drawable = context.getDrawable(i2);
                    if (drawable != null) {
                        imageView.setImageDrawable(drawable);
                    }
                    if (drawable instanceof Animatable) {
                        Animatable animatable = (Animatable) drawable;
                        animatable.stop();
                        animatable.start();
                    }
                }
                oq6.A++;
            }
            if (oq6.C) {
                ImageView imageView2 = oq6.H;
                if (oq6.B % 2 == 0) {
                    i = R$drawable.picture3d_editor_ic_rotate_first;
                } else {
                    i = R$drawable.picture3d_editor_ic_rotate_second;
                }
                if (imageView2 != null) {
                    Drawable drawable2 = context.getDrawable(i);
                    if (drawable2 != null) {
                        imageView2.setImageDrawable(drawable2);
                    }
                    if (drawable2 instanceof Animatable) {
                        Animatable animatable2 = (Animatable) drawable2;
                        animatable2.stop();
                        animatable2.start();
                    }
                }
                oq6.B++;
            }
            oq6.D = false;
            oq6.C = false;
            A0.y(false);
            A0.T();
            A0.F(true);
            oq6.B0(0.0f, false);
        }
        nq6 nq6 = oq6.Q;
        if (nq6 != null) {
            nq6.L(0);
        }
        oq6.T = 0.0f;
        oq6.n.setCurrentValue(0);
        oq6.C0(0);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void m0(boolean z) {
        super.m0(z);
        RotateClipFrameView rotateClipFrameView = this.R;
        if (rotateClipFrameView != null) {
            rotateClipFrameView.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        boolean z;
        int i2;
        RectF rectF;
        boolean z2;
        int id = view.getId();
        int i3 = R$id.picture3d_editor_id_ratio;
        if (id != i3) {
            z0();
        }
        if (id == R$id.picture3d_editor_id_rotate) {
            cy8 A0 = A0();
            if (A0 != null) {
                if (!A0.A()) {
                    synchronized (A0) {
                        z2 = A0.K.d;
                    }
                    if (z2) {
                        return;
                    }
                }
                ImageView imageView = this.H;
                if (this.B % 2 == 0) {
                    i2 = R$drawable.picture3d_editor_ic_rotate_first;
                } else {
                    i2 = R$drawable.picture3d_editor_ic_rotate_second;
                }
                if (imageView != null) {
                    Drawable drawable = this.c.getDrawable(i2);
                    if (drawable != null) {
                        imageView.setImageDrawable(drawable);
                    }
                    if (drawable instanceof Animatable) {
                        Animatable animatable = (Animatable) drawable;
                        animatable.stop();
                        animatable.start();
                    }
                }
                this.B++;
                RotateClipFrameView rotateClipFrameView = this.R;
                if (rotateClipFrameView != null) {
                    rotateClipFrameView.setChangeMaskClip(true);
                }
                RuleScrollerView ruleScrollerView = this.n;
                if (ruleScrollerView != null) {
                    ruleScrollerView.p();
                }
                cy8 A02 = A0();
                if (A02 == null || this.R == null) {
                    kg8.K("EditorRotateClipUIController", "rotateImage, animator or view is null! animator = " + A02 + ", view = " + this.R, null);
                } else {
                    synchronized (A02) {
                        rectF = A02.p;
                    }
                    RectF t = A02.t();
                    float width = t.width();
                    float height = t.height();
                    float centerX = t.centerX();
                    float centerY = t.centerY();
                    float centerX2 = rectF.centerX();
                    float centerY2 = rectF.centerY();
                    float height2 = rectF.height();
                    float width2 = rectF.width();
                    float j = oya.j(height2, width2, width, height, 2);
                    A02.y(false);
                    this.f.post(new Runnable(A02, centerX2, height2 * j, centerY2, width2 * j, centerX, centerY, j) { // from class: com.oplus.aiunit.vision.jq6
                        public final /* synthetic */ cy8 b;
                        public final /* synthetic */ float c;
                        public final /* synthetic */ float d;
                        public final /* synthetic */ float e;
                        public final /* synthetic */ float f;
                        public final /* synthetic */ float g;
                        public final /* synthetic */ float h;
                        public final /* synthetic */ float i;

                        {
                            this.b = r2;
                            this.c = r3;
                            this.d = r4;
                            this.e = r5;
                            this.f = r6;
                            this.g = r7;
                            this.h = r8;
                            this.i = r9;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int F;
                            oq6 oq6 = oq6.this;
                            oq6.getClass();
                            float f = this.d / 2.0f;
                            float f2 = this.c;
                            float f3 = this.f / 2.0f;
                            float f4 = this.e;
                            cy8 cy8 = this.b;
                            cy8.h(f2 - f, f4 - f3, f2 + f, f4 + f3);
                            synchronized (cy8) {
                                xan xan = cy8.K;
                                xan.l = true;
                                xan.c();
                                cy8.g.setDrawPartialArea(true);
                            }
                            float f5 = this.g;
                            float f6 = this.h;
                            cy8.G(-90.0f, f5, f6);
                            cy8.I(this.i, f5, f6);
                            cy8.T();
                            RotateClipFrameView rotateClipFrameView2 = oq6.R;
                            if (rotateClipFrameView2 != null) {
                                oq6.k.c(rotateClipFrameView2.getRestoreState());
                            }
                            nq6 nq6 = oq6.Q;
                            if (nq6 != null && (F = nq6.F()) < 8) {
                                float[] fArr = oq6.W;
                                float f7 = fArr[F];
                                if (!(Float.compare(f7, 0.0f) == 0 || Float.compare(f7, 1.0f) == 0)) {
                                    float f8 = 1.0f / f7;
                                    for (int i4 = 0; i4 < 8; i4++) {
                                        if (Float.compare(f8, fArr[i4]) == 0 && i4 < oq6.Q.getItemCount()) {
                                            oq6.Q.L(i4);
                                            oq6.B0(fArr[i4], true);
                                        }
                                    }
                                }
                            }
                        }
                    });
                    this.T -= 0.049804688f;
                }
                this.C = true;
            }
        } else if (id == R$id.picture3d_editor_id_mirror) {
            cy8 A03 = A0();
            if (A03 != null) {
                if (!A03.A()) {
                    synchronized (A03) {
                        z = A03.K.d;
                    }
                    if (z) {
                        return;
                    }
                }
                RotateClipFrameView rotateClipFrameView2 = this.R;
                if (rotateClipFrameView2 != null) {
                    rotateClipFrameView2.setChangeMaskClip(true);
                }
                RuleScrollerView ruleScrollerView2 = this.n;
                if (ruleScrollerView2 != null) {
                    ruleScrollerView2.p();
                }
                cy8 A04 = A0();
                if (A04 != null) {
                    A04.y(false);
                    A04.T();
                    synchronized (A04) {
                        kg8.e("GestureAnimator", String.format("[flip] flip image %s", "horizontally"), null);
                        if (A04.H <= 1.0f) {
                            A04.H = Math.max(((float) Math.sqrt((double) ((A04.r.height() * A04.r.height()) + (A04.r.width() * A04.r.width())))) + 1.0f, 1.0f);
                        }
                        A04.f.reset();
                        A04.I++;
                        float f = 180.0f;
                        if (A04.j.equalsAxisAngleTransform(A04.i)) {
                            A04.h.makeFinalMatrix(A04.r(), A04.s());
                            A04.f.setAxisAngleTransform(new AxisAngleTransform(A04.h.calculateRelativelyYAxis().clone(), 180.0f));
                        } else {
                            AxisAngleTransform axisAngleTransform = A04.h.getAxisAngleTransform();
                            if (A04.g.getAxisAngleTransform().getAngle() < axisAngleTransform.getAngle()) {
                                f = -180.0f;
                            }
                            A04.f.setAxisAngleTransform(new AxisAngleTransform(axisAngleTransform.getAxis().clone(), f));
                        }
                        A04.h.applyAxisAngleTransform(A04.f);
                        A04.j.apply(A04.h);
                        A04.i(A04.h.getAxisAngleTransform());
                        A04.E();
                    }
                    E0();
                }
                ImageView imageView2 = this.G;
                if (this.A % 2 == 0) {
                    i = R$drawable.picture3d_editor_ic_mirror_first;
                } else {
                    i = R$drawable.picture3d_editor_ic_mirror_second;
                }
                if (imageView2 != null) {
                    Drawable drawable2 = this.c.getDrawable(i);
                    if (drawable2 != null) {
                        imageView2.setImageDrawable(drawable2);
                    }
                    if (drawable2 instanceof Animatable) {
                        Animatable animatable2 = (Animatable) drawable2;
                        animatable2.stop();
                        animatable2.start();
                    }
                }
                this.A++;
                this.D = true;
            }
        } else if (id == i3) {
            D0();
        }
    }

    public final void z0() {
        COUIPopupWindow cOUIPopupWindow = this.O;
        if (cOUIPopupWindow != null && cOUIPopupWindow.isShowing()) {
            this.O.dismiss();
            this.F.setSelected(false);
        }
    }
}
