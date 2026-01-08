package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.vision.vrf;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoUIController$initTabView$1;
import com.oplus.gallery.pictureeditorpage.gl.widget.GLSplitMenu;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorAiIDPhotoUIController.kt */
@SourceDebugExtension({"SMAP\nEditorAiIDPhotoUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorAiIDPhotoUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/EditorAiIDPhotoUIController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,833:1\n1#2:834\n1855#3,2:835\n*S KotlinDebug\n*F\n+ 1 EditorAiIDPhotoUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/EditorAiIDPhotoUIController\n*L\n356#1:835,2\n*E\n"})
/* loaded from: classes10.dex */
public final class uc6 extends zm6 {
    public boolean C;
    public boolean D;
    public boolean E;
    public er4 F;
    public a G;
    public ViewGroup H;
    public View O;
    public AnimationDrawable P;
    public EditorAiIDPhotoUIController$initTabView$1 Q;
    public ArrayList R;
    public rug S;
    public COUIToolTips T;
    public ImageView U;
    public AnimatorSet V;
    public AnimatorSet W;
    public AnimatorSet X;
    public Integer Z;
    public xz1 e0;
    public boolean Y = true;
    public final Lazy a0 = LazyKt.lazy(new yc6(this));
    public final Lazy b0 = LazyKt.lazy(new xc6(this));
    public final AtomicBoolean c0 = new AtomicBoolean(true);
    public final ArrayList d0 = new ArrayList();

    /* compiled from: EditorAiIDPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a();

        void l(boolean z);
    }

    /* compiled from: EditorAiIDPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isAnim;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$isAnim = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hideLoadingView] isAnim=" + this.$isAnim;
        }
    }

    /* compiled from: EditorAiIDPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $dialogType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$dialogType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showDialog] dialogType=" + this.$dialogType;
        }
    }

    public uc6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000e, code lost:
        if (r0.f() == true) goto L_0x0012;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A0(int r5, int r6, int r7, int r8) {
        /*
            r4 = this;
            boolean r0 = r4.C
            if (r0 != 0) goto L_0x004a
            com.oplus.aiunit.vision.er4 r0 = r4.F
            r1 = 0
            if (r0 == 0) goto L_0x0011
            boolean r0 = r0.f()
            r2 = 1
            if (r0 != r2) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r2 = r1
        L_0x0012:
            if (r2 != 0) goto L_0x004a
            boolean r0 = r4.D0()
            if (r0 == 0) goto L_0x001b
            goto L_0x004a
        L_0x001b:
            com.oplus.aiunit.vision.er4$a r0 = new com.oplus.aiunit.vision.er4$a
            android.content.Context r2 = r4.c
            java.lang.String r3 = "mContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r0.<init>(r2)
            r0.e(r1)
            r0.i(r6)
            if (r8 == 0) goto L_0x0037
            com.oplus.aiunit.vision.sc6 r6 = new com.oplus.aiunit.vision.sc6
            r6.<init>(r5)
            r0.n(r8, r6)
        L_0x0037:
            if (r7 == 0) goto L_0x0041
            com.oplus.aiunit.vision.tc6 r6 = new com.oplus.aiunit.vision.tc6
            r6.<init>(r5)
            r0.p(r7, r6)
        L_0x0041:
            com.oplus.aiunit.vision.er4 r5 = r0.a()
            r5.k()
            r4.F = r5
        L_0x004a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uc6.A0(int, int, int, int):void");
    }

    public final void B0(boolean z) {
        kg8.c("EditorAiIdPhotoUIController", 3, new b(z));
        ViewGroup viewGroup = this.H;
        if (viewGroup == null) {
            return;
        }
        if (z) {
            kg8.c("EditorAiIdPhotoUIController", 3, bd6.INSTANCE);
            ArrayList arrayList = new ArrayList();
            arrayList.add(ld6.b(this.H, false, Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f), 0));
            arrayList.add(ld6.b(this.O, false, Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f), 0));
            arrayList.add(ld6.a(this.o, 0.3f, Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f)));
            this.X = ld6.e(arrayList, new ar7(this));
            return;
        }
        viewGroup.setVisibility(4);
        AnimationDrawable animationDrawable = this.P;
        if (animationDrawable != null) {
            if (!animationDrawable.isRunning()) {
                animationDrawable = null;
            }
            if (animationDrawable != null) {
                animationDrawable.stop();
            }
        }
    }

    public final void C0() {
        COUIToolTips cOUIToolTips;
        COUIToolTips cOUIToolTips2 = this.T;
        boolean z = false;
        if (cOUIToolTips2 != null && cOUIToolTips2.isShowing()) {
            z = true;
        }
        if (z && (cOUIToolTips = this.T) != null) {
            cOUIToolTips.dismiss();
        }
    }

    public final boolean D0() {
        Context context = this.c;
        if (!(context instanceof Activity)) {
            return false;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        if (!((Activity) context).isFinishing()) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (!((Activity) context).isDestroyed()) {
                return false;
            }
        }
        return true;
    }

    public final boolean E0() {
        rc6 rc6;
        boolean z;
        zd6 zd6 = this.p;
        if (zd6 instanceof rc6) {
            rc6 = (rc6) zd6;
        } else {
            rc6 = null;
        }
        if (rc6 == null) {
            return false;
        }
        r86 r86 = rc6.b;
        if (r86 == null || !r86.v()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final void F0() {
        EditorCompareButton editorCompareButton = this.l;
        if (editorCompareButton != null) {
            editorCompareButton.setVisible(false);
        }
        ImageView imageView = this.U;
        if (imageView != null) {
            imageView.setEnabled(false);
        }
        EditorLinearListView editorLinearListView = this.o;
        if (editorLinearListView != null) {
            editorLinearListView.setEnabled(false);
        }
        H0(350);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        StringBuilder sb = new StringBuilder("[destroyView]hasModified->");
        sb.append(this.E);
        sb.append(",mIsDestory->");
        al2.b(sb, this.C, "EditorAiIdPhotoUIController", 3);
        if (this.C || this.E || E0()) {
            this.C = true;
            super.G();
            pe6.k0(this.H);
            B0(false);
            this.l.setVisible(false);
            i0(this.O, false);
            i0(this.U, false);
            er4 er4 = this.F;
            if (er4 != null) {
                if (!er4.f()) {
                    er4 = null;
                }
                if (er4 != null) {
                    er4.a();
                }
            }
            C0();
            AnimationDrawable animationDrawable = this.P;
            if (animationDrawable != null) {
                animationDrawable.stop();
            }
            AnimatorSet animatorSet = this.V;
            if (animatorSet != null) {
                if (animatorSet.isRunning()) {
                    animatorSet.cancel();
                }
                animatorSet.removeAllListeners();
            }
            AnimatorSet animatorSet2 = this.W;
            if (animatorSet2 != null) {
                if (animatorSet2.isRunning()) {
                    animatorSet2.cancel();
                }
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.X;
            if (animatorSet3 != null) {
                if (animatorSet3.isRunning()) {
                    animatorSet3.cancel();
                }
                animatorSet3.removeAllListeners();
                return;
            }
            return;
        }
        ImageView imageView = this.U;
        if (imageView != null) {
            imageView.setEnabled(false);
        }
        kg8.c("EditorAiIdPhotoUIController", 3, ad6.INSTANCE);
        ArrayList arrayList = new ArrayList();
        ImageView imageView2 = this.U;
        if (imageView2 != null) {
            arrayList.add(ld6.b(imageView2, false, Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f), 0));
        }
        arrayList.add(ld6.b(this.H, false, 250, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f), 0));
        arrayList.add(ld6.b(this.O, false, Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f), 0));
        this.W = ld6.e(arrayList, new nf5(this));
        H0(Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0018, code lost:
        if ((!r0.isEmpty()) == true) goto L_0x001c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void G0(boolean r6) {
        /*
            r5 = this;
            com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoUIController$initTabView$1 r0 = r5.Q
            r1 = 0
            java.lang.String r2 = "menuAdapter"
            if (r0 != 0) goto L_0x000b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r1
        L_0x000b:
            java.util.List<T extends com.oplus.aiunit.vision.fy1> r0 = r0.c
            if (r0 == 0) goto L_0x001b
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            r4 = 1
            r3 = r3 ^ r4
            if (r3 != r4) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r4 = 0
        L_0x001c:
            if (r4 == 0) goto L_0x0050
            java.util.Iterator r0 = r0.iterator()
        L_0x0022:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0050
            java.lang.Object r3 = r0.next()
            com.oplus.aiunit.vision.sl6 r3 = (com.oplus.aiunit.vision.sl6) r3
            r3.setEnable(r6)
            if (r6 == 0) goto L_0x0040
            kotlin.Lazy r4 = r5.a0
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            goto L_0x004c
        L_0x0040:
            kotlin.Lazy r4 = r5.b0
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
        L_0x004c:
            r3.setTextColor(r4)
            goto L_0x0022
        L_0x0050:
            com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoUIController$initTabView$1 r5 = r5.Q
            if (r5 != 0) goto L_0x0058
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            goto L_0x0059
        L_0x0058:
            r1 = r5
        L_0x0059:
            r1.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uc6.G0(boolean):void");
    }

    public final void H0(int i) {
        BaseActivity r0;
        int i2;
        oma F0;
        GLSplitMenu b2;
        zaa V0;
        com.oplus.gallery.pictureeditorpage.gl.widget.a e;
        q8h q8h = this.d;
        if (!(q8h == null || (V0 = q8h.V0()) == null || (e = V0.e()) == null)) {
            e.K(0);
            e.f0(i, 0);
        }
        if (!(q8h == null || (F0 = q8h.F0()) == null || (b2 = F0.b()) == null)) {
            b2.K(0);
            b2.U(i, 0);
        }
        if (q8h != null && (r0 = q8h.r0()) != null) {
            SystemBarController.Impl impl = r0.f13991a.f14016a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "getNaviBarColor");
            Window window = systemBarController.f14020a;
            if (window == null) {
                i2 = 0;
            } else {
                i2 = window.getNavigationBarColor();
            }
            this.Z = Integer.valueOf(i2);
            r0.y(0);
        }
    }

    public final void I0(int i) {
        oma F0;
        GLSplitMenu b2;
        zaa V0;
        com.oplus.gallery.pictureeditorpage.gl.widget.a e;
        if (i == 1) {
            ViewGroup viewGroup = this.H;
            if (viewGroup != null) {
                AnimationDrawable animationDrawable = this.P;
                if (animationDrawable != null) {
                    animationDrawable.start();
                }
                if (viewGroup.getVisibility() != 0) {
                    viewGroup.setVisibility(0);
                    if (this.Y) {
                        kg8.c("EditorAiIdPhotoUIController", 3, zc6.INSTANCE);
                        q8h q8h = this.d;
                        if (!(q8h == null || (V0 = q8h.V0()) == null || (e = V0.e()) == null || e.r() != 0)) {
                            e.e0();
                        }
                        if (!(q8h == null || (F0 = q8h.F0()) == null || (b2 = F0.b()) == null || b2.r() != 0)) {
                            q8h.F0().b().T();
                        }
                        ArrayList arrayList = new ArrayList();
                        ImageView imageView = this.U;
                        if (imageView != null) {
                            ObjectAnimator b3 = ld6.b(imageView, true, Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f), 0);
                            b3.setStartDelay(200);
                            arrayList.add(b3);
                        }
                        arrayList.add(ld6.b(this.H, true, Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f), 0));
                        arrayList.add(ld6.b(this.g, true, Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f), 0));
                        if (!E0()) {
                            arrayList.add(ld6.a(this.O, 0.2f, 250, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f)));
                        }
                        this.V = ld6.e(arrayList, new xle(this));
                        this.Y = false;
                    }
                }
            }
            a aVar = this.G;
            if (aVar != null) {
                aVar.l(false);
            }
            G0(false);
        } else if (i == 2) {
            B0(true);
            a aVar2 = this.G;
            if (aVar2 != null) {
                aVar2.l(true);
            }
            G0(true);
            ImageView imageView2 = this.U;
            if (imageView2 != null) {
                imageView2.setEnabled(true);
                imageView2.setVisibility(0);
                if (!imageView2.hasOnClickListeners()) {
                    imageView2.setOnClickListener(new ppg(this, 1));
                }
            }
        }
    }

    public final void J0() {
        ViewGroup.LayoutParams layoutParams;
        int i;
        ImageView imageView = this.U;
        RelativeLayout.LayoutParams layoutParams2 = null;
        if (imageView != null) {
            layoutParams = imageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        }
        if (layoutParams2 != null) {
            Context context = this.c;
            Resources resources = context.getResources();
            vrf.b bVar = vrf.l;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            bVar.getClass();
            if (vrf.b.c(context)) {
                i = R$dimen.picture3d_editor_aiidphoto_tips_margin_right_landscape;
            } else {
                i = R$dimen.picture3d_editor_aiidphoto_tips_margin_right;
            }
            layoutParams2.rightMargin = resources.getDimensionPixelOffset(i);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        return R$dimen.picture3d_preview_container_bar_height;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        return R$dimen.picture3d_editor_toolbar_width_landscape_default;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        J0();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        ViewGroup viewGroup;
        ImageView imageView;
        Drawable drawable;
        AnimationDrawable animationDrawable;
        List list;
        this.e.inflate(R$layout.picture3d_ai_id_photo_loading_layout, (ViewGroup) this.i, true);
        RelativeLayout relativeLayout = this.i;
        EditorAiIDPhotoUIController$initTabView$1 editorAiIDPhotoUIController$initTabView$1 = null;
        if (relativeLayout == null || (viewGroup = (ViewGroup) relativeLayout.findViewById(R$id.idphoto_loading_layout)) == null) {
            viewGroup = null;
        } else {
            viewGroup.setVisibility(4);
        }
        this.H = viewGroup;
        if (viewGroup != null) {
            imageView = (ImageView) viewGroup.findViewById(R$id.loading_gif);
        } else {
            imageView = null;
        }
        if (imageView != null) {
            drawable = imageView.getDrawable();
        } else {
            drawable = null;
        }
        if (drawable instanceof AnimationDrawable) {
            animationDrawable = (AnimationDrawable) drawable;
        } else {
            animationDrawable = null;
        }
        this.P = animationDrawable;
        Context context = this.c;
        View view = new View(context);
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        view.setBackgroundColor(view.getResources().getColor(R$color.picture3d_editor_background_editable, null));
        x(view, false, false);
        this.O = view;
        ImageView imageView2 = new ImageView(context);
        imageView2.setId(R$id.picture3d_ai_id_photo_tips);
        imageView2.setImageResource(R$drawable.picture3d_aiidphoto_edit_tips_selector);
        Resources resources = imageView2.getResources();
        int i = R$dimen.pciture3d_editor_menu_popu_tips_size;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(resources.getDimensionPixelOffset(i), imageView2.getResources().getDimensionPixelOffset(i));
        int i2 = R$id.default_preview_area;
        layoutParams.addRule(6, i2);
        layoutParams.addRule(7, i2);
        imageView2.setLayoutParams(layoutParams);
        imageView2.setEnabled(false);
        imageView2.setForceDarkAllowed(false);
        x(imageView2, false, true);
        this.U = imageView2;
        J0();
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(R$id.preview_horizontal_list);
        this.o = editorLinearListView;
        if (editorLinearListView != null) {
            editorLinearListView.setOverScrollEnable(false);
        }
        this.R = kw6.p(context, R$array.picture3d_editor_array_aiidphoto_state_id_array, R$array.picture3d_editor_array_aiidphoto_state_icon_array, R$array.picture3d_editor_array_aiidphoto_state_text_array, 0);
        if (!bq4.e("feature_is_support_beauty_entrance", false, 6)) {
            ArrayList arrayList = this.R;
            if (arrayList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
                arrayList = null;
            }
            list = CollectionsKt.toMutableList((Collection) arrayList);
            list.remove(1);
        } else {
            list = this.R;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
                list = null;
            }
        }
        EditorAiIDPhotoUIController$initTabView$1 editorAiIDPhotoUIController$initTabView$12 = new EditorAiIDPhotoUIController$initTabView$1(context, list);
        this.Q = editorAiIDPhotoUIController$initTabView$12;
        editorAiIDPhotoUIController$initTabView$12.f = new wc6(this);
        EditorLinearListView editorLinearListView2 = this.o;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setAdapter(editorAiIDPhotoUIController$initTabView$12);
        }
        EditorAiIDPhotoUIController$initTabView$1 editorAiIDPhotoUIController$initTabView$13 = this.Q;
        if (editorAiIDPhotoUIController$initTabView$13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
        } else {
            editorAiIDPhotoUIController$initTabView$1 = editorAiIDPhotoUIController$initTabView$13;
        }
        xz1 xz1 = new xz1(editorAiIDPhotoUIController$initTabView$1, R$id.picture3d_editor_id_aiidphoto_tab_beauty);
        ArrayList arrayList2 = this.d0;
        arrayList2.add(xz1);
        this.e0 = xz1;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((bxc) it.next()).d();
        }
        EditorBottomActionBar editorBottomActionBar = this.k;
        if (editorBottomActionBar != null) {
            editorBottomActionBar.h(context.getString(R$string.picture3d_button_save));
        }
        I0(1);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void f0(boolean z) {
        if (!this.D) {
            super.f0(z);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void q0(int i) {
        int i2;
        int i3;
        int i4;
        kg8.c("EditorAiIdPhotoUIController", 3, new c(i));
        B0(false);
        if (i == 3) {
            A0(3, R$string.picture3d_photo_editor_repair_dialog_network_cancel_title, R$string.picture3d_aiidphoto_dialog_btn_retry, R$string.picture3d_aiidphoto_cancel);
        } else if (i == 7) {
            int i5 = R$string.picture3d_aiidphoto_dialog_detect_no_face_title;
            if (E0()) {
                i2 = R$string.picture3d_aiidphoto_dialog_btn_reshoot;
            } else {
                i2 = com.oplus.gallery.basebiz.R$string.base_statement_quit;
            }
            A0(7, i5, 0, i2);
        } else if (i == 8) {
            int i6 = R$string.picture3d_aiidphoto_dialog_detect_multi_face_title;
            if (E0()) {
                i3 = R$string.picture3d_aiidphoto_dialog_btn_reshoot;
            } else {
                i3 = com.oplus.gallery.basebiz.R$string.base_statement_quit;
            }
            A0(8, i6, 0, i3);
        } else if (i != 9) {
            A0(2, R$string.picture3d_aiidphoto_dialog_server_overtime_title, R$string.picture3d_aiidphoto_dialog_btn_retry, R$string.picture3d_aiidphoto_cancel);
        } else {
            int i7 = R$string.picture3d_aiidphoto_dialog_nonconformance_shooting_title;
            if (E0()) {
                i4 = R$string.picture3d_aiidphoto_dialog_btn_reshoot;
            } else {
                i4 = com.oplus.gallery.basebiz.R$string.base_statement_quit;
            }
            A0(9, i7, 0, i4);
        }
    }

    @Override // com.oplus.aiunit.vision.zm6
    public final EditorLinearListView z0() {
        return this.o;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void u0(boolean z) {
    }
}
