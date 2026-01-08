package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.bottomnavigation.COUINavigationItemView;
import com.coui.appcompat.bottomnavigation.COUINavigationMenuView;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.MagnifierView;
import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.ui.UILog;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.gl.widget.a;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import com.oplus.supertext.core.view.ExtractionIconView;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: EditorSuperTextUIController.kt */
@SourceDebugExtension({"SMAP\nEditorSuperTextUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSuperTextUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/recognize/EditorSuperTextUIController\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,453:1\n260#2:454\n1#3:455\n*S KotlinDebug\n*F\n+ 1 EditorSuperTextUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/recognize/EditorSuperTextUIController\n*L\n177#1:454\n*E\n"})
/* loaded from: classes10.dex */
public final class qt6 extends ie6 implements View.OnClickListener, NavigationBarView.OnItemSelectedListener {
    public COUINavigationView F;
    public COUINavigationMenuView G;
    public View H;
    public ImageView O;
    public boolean P;
    public final pt6 Q = new pt6(this);
    public int R = 1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qt6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
    }

    public static boolean C0(AppUiResponder.b bVar) {
        Rect rect = ogj.f8043a;
        if (ogj.q(bVar.f14055a.f14056a.intValue()) < 600 || ogj.q(bVar.f14055a.f14056a.intValue()) > 360) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void A() {
        COUINavigationView cOUINavigationView;
        View view;
        int i;
        int i2;
        COUINavigationMenuView cOUINavigationMenuView;
        View view2;
        ImageView imageView;
        super.A();
        ViewGroup viewGroup = this.f;
        SurfaceView surfaceView = null;
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.picture3d_super_text_selection, (ViewGroup) null, false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) inflate;
        viewGroup.addView(viewGroup2, 0, new ViewGroup.LayoutParams(-1, -1));
        View inflate2 = this.C.r0().getLayoutInflater().inflate(R$layout.picture3d_editor_super_text_title_bar_layout, this.D, false);
        this.H = inflate2;
        viewGroup.addView(inflate2);
        View view3 = this.H;
        if (view3 != null) {
            view3.bringToFront();
        }
        View view4 = this.H;
        if (!(view4 == null || (imageView = (ImageView) view4.findViewById(R$id.iv_close)) == null)) {
            imageView.setOnClickListener(this);
            this.O = imageView;
            g5j.f(imageView);
        }
        ld6.d(this.O, true, 300, null);
        ld6.d(this.k, true, 300, null);
        EditorBottomActionBar editorBottomActionBar = this.k;
        if (editorBottomActionBar != null) {
            cOUINavigationView = (COUINavigationView) editorBottomActionBar.findViewById(R$id.editor_id_menu);
        } else {
            cOUINavigationView = null;
        }
        this.F = cOUINavigationView;
        if (cOUINavigationView != null) {
            view = cOUINavigationView.getDividerView();
        } else {
            view = null;
        }
        if (view != null) {
            view.setVisibility(8);
        }
        COUINavigationView cOUINavigationView2 = this.F;
        if (cOUINavigationView2 != null) {
            cOUINavigationView2.setBackgroundColor(0);
        }
        COUINavigationView cOUINavigationView3 = this.F;
        if (cOUINavigationView3 != null) {
            i2 = cOUINavigationView3.getChildCount();
            i = 0;
        } else {
            i2 = 0;
            i = 0;
        }
        while (true) {
            if (i >= i2) {
                cOUINavigationMenuView = null;
                break;
            }
            COUINavigationView cOUINavigationView4 = this.F;
            if (cOUINavigationView4 != null) {
                view2 = cOUINavigationView4.getChildAt(i);
            } else {
                view2 = null;
            }
            if (view2 instanceof COUINavigationMenuView) {
                cOUINavigationMenuView = (COUINavigationMenuView) view2;
            } else {
                cOUINavigationMenuView = null;
            }
            if (cOUINavigationMenuView != null) {
                break;
            }
            i++;
        }
        this.G = cOUINavigationMenuView;
        zd6 zd6 = this.p;
        Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextState");
        jt6 jt6 = (jt6) zd6;
        jt6.getClass();
        Intrinsics.checkNotNullParameter(viewGroup2, "containerView");
        ohl ohl = jt6.O;
        ohl.getClass();
        Intrinsics.checkNotNullParameter(viewGroup2, TtmlNode.RUBY_CONTAINER);
        ExtractionIconView extractionIconView = (ExtractionIconView) viewGroup2.findViewById(R$id.super_text_extraction_view);
        ohl.d = extractionIconView;
        if (extractionIconView != null) {
            extractionIconView.setBorderEnable(false);
            extractionIconView.setUnSelectedColor(extractionIconView.getResources().getColor(R$color.picture3d_super_text_unselected_color, null));
            extractionIconView.setOnClickListener(new lal(ohl, 1));
        }
        SuperTextSelectionLayout superTextSelectionLayout = (SuperTextSelectionLayout) viewGroup2.findViewById(R$id.super_text_selection_layout);
        ohl.e = superTextSelectionLayout;
        if (superTextSelectionLayout != null) {
            superTextSelectionLayout.setInterceptParentMotionCallback(ohl.f);
            superTextSelectionLayout.setNegateNextImmersionChangeCallback(null);
            superTextSelectionLayout.setSingleTapCallback(ohl.g);
            superTextSelectionLayout.setStateChangedCallback(ohl.h);
        }
        ExtractionIconView extractionIconView2 = ohl.d;
        if (extractionIconView2 != null) {
            extractionIconView2.setBackgroundSelected(true);
        }
        jt6.c.v = null;
        a e1 = jt6.d.e1();
        if (e1 instanceof SurfaceView) {
            surfaceView = (SurfaceView) e1;
        }
        if (surfaceView != null) {
            Intrinsics.checkNotNullParameter(surfaceView, "view");
            SuperTextSelectionLayout superTextSelectionLayout2 = ohl.e;
            if (superTextSelectionLayout2 != null) {
                Intrinsics.checkNotNullParameter(surfaceView, "view");
                MagnifierView magnifierView = superTextSelectionLayout2.i;
                magnifierView.o.clear();
                magnifierView.a(surfaceView, false);
                magnifierView.a(superTextSelectionLayout2.h, false);
            }
        }
        SuperTextSelectionLayout superTextSelectionLayout3 = ohl.e;
        if (superTextSelectionLayout3 != null) {
            superTextSelectionLayout3.setDoubleClickEnable(true);
        }
        COUINavigationView cOUINavigationView5 = this.F;
        if (cOUINavigationView5 != null) {
            cOUINavigationView5.setOnItemSelectedListener(new uij(this, 7));
            cOUINavigationView5.addOnLayoutChangeListener(this.Q);
        }
    }

    @Override // com.oplus.aiunit.vision.ie6
    public final View A0() {
        COUINavigationView cOUINavigationView = this.F;
        if (cOUINavigationView != null) {
            return cOUINavigationView.findViewById(R$id.navigation_super_text_convert);
        }
        return null;
    }

    public final void D0(boolean z) {
        View view;
        COUINavigationMenuView cOUINavigationMenuView = this.G;
        if (cOUINavigationMenuView != null) {
            int childCount = cOUINavigationMenuView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                COUINavigationMenuView cOUINavigationMenuView2 = this.G;
                COUINavigationItemView cOUINavigationItemView = null;
                if (cOUINavigationMenuView2 != null) {
                    view = cOUINavigationMenuView2.getChildAt(i);
                } else {
                    view = null;
                }
                if (view instanceof COUINavigationItemView) {
                    cOUINavigationItemView = (COUINavigationItemView) view;
                }
                if (cOUINavigationItemView != null) {
                    cOUINavigationItemView.setClickable(z);
                }
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    public final void E0(boolean z) {
        int i;
        View view;
        COUINavigationMenuView cOUINavigationMenuView = this.G;
        if (cOUINavigationMenuView != null) {
            i = cOUINavigationMenuView.getChildCount();
        } else {
            i = 0;
        }
        for (int i2 = 0; i2 < i; i2++) {
            COUINavigationMenuView cOUINavigationMenuView2 = this.G;
            COUINavigationItemView cOUINavigationItemView = null;
            if (cOUINavigationMenuView2 != null) {
                view = cOUINavigationMenuView2.getChildAt(i2);
            } else {
                view = null;
            }
            if (view instanceof COUINavigationItemView) {
                cOUINavigationItemView = (COUINavigationItemView) view;
            }
            if (cOUINavigationItemView != null) {
                cOUINavigationItemView.setEnabled(z);
            }
        }
    }

    public final boolean F0(boolean z) {
        boolean z2 = this.P;
        if (z == z2) {
            return z2;
        }
        q8h q8h = this.d;
        if (z) {
            View view = this.H;
            if (view != null) {
                view.setVisibility(8);
            }
            this.h.setVisibility(8);
            q8h.r0().t();
            q8h.r0().f13991a.f14016a.a();
        } else {
            View view2 = this.H;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            this.h.setVisibility(0);
            q8h.r0().J();
            SystemBarController.Impl impl = q8h.r0().f13991a.f14016a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "showNaviBar");
            Window window = systemBarController.f14020a;
            if (window != null) {
                UILog.b(systemBarController.c, "showNaviBar. ");
                WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
                if (insetsController != null) {
                    insetsController.show(WindowInsetsCompat.Type.navigationBars());
                }
            }
        }
        q8h.r0().f13991a.f14016a.b.d(2);
        this.P = z;
        return z;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        super.G();
        ImageView imageView = this.O;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        COUINavigationView cOUINavigationView = this.F;
        if (cOUINavigationView != null) {
            cOUINavigationView.setOnNavigationItemSelectedListener(null);
            cOUINavigationView.removeOnLayoutChangeListener(this.Q);
        }
    }

    public final void G0() {
        int i;
        ViewGroup.LayoutParams layoutParams;
        q8h q8h = this.d;
        int i1 = q8h.r0().i1(true);
        int dimensionPixelSize = this.C.getResources().getDimensionPixelSize(R$dimen.picture3d_super_text_icon_margin_bottom);
        zd6 zd6 = this.p;
        Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextState");
        jt6 jt6 = (jt6) zd6;
        int i2 = i1 + dimensionPixelSize;
        BaseActivity r0 = q8h.r0();
        if (ResourceUtils.e(r0)) {
            i = r0.O0(true);
        } else {
            i = r0.k1(true);
        }
        int dimensionPixelSize2 = r0.getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.picture3d_super_text_icon_margin) + i;
        ohl ohl = jt6.O;
        ExtractionIconView extractionIconView = ohl.d;
        RelativeLayout.LayoutParams layoutParams2 = null;
        if (extractionIconView != null) {
            layoutParams = extractionIconView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        }
        if (layoutParams2 == null) {
            return;
        }
        if (layoutParams2.bottomMargin != i2 || layoutParams2.getMarginEnd() != dimensionPixelSize2) {
            layoutParams2.bottomMargin = i2;
            layoutParams2.setMarginEnd(dimensionPixelSize2);
            ExtractionIconView extractionIconView2 = ohl.d;
            if (extractionIconView2 != null) {
                extractionIconView2.requestLayout();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zm6, com.oplus.aiunit.vision.pe6
    public final int N() {
        return R$layout.picture3d_editor_menu_bottom_action_bar_layout;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        return R$dimen.picture3d_editor_toolbar_width_landscape;
    }

    @Override // com.oplus.aiunit.vision.zm6, com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return 0;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void V() {
        kg8.e("EditorSuperTextUIController", "hideDialog: dost not contain this which:2", null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x018d  */
    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b0(com.oplus.gallery.basebiz.uikit.activity.BaseActivity r12, int r13, com.oplus.aiunit.vision.pd6 r14) {
        /*
        // Method dump skipped, instructions count: 414
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qt6.b0(com.oplus.gallery.basebiz.uikit.activity.BaseActivity, int, com.oplus.aiunit.vision.pd6):void");
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void m0(boolean z) {
        super.m0(z);
        if (!this.P) {
            q8h q8h = this.d;
            if (!C0(q8h.r0().k())) {
                q8h.r0().J();
            }
            View view = this.H;
            if (view != null) {
                view.setVisibility(0);
            }
            this.h.setVisibility(0);
        }
        ControlledRelativeLayout controlledRelativeLayout = this.h;
        if (controlledRelativeLayout != null) {
            controlledRelativeLayout.setBackgroundResource(R$color.picture3d_super_text_menu_bar_color);
        }
        this.g.setBackgroundResource(com.oplus.gallery.basebiz.R$color.common_transparent);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        int i = R$id.iv_close;
        if (num != null && num.intValue() == i) {
            this.p.n(null);
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
    public final boolean onNavigationItemSelected(MenuItem menuItem) {
        jt6 jt6;
        qt6 qt6;
        Bitmap bitmap;
        pil pil;
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        int itemId = menuItem.getItemId();
        if (itemId == R$id.navigation_super_text_adjust) {
            zd6 zd6 = this.p;
            if (zd6 instanceof jt6) {
                jt6 = (jt6) zd6;
            } else {
                jt6 = null;
            }
            if (jt6 != null) {
                ljk ljk = jt6.g;
                Intrinsics.checkNotNull(ljk, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.recognize.SuperTextSheet");
                if (((pjl) ljk).a0() != null) {
                    if (jt6.x == null) {
                        ljk ljk2 = jt6.g;
                        Intrinsics.checkNotNull(ljk2, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.recognize.SuperTextSheet");
                        pil a0 = ((pjl) ljk2).a0();
                        if (a0 != null) {
                            pil = new pil(a0.c());
                        } else {
                            pil = null;
                        }
                        jt6.x = pil;
                    }
                    PhotoEditorView photoEditorView = jt6.c;
                    photoEditorView.a0 = null;
                    photoEditorView.T = jt6.e.getColor(R$color.picture3d_editor_background_editable);
                    photoEditorView.t();
                    ohl ohl = jt6.O;
                    ohl.b(false);
                    ohl.a();
                    SuperTextSelectionLayout superTextSelectionLayout = ohl.e;
                    if (superTextSelectionLayout != null) {
                        superTextSelectionLayout.setVisibility(8);
                    }
                    ExtractionIconView extractionIconView = ohl.d;
                    if (extractionIconView != null) {
                        extractionIconView.setIconDisplay(false);
                    }
                    pe6 pe6 = jt6.h;
                    if (pe6 instanceof qt6) {
                        qt6 = (qt6) pe6;
                    } else {
                        qt6 = null;
                    }
                    if (qt6 != null) {
                        qt6.P = false;
                        View view = qt6.H;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        qt6.d.r0().t();
                        ControlledRelativeLayout controlledRelativeLayout = qt6.h;
                        if (controlledRelativeLayout != null) {
                            controlledRelativeLayout.setBackgroundResource(R$color.picture3d_editor_title_bar_background);
                        }
                    }
                    q8h q8h = jt6.d;
                    Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
                    ViewGroup viewGroup = jt6.f;
                    PhotoEditorView photoEditorView2 = jt6.c;
                    Intrinsics.checkNotNullExpressionValue(photoEditorView2, "getEditorView(...)");
                    at6 at6 = new at6(q8h, viewGroup, photoEditorView2);
                    vn6 vn6 = jt6.b.G;
                    if (vn6 != null) {
                        synchronized (vn6) {
                            vn6.i.clear();
                        }
                    }
                    pil pil2 = jt6.x;
                    if (!(pil2 == null || (bitmap = pil2.d.f2823a) == null)) {
                        if (bitmap.isRecycled()) {
                            kg8.K("EditorSuperTextState", "can't set animation texture because bitmap is recycled", null);
                        } else {
                            PhotoEditorView photoEditorView3 = jt6.c;
                            photoEditorView3.g0 = true;
                            photoEditorView3.X();
                            photoEditorView3.b0(new wed(bitmap), false);
                        }
                    }
                    jt6.l(at6);
                    jt6.A = true;
                    jt6.P(true);
                    jt6.O(true);
                }
            }
            kge<Integer> kge = c9h.f2690a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new b9h("adjust", null), 3, null);
        } else if (itemId == R$id.navigation_super_text_convert) {
            B0();
            kge<Integer> kge2 = c9h.f2690a;
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new b9h("converttext", null), 3, null);
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void q0(int i) {
        if (i != 1) {
            sum.a("showDialog: dost not contain this which:", i, "EditorSuperTextUIController", null);
        }
    }

    @Override // com.oplus.aiunit.vision.zm6
    public final EditorLinearListView z0() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
    }
}
