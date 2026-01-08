package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.button.COUILoadingButton;
import com.coui.appcompat.poplist.COUIPopupWindow;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.google.common.collect.HashBiMap;
import com.oplus.aiunit.vision.ld6;
import com.oplus.aiunit.vision.q6d;
import com.oplus.aiunit.vision.vrf;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.business_lib.template.editor.widget.VerticalWrapperLayout;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.EditorDownloadProgressButton;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.MosaicEntry;
import com.oplus.gallery.pictureeditorpage.widget.ScannerLineView;
import java.util.ArrayList;
import java.util.function.IntConsumer;
import kotlin.collections.CollectionsKt;

/* compiled from: EditorMosaicUIController.java */
/* loaded from: classes10.dex */
public final class fm6 extends pe6 {
    @VisibleForTesting(otherwise = 2)
    public EditorDownloadProgressButton F;
    @VisibleForTesting(otherwise = 2)
    public COUILoadingButton G;
    public LinearLayout H;
    public jm6 O;
    public LinearLayout P;
    public View Q;
    public final boolean S;
    public e V;
    public d W;
    public MosaicEntry.Pattern b0;
    public MosaicEntry.a e0;
    public boolean g0;
    public c h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public final vn0<Bundle> A = new vn0<>(new Bundle());
    public final ul6 B = new ul6(this);
    public final a C = new a();
    public final b E = new b();
    public boolean R = false;
    public final HashBiMap T = HashBiMap.create();
    public final HashBiMap U = HashBiMap.create();
    public final int X = this.q.getDimensionPixelSize(R$dimen.picture3d_privacy_mosaic_layout_long_size);
    public final int Y = this.q.getDimensionPixelSize(R$dimen.picture3d_privacy_mosaic_margin);
    public final int Z = this.q.getDimensionPixelSize(R$dimen.picture3d_mosaic_toolbar_margin);
    public RelativeLayout a0 = null;
    public int c0 = 0;
    public int d0 = 0;
    public ValueAnimator f0 = null;
    public ScannerLineView o0 = null;
    public int p0 = -1;
    public xl6 q0 = null;
    public int r0 = 0;
    public final int D = this.c.getResources().getDimensionPixelSize(R$dimen.picture3d_seek_bar_pop_window_height);

    /* compiled from: EditorMosaicUIController.java */
    /* loaded from: classes10.dex */
    public class a implements o3d {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.u2d
        public final void a() {
            fm6.this.d.r0().runOnUiThread(new mv3(this, 5));
        }

        @Override // com.oplus.aiunit.vision.k2d
        public final void b(int i) {
            fm6.this.d.r0().runOnUiThread(new awl(this, 4));
        }

        @Override // com.oplus.aiunit.vision.u2d
        public final void c(int i) {
            fm6.this.M0(i);
        }

        @Override // com.oplus.aiunit.vision.k2d
        public final void d(long j, long j2) {
            fm6.this.d.r0().runOnUiThread(new em6(this, j, j2));
        }

        @Override // com.oplus.aiunit.vision.k2d
        public final void e(int i) {
            fm6.this.M0(i);
        }
    }

    /* compiled from: EditorMosaicUIController.java */
    /* loaded from: classes10.dex */
    public class b implements BaseRecyclerAdapter.a<sl6> {
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            boolean z;
            fm6 fm6 = fm6.this;
            if (fm6.S) {
                c cVar = fm6.h0;
                if (cVar != null) {
                    z = cVar.isShowing();
                } else {
                    z = false;
                }
                if (z) {
                    cVar.dismiss();
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            boolean z;
            fm6 fm6 = fm6.this;
            fm6.c0 = i;
            fm6.L0(i);
            if (!fm6.S) {
                c cVar = fm6.h0;
                if (cVar != null) {
                    z = cVar.isShowing();
                } else {
                    z = false;
                }
                if (!z) {
                    fm6.Q0();
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            boolean z;
            fm6 fm6 = fm6.this;
            if (!fm6.R) {
                c cVar = fm6.h0;
                if (cVar != null) {
                    z = cVar.isShowing();
                } else {
                    z = false;
                }
                if (!z) {
                    fm6.Q0();
                }
            }
        }
    }

    /* compiled from: EditorMosaicUIController.java */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes10.dex */
    public class c extends COUIPopupWindow {

        /* renamed from: a  reason: collision with root package name */
        public final COUISeekBar f4204a;
        public final VerticalWrapperLayout b;

        public c(Context context, View view) {
            super(context);
            setContentView(view);
            COUISeekBar cOUISeekBar = (COUISeekBar) view.findViewById(R$id.mosaic_stroke_seek_bar);
            this.f4204a = cOUISeekBar;
            this.b = (VerticalWrapperLayout) view.findViewById(R$id.seekBar_layout);
            cOUISeekBar.setProgress(0);
        }
    }

    /* compiled from: EditorMosaicUIController.java */
    /* loaded from: classes10.dex */
    public interface d {
    }

    /* compiled from: EditorMosaicUIController.java */
    /* loaded from: classes10.dex */
    public interface e {
    }

    public fm6(q8h q8h, ViewGroup viewGroup, zd6 zd6, boolean z) {
        super(q8h, viewGroup, zd6);
        this.S = false;
        this.S = z;
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.auto_mosaic_pattern_horizontal_list), Integer.valueOf(R$id.mosaic_horizontal_list), Integer.valueOf(R$id.seekBar_layout), Integer.valueOf(R$id.mosaic_stroke_seek_bar)});
    }

    public static boolean D0() {
        Context context = zt4.f13129a;
        if (context == null) {
            return false;
        }
        h7a h7a = (h7a) ((GalleryApplication) context).a(h7a.class);
        if (h7a == null) {
            kg8.K("EditorMosaicUIController", "[isNeedDownloadAutoMosaicModel], configAbility is null", null);
            return false;
        }
        Boolean l6 = h7a.l6("is_need_download_auto_mosaic_model", false);
        h7a.close();
        return l6.booleanValue();
    }

    public final void A0() {
        ScannerLineView scannerLineView = this.o0;
        if (scannerLineView != null) {
            scannerLineView.a(false);
            i0(this.o0, false);
        }
    }

    public final int B0() {
        int i;
        int i2;
        int i3;
        Rect rect = new Rect();
        this.a0.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        this.o.getGlobalVisibleRect(rect2);
        if (this.g0 && rect2.height() > rect2.width()) {
            i2 = rect2.top;
            i3 = rect.top;
        } else if (rect2.width() > rect2.height()) {
            i2 = rect2.left;
            i3 = rect.left;
        } else {
            i = 0;
            return i * 2;
        }
        i = i2 - i3;
        return i * 2;
    }

    public final int C0() {
        int i;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.P.getLayoutParams();
        boolean P0 = P0();
        int i2 = this.X;
        if (P0) {
            return i2;
        }
        if (this.g0) {
            i = layoutParams.topMargin;
        } else {
            i = layoutParams.getMarginStart();
        }
        return i2 + i;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void D(boolean z) {
        boolean z2;
        if (z) {
            c cVar = this.h0;
            boolean z3 = false;
            if (cVar != null) {
                z2 = cVar.isShowing();
            } else {
                z2 = false;
            }
            if (z2) {
                c cVar2 = this.h0;
                if (cVar2 != null) {
                    z3 = cVar2.isShowing();
                }
                if (z3) {
                    cVar2.dismiss();
                }
                Q0();
            }
        }
    }

    public final void E0() {
        HashBiMap hashBiMap;
        int i;
        MosaicEntry.Pattern pattern;
        if (this.R) {
            hashBiMap = this.U;
        } else {
            hashBiMap = this.T;
        }
        if (hashBiMap.isEmpty()) {
            if (this.R) {
                i = R$array.picture3d_editor_array_auto_mosaic_style_id_array;
            } else {
                i = R$array.picture3d_editor_array_manual_mosaic_style_id_array;
            }
            int[] b2 = ResourceUtils.b(i, this.c);
            for (int i2 = 0; i2 < b2.length; i2++) {
                int i3 = b2[i2];
                int i4 = R$id.picture3d_editor_id_mosaic_style_pixel;
                if (i3 == i4) {
                    pattern = MosaicEntry.Pattern.PIXEL;
                } else if (i3 == R$id.picture3d_editor_id_mosaic_style_burnished) {
                    pattern = MosaicEntry.Pattern.BURNISHED;
                } else if (i3 == R$id.picture3d_editor_id_mosaic_style_blur) {
                    pattern = MosaicEntry.Pattern.BLUR;
                } else if (i3 == R$id.picture3d_editor_id_mosaic_style_dot) {
                    pattern = MosaicEntry.Pattern.DOT;
                } else if (i3 == R$id.picture3d_icon_mosaic_style_polka_dot) {
                    pattern = MosaicEntry.Pattern.POLKA_DOT;
                } else if (i3 == R$id.picture3d_icon_mosaic_style_camouflage) {
                    pattern = MosaicEntry.Pattern.CAMOUFLAGE;
                } else {
                    pattern = null;
                }
                if (pattern != null) {
                    hashBiMap.put(Integer.valueOf(i2), pattern);
                }
                this.b0 = (MosaicEntry.Pattern) hashBiMap.get(Integer.valueOf(i4));
                this.l0 = this.q.getInteger(R$integer.picture3d_default_progress_value_fifty);
            }
        }
        int i5 = this.c0;
        int i6 = this.d0;
        this.c0 = i6;
        this.d0 = i5;
        if (i5 != i6) {
            this.p0 = i6;
        }
        this.O.L(i6);
        L0(this.c0);
    }

    public final void F0() {
        ViewParent viewParent;
        ViewParent parent = this.H.getParent();
        if (this.g0) {
            viewParent = this.f;
        } else {
            viewParent = this.g;
        }
        if (parent != viewParent && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(this.H);
        } else if (parent == viewParent) {
            return;
        }
        int i = R$dimen.picture3d_mosaic_mosaic_height;
        Resources resources = this.q;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, resources.getDimensionPixelSize(i));
        if (this.g0) {
            layoutParams.addRule(14);
            layoutParams.bottomMargin = resources.getDimensionPixelSize(R$dimen.picture3d_mosaic_button_margin_bottom_landscape);
            this.H.setLayoutParams(layoutParams);
            LinearLayout linearLayout = this.H;
            vrf.l.getClass();
            vrf.b.a(linearLayout);
            x(this.H, false, true);
            return;
        }
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        layoutParams.bottomMargin = resources.getDimensionPixelSize(R$dimen.picture3d_mosaic_button_margin_bottom_portrait);
        this.H.setLayoutParams(layoutParams);
        this.g.addView(this.H);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f0.cancel();
        }
        LinearLayout linearLayout = this.H;
        boolean z = false;
        if (linearLayout != null) {
            i0(linearLayout, false);
            ControlledRelativeLayout controlledRelativeLayout = this.g;
            if (controlledRelativeLayout != null) {
                controlledRelativeLayout.removeView(this.H);
                this.g.removeView(this.P);
            }
            this.H = null;
        }
        J0();
        A0();
        this.g.removeOnLayoutChangeListener(this.q0);
        super.G();
        c cVar = this.h0;
        if (cVar != null) {
            z = cVar.isShowing();
        }
        if (z) {
            cVar.dismiss();
        }
        dg1.g.e = null;
    }

    public final void G0() {
        COUILoadingButton cOUILoadingButton;
        COUILoadingButton cOUILoadingButton2;
        if (this.R) {
            cOUILoadingButton2 = this.F;
            cOUILoadingButton = this.G;
        } else {
            cOUILoadingButton2 = this.G;
            cOUILoadingButton = this.F;
        }
        S0(cOUILoadingButton2, true);
        S0(cOUILoadingButton, false);
        int i = R$color.picture3d_mosaic_button_selected_color;
        Resources resources = this.q;
        cOUILoadingButton2.setTextColor(resources.getColor(i, null));
        cOUILoadingButton.setTextColor(resources.getColor(R$color.picture3d_mosaic_button_unselected_color, null));
    }

    public final void H0() {
        int i;
        int i2;
        boolean z = false;
        if (this.O != null) {
            boolean z2 = this.R;
            if (z2) {
                i = R$array.picture3d_editor_array_auto_mosaic_style_id_array;
            } else {
                i = R$array.picture3d_editor_array_manual_mosaic_style_id_array;
            }
            if (z2) {
                i2 = R$array.picture3d_editor_array_auto_mosaic_style_icon_array;
            } else {
                i2 = R$array.picture3d_editor_array_manual_mosaic_style_icon_array;
            }
            ArrayList<sl6> o = kw6.o(this.c, i, i2, R$array.picture3d_editor_array_mosaic_style_text_id_array);
            if (this.R) {
                sl6 sl6 = new sl6();
                sl6.setEnable(false);
                o.add(sl6);
            }
            this.O.O(o);
            E0();
        }
        c cVar = this.h0;
        if (cVar != null) {
            z = cVar.isShowing();
        }
        if (z) {
            cVar.dismiss();
        }
    }

    public final void I0(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        int i2;
        LinearLayout linearLayout;
        if (z && (linearLayout = this.P) != null) {
            this.g.removeView(linearLayout);
        } else if (this.P != null) {
            return;
        }
        View view = this.Q;
        if (view != null) {
            z2 = view.isSelected();
            z3 = this.Q.isEnabled();
        } else {
            z2 = false;
            z3 = false;
        }
        if (this.q0 == null) {
            xl6 xl6 = new xl6(this);
            this.q0 = xl6;
            this.g.addOnLayoutChangeListener(xl6);
        }
        if (this.g0) {
            i = R$layout.picture3d_editor_privacy_mosaic_layout_landscape;
        } else {
            i = R$layout.picture3d_editor_privacy_mosaic_layout;
        }
        LinearLayout linearLayout2 = (LinearLayout) this.e.inflate(i, (ViewGroup) this.g, false);
        this.P = linearLayout2;
        this.g.addView(linearLayout2);
        int B0 = B0();
        int itemSpacing = this.o.getItemSpacing();
        if (this.g0) {
            i2 = this.o.getItemHeight();
        } else {
            i2 = this.o.getItemWidth();
        }
        N0(i2 + itemSpacing + B0);
        View findViewById = this.P.findViewById(R$id.privacy_mosaic_view);
        this.Q = findViewById;
        if (z3) {
            findViewById.setSelected(z2);
        } else {
            findViewById.setEnabled(false);
        }
        xs7 xs7 = new xs7(this.Q, 0);
        int dimensionPixelSize = this.q.getDimensionPixelSize(R$dimen.picture3d_privacy_mosaic_icon_animation_size);
        xs7.i = dimensionPixelSize;
        xs7.h = dimensionPixelSize;
        bt7.d(xs7, this.Q);
        this.Q.setOnClickListener(new hof(this, 2));
    }

    public final void J0() {
        RelativeLayout relativeLayout = this.a0;
        if (relativeLayout != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.topMargin = 0;
            layoutParams.setMarginStart(0);
            this.a0.requestLayout();
        }
        if (this.o != null) {
            K0();
        }
    }

    public final void K0() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.o.getLayoutParams();
        if (this.g0) {
            layoutParams.addRule(15);
        } else {
            layoutParams.addRule(14);
        }
    }

    public final void L0(int i) {
        MosaicEntry.Pattern pattern;
        if (this.R) {
            this.b0 = (MosaicEntry.Pattern) this.U.get(Integer.valueOf(i));
        } else {
            this.b0 = (MosaicEntry.Pattern) this.T.get(Integer.valueOf(i));
        }
        e eVar = this.V;
        if (eVar != null && (pattern = this.b0) != null) {
            q6d.c cVar = (q6d.c) eVar;
            synchronized (q6d.this) {
                q6d q6d = q6d.this;
                if (q6d.D != pattern) {
                    q6d.D = pattern;
                    if (q6d.i0.R && q6d.X != pattern) {
                        q6d.X = pattern;
                        if (q6d.A.size() > 0) {
                            q6d.this.j0(pattern, true);
                        }
                    }
                }
            }
        }
    }

    public final void M0(int i) {
        Drawable drawable = ResourcesCompat.getDrawable(this.q, R$drawable.picture3d_editor_ic_download, null);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        this.d.r0().runOnUiThread(new bm6(i, 0, this, drawable));
    }

    public final void N0(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.P.getLayoutParams();
        int i2 = i / 2;
        boolean z = this.g0;
        int i3 = this.X;
        if (z) {
            layoutParams.topMargin = Math.max(i2 - (i3 / 2), this.Z);
        } else {
            layoutParams.setMarginStart(Math.max(i2 - (i3 / 2), this.Y));
        }
        this.P.requestLayout();
    }

    public final void O0() {
        this.k0 = 8388659;
        boolean z = this.g0;
        int i = this.D;
        if (z) {
            if (this.g.getHeight() < kw6.m()) {
                int height = this.g.getHeight();
                vrf.l.getClass();
                this.j0 = (height - (vrf.o * 2)) - kw6.e();
            } else {
                int height2 = this.g.getHeight();
                vrf.l.getClass();
                this.j0 = height2 - (vrf.o * 2);
            }
            this.i0 = i;
        } else {
            if (ResourceUtils.e(this.c)) {
                this.k0 = 8388661;
            }
            if (this.g.getWidth() < kw6.m()) {
                int width = this.g.getWidth();
                vrf.l.getClass();
                this.i0 = (width - (vrf.p * 2)) - kw6.e();
            } else {
                int width2 = this.g.getWidth();
                vrf.l.getClass();
                this.i0 = width2 - (vrf.p * 2);
            }
            this.j0 = i;
        }
        this.h0.setWidth(this.i0);
        this.h0.setHeight(this.j0);
    }

    public final boolean P0() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.P.getLayoutParams();
        if (this.g0) {
            if (layoutParams.topMargin > this.Z) {
                return true;
            }
            return false;
        } else if (layoutParams.getMarginStart() > this.Y) {
            return true;
        } else {
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_editor_text_mosaic;
    }

    public final void Q0() {
        int i;
        int i2;
        zd6 zd6 = this.p;
        if (zd6 != null && this.h0 != null) {
            View decorView = zd6.d.r0().getWindow().getDecorView();
            O0();
            if (this.g0) {
                if (this.g.getHeight() < kw6.m()) {
                    vrf.l.getClass();
                    i = kw6.e() + vrf.o;
                } else {
                    vrf.l.getClass();
                    i = vrf.o;
                }
                int[] iArr = new int[2];
                this.o.getLocationInWindow(iArr);
                i2 = (iArr[0] - this.i0) - this.m0;
            } else {
                i2 = (this.g.getWidth() - this.i0) / 2;
                int[] iArr2 = new int[2];
                this.o.getLocationInWindow(iArr2);
                i = (iArr2[1] - this.j0) - this.n0;
            }
            this.h0.showAtLocation(decorView, this.k0, i2, i);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        if (this.S) {
            return R$dimen.picture3d_auto_mosaic_container_bar_height;
        }
        return R$dimen.picture3d_mosaic_container_bar_height;
    }

    public final void R0(int i, int i2, boolean z, IntConsumer intConsumer, am6 am6) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        int i3 = 0;
        ofInt.addUpdateListener(new cm6(0, ofInt, intConsumer));
        this.F.setClickable(false);
        this.G.setClickable(false);
        ofInt.addListener(new hm6(this, am6));
        ofInt.setDuration(300L);
        COUIEaseInterpolator cOUIEaseInterpolator = new COUIEaseInterpolator();
        ofInt.setInterpolator(cOUIEaseInterpolator);
        ofInt.start();
        if (z) {
            i3 = 100;
        }
        ld6.c(this.P, z, i3, 200, cOUIEaseInterpolator, new ld6.b(z) { // from class: com.oplus.aiunit.vision.dm6
            public final /* synthetic */ boolean b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.ld6.b
            public final void onAnimationEnd() {
                fm6 fm6 = fm6.this;
                if (!this.b) {
                    fm6.P.setVisibility(8);
                } else {
                    fm6.getClass();
                }
            }
        });
        this.f0 = ofInt;
    }

    public final void S0(COUILoadingButton cOUILoadingButton, boolean z) {
        int i = R$color.picture3d_mosaic_auto_mosaic_normal_background_color;
        Context context = this.c;
        int color = context.getColor(i);
        int color2 = context.getColor(R$color.picture3d_mosaic_selected_icon_background_color);
        if (z) {
            new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
            if (!(cOUILoadingButton == null || color2 == 0)) {
                cOUILoadingButton.setDrawableColor(color2);
            }
        } else {
            new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
            if (!(cOUILoadingButton == null || color == 0)) {
                cOUILoadingButton.setDrawableColor(color);
            }
        }
        cOUILoadingButton.invalidate();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(@NonNull AppUiResponder.b bVar) {
        if (this.S) {
            if (kw6.t(bVar)) {
                return R$layout.picture3d_editor_auto_mosaic_toolbar_landscape;
            }
            return R$layout.picture3d_editor_auto_mosaic_toolbar;
        } else if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_mosaic_toolbar_landscape;
        } else {
            return R$layout.picture3d_editor_mosaic_toolbar;
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(@NonNull BaseActivity baseActivity, int i, @NonNull pd6 pd6) {
        boolean z;
        super.b0(baseActivity, i, pd6);
        boolean t = kw6.t(pd6.f8441a);
        if (t != this.g0) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = t;
        int i2 = kw6.i(pd6.f8441a);
        if (!this.R) {
            J0();
        }
        if (this.g != null) {
            if (this.P != null && this.R) {
                I0(z);
            }
            if (this.H != null) {
                F0();
            }
            this.g0 = t;
            EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(R$id.auto_mosaic_pattern_horizontal_list);
            if (editorLinearListView != null) {
                editorLinearListView.setOrientation(i2);
            }
            c cVar = this.h0;
            if (cVar != null) {
                cVar.b.setOrientation(i2);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00d7  */
    @Override // com.oplus.aiunit.vision.pe6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e0() {
        /*
        // Method dump skipped, instructions count: 440
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fm6.e0():void");
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void f0(boolean z) {
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        super.f0(z);
        ScannerLineView scannerLineView = this.o0;
        if (scannerLineView != null && (z2 = scannerLineView.j) && z2) {
            ValueAnimator valueAnimator2 = scannerLineView.e;
            if (valueAnimator2 == null || valueAnimator2.isPaused()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3 && (valueAnimator = scannerLineView.e) != null) {
                valueAnimator.pause();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0016, code lost:
        if (r0.isPaused() == true) goto L_0x001a;
     */
    @Override // com.oplus.aiunit.vision.pe6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m0(boolean r3) {
        /*
            r2 = this;
            super.m0(r3)
            com.oplus.gallery.pictureeditorpage.widget.ScannerLineView r3 = r2.o0
            if (r3 == 0) goto L_0x0023
            boolean r0 = r3.j
            if (r0 == 0) goto L_0x0023
            if (r0 == 0) goto L_0x0023
            android.animation.ValueAnimator r0 = r3.e
            if (r0 == 0) goto L_0x0019
            boolean r0 = r0.isPaused()
            r1 = 1
            if (r0 != r1) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r1 = 0
        L_0x001a:
            if (r1 == 0) goto L_0x0023
            android.animation.ValueAnimator r3 = r3.e
            if (r3 == 0) goto L_0x0023
            r3.resume()
        L_0x0023:
            boolean r3 = r2.R
            if (r3 != 0) goto L_0x002a
            r2.J0()
        L_0x002a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fm6.m0(boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0075  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z0() {
        /*
            r8 = this;
            boolean r0 = r8.R
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            r0 = 1
            r8.R = r0
            com.oplus.aiunit.vision.fm6$d r1 = r8.W
            if (r1 == 0) goto L_0x0011
            com.oplus.aiunit.vision.q6d$b r1 = (com.oplus.aiunit.vision.q6d.b) r1
            r1.a(r0)
        L_0x0011:
            r8.G0()
            com.oplus.aiunit.vision.fm6$d r0 = r8.W
            r1 = 0
            if (r0 == 0) goto L_0x001e
            com.oplus.aiunit.vision.q6d$b r0 = (com.oplus.aiunit.vision.q6d.b) r0
            r0.a(r1)
        L_0x001e:
            r8.H0()
            android.widget.LinearLayout r0 = r8.P
            if (r0 == 0) goto L_0x0029
            r0.setVisibility(r1)
            goto L_0x0032
        L_0x0029:
            android.content.Context r0 = r8.c
            boolean r0 = com.oplus.aiunit.vision.vrf.a(r0)
            r8.I0(r0)
        L_0x0032:
            android.widget.RelativeLayout r0 = r8.a0
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r0 = (android.widget.RelativeLayout.LayoutParams) r0
            int r1 = r8.B0()
            int r3 = r1 / 2
            boolean r1 = r8.P0()
            android.widget.LinearLayout r2 = r8.P
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r2 = (android.widget.RelativeLayout.LayoutParams) r2
            if (r1 == 0) goto L_0x005e
            boolean r1 = r8.g0
            int r4 = r8.X
            if (r1 == 0) goto L_0x0058
            int r1 = r2.topMargin
            int r4 = r4 + r1
            goto L_0x0063
        L_0x0058:
            int r1 = r2.getMarginStart()
            int r1 = r1 + r4
            goto L_0x0062
        L_0x005e:
            int r1 = r8.C0()
        L_0x0062:
            r4 = r1
        L_0x0063:
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r1 = r8.o
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r1 = (android.widget.RelativeLayout.LayoutParams) r1
            boolean r2 = r8.g0
            if (r2 == 0) goto L_0x0075
            r2 = 15
            r1.removeRule(r2)
            goto L_0x007a
        L_0x0075:
            r2 = 14
            r1.removeRule(r2)
        L_0x007a:
            com.oplus.aiunit.vision.zl6 r6 = new com.oplus.aiunit.vision.zl6
            r6.<init>(r0)
            com.oplus.aiunit.vision.am6 r7 = new com.oplus.aiunit.vision.am6
            r7.<init>(r4, r0, r8)
            r5 = 1
            r2 = r8
            r2.R0(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fm6.z0():void");
    }
}
