package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.seekbar.COUISectionSeekBar;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bxn;
import com.oplus.aiunit.vision.cxn;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.dxn;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.exn;
import com.oplus.aiunit.vision.fxn;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.gxn;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hl2;
import com.oplus.aiunit.vision.hxn;
import com.oplus.aiunit.vision.jkd;
import com.oplus.aiunit.vision.jxn;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kk2;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.kxn;
import com.oplus.aiunit.vision.lu7;
import com.oplus.aiunit.vision.lxn;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.mxn;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.oxn;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pwn;
import com.oplus.aiunit.vision.qxn;
import com.oplus.aiunit.vision.rde;
import com.oplus.aiunit.vision.rtb;
import com.oplus.aiunit.vision.rwn;
import com.oplus.aiunit.vision.rxn;
import com.oplus.aiunit.vision.swn;
import com.oplus.aiunit.vision.t65;
import com.oplus.aiunit.vision.tpe;
import com.oplus.aiunit.vision.twn;
import com.oplus.aiunit.vision.uij;
import com.oplus.aiunit.vision.uwn;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.vsn;
import com.oplus.aiunit.vision.vwn;
import com.oplus.aiunit.vision.wwn;
import com.oplus.aiunit.vision.xwn;
import com.oplus.aiunit.vision.yt4;
import com.oplus.aiunit.vision.ywn;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zwn;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.watermark.FrameBackgroundColor;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.AnimatorUpdateType;
import com.oplus.gallery.photoeditor.editingvvm.preview.LayoutChaneAnimationType;
import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.adapter.WatermarkPersonalizedEditPictureAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.adapter.WatermarkPersonalizedEditRestrictBgAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.adapter.WatermarkPersonalizedEditTextureAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.bean.BackgroundType;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.bean.Type;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.widget.GridSpacingItemDecoration;
import com.support.dialog.R$style;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: WatermarkPersonalizedEditSection.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0005\t\n\u000b\f\rB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/WatermarkPersonalizedEditSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Landroid/view/View$OnClickListener;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "e", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkPersonalizedEditSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkPersonalizedEditSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/WatermarkPersonalizedEditSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,3119:1\n1#2:3120\n95#3,14:3121\n95#3,14:3135\n350#4:3149\n368#4:3150\n341#4:3151\n359#4:3152\n350#4:3153\n368#4:3154\n1855#5,2:3155\n766#5:3157\n857#5,2:3158\n1855#5,2:3160\n337#6:3162\n337#6:3163\n337#6:3164\n*S KotlinDebug\n*F\n+ 1 WatermarkPersonalizedEditSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/WatermarkPersonalizedEditSection\n*L\n1162#1:3121,14\n1163#1:3135,14\n1615#1:3149\n1615#1:3150\n1619#1:3151\n1619#1:3152\n1624#1:3153\n1624#1:3154\n2134#1:3155,2\n2621#1:3157\n2621#1:3158,2\n2949#1:3160,2\n527#1:3162\n531#1:3163\n534#1:3164\n*E\n"})
/* loaded from: classes10.dex */
public class WatermarkPersonalizedEditSection extends BaseEditingSection implements View.OnClickListener {
    public static final int i1 = R$layout.photo_editor_personalise_layout;
    public static final int j1 = R$layout.photo_editor_personalise_layout_land;
    public static final int k1 = R$layout.photo_editor_personalise_layout_medium;
    public static final doj l1 = new doj(WatermarkPersonalizedEditSection.class);
    public boolean A;
    public View A0;
    public View B;
    public CustomInfoEditDialogHelper B0;
    public ScrollView C;
    public View D;
    public AnimatorSet D0;
    public RelativeLayout E;
    public AnimatorSet E0;
    public RelativeLayout F;
    public AnimatorSet F0;
    public LinearLayout G;
    public AnimatorSet G0;
    public COUIButton H;
    public ObjectAnimator H0;
    public boolean I0;
    public boolean J0;
    public boolean L0;
    public COUIButton O;
    public COUIButton P;
    public COUIButton Q;
    public List<String> Q0;
    public LinearLayout R;
    public boolean R0;
    public COUIButton S;
    public String S0;
    public COUIButton T;
    public final List<Integer> T0;
    public COUIButton U;
    public AppUiResponder.b U0;
    public GridSpacingItemDecoration V0;
    public String W0;
    public final boolean X0;
    public final Lazy Y0;
    public View Z;
    public final Lazy Z0;
    public EditorLinearListView a0;
    public final Lazy a1;
    public WatermarkPersonalizedEditSection$initTextEditLayout$1 b0;
    public final lu7 b1;
    public RelativeLayout c0;
    public com.oplus.gallery.photoeditor.editingvvm.preview.d c1;
    public EditorLinearListView d0;
    public final Lazy d1;
    public WatermarkPersonalizedEditPictureAdapter e0;
    public int e1;
    public RelativeLayout f0;
    @SuppressLint({"NotifyDataSetChanged"})
    public final m f1;
    public TextView g0;
    public final g g1;
    public View h0;
    public final swn h1;
    public EditorLinearListView i0;
    public WatermarkPersonalizedEditSection$initCompositionEditLayout$3 j0;
    public View k0;
    public LinearLayout l0;
    public FrameLayout m0;
    public ImageView n0;
    public FrameLayout o0;
    public ImageView p0;
    public gmd<Unit> q;
    public FrameLayout q0;
    public gmd<Unit> r;
    public ImageView r0;
    public gmd<Unit> s;
    public COUIRoundImageView s0;
    public gmd<Unit> t;
    public RelativeLayout t0;
    public gmd<WatermarkMasterStyle> u;
    public EditorLinearListView u0;
    public gmd<Map.Entry<Integer, Pair<String, String>>> v;
    public WatermarkPersonalizedEditTextureAdapter v0;
    public gmd<String> w;
    public View w0;
    public gmd<Unit> x;
    public RelativeLayout x0;
    public ImageView y;
    public EditorLinearListView y0;
    public Bitmap z;
    public WatermarkPersonalizedEditRestrictBgAdapter z0;
    public int V = -1;
    public int W = -1;
    public int X = -1;
    public int Y = -1;
    public SelectedType C0 = SelectedType.NONE;
    public boolean K0 = true;
    public boolean M0 = true;
    public final ArrayList N0 = new ArrayList();
    public int O0 = Integer.MIN_VALUE;
    public int P0 = Integer.MIN_VALUE;

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public final class a implements BaseRecyclerAdapter.a<pwn> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, pwn pwn) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(pwn, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new c(i));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, pwn pwn) {
            pwn pwn2 = pwn;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(pwn2, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new b(i, pwn2));
            int viewId = pwn2.getViewId();
            int i2 = WatermarkPersonalizedEditSection.i1;
            WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = WatermarkPersonalizedEditSection.this;
            watermarkPersonalizedEditSection.getClass();
            rxn rxn = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, 67108862);
            rxn.t = new vsn(null, EditAction.CHANGE_COMPOSITE_POSITION, null, null, null, null, Integer.valueOf(viewId), null, null, null, null, null, null, null, null, null, null, null, 1048445);
            gmd<Unit> gmd = watermarkPersonalizedEditSection.q;
            if (gmd != null) {
                gmd.a(rxn);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, pwn pwn) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(pwn, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new a(i));
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    @SourceDebugExtension({"SMAP\nWatermarkPersonalizedEditSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkPersonalizedEditSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/WatermarkPersonalizedEditSection$OnPictureEditItemClickListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3119:1\n1#2:3120\n*E\n"})
    /* loaded from: classes10.dex */
    public final class b implements BaseRecyclerAdapter.a<rwn> {

        /* compiled from: WatermarkPersonalizedEditSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15109a;

            static {
                int[] iArr = new int[Type.values().length];
                try {
                    iArr[Type.PICTURE_NONE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Type.PICTURE_BUILT_IN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Type.PICTURE_REMOTE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f15109a = iArr;
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, rwn rwn) {
            rwn rwn2 = rwn;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(rwn2, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new f(i, rwn2));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, rwn rwn) {
            String str;
            rwn rwn2 = rwn;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(rwn2, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new e(i, rwn2));
            WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = WatermarkPersonalizedEditSection.this;
            watermarkPersonalizedEditSection.e1 = i;
            int i2 = a.f15109a[rwn2.f9674a.ordinal()];
            if (i2 == 1) {
                WatermarkPersonalizedEditSection.y0(watermarkPersonalizedEditSection, rwn2.getViewId(), "");
            } else if (i2 == 2) {
                String str2 = rwn2.e;
                if (str2 == null) {
                    return;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(str2, WatermarkMasterStyle.COLOR_CARD, false, 2, null)) {
                    int viewId = rwn2.getViewId();
                    rxn rxn = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, 67108862);
                    rxn.t = new vsn(Integer.valueOf(viewId), EditAction.CHANGE_COLOR_CRAD, null, null, null, str2, null, null, null, null, null, null, null, null, null, null, null, null, 1048540);
                    gmd<Unit> gmd = watermarkPersonalizedEditSection.q;
                    if (gmd != null) {
                        gmd.a(rxn);
                        return;
                    }
                    return;
                }
                WatermarkPersonalizedEditSection.y0(watermarkPersonalizedEditSection, rwn2.getViewId(), str2);
            } else if (i2 == 3 && (str = rwn2.g) != null) {
                int viewId2 = rwn2.getViewId();
                rxn rxn2 = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, 67108862);
                rxn2.t = new vsn(Integer.valueOf(viewId2), EditAction.CHANGE_LOGO_REMOTE, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, 1048540);
                gmd<Unit> gmd2 = watermarkPersonalizedEditSection.q;
                if (gmd2 != null) {
                    gmd2.a(rxn2);
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, rwn rwn) {
            rwn rwn2 = rwn;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(rwn2, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new d(i, rwn2));
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public final class c implements BaseRecyclerAdapter.a<qxn> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, qxn qxn) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(qxn, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new h(i));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, qxn qxn) {
            qxn qxn2 = qxn;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(qxn2, MapController.ITEM_LAYER_TAG);
            int viewId = qxn2.getViewId();
            WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = WatermarkPersonalizedEditSection.this;
            WatermarkPersonalizedEditSection.x0(watermarkPersonalizedEditSection, viewId, qxn2.e, qxn2.f, WatermarkPersonalizedEditSection.z0(watermarkPersonalizedEditSection, qxn2));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, qxn qxn) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(qxn, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new g(i));
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public final class d implements BaseRecyclerAdapter.a<oxn> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, oxn oxn) {
            oxn oxn2 = oxn;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(oxn2, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new k(i, oxn2));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, oxn oxn) {
            oxn oxn2 = oxn;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(oxn2, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new j(i, oxn2));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        /* JADX WARNING: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x00b1  */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void i(android.view.View r18, int r19, com.oplus.aiunit.vision.oxn r20) {
            /*
            // Method dump skipped, instructions count: 647
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection.d.i(android.view.View, int, java.lang.Object):void");
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public final class e implements BaseRecyclerAdapter.a<qxn> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public e() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, qxn qxn) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(qxn, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new n(i));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, qxn qxn) {
            qxn qxn2 = qxn;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(qxn2, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new m(i));
            int i2 = qxn2.d;
            WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = WatermarkPersonalizedEditSection.this;
            if (i2 == 3) {
                String str = qxn2.f9207a;
                if (str != null) {
                    int viewId = qxn2.getViewId();
                    ArrayList z0 = WatermarkPersonalizedEditSection.z0(watermarkPersonalizedEditSection, qxn2);
                    rxn rxn = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, 67108862);
                    rxn.t = new vsn(Integer.valueOf(viewId), EditAction.CHANGE_BACKGROUND, null, null, null, null, null, null, null, null, null, str, ChangeBackgroundType.TEXTURE, null, null, null, null, z0, 499708);
                    gmd<Unit> gmd = watermarkPersonalizedEditSection.q;
                    if (gmd != null) {
                        gmd.a(rxn);
                    }
                }
            } else if (i2 == 0) {
                String str2 = qxn2.e;
                if (str2 != null) {
                    WatermarkPersonalizedEditSection.x0(watermarkPersonalizedEditSection, qxn2.getViewId(), str2, qxn2.f, WatermarkPersonalizedEditSection.z0(watermarkPersonalizedEditSection, qxn2));
                }
            } else if (i2 == 4) {
                ArrayList z02 = WatermarkPersonalizedEditSection.z0(watermarkPersonalizedEditSection, qxn2);
                rxn rxn2 = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, 67108862);
                rxn2.t = new vsn(Integer.valueOf(qxn2.getViewId()), EditAction.CHANGE_BITMAP_COLORS, null, null, null, null, null, null, null, null, null, null, null, qxn2.h, qxn2.i, qxn2.j, qxn2.k, z02, 32764);
                gmd<Unit> gmd2 = watermarkPersonalizedEditSection.q;
                if (gmd2 != null) {
                    gmd2.a(rxn2);
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, qxn qxn) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(qxn, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkPersonalizedEditSection", 3, new l(i));
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class f {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15113a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[SelectedType.values().length];
            try {
                iArr[SelectedType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectedType.PICTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectedType.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SelectedType.COMPOSITION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SelectedType.BACKGROUND_COLOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SelectedType.TEXTURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f15113a = iArr;
            int[] iArr2 = new int[FrameBackgroundColor.values().length];
            try {
                iArr2[FrameBackgroundColor.WHITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[FrameBackgroundColor.BLACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[FrameBackgroundColor.BLUR.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            b = iArr2;
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ WatermarkPersonalizedEditSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection) {
            super(1);
            this.this$0 = watermarkPersonalizedEditSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.this$0;
            int i = WatermarkPersonalizedEditSection.i1;
            if (z) {
                watermarkPersonalizedEditSection.v0(300);
            } else {
                watermarkPersonalizedEditSection.q0(200);
            }
            WatermarkPersonalizedEditSection watermarkPersonalizedEditSection2 = this.this$0;
            boolean z2 = !z;
            WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter = watermarkPersonalizedEditSection2.e0;
            if (watermarkPersonalizedEditPictureAdapter != null) {
                watermarkPersonalizedEditPictureAdapter.p = z2;
            }
            WatermarkPersonalizedEditTextureAdapter watermarkPersonalizedEditTextureAdapter = watermarkPersonalizedEditSection2.v0;
            if (watermarkPersonalizedEditTextureAdapter != null) {
                watermarkPersonalizedEditTextureAdapter.p = z2;
            }
            WatermarkPersonalizedEditRestrictBgAdapter watermarkPersonalizedEditRestrictBgAdapter = watermarkPersonalizedEditSection2.z0;
            if (watermarkPersonalizedEditRestrictBgAdapter != null) {
                watermarkPersonalizedEditRestrictBgAdapter.o = z2;
            }
            kg8.c("WatermarkPersonalizedEditSection", 3, new kxn(z2));
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<List<? extends com.oplus.gallery.photoeditor.editingvvm.preview.d>> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<com.oplus.gallery.photoeditor.editingvvm.preview.d>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends com.oplus.gallery.photoeditor.editingvvm.preview.d> invoke() {
            return CollectionsKt.listOf((Object[]) new com.oplus.gallery.photoeditor.editingvvm.preview.d[]{d.b.f14999a, d.c.f15000a});
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<rtb> {
        final /* synthetic */ WatermarkPersonalizedEditSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection) {
            super(0);
            this.this$0 = watermarkPersonalizedEditSection;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$2$lambda$1$lambda$0(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection) {
            Intrinsics.checkNotNullParameter(watermarkPersonalizedEditSection, "this$0");
            ImageView imageView = watermarkPersonalizedEditSection.y;
            if (imageView != null) {
                imageView.setImageBitmap(watermarkPersonalizedEditSection.z);
            }
            ObjectAnimator objectAnimator = watermarkPersonalizedEditSection.H0;
            if (objectAnimator != null) {
                objectAnimator.start();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final rtb invoke() {
            WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.this$0;
            int i = WatermarkPersonalizedEditSection.i1;
            Context context = watermarkPersonalizedEditSection.h;
            if (context == null) {
                return new rtb(context);
            }
            jkd jkd = new jkd(context, null, R$layout.watermark_personalized_edit_dialog_loading, 2);
            jkd.f9614a = new uij(watermarkPersonalizedEditSection, 5);
            return jkd;
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Handler> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class k extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkPersonalizedEditSection f15115a;
        public final /* synthetic */ ObjectAnimator b;
        public final /* synthetic */ ObjectAnimator c;
        public final /* synthetic */ ValueAnimator d;
        public final /* synthetic */ rxn e;

        public k(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2, ValueAnimator valueAnimator, rxn rxn) {
            this.f15115a = watermarkPersonalizedEditSection;
            this.b = objectAnimator;
            this.c = objectAnimator2;
            this.d = valueAnimator;
            this.e = rxn;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            View view;
            View view2;
            View view3;
            Intrinsics.checkNotNullParameter(animator, "animation");
            int i = WatermarkPersonalizedEditSection.i1;
            WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.f15115a;
            watermarkPersonalizedEditSection.getClass();
            View view4 = watermarkPersonalizedEditSection.B;
            if (view4 != null) {
                view4.setVisibility(4);
            }
            RelativeLayout relativeLayout = watermarkPersonalizedEditSection.E;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(4);
            }
            View view5 = watermarkPersonalizedEditSection.D;
            if (view5 != null) {
                view5.setVisibility(4);
            }
            if (!(this.b == null || (view3 = watermarkPersonalizedEditSection.B) == null)) {
                view3.setTranslationX(0.0f);
            }
            if (!(this.c == null || (view2 = watermarkPersonalizedEditSection.D) == null)) {
                view2.setTranslationX(0.0f);
            }
            if (!(this.d == null || (view = watermarkPersonalizedEditSection.B) == null)) {
                view.setClipBounds(null);
            }
            rde rde = new rde(AnimatorUpdateType.RESET, 0, null, 0);
            rxn rxn = this.e;
            rxn.s = rde;
            gmd<Unit> gmd = watermarkPersonalizedEditSection.q;
            if (gmd != null) {
                gmd.a(rxn);
            }
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onUiConfigChanged]: change config";
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function1<rxn, Unit> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ WatermarkPersonalizedEditSection this$0;

        /* compiled from: WatermarkPersonalizedEditSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ rxn $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(rxn rxn) {
                super(0);
                this.$it = rxn;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "personalizedEditObserver " + this.$it.f9687a;
            }
        }

        /* compiled from: WatermarkPersonalizedEditSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15116a;

            static {
                int[] iArr = new int[WatermarkPersonalizedEditUiBeanId.values().length];
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.INIT_DATA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.PICTURE_ADD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.UPDATE_TEXT_EDIT_DATA.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.PICTURE_DELETE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.INIT_COLORFUL_BG_BITMAP.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.RESET.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.WATERMARK_CAMERA_GET_BITMAP.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.WATERMARK_CAMERA_SEND_DATA_START.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.WATERMARK_CAMERA_SEND_DATA_FINISH.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                f15116a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, ala<EditingFragment, EditingVM> ala) {
            super(1);
            this.this$0 = watermarkPersonalizedEditSection;
            this.$sectionBus = ala;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(rxn rxn) {
            invoke(rxn);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r7v4. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX DEBUG: Type inference failed for r2v33. Raw type applied. Possible types: java.util.List<T extends com.oplus.aiunit.vision.fy1>, java.util.List */
        /* JADX DEBUG: Type inference failed for r2v34. Raw type applied. Possible types: java.util.List<T extends com.oplus.aiunit.vision.fy1>, java.util.List */
        /* JADX DEBUG: Type inference failed for r1v7. Raw type applied. Possible types: java.util.List<T extends com.oplus.aiunit.vision.fy1>, java.util.List */
        /* JADX DEBUG: Type inference failed for r2v37. Raw type applied. Possible types: java.util.List<T extends com.oplus.aiunit.vision.fy1>, java.util.List */
        /* JADX DEBUG: Type inference failed for r1v11. Raw type applied. Possible types: java.util.List<T extends com.oplus.aiunit.vision.fy1>, java.util.List */
        /* JADX WARN: Type inference failed for: r10v3, types: [android.widget.FrameLayout, android.view.View] */
        /* JADX WARN: Type inference failed for: r10v4, types: [android.widget.ImageView] */
        /* JADX WARN: Type inference failed for: r10v6, types: [android.widget.FrameLayout, android.view.View] */
        /* JADX WARN: Type inference failed for: r10v7, types: [android.widget.ImageView] */
        /* JADX WARN: Type inference failed for: r10v9, types: [android.widget.FrameLayout, android.view.View] */
        /* JADX WARN: Type inference failed for: r10v10, types: [android.widget.ImageView] */
        /* JADX WARN: Type inference failed for: r10v12, types: [com.coui.appcompat.imageview.COUIRoundImageView] */
        /* JADX WARN: Type inference failed for: r10v29 */
        /* JADX WARN: Type inference failed for: r10v32 */
        /* JADX WARN: Type inference failed for: r10v35 */
        /* JADX WARN: Type inference failed for: r10v38 */
        /* JADX WARN: Type inference failed for: r10v41 */
        /* JADX WARN: Type inference failed for: r10v44 */
        /* JADX WARN: Type inference failed for: r10v47 */
        /* JADX WARN: Type inference failed for: r12v5, types: [com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView] */
        /* JADX WARN: Type inference failed for: r5v13, types: [android.widget.RelativeLayout] */
        /* JADX WARN: Type inference failed for: r5v19 */
        /* JADX WARN: Type inference failed for: r4v36, types: [com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView] */
        /* JADX WARN: Type inference failed for: r5v24, types: [android.widget.RelativeLayout] */
        /* JADX WARN: Type inference failed for: r5v31 */
        /* JADX WARN: Type inference failed for: r4v54 */
        /* JADX WARN: Type inference failed for: r12v7 */
        /* JADX WARN: Type inference failed for: r3v19, types: [com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView, androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView] */
        /* JADX WARN: Type inference failed for: r3v37 */
        public final void invoke(rxn rxn) {
            LinearLayout linearLayout;
            boolean z;
            int i;
            ImageView imageView;
            FrameLayout frameLayout;
            int i2;
            COUIButton cOUIButton;
            WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter;
            COUIRoundImageView cOUIRoundImageView;
            Intrinsics.checkNotNullParameter(rxn, "it");
            kg8.x("WatermarkPersonalizedEditSection", 3, new a(rxn));
            boolean z2 = true;
            switch (b.f15116a[rxn.f9687a.ordinal()]) {
                case 1:
                    int C = this.this$0.C(this.$sectionBus.Y().k());
                    WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.this$0;
                    String str = rxn.b;
                    watermarkPersonalizedEditSection.W0 = str;
                    int i3 = WatermarkPersonalizedEditSection.i1;
                    if (C == i3) {
                        SelectedType selectedType = watermarkPersonalizedEditSection.C0;
                        View view = watermarkPersonalizedEditSection.d;
                        LinearLayout linearLayout2 = view != null ? (LinearLayout) view.findViewById(R$id.rl_bottom_tool_frame_list) : null;
                        watermarkPersonalizedEditSection.G = linearLayout2;
                        watermarkPersonalizedEditSection.H = linearLayout2 != null ? (COUIButton) linearLayout2.findViewById(R$id.btn_picture) : null;
                        LinearLayout linearLayout3 = watermarkPersonalizedEditSection.G;
                        watermarkPersonalizedEditSection.O = linearLayout3 != null ? (COUIButton) linearLayout3.findViewById(R$id.btn_text) : null;
                        LinearLayout linearLayout4 = watermarkPersonalizedEditSection.G;
                        watermarkPersonalizedEditSection.P = linearLayout4 != null ? (COUIButton) linearLayout4.findViewById(R$id.btn_background_color) : null;
                        LinearLayout linearLayout5 = watermarkPersonalizedEditSection.G;
                        watermarkPersonalizedEditSection.Q = linearLayout5 != null ? (COUIButton) linearLayout5.findViewById(R$id.btn_texture) : null;
                        View view2 = watermarkPersonalizedEditSection.d;
                        LinearLayout linearLayout6 = view2 != null ? (LinearLayout) view2.findViewById(R$id.rl_bottom_tool_text_list) : null;
                        watermarkPersonalizedEditSection.R = linearLayout6;
                        watermarkPersonalizedEditSection.S = linearLayout6 != null ? (COUIButton) linearLayout6.findViewById(R$id.btn_picture_edit) : null;
                        LinearLayout linearLayout7 = watermarkPersonalizedEditSection.R;
                        watermarkPersonalizedEditSection.T = linearLayout7 != null ? (COUIButton) linearLayout7.findViewById(R$id.btn_text_edit) : null;
                        LinearLayout linearLayout8 = watermarkPersonalizedEditSection.R;
                        watermarkPersonalizedEditSection.U = linearLayout8 != null ? (COUIButton) linearLayout8.findViewById(R$id.btn_composition_edit) : null;
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        watermarkPersonalizedEditSection.V = context.getColor(R$color.picture3d_editor_personalise_drawable_checked);
                        Context context2 = zt4.f13129a;
                        if (context2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context2 = null;
                        }
                        watermarkPersonalizedEditSection.X = context2.getColor(R$color.picture3d_editor_personalise_drawable_unchecked);
                        Context context3 = zt4.f13129a;
                        if (context3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context3 = null;
                        }
                        watermarkPersonalizedEditSection.W = context3.getColor(R$color.picture3d_editor_personalise_text_checked);
                        Context context4 = zt4.f13129a;
                        if (context4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context4 = null;
                        }
                        watermarkPersonalizedEditSection.Y = context4.getColor(R$color.picture3d_editor_personalise_text_unchecked);
                        watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.H, false);
                        watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.O, false);
                        watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.P, false);
                        watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.Q, false);
                        watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.S, false);
                        watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.T, false);
                        watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.U, false);
                        COUIButton cOUIButton2 = watermarkPersonalizedEditSection.Q;
                        if (cOUIButton2 != null) {
                            cOUIButton2.setVisibility(8);
                        }
                        WatermarkMasterStyle.Companion companion = WatermarkMasterStyle.Companion;
                        if (companion.isOnlyOverlayStyle(str)) {
                            LinearLayout linearLayout9 = watermarkPersonalizedEditSection.R;
                            if (linearLayout9 != null) {
                                linearLayout9.setVisibility(0);
                            }
                            LinearLayout linearLayout10 = watermarkPersonalizedEditSection.G;
                            if (linearLayout10 != null) {
                                linearLayout10.setVisibility(8);
                            }
                            if (companion.isSupportLogoEdit(str)) {
                                COUIButton cOUIButton3 = watermarkPersonalizedEditSection.S;
                                if (cOUIButton3 != null) {
                                    cOUIButton3.setVisibility(0);
                                }
                                int i4 = f.f15113a[selectedType.ordinal()];
                                if (i4 == 1 || i4 == 2) {
                                    watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.S, true);
                                } else if (i4 == 3) {
                                    watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.T, true);
                                } else if (i4 == 4) {
                                    watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.U, true);
                                }
                            } else {
                                COUIButton cOUIButton4 = watermarkPersonalizedEditSection.S;
                                if (cOUIButton4 != null) {
                                    cOUIButton4.setVisibility(8);
                                }
                                int i5 = f.f15113a[selectedType.ordinal()];
                                if (i5 == 1 || i5 == 3) {
                                    watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.T, true);
                                } else if (i5 == 4) {
                                    watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.U, true);
                                }
                            }
                        } else if (companion.isHasselFrame(str) || companion.isRestrictStyle(str) || companion.isRealmeMemory(str)) {
                            COUIButton cOUIButton5 = watermarkPersonalizedEditSection.H;
                            if (cOUIButton5 != null) {
                                cOUIButton5.setVisibility(8);
                            }
                            LinearLayout linearLayout11 = watermarkPersonalizedEditSection.R;
                            if (linearLayout11 != null) {
                                linearLayout11.setVisibility(8);
                            }
                            LinearLayout linearLayout12 = watermarkPersonalizedEditSection.G;
                            if (linearLayout12 != null) {
                                linearLayout12.setVisibility(0);
                            }
                            if (companion.isRestrictStyle(str)) {
                                List<qxn> list = rxn.k;
                                if (list != null && t65.b(list)) {
                                    COUIButton cOUIButton6 = watermarkPersonalizedEditSection.Q;
                                    if (cOUIButton6 != null) {
                                        cOUIButton6.setVisibility(8);
                                    }
                                } else {
                                    COUIButton cOUIButton7 = watermarkPersonalizedEditSection.Q;
                                    if (cOUIButton7 != null) {
                                        cOUIButton7.setVisibility(0);
                                    }
                                }
                                COUIButton cOUIButton8 = watermarkPersonalizedEditSection.P;
                                if (cOUIButton8 != null) {
                                    cOUIButton8.setVisibility(8);
                                }
                                List<rwn> list2 = rxn.j;
                                if (list2 != null && t65.b(list2)) {
                                    COUIButton cOUIButton9 = watermarkPersonalizedEditSection.H;
                                    if (cOUIButton9 != null) {
                                        cOUIButton9.setVisibility(8);
                                    }
                                } else {
                                    COUIButton cOUIButton10 = watermarkPersonalizedEditSection.H;
                                    if (cOUIButton10 != null) {
                                        cOUIButton10.setVisibility(0);
                                    }
                                }
                                if (watermarkPersonalizedEditSection.C(watermarkPersonalizedEditSection.c.Y().k()) == i3) {
                                    COUIButton cOUIButton11 = watermarkPersonalizedEditSection.P;
                                    if (cOUIButton11 != null && cOUIButton11.getVisibility() == 8) {
                                        COUIButton cOUIButton12 = watermarkPersonalizedEditSection.H;
                                        if (cOUIButton12 != null && cOUIButton12.getVisibility() == 8) {
                                            COUIButton cOUIButton13 = watermarkPersonalizedEditSection.Q;
                                            if ((cOUIButton13 != null && cOUIButton13.getVisibility() == 8) && (cOUIButton = watermarkPersonalizedEditSection.O) != null) {
                                                cOUIButton.setVisibility(8);
                                            }
                                        }
                                    }
                                }
                                int i6 = f.f15113a[watermarkPersonalizedEditSection.C0.ordinal()];
                                if (i6 == 1 || i6 == 2) {
                                    COUIButton cOUIButton14 = watermarkPersonalizedEditSection.H;
                                    if (cOUIButton14 != null && cOUIButton14.getVisibility() == 0) {
                                        watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.H, true);
                                    } else {
                                        watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.O, true);
                                    }
                                } else if (i6 == 5) {
                                    watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.P, true);
                                } else if (i6 == 6) {
                                    watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.Q, true);
                                }
                            } else {
                                int i7 = f.f15113a[selectedType.ordinal()];
                                if (i7 == 1 || i7 == 3) {
                                    watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.O, true);
                                } else if (i7 == 5) {
                                    watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.P, true);
                                } else if (i7 == 6) {
                                    watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.Q, true);
                                }
                            }
                        } else {
                            COUIButton cOUIButton15 = watermarkPersonalizedEditSection.H;
                            if (cOUIButton15 != null) {
                                cOUIButton15.setVisibility(0);
                            }
                            LinearLayout linearLayout13 = watermarkPersonalizedEditSection.R;
                            if (linearLayout13 != null) {
                                linearLayout13.setVisibility(8);
                            }
                            LinearLayout linearLayout14 = watermarkPersonalizedEditSection.G;
                            if (linearLayout14 != null) {
                                linearLayout14.setVisibility(0);
                            }
                            int i8 = f.f15113a[selectedType.ordinal()];
                            if (i8 == 1 || i8 == 2) {
                                watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.H, true);
                            } else if (i8 == 3) {
                                watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.O, true);
                            } else if (i8 == 5) {
                                watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.P, true);
                            } else if (i8 == 6) {
                                watermarkPersonalizedEditSection.V0(watermarkPersonalizedEditSection.Q, true);
                            }
                        }
                        COUIButton cOUIButton16 = watermarkPersonalizedEditSection.P;
                        if (cOUIButton16 != null) {
                            cOUIButton16.setOnClickListener(watermarkPersonalizedEditSection);
                        }
                        COUIButton cOUIButton17 = watermarkPersonalizedEditSection.H;
                        if (cOUIButton17 != null) {
                            cOUIButton17.setOnClickListener(watermarkPersonalizedEditSection);
                        }
                        COUIButton cOUIButton18 = watermarkPersonalizedEditSection.O;
                        if (cOUIButton18 != null) {
                            cOUIButton18.setOnClickListener(watermarkPersonalizedEditSection);
                        }
                        COUIButton cOUIButton19 = watermarkPersonalizedEditSection.Q;
                        if (cOUIButton19 != null) {
                            cOUIButton19.setOnClickListener(watermarkPersonalizedEditSection);
                        }
                        COUIButton cOUIButton20 = watermarkPersonalizedEditSection.S;
                        if (cOUIButton20 != null) {
                            cOUIButton20.setOnClickListener(watermarkPersonalizedEditSection);
                        }
                        COUIButton cOUIButton21 = watermarkPersonalizedEditSection.T;
                        if (cOUIButton21 != null) {
                            cOUIButton21.setOnClickListener(watermarkPersonalizedEditSection);
                        }
                        COUIButton cOUIButton22 = watermarkPersonalizedEditSection.U;
                        if (cOUIButton22 != null) {
                            cOUIButton22.setOnClickListener(watermarkPersonalizedEditSection);
                        }
                    }
                    this.this$0.L0 = !t65.b(rxn.j);
                    List<oxn> list3 = rxn.n;
                    if (list3 != null) {
                        WatermarkPersonalizedEditSection watermarkPersonalizedEditSection2 = this.this$0;
                        SelectedType selectedType2 = watermarkPersonalizedEditSection2.C0;
                        String str2 = rxn.b;
                        if (!list3.isEmpty()) {
                            View view3 = watermarkPersonalizedEditSection2.d;
                            EditorLinearListView editorLinearListView = view3 != null ? (EditorLinearListView) view3.findViewById(R$id.lv_text_list) : null;
                            watermarkPersonalizedEditSection2.a0 = editorLinearListView;
                            if (editorLinearListView != null) {
                                editorLinearListView.setOrientation(1);
                            }
                            WatermarkPersonalizedEditSection$initTextEditLayout$1 watermarkPersonalizedEditSection$initTextEditLayout$1 = new WatermarkPersonalizedEditSection$initTextEditLayout$1(list3, watermarkPersonalizedEditSection2, watermarkPersonalizedEditSection2.f);
                            watermarkPersonalizedEditSection2.b0 = watermarkPersonalizedEditSection$initTextEditLayout$1;
                            watermarkPersonalizedEditSection$initTextEditLayout$1.f = new d();
                            watermarkPersonalizedEditSection$initTextEditLayout$1.L(rxn.i);
                            EditorLinearListView editorLinearListView2 = watermarkPersonalizedEditSection2.a0;
                            if (editorLinearListView2 != null) {
                                editorLinearListView2.setAdapter(watermarkPersonalizedEditSection2.b0);
                            }
                            if (C == i3) {
                                if (selectedType2 == SelectedType.TEXT) {
                                    EditorLinearListView editorLinearListView3 = watermarkPersonalizedEditSection2.a0;
                                    if (editorLinearListView3 != null) {
                                        editorLinearListView3.setVisibility(0);
                                    }
                                } else if (selectedType2 == SelectedType.NONE) {
                                    if (!WatermarkMasterStyle.Companion.isSupportLogoEdit(str2) || !watermarkPersonalizedEditSection2.L0) {
                                        EditorLinearListView editorLinearListView4 = watermarkPersonalizedEditSection2.a0;
                                        if (editorLinearListView4 != null) {
                                            editorLinearListView4.setVisibility(0);
                                        }
                                    } else {
                                        EditorLinearListView editorLinearListView5 = watermarkPersonalizedEditSection2.a0;
                                        if (editorLinearListView5 != null) {
                                            editorLinearListView5.setVisibility(8);
                                        }
                                    }
                                } else if (!WatermarkMasterStyle.Companion.isSupportLogoEdit(str2)) {
                                    View view4 = watermarkPersonalizedEditSection2.d;
                                    View findViewById = view4 != null ? view4.findViewById(R$id.section_between_picture_and_text) : null;
                                    watermarkPersonalizedEditSection2.Z = findViewById;
                                    if (findViewById != null) {
                                        findViewById.setVisibility(8);
                                    }
                                }
                            }
                            EditorLinearListView editorLinearListView6 = watermarkPersonalizedEditSection2.a0;
                            if (editorLinearListView6 != null) {
                                editorLinearListView6.setLayoutManager(new WatermarkPersonalizedEditSection$initTextEditLayout$2(watermarkPersonalizedEditSection2, C, str2, watermarkPersonalizedEditSection2.h));
                            }
                        } else if (C == i3) {
                            COUIButton cOUIButton23 = watermarkPersonalizedEditSection2.O;
                            if (cOUIButton23 != null) {
                                cOUIButton23.setVisibility(8);
                            }
                        } else if (C == WatermarkPersonalizedEditSection.j1 || C == WatermarkPersonalizedEditSection.k1) {
                            View view5 = watermarkPersonalizedEditSection2.d;
                            RelativeLayout relativeLayout = view5 != null ? (RelativeLayout) view5.findViewById(R$id.rl_text_area) : null;
                            if (relativeLayout != null) {
                                relativeLayout.setVisibility(8);
                            }
                            View view6 = watermarkPersonalizedEditSection2.d;
                            View findViewById2 = view6 != null ? view6.findViewById(R$id.section_between_text_and_background) : null;
                            if (findViewById2 != null) {
                                findViewById2.setVisibility(8);
                            }
                        }
                    }
                    WatermarkPersonalizedEditSection watermarkPersonalizedEditSection3 = this.this$0;
                    int i9 = rxn.h;
                    SelectedType selectedType3 = watermarkPersonalizedEditSection3.C0;
                    String str3 = rxn.b;
                    List<rwn> list4 = rxn.j;
                    watermarkPersonalizedEditSection3.e1 = i9;
                    View view7 = watermarkPersonalizedEditSection3.d;
                    EditorLinearListView editorLinearListView7 = view7 != null ? (EditorLinearListView) view7.findViewById(R$id.lv_picture_list) : null;
                    watermarkPersonalizedEditSection3.d0 = editorLinearListView7;
                    watermarkPersonalizedEditSection3.S0(C, editorLinearListView7);
                    if (list4 != null) {
                        WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter2 = new WatermarkPersonalizedEditPictureAdapter(list4, watermarkPersonalizedEditSection3.f, C);
                        watermarkPersonalizedEditPictureAdapter2.L(i9);
                        watermarkPersonalizedEditPictureAdapter2.f = new b();
                        watermarkPersonalizedEditPictureAdapter2.f13607a = true;
                        watermarkPersonalizedEditPictureAdapter2.l = false;
                        watermarkPersonalizedEditSection3.e0 = watermarkPersonalizedEditPictureAdapter2;
                        jxn jxn = new jxn(watermarkPersonalizedEditSection3);
                        Intrinsics.checkNotNullParameter(jxn, "listener");
                        watermarkPersonalizedEditPictureAdapter2.q = jxn;
                        EditorLinearListView editorLinearListView8 = watermarkPersonalizedEditSection3.d0;
                        if (editorLinearListView8 != null) {
                            editorLinearListView8.setAdapter(watermarkPersonalizedEditSection3.e0);
                        }
                        EditorLinearListView editorLinearListView9 = watermarkPersonalizedEditSection3.d0;
                        if (editorLinearListView9 != null) {
                            editorLinearListView9.scrollToPosition(i9);
                        }
                    }
                    if (C == i3) {
                        if (selectedType3 == SelectedType.PICTURE || (selectedType3 == SelectedType.NONE && WatermarkMasterStyle.Companion.isSupportLogoEdit(str3))) {
                            EditorLinearListView editorLinearListView10 = watermarkPersonalizedEditSection3.d0;
                            if (editorLinearListView10 != null) {
                                editorLinearListView10.setVisibility(0);
                            }
                        } else {
                            EditorLinearListView editorLinearListView11 = watermarkPersonalizedEditSection3.d0;
                            if (editorLinearListView11 != null) {
                                editorLinearListView11.setVisibility(8);
                            }
                        }
                    } else if (!WatermarkMasterStyle.Companion.isSupportLogoEdit(str3)) {
                        View view8 = watermarkPersonalizedEditSection3.d;
                        RelativeLayout relativeLayout2 = view8 != null ? (RelativeLayout) view8.findViewById(R$id.rl_picture_area) : null;
                        watermarkPersonalizedEditSection3.c0 = relativeLayout2;
                        if (relativeLayout2 != null) {
                            relativeLayout2.setVisibility(8);
                        }
                    } else {
                        View view9 = watermarkPersonalizedEditSection3.d;
                        watermarkPersonalizedEditSection3.c0 = view9 != null ? (RelativeLayout) view9.findViewById(R$id.rl_picture_area) : null;
                        if (list4 != null ? !list4.isEmpty() : false) {
                            RelativeLayout relativeLayout3 = watermarkPersonalizedEditSection3.c0;
                            if (relativeLayout3 != null) {
                                relativeLayout3.setVisibility(0);
                            }
                        } else {
                            RelativeLayout relativeLayout4 = watermarkPersonalizedEditSection3.c0;
                            if (relativeLayout4 != null) {
                                relativeLayout4.setVisibility(8);
                            }
                        }
                    }
                    List<pwn> list5 = rxn.r;
                    if (list5 != null) {
                        WatermarkPersonalizedEditSection watermarkPersonalizedEditSection4 = this.this$0;
                        int i10 = rxn.p;
                        SelectedType selectedType4 = watermarkPersonalizedEditSection4.C0;
                        String str4 = rxn.b;
                        int i11 = rxn.q;
                        View view10 = watermarkPersonalizedEditSection4.d;
                        RelativeLayout relativeLayout5 = view10 != null ? (RelativeLayout) view10.findViewById(R$id.rl_composition_layout) : null;
                        watermarkPersonalizedEditSection4.f0 = relativeLayout5;
                        watermarkPersonalizedEditSection4.g0 = relativeLayout5 != null ? (TextView) relativeLayout5.findViewById(R$id.tv_text_size) : null;
                        watermarkPersonalizedEditSection4.W0(i11);
                        RelativeLayout relativeLayout6 = watermarkPersonalizedEditSection4.f0;
                        COUISectionSeekBar cOUISectionSeekBar = relativeLayout6 != null ? (COUISectionSeekBar) relativeLayout6.findViewById(R$id.section_seek_bar) : null;
                        if (cOUISectionSeekBar != null) {
                            cOUISectionSeekBar.setMaxMovingDistance(0);
                            cOUISectionSeekBar.setMaxHeightDeformed(0.0f);
                            cOUISectionSeekBar.setMax(2);
                            if (i11 > 2) {
                                linearLayout = null;
                                kg8.s("WatermarkPersonalizedEditSection", 3, null, new gxn(i11), 4);
                                i11 = 2;
                            } else {
                                linearLayout = null;
                            }
                            cOUISectionSeekBar.setProgress(i11);
                            cOUISectionSeekBar.setOnSeekBarChangeListener(new hxn(watermarkPersonalizedEditSection4));
                        } else {
                            linearLayout = null;
                        }
                        RelativeLayout relativeLayout7 = watermarkPersonalizedEditSection4.f0;
                        EditorLinearListView editorLinearListView12 = relativeLayout7 != null ? (EditorLinearListView) relativeLayout7.findViewById(R$id.lv_watermark_position_list) : linearLayout;
                        watermarkPersonalizedEditSection4.i0 = editorLinearListView12;
                        int i12 = WatermarkPersonalizedEditSection.j1;
                        BaseActivity baseActivity = watermarkPersonalizedEditSection4.f;
                        if ((C == i12 || C == WatermarkPersonalizedEditSection.k1) && editorLinearListView12 != 0) {
                            editorLinearListView12.setLayoutManager(new WatermarkPersonalizedEditSection$initCompositionEditLayout$2$1(baseActivity));
                            GridSpacingItemDecoration gridSpacingItemDecoration = watermarkPersonalizedEditSection4.V0;
                            if (gridSpacingItemDecoration != null) {
                                editorLinearListView12.removeItemDecoration(gridSpacingItemDecoration);
                            }
                            GridSpacingItemDecoration gridSpacingItemDecoration2 = new GridSpacingItemDecoration(baseActivity.getResources().getDimensionPixelOffset(R$dimen.picture3d_editor_personalise_composition_list_watermark_list_spacing));
                            watermarkPersonalizedEditSection4.V0 = gridSpacingItemDecoration2;
                            editorLinearListView12.addItemDecoration(gridSpacingItemDecoration2);
                        }
                        WatermarkPersonalizedEditSection$initCompositionEditLayout$3 watermarkPersonalizedEditSection$initCompositionEditLayout$3 = new WatermarkPersonalizedEditSection$initCompositionEditLayout$3(list5, C, watermarkPersonalizedEditSection4, baseActivity);
                        watermarkPersonalizedEditSection4.j0 = watermarkPersonalizedEditSection$initCompositionEditLayout$3;
                        watermarkPersonalizedEditSection$initCompositionEditLayout$3.L(i10);
                        watermarkPersonalizedEditSection$initCompositionEditLayout$3.f13607a = true;
                        watermarkPersonalizedEditSection$initCompositionEditLayout$3.f = new a();
                        watermarkPersonalizedEditSection$initCompositionEditLayout$3.l = false;
                        EditorLinearListView editorLinearListView13 = watermarkPersonalizedEditSection4.i0;
                        if (editorLinearListView13 != null) {
                            editorLinearListView13.setAdapter(watermarkPersonalizedEditSection4.j0);
                        }
                        EditorLinearListView editorLinearListView14 = watermarkPersonalizedEditSection4.i0;
                        if (editorLinearListView14 != null) {
                            editorLinearListView14.scrollToPosition(i10);
                        }
                        if (C == i3) {
                            if (selectedType4 == SelectedType.COMPOSITION) {
                                RelativeLayout relativeLayout8 = watermarkPersonalizedEditSection4.f0;
                                if (relativeLayout8 != null) {
                                    relativeLayout8.setVisibility(0);
                                }
                            } else {
                                RelativeLayout relativeLayout9 = watermarkPersonalizedEditSection4.f0;
                                if (relativeLayout9 != null) {
                                    relativeLayout9.setVisibility(8);
                                }
                            }
                        } else if (WatermarkMasterStyle.Companion.isOnlyFrameStyle(str4)) {
                            View view11 = watermarkPersonalizedEditSection4.d;
                            View view12 = view11 != null ? (RelativeLayout) view11.findViewById(R$id.rl_composition_layout) : linearLayout;
                            if (view12 == null) {
                                i2 = 8;
                            } else {
                                i2 = 8;
                                view12.setVisibility(8);
                            }
                            View view13 = watermarkPersonalizedEditSection4.d;
                            View findViewById3 = view13 != null ? view13.findViewById(R$id.section_between_background_and_composition) : linearLayout;
                            watermarkPersonalizedEditSection4.h0 = findViewById3;
                            if (findViewById3 != null) {
                                findViewById3.setVisibility(i2);
                            }
                        }
                    } else {
                        linearLayout = null;
                    }
                    WatermarkPersonalizedEditSection watermarkPersonalizedEditSection5 = this.this$0;
                    boolean z3 = rxn.l;
                    watermarkPersonalizedEditSection5.R0 = z3;
                    List<qxn> list6 = rxn.k;
                    if (list6 != null) {
                        int i13 = rxn.m;
                        SelectedType selectedType5 = watermarkPersonalizedEditSection5.C0;
                        String str5 = rxn.b;
                        View view14 = watermarkPersonalizedEditSection5.d;
                        watermarkPersonalizedEditSection5.u0 = view14 != null ? (EditorLinearListView) view14.findViewById(R$id.lv_texture_list) : linearLayout;
                        WatermarkMasterStyle.Companion companion2 = WatermarkMasterStyle.Companion;
                        if (companion2.isRestrictStyle(str5)) {
                            BaseActivity baseActivity2 = watermarkPersonalizedEditSection5.f;
                            if (z3) {
                                View view15 = watermarkPersonalizedEditSection5.d;
                                watermarkPersonalizedEditSection5.y0 = view15 != null ? (EditorLinearListView) view15.findViewById(R$id.lv_restrict_bg_list) : linearLayout;
                                WatermarkPersonalizedEditRestrictBgAdapter watermarkPersonalizedEditRestrictBgAdapter = new WatermarkPersonalizedEditRestrictBgAdapter(list6, baseActivity2);
                                watermarkPersonalizedEditRestrictBgAdapter.L(i13);
                                watermarkPersonalizedEditRestrictBgAdapter.f = new c();
                                watermarkPersonalizedEditRestrictBgAdapter.f13607a = true;
                                watermarkPersonalizedEditRestrictBgAdapter.l = false;
                                watermarkPersonalizedEditSection5.z0 = watermarkPersonalizedEditRestrictBgAdapter;
                                EditorLinearListView editorLinearListView15 = watermarkPersonalizedEditSection5.y0;
                                if (editorLinearListView15 != null) {
                                    editorLinearListView15.setAdapter(watermarkPersonalizedEditRestrictBgAdapter);
                                }
                                EditorLinearListView editorLinearListView16 = watermarkPersonalizedEditSection5.y0;
                                if (editorLinearListView16 != null) {
                                    editorLinearListView16.scrollToPosition(i13);
                                }
                                if (C == i3) {
                                    EditorLinearListView editorLinearListView17 = watermarkPersonalizedEditSection5.y0;
                                    if (editorLinearListView17 != null) {
                                        editorLinearListView17.setVisibility(selectedType5 == SelectedType.TEXTURE ? 0 : 8);
                                    }
                                } else {
                                    boolean z4 = companion2.isRestrictStyle(str5) && (list6.isEmpty() ^ true);
                                    View view16 = watermarkPersonalizedEditSection5.d;
                                    watermarkPersonalizedEditSection5.x0 = view16 != null ? (RelativeLayout) view16.findViewById(R$id.rl_restrict_bg_area) : linearLayout;
                                    View view17 = watermarkPersonalizedEditSection5.d;
                                    watermarkPersonalizedEditSection5.A0 = view17 != null ? view17.findViewById(R$id.section_between_restrict_bg_and_composition) : linearLayout;
                                    RelativeLayout relativeLayout10 = watermarkPersonalizedEditSection5.x0;
                                    if (relativeLayout10 != null) {
                                        relativeLayout10.setVisibility(z4 ? 0 : 8);
                                    }
                                    View view18 = watermarkPersonalizedEditSection5.A0;
                                    if (view18 != null) {
                                        view18.setVisibility(z4 ? 0 : 8);
                                    }
                                    View view19 = watermarkPersonalizedEditSection5.d;
                                    View view20 = view19 != null ? (RelativeLayout) view19.findViewById(R$id.rl_background_area) : linearLayout;
                                    if (view20 != null) {
                                        view20.setVisibility(8);
                                    }
                                }
                            } else {
                                WatermarkPersonalizedEditTextureAdapter watermarkPersonalizedEditTextureAdapter = new WatermarkPersonalizedEditTextureAdapter(list6, baseActivity2, C);
                                watermarkPersonalizedEditTextureAdapter.L(i13);
                                watermarkPersonalizedEditTextureAdapter.f = new e();
                                watermarkPersonalizedEditTextureAdapter.f13607a = true;
                                watermarkPersonalizedEditTextureAdapter.l = false;
                                watermarkPersonalizedEditSection5.v0 = watermarkPersonalizedEditTextureAdapter;
                                watermarkPersonalizedEditSection5.S0(C, watermarkPersonalizedEditSection5.u0);
                                EditorLinearListView editorLinearListView18 = watermarkPersonalizedEditSection5.u0;
                                if (editorLinearListView18 != null) {
                                    editorLinearListView18.setAdapter(watermarkPersonalizedEditSection5.v0);
                                }
                                EditorLinearListView editorLinearListView19 = watermarkPersonalizedEditSection5.u0;
                                if (editorLinearListView19 != null) {
                                    editorLinearListView19.scrollToPosition(i13);
                                }
                                if (C == i3) {
                                    EditorLinearListView editorLinearListView20 = watermarkPersonalizedEditSection5.u0;
                                    if (editorLinearListView20 != null) {
                                        editorLinearListView20.setVisibility(selectedType5 == SelectedType.TEXTURE ? 0 : 8);
                                    }
                                } else {
                                    boolean z5 = companion2.isRestrictStyle(str5) && (list6.isEmpty() ^ true);
                                    View view21 = watermarkPersonalizedEditSection5.d;
                                    watermarkPersonalizedEditSection5.t0 = view21 != null ? (RelativeLayout) view21.findViewById(R$id.rl_texture_area) : linearLayout;
                                    View view22 = watermarkPersonalizedEditSection5.d;
                                    watermarkPersonalizedEditSection5.w0 = view22 != null ? view22.findViewById(R$id.section_between_texture_and_restrict_bg) : linearLayout;
                                    RelativeLayout relativeLayout11 = watermarkPersonalizedEditSection5.t0;
                                    if (relativeLayout11 != null) {
                                        relativeLayout11.setVisibility(z5 ? 0 : 8);
                                    }
                                    View view23 = watermarkPersonalizedEditSection5.w0;
                                    if (view23 != null) {
                                        view23.setVisibility(z5 ? 0 : 8);
                                    }
                                }
                            }
                        }
                    }
                    WatermarkPersonalizedEditSection watermarkPersonalizedEditSection6 = this.this$0;
                    FrameBackgroundColor frameBackgroundColor = rxn.c;
                    SelectedType selectedType6 = watermarkPersonalizedEditSection6.C0;
                    String str6 = rxn.b;
                    List<FrameBackgroundColor> list7 = rxn.d;
                    View view24 = watermarkPersonalizedEditSection6.d;
                    LinearLayout linearLayout15 = view24 != null ? (LinearLayout) view24.findViewById(R$id.rl_background_color_list) : linearLayout;
                    watermarkPersonalizedEditSection6.l0 = linearLayout15;
                    FrameLayout frameLayout2 = linearLayout15 != null ? (FrameLayout) linearLayout15.findViewById(R$id.fl_white_color) : linearLayout;
                    watermarkPersonalizedEditSection6.m0 = frameLayout2;
                    watermarkPersonalizedEditSection6.n0 = frameLayout2 != 0 ? (ImageView) frameLayout2.findViewById(R$id.iv_white_color_ring) : linearLayout;
                    LinearLayout linearLayout16 = watermarkPersonalizedEditSection6.l0;
                    FrameLayout frameLayout3 = linearLayout16 != null ? (FrameLayout) linearLayout16.findViewById(R$id.fl_black_color) : linearLayout;
                    watermarkPersonalizedEditSection6.o0 = frameLayout3;
                    watermarkPersonalizedEditSection6.p0 = frameLayout3 != 0 ? (ImageView) frameLayout3.findViewById(R$id.iv_black_color_ring) : linearLayout;
                    LinearLayout linearLayout17 = watermarkPersonalizedEditSection6.l0;
                    FrameLayout frameLayout4 = linearLayout17 != null ? (FrameLayout) linearLayout17.findViewById(R$id.fl_colorful_color) : linearLayout;
                    watermarkPersonalizedEditSection6.q0 = frameLayout4;
                    watermarkPersonalizedEditSection6.r0 = frameLayout4 != 0 ? (ImageView) frameLayout4.findViewById(R$id.iv_colorful_color_ring) : linearLayout;
                    FrameLayout frameLayout5 = watermarkPersonalizedEditSection6.q0;
                    watermarkPersonalizedEditSection6.s0 = frameLayout5 != null ? (COUIRoundImageView) frameLayout5.findViewById(R$id.iv_colorful_color) : linearLayout;
                    FrameLayout frameLayout6 = watermarkPersonalizedEditSection6.m0;
                    if (frameLayout6 != null) {
                        frameLayout6.setVisibility(8);
                    }
                    FrameLayout frameLayout7 = watermarkPersonalizedEditSection6.o0;
                    if (frameLayout7 != null) {
                        frameLayout7.setVisibility(8);
                    }
                    FrameLayout frameLayout8 = watermarkPersonalizedEditSection6.q0;
                    if (frameLayout8 != null) {
                        frameLayout8.setVisibility(8);
                    }
                    for (FrameBackgroundColor frameBackgroundColor2 : list7) {
                        int i14 = f.b[frameBackgroundColor2.ordinal()];
                        if (i14 == 1) {
                            FrameLayout frameLayout9 = watermarkPersonalizedEditSection6.m0;
                            if (frameLayout9 != null) {
                                frameLayout9.setVisibility(0);
                            }
                        } else if (i14 == 2) {
                            FrameLayout frameLayout10 = watermarkPersonalizedEditSection6.o0;
                            if (frameLayout10 != null) {
                                frameLayout10.setVisibility(0);
                            }
                        } else if (i14 == 3 && (frameLayout = watermarkPersonalizedEditSection6.q0) != null) {
                            frameLayout.setVisibility(0);
                        }
                    }
                    ImageView imageView2 = watermarkPersonalizedEditSection6.n0;
                    if (imageView2 != null) {
                        imageView2.setVisibility(4);
                    }
                    ImageView imageView3 = watermarkPersonalizedEditSection6.p0;
                    if (imageView3 != null) {
                        imageView3.setVisibility(4);
                    }
                    ImageView imageView4 = watermarkPersonalizedEditSection6.r0;
                    if (imageView4 != null) {
                        imageView4.setVisibility(4);
                    }
                    int ordinal = frameBackgroundColor.ordinal();
                    if (ordinal == FrameBackgroundColor.WHITE.ordinal()) {
                        ImageView imageView5 = watermarkPersonalizedEditSection6.n0;
                        if (imageView5 != null) {
                            imageView5.setVisibility(0);
                        }
                    } else if (ordinal == FrameBackgroundColor.BLACK.ordinal()) {
                        ImageView imageView6 = watermarkPersonalizedEditSection6.p0;
                        if (imageView6 != null) {
                            imageView6.setVisibility(0);
                        }
                    } else if (ordinal == FrameBackgroundColor.BLUR.ordinal() && (imageView = watermarkPersonalizedEditSection6.r0) != null) {
                        imageView.setVisibility(0);
                    }
                    FrameLayout frameLayout11 = watermarkPersonalizedEditSection6.m0;
                    if (frameLayout11 != null) {
                        frameLayout11.setOnClickListener(watermarkPersonalizedEditSection6);
                    }
                    FrameLayout frameLayout12 = watermarkPersonalizedEditSection6.o0;
                    if (frameLayout12 != null) {
                        frameLayout12.setOnClickListener(watermarkPersonalizedEditSection6);
                    }
                    FrameLayout frameLayout13 = watermarkPersonalizedEditSection6.q0;
                    if (frameLayout13 != null) {
                        frameLayout13.setOnClickListener(watermarkPersonalizedEditSection6);
                    }
                    if (C != WatermarkPersonalizedEditSection.i1) {
                        WatermarkMasterStyle.Companion companion3 = WatermarkMasterStyle.Companion;
                        if (companion3.isOnlyOverlayStyle(str6)) {
                            View view25 = watermarkPersonalizedEditSection6.d;
                            View view26 = view25 != null ? (RelativeLayout) view25.findViewById(R$id.rl_background_area) : linearLayout;
                            if (view26 == null) {
                                i = 8;
                            } else {
                                i = 8;
                                view26.setVisibility(8);
                            }
                            View view27 = watermarkPersonalizedEditSection6.d;
                            View findViewById4 = view27 != null ? view27.findViewById(R$id.section_between_text_and_background) : linearLayout;
                            watermarkPersonalizedEditSection6.k0 = findViewById4;
                            if (findViewById4 != null) {
                                findViewById4.setVisibility(i);
                            }
                        } else if (companion3.isRestrictStyle(str6)) {
                            View view28 = watermarkPersonalizedEditSection6.d;
                            View view29 = view28 != null ? (RelativeLayout) view28.findViewById(R$id.rl_background_area) : linearLayout;
                            if (view29 != null) {
                                view29.setVisibility(8);
                            }
                        }
                    } else if (selectedType6 == SelectedType.BACKGROUND_COLOR) {
                        LinearLayout linearLayout18 = watermarkPersonalizedEditSection6.l0;
                        if (linearLayout18 != null) {
                            linearLayout18.setVisibility(0);
                        }
                    } else {
                        LinearLayout linearLayout19 = watermarkPersonalizedEditSection6.l0;
                        if (linearLayout19 != null) {
                            linearLayout19.setVisibility(8);
                        }
                    }
                    this.this$0.Q0 = rxn.x;
                    int i15 = com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.v0;
                    int a2 = g.b.a();
                    List<String> list8 = this.this$0.Q0;
                    if (list8 == null || !(!list8.isEmpty())) {
                        z2 = false;
                    }
                    if (!z2 || this.this$0.T0.contains(Integer.valueOf(a2))) {
                        z = false;
                    } else {
                        z = false;
                        this.this$0.T0.add(0, Integer.valueOf(a2));
                    }
                    this.this$0.K0 = z;
                    return;
                case 2:
                    rwn rwn = rxn.g;
                    if (!(rwn == null || (watermarkPersonalizedEditPictureAdapter = this.this$0.e0) == null)) {
                        Intrinsics.checkNotNullParameter(rwn, MapController.ITEM_LAYER_TAG);
                        watermarkPersonalizedEditPictureAdapter.c.add(rwn);
                        watermarkPersonalizedEditPictureAdapter.notifyItemInserted(watermarkPersonalizedEditPictureAdapter.c.indexOf(rwn));
                        watermarkPersonalizedEditPictureAdapter.notifyItemRangeChanged(0, watermarkPersonalizedEditPictureAdapter.c.size());
                        return;
                    }
                    return;
                case 3:
                    WatermarkPersonalizedEditSection$initTextEditLayout$1 watermarkPersonalizedEditSection$initTextEditLayout$12 = this.this$0.b0;
                    if (watermarkPersonalizedEditSection$initTextEditLayout$12 != null) {
                        watermarkPersonalizedEditSection$initTextEditLayout$12.O(rxn.n);
                    }
                    WatermarkPersonalizedEditSection$initTextEditLayout$1 watermarkPersonalizedEditSection$initTextEditLayout$13 = this.this$0.b0;
                    if (watermarkPersonalizedEditSection$initTextEditLayout$13 != null) {
                        watermarkPersonalizedEditSection$initTextEditLayout$13.notifyDataSetChanged();
                        return;
                    }
                    return;
                case 4:
                    WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter3 = this.this$0.e0;
                    if (watermarkPersonalizedEditPictureAdapter3 != null) {
                        int i16 = rxn.f;
                        watermarkPersonalizedEditPictureAdapter3.c.remove(i16);
                        watermarkPersonalizedEditPictureAdapter3.notifyItemRemoved(i16);
                        watermarkPersonalizedEditPictureAdapter3.notifyItemRangeChanged(0, watermarkPersonalizedEditPictureAdapter3.c.size());
                        return;
                    }
                    return;
                case 5:
                    StringBuilder sb = new StringBuilder("it.colorfulBgBitmap is null [");
                    if (rxn.e != null) {
                        z2 = false;
                    }
                    sb.append(z2);
                    sb.append(']');
                    kg8.K("WatermarkPersonalizedEditSection", sb.toString(), null);
                    Bitmap bitmap = rxn.e;
                    if (!(bitmap == null || (cOUIRoundImageView = this.this$0.s0) == null)) {
                        cOUIRoundImageView.setImageBitmap(bitmap);
                        return;
                    }
                    return;
                case 6:
                    WatermarkPersonalizedEditSection watermarkPersonalizedEditSection7 = this.this$0;
                    int i17 = WatermarkPersonalizedEditSection.i1;
                    er4.a aVar = new er4.a(R$style.COUIAlertDialog_BottomWarning, watermarkPersonalizedEditSection7.f, Integer.valueOf(com.support.appcompat.R$style.Theme_COUI_Dark_Yellow));
                    aVar.i(R$string.picture_editor_personalized_watermark_reset_dialog_title);
                    aVar.l(R$string.picture_editor_personalized_watermark_reset_dialog_msg);
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                    cOUIAlertDialogBuilder.setButtonLayoutDynamicLayout(false);
                    aVar.f(true);
                    cOUIAlertDialogBuilder.setNeutralButton(R$string.picture_editor_reset_dialog_neutral_btn, (DialogInterface.OnClickListener) new wwn(watermarkPersonalizedEditSection7));
                    aVar.n(com.oplus.gallery.basebiz.R$string.common_cancel, null);
                    aVar.a().k();
                    return;
                case 7:
                    WatermarkPersonalizedEditSection watermarkPersonalizedEditSection8 = this.this$0;
                    Bitmap bitmap2 = rxn.u;
                    if (bitmap2 != null) {
                        watermarkPersonalizedEditSection8.z = bitmap2;
                        if (watermarkPersonalizedEditSection8.A) {
                            ImageView imageView7 = watermarkPersonalizedEditSection8.y;
                            if (imageView7 != null) {
                                imageView7.setImageBitmap(bitmap2);
                            }
                        } else {
                            watermarkPersonalizedEditSection8.A = true;
                        }
                        if (!((Handler) watermarkPersonalizedEditSection8.Z0.getValue()).hasCallbacks(watermarkPersonalizedEditSection8.b1)) {
                            watermarkPersonalizedEditSection8.J0().a(0);
                            return;
                        }
                        return;
                    }
                    int i18 = WatermarkPersonalizedEditSection.i1;
                    watermarkPersonalizedEditSection8.getClass();
                    return;
                case 8:
                    WatermarkPersonalizedEditSection watermarkPersonalizedEditSection9 = this.this$0;
                    int i19 = WatermarkPersonalizedEditSection.i1;
                    watermarkPersonalizedEditSection9.v0(0);
                    return;
                case 9:
                    WatermarkPersonalizedEditSection watermarkPersonalizedEditSection10 = this.this$0;
                    int i20 = WatermarkPersonalizedEditSection.i1;
                    watermarkPersonalizedEditSection10.q0(0);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<Integer> {
        final /* synthetic */ WatermarkPersonalizedEditSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection) {
            super(0);
            this.this$0 = watermarkPersonalizedEditSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Resources resources;
            WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.this$0;
            int i = WatermarkPersonalizedEditSection.i1;
            Context context = watermarkPersonalizedEditSection.h;
            if (context == null || (resources = context.getResources()) == null) {
                return null;
            }
            return Integer.valueOf(resources.getDimensionPixelSize(R$dimen.picture3d_editor_personalise_text_list_menu_max_height));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkPersonalizedEditSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        String str;
        Object obj;
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Context context = this.h;
        Boolean bool = null;
        if (context != null) {
            int i2 = com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.v0;
            str = context.getString(g.b.a());
        } else {
            str = null;
        }
        this.S0 = str == null ? "" : str;
        boolean z = false;
        this.T0 = CollectionsKt.mutableListOf(Integer.valueOf(R$string.picture_editor_text_watermark_image_parameters), Integer.valueOf(R$string.picture_editor_text_watermark_time_and_site), Integer.valueOf(R$string.picture_editor_text_watermark_time), Integer.valueOf(R$string.picture_editor_text_watermark_site), Integer.valueOf(R$string.picture_editor_text_watermark_custom), Integer.valueOf(R$string.picture_editor_text_watermark_none));
        Map map = (Map) han.b(this.j, "WatermarkMasterVM/PersonalizedDataTransfer");
        if (map != null) {
            obj = map.get("personalized_data_from_camera");
        } else {
            obj = null;
        }
        bool = obj instanceof Boolean ? (Boolean) obj : bool;
        this.X0 = bool != null ? bool.booleanValue() : z;
        this.Y0 = LazyKt.lazy(new i(this));
        this.Z0 = LazyKt.lazy(j.INSTANCE);
        this.a1 = LazyKt.lazy(new o(this));
        this.b1 = new lu7(this, 6);
        this.d1 = LazyKt.lazy(h.INSTANCE);
        this.f1 = new m(this, ala);
        this.g1 = new g(this);
        this.h1 = new swn(this, ala);
    }

    public static ObjectAnimator E0(View view) {
        if (view != null) {
            view.setVisibility(0);
        }
        if (view != null) {
            view.setAlpha(0.0f);
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(new COUIInEaseInterpolator());
        Intrinsics.checkNotNull(ofFloat);
        return ofFloat;
    }

    public static String K0(String str, String str2) {
        boolean z;
        String str3;
        if (str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        if (!Intrinsics.areEqual(WatermarkMasterStyle.Companion.getSeries(str), WatermarkMasterStyle.SERIES_FILM) || !Intrinsics.areEqual(str, "personalize_film_2")) {
            return str2;
        }
        if (StringsKt__StringsJVMKt.endsWith$default(str2, "_dark", false, 2, null)) {
            StringBuilder sb = new StringBuilder();
            String substring = str2.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) str2, "_dark", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            sb.append(substring);
            sb.append("_vertical_dark");
            str3 = sb.toString();
        } else {
            str3 = str2.concat("_vertical");
        }
        return str3;
    }

    public static SelectedType M0(int i2) {
        boolean z;
        boolean z2 = false;
        if (i2 == R$id.btn_picture || i2 == R$id.btn_picture_edit) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return SelectedType.PICTURE;
        }
        if (i2 == R$id.btn_text || i2 == R$id.btn_text_edit) {
            z2 = true;
        }
        if (z2) {
            return SelectedType.TEXT;
        }
        if (i2 == R$id.btn_texture) {
            return SelectedType.TEXTURE;
        }
        if (i2 == R$id.btn_background_color) {
            return SelectedType.BACKGROUND_COLOR;
        }
        if (i2 == R$id.btn_composition_edit) {
            return SelectedType.COMPOSITION;
        }
        return SelectedType.NONE;
    }

    public static final void x0(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, int i2, String str, String str2, ArrayList arrayList) {
        watermarkPersonalizedEditSection.getClass();
        rxn rxn = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, 67108862);
        rxn.t = new vsn(Integer.valueOf(i2), EditAction.CHANGE_BACKGROUND, null, null, null, null, null, null, null, str, str2, null, ChangeBackgroundType.REMOTE_COLOR, null, null, null, null, arrayList, 501756);
        gmd<Unit> gmd = watermarkPersonalizedEditSection.q;
        if (gmd != null) {
            gmd.a(rxn);
        }
    }

    public static final void y0(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, int i2, String str) {
        String str2;
        boolean z;
        watermarkPersonalizedEditSection.getClass();
        rxn rxn = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, 67108862);
        String K0 = K0(watermarkPersonalizedEditSection.W0, str);
        if (K0 == null) {
            str2 = str;
        } else {
            str2 = K0;
        }
        if (str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            rxn.t = new vsn(Integer.valueOf(i2), EditAction.CHANGE_LOGO_VISIBILITY, null, null, null, str2, null, null, null, null, null, null, null, null, null, null, null, null, 1048540);
        } else {
            rxn.t = new vsn(Integer.valueOf(i2), EditAction.CHANGE_LOGO, null, null, null, str2, null, null, null, null, null, null, null, null, null, null, null, null, 1048540);
        }
        gmd<Unit> gmd = watermarkPersonalizedEditSection.q;
        if (gmd != null) {
            gmd.a(rxn);
        }
    }

    public static final ArrayList z0(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, qxn qxn) {
        String str;
        watermarkPersonalizedEditSection.getClass();
        ArrayList arrayList = new ArrayList();
        int i2 = 67108862;
        List<Pair<Integer, List<String>>> list = qxn.l;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                int intValue = ((Number) pair.getFirst()).intValue();
                List list2 = (List) pair.getSecond();
                rxn rxn = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, i2);
                rxn.t = new vsn(Integer.valueOf(intValue), EditAction.CHANGE_TEXT_COLORS, null, null, null, null, null, null, null, null, null, null, null, list2, null, null, null, null, 1015804);
                arrayList.add(rxn);
                i2 = 67108862;
            }
        }
        List<rwn> list3 = qxn.g;
        if (list3 != null) {
            int i3 = watermarkPersonalizedEditSection.e1;
            if (i3 < 0 || i3 >= list3.size()) {
                watermarkPersonalizedEditSection.e1 = 0;
            }
            rwn rwn = (rwn) CollectionsKt.getOrNull(list3, watermarkPersonalizedEditSection.e1);
            if (!(rwn == null || (str = rwn.g) == null)) {
                int viewId = list3.get(watermarkPersonalizedEditSection.e1).getViewId();
                rxn rxn2 = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, 67108862);
                rxn2.t = new vsn(Integer.valueOf(viewId), EditAction.CHANGE_LOGO_REMOTE, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, 1048540);
                arrayList.add(rxn2);
            }
            int i4 = watermarkPersonalizedEditSection.e1;
            WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter = watermarkPersonalizedEditSection.e0;
            if (watermarkPersonalizedEditPictureAdapter != null) {
                watermarkPersonalizedEditPictureAdapter.O(list3);
                watermarkPersonalizedEditPictureAdapter.L(i4);
            }
            EditorLinearListView editorLinearListView = watermarkPersonalizedEditSection.d0;
            if (editorLinearListView != null) {
                editorLinearListView.scrollToPosition(i4);
            }
        }
        return arrayList;
    }

    public final void A0(int i2) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.LayoutParams layoutParams5;
        ala<EditingFragment, EditingVM> ala = this.c;
        int i12 = ala.Y().i1(false);
        int k12 = ala.Y().k1(false);
        int O0 = ala.Y().O0(false);
        int i3 = j1;
        BaseActivity baseActivity = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams4 = null;
        if (i2 == i3) {
            int dimensionPixelSize = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_personalise_land_preview_container_margin_horizontal);
            int dimensionPixelSize2 = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_personalise_land_tool_container_width);
            ImageView imageView = this.y;
            if (imageView != null) {
                layoutParams3 = imageView.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
            } else {
                marginLayoutParams2 = null;
            }
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.leftMargin = O0 + dimensionPixelSize;
                ImageView imageView2 = this.y;
                if (imageView2 != null) {
                    imageView2.setLayoutParams(marginLayoutParams2);
                }
            }
            ScrollView scrollView = this.C;
            if (scrollView != null) {
                layoutParams4 = scrollView.getLayoutParams();
            } else {
                layoutParams4 = null;
            }
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
            } else {
                marginLayoutParams3 = null;
            }
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.rightMargin = dimensionPixelSize + k12;
                ScrollView scrollView2 = this.C;
                if (scrollView2 != null) {
                    scrollView2.setLayoutParams(marginLayoutParams3);
                }
            }
            View view = this.B;
            if (view != null) {
                layoutParams5 = view.getLayoutParams();
            } else {
                layoutParams5 = null;
            }
            if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams5;
            }
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.width = dimensionPixelSize2 + k12;
                View view2 = this.B;
                if (view2 != null) {
                    view2.setLayoutParams(marginLayoutParams4);
                }
            }
        } else if (i2 == k1) {
            int dimensionPixelSize3 = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_personalise_medium_layout_margin_bottom);
            ImageView imageView3 = this.y;
            if (imageView3 != null) {
                layoutParams = imageView3.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i12 + dimensionPixelSize3;
                ImageView imageView4 = this.y;
                if (imageView4 != null) {
                    imageView4.setLayoutParams(marginLayoutParams);
                }
            }
            ScrollView scrollView3 = this.C;
            if (scrollView3 != null) {
                layoutParams2 = scrollView3.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams2;
            }
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.bottomMargin = i12 + dimensionPixelSize3;
                ScrollView scrollView4 = this.C;
                if (scrollView4 != null) {
                    scrollView4.setLayoutParams(marginLayoutParams4);
                }
            }
        }
    }

    public final void B0(int i2, String str, int i3, int i4, boolean z) {
        List<String> list;
        WatermarkPersonalizedEditSection$initTextEditLayout$1 watermarkPersonalizedEditSection$initTextEditLayout$1;
        List<T> list2;
        oxn oxn;
        Map.Entry<Integer, Pair<String, String>> a2;
        String str2;
        String str3 = str;
        String N0 = N0(this.T0.get(i3).intValue());
        if (!(N0 == null || (list = this.Q0) == null)) {
            if (!list.contains(str3) || z) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!Intrinsics.areEqual((String) obj, str3)) {
                        arrayList.add(obj);
                    }
                }
                if (!(!arrayList.isEmpty())) {
                    arrayList = null;
                }
                if (!(arrayList == null || (str2 = (String) CollectionsKt___CollectionsKt.random(arrayList, Random.Default)) == null)) {
                    str3 = str2;
                }
                WatermarkPersonalizedEditSection$initTextEditLayout$1 watermarkPersonalizedEditSection$initTextEditLayout$12 = this.b0;
                if (!(watermarkPersonalizedEditSection$initTextEditLayout$12 == null || (list2 = watermarkPersonalizedEditSection$initTextEditLayout$12.c) == 0 || (oxn = (oxn) list2.get(i2)) == null)) {
                    Intrinsics.checkNotNull(oxn);
                    gmd<Map.Entry<Integer, Pair<String, String>>> gmd = this.v;
                    if (!(gmd == null || (a2 = gmd.a(N0)) == null)) {
                        Intrinsics.checkNotNullParameter(N0, "<set-?>");
                        oxn.b = N0;
                        oxn.a(str3);
                        int intValue = a2.getKey().intValue();
                        String str4 = oxn.c;
                        rxn rxn = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, 67108862);
                        rxn.t = new vsn(Integer.valueOf(i4), EditAction.CHANGE_TEXT_SOURCE, Integer.valueOf(intValue), null, str4, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048552);
                        gmd<Unit> gmd2 = this.q;
                        if (gmd2 != null) {
                            gmd2.a(rxn);
                        }
                    }
                }
                if (z && (watermarkPersonalizedEditSection$initTextEditLayout$1 = this.b0) != null) {
                    watermarkPersonalizedEditSection$initTextEditLayout$1.notifyItemChanged(i2);
                }
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(bVar, "config");
        boolean t = kw6.t(bVar);
        if (bVar.g.f14056a == AppUiResponder.ScreenMode.LARGE) {
            z = true;
        } else {
            z = false;
        }
        boolean booleanValue = bVar.i.f14056a.booleanValue();
        boolean booleanValue2 = bVar.h.f14056a.booleanValue();
        boolean e2 = bq4.e("is_multi_display", false, 6);
        boolean c2 = yt4.c(this.f);
        if (booleanValue || booleanValue2 || (!t && ((e2 && c2) || !z))) {
            return i1;
        }
        return j1;
    }

    public final void C0(int i2, int i3, String str) {
        rxn rxn = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, 67108862);
        rxn.t = new vsn(Integer.valueOf(i2), EditAction.CHANGE_TEXT_SOURCE, Integer.valueOf(i3), str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048560);
        gmd<Unit> gmd = this.q;
        if (gmd != null) {
            gmd.a(rxn);
        }
    }

    public final ObjectAnimator F0(int i2, View view) {
        if (i2 != j1 && i2 != k1) {
            return null;
        }
        float dimensionPixelSize = (float) this.f.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_personalise_page_transform_translation_x_offset);
        if (view != null) {
            view.setTranslationX(dimensionPixelSize);
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", dimensionPixelSize, 0.0f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(new COUIMoveEaseInterpolator());
        return ofFloat;
    }

    public final ObjectAnimator G0(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(180L);
        ofFloat.setInterpolator(new COUIOutEaseInterpolator());
        Intrinsics.checkNotNull(ofFloat);
        return ofFloat;
    }

    public final ObjectAnimator H0(int i2, View view) {
        if (i2 != j1 && i2 != k1) {
            return null;
        }
        float dimensionPixelSize = (float) this.f.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_personalise_page_transform_translation_x_offset);
        if (view != null) {
            view.setTranslationX(0.0f);
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, dimensionPixelSize);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(new COUIMoveEaseInterpolator());
        return ofFloat;
    }

    public final void I0() {
        AnimatorSet animatorSet = this.D0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.E0;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = this.F0;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        AnimatorSet animatorSet4 = this.G0;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        View view = this.d;
        if (view != null) {
            u0(view);
            this.d = null;
        }
    }

    public final rtb J0() {
        return (rtb) this.Y0.getValue();
    }

    public final View L0() {
        return this.c.e();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.pv0
    public final void N(tpe.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "func");
        AnimatorSet animatorSet = this.F0;
        if (animatorSet != null) {
            animatorSet.addListener(new lxn(cVar));
        }
        AnimatorSet animatorSet2 = this.G0;
        if (animatorSet2 != null) {
            animatorSet2.addListener(new mxn(cVar));
        }
    }

    public final String N0(int i2) {
        String string;
        int i3 = com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.v0;
        if (i2 == g.b.a()) {
            return this.S0;
        }
        Context context = this.h;
        if (context == null || (string = context.getString(i2)) == null) {
            return null;
        }
        return string;
    }

    public final ViewGroup O0(SelectedType selectedType, String str) {
        switch (f.f15113a[selectedType.ordinal()]) {
            case 1:
                if (!WatermarkMasterStyle.Companion.isSupportLogoEdit(str) || !this.L0) {
                    return this.a0;
                }
                return this.d0;
            case 2:
                return this.d0;
            case 3:
                return this.a0;
            case 4:
                return this.f0;
            case 5:
                return this.l0;
            case 6:
                if (this.R0) {
                    return this.y0;
                }
                return this.u0;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void P0() {
        ConstraintLayout constraintLayout;
        ImageView imageView = (ImageView) this.c.e().findViewById(R$id.rl_preview_container_layout);
        RelativeLayout.LayoutParams layoutParams = null;
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(this.h1);
            Bitmap bitmap = this.z;
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
            }
        } else {
            imageView = null;
        }
        this.y = imageView;
        RelativeLayout relativeLayout = (RelativeLayout) L0().findViewById(R$id.rl_preview_and_tool_container_layout);
        if (relativeLayout == null) {
            relativeLayout = null;
        } else if (this.X0) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            relativeLayout.setBackgroundColor(context.getColor(R$color.picture3d_editor_personalise_bg_color));
        }
        this.F = relativeLayout;
        RelativeLayout relativeLayout2 = (RelativeLayout) L0().findViewById(R$id.rl_preview_area_background);
        this.C = (ScrollView) L0().findViewById(R$id.sv_tool_container);
        this.B = L0().findViewById(R$id.cl_tool_container);
        this.E = (RelativeLayout) L0().findViewById(R$id.rl_bottom_tool_layout);
        FrameLayout frameLayout = (FrameLayout) L0().findViewById(R$id.il_bottom_tool_layout);
        this.D = L0().findViewById(R$id.divider_line);
        ViewGroup viewGroup = this.e;
        if (viewGroup != null && (constraintLayout = (ConstraintLayout) viewGroup.findViewById(R$id.photo_editor_personalise_framework)) != null) {
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            }
            if (layoutParams != null) {
                layoutParams.addRule(2, R$id.title_bar_container);
            }
        }
    }

    public final boolean Q0() {
        boolean z = this.X0;
        Lazy lazy = this.d1;
        if (z) {
            return CollectionsKt.contains((List) lazy.getValue(), this.c1);
        }
        com.oplus.gallery.photoeditor.editingvvm.preview.d dVar = (com.oplus.gallery.photoeditor.editingvvm.preview.d) han.b(this.j, "PreviewVM/PreviewAnimationState");
        if (dVar != null) {
            return ((List) lazy.getValue()).contains(dVar);
        }
        return false;
    }

    public final void R0(RectF rectF) {
        gmd<Unit> gmd = this.r;
        if (gmd != null) {
            gmd<Unit> gmd2 = this.s;
            if (gmd2 != null) {
                gmd2.a(Boolean.TRUE);
            }
            gmd<Unit> gmd3 = this.t;
            if (gmd3 != null) {
                gmd3.a(LayoutChaneAnimationType.REVERT);
            }
            gmd.a(rectF);
        }
    }

    public final void S0(int i2, EditorLinearListView editorLinearListView) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (i2 == j1 || i2 == k1) {
            if (editorLinearListView != null) {
                editorLinearListView.setLayoutManager(new GridLayoutManager(this.f) { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection$setListViewLayoutParams$1
                    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    public final boolean canScrollVertically() {
                        return false;
                    }
                });
            }
            if (this.K0 && editorLinearListView != null) {
                editorLinearListView.addItemDecoration(new RecyclerView.ItemDecoration(this) { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection$setListViewLayoutParams$2

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ WatermarkPersonalizedEditSection f15118a;

                    {
                        this.f15118a = r1;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                        Integer num;
                        Intrinsics.checkNotNullParameter(rect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(recyclerView, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        int i3 = WatermarkPersonalizedEditSection.i1;
                        Resources resources = this.f15118a.g;
                        if (resources != null) {
                            num = Integer.valueOf(resources.getDimensionPixelSize(R$dimen.picture3d_editor_personalise_item_offset));
                        } else {
                            num = null;
                        }
                        Intrinsics.checkNotNull(num);
                        rect.top = num.intValue();
                    }
                });
            }
        } else if (WatermarkMasterStyle.Companion.isMasterSignSeriesStyle(this.W0) && this.K0) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
            if (editorLinearListView != null) {
                layoutParams = editorLinearListView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (editorLinearListView != null) {
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = 0;
                    marginLayoutParams2 = marginLayoutParams;
                }
                editorLinearListView.setLayoutParams(marginLayoutParams2);
            }
            if (editorLinearListView != null) {
                editorLinearListView.addItemDecoration(new RecyclerView.ItemDecoration(this) { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection$setListViewLayoutParams$4

                    /* renamed from: a  reason: collision with root package name */
                    public final Lazy f15119a;

                    /* compiled from: WatermarkPersonalizedEditSection.kt */
                    /* loaded from: classes10.dex */
                    public static final class a extends Lambda implements Function0<Integer> {
                        final /* synthetic */ WatermarkPersonalizedEditSection this$0;

                        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                        public a(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection) {
                            super(0);
                            this.this$0 = watermarkPersonalizedEditSection;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Integer invoke() {
                            WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.this$0;
                            int i = WatermarkPersonalizedEditSection.i1;
                            Resources resources = watermarkPersonalizedEditSection.g;
                            Integer valueOf = resources != null ? Integer.valueOf(resources.getDimensionPixelSize(R$dimen.picture3d_editor_personalise_picture_list_margin_bottom)) : null;
                            Intrinsics.checkNotNull(valueOf);
                            return valueOf;
                        }
                    }

                    {
                        this.f15119a = LazyKt.lazy(new a(r2));
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(rect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(recyclerView, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(rect, view, recyclerView, state);
                        TextView textView = (TextView) view.findViewById(R$id.logo_tv);
                        if (textView != null) {
                            int lineCount = textView.getLineCount();
                            Lazy lazy = this.f15119a;
                            if (lineCount == 1) {
                                rect.bottom = ((Number) lazy.getValue()).intValue();
                            } else {
                                rect.bottom = ((Number) lazy.getValue()).intValue() - textView.getLineHeight();
                            }
                        }
                    }
                });
            }
        }
    }

    public final void T0(int i2) {
        ConstraintLayout constraintLayout;
        View view = this.d;
        if (view instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) view;
        } else {
            constraintLayout = null;
        }
        if (constraintLayout != null) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            int i3 = R$id.rl_preview_container_layout;
            constraintSet.clear(i3, 4);
            constraintSet.constrainHeight(i3, i2);
            constraintSet.applyTo(constraintLayout);
            return;
        }
        kg8.G(3, "WatermarkPersonalizedEditSection", "[setPreviewConstraintWithHeight] sectionContentView is null, cannot do");
    }

    public final void U0(int i2, int i3, int i4) {
        List<T> list;
        oxn oxn;
        Context context;
        String string;
        String str;
        WatermarkMasterStyle watermarkMasterStyle;
        WatermarkElement findElementById;
        WatermarkElement.ElementContent content;
        WatermarkPersonalizedEditSection$initTextEditLayout$1 watermarkPersonalizedEditSection$initTextEditLayout$1 = this.b0;
        if (watermarkPersonalizedEditSection$initTextEditLayout$1 != null && (list = watermarkPersonalizedEditSection$initTextEditLayout$1.c) != 0 && (oxn = (oxn) list.get(i2)) != null && (context = this.h) != null && (string = context.getString(this.T0.get(i3).intValue())) != null) {
            Intrinsics.checkNotNull(string);
            String str2 = "";
            if (Intrinsics.areEqual(oxn.b, context.getString(R$string.picture_editor_text_watermark_custom))) {
                str = oxn.c;
            } else {
                gmd<WatermarkMasterStyle> gmd = this.u;
                if (gmd != null) {
                    watermarkMasterStyle = gmd.a(new Object[0]);
                } else {
                    watermarkMasterStyle = null;
                }
                if (watermarkMasterStyle == null || (findElementById = watermarkMasterStyle.findElementById(i4)) == null || (content = findElementById.getContent()) == null || (str = content.getContent()) == null) {
                    str = str2;
                }
            }
            n nVar = new n(i2, i4, this, string);
            Intrinsics.checkNotNullParameter(context, "context");
            String string2 = context.getString(R$string.picture_editor_text_watermark_custom_title);
            if (string2 == null) {
                string2 = str2;
            }
            if (str == null) {
                str = str2;
            }
            String string3 = context.getResources().getString(R$string.picture_editor_text_watermark_custom_hint);
            if (string3 != null) {
                str2 = string3;
            }
            CustomInfoEditDialogHelper customInfoEditDialogHelper = new CustomInfoEditDialogHelper(context, com.support.appcompat.R$style.Theme_COUI_Dark_Yellow, R$style.COUIAlertDialog_BottomWarning);
            customInfoEditDialogHelper.c = string2;
            customInfoEditDialogHelper.d = str;
            customInfoEditDialogHelper.e = str2;
            customInfoEditDialogHelper.f = true;
            customInfoEditDialogHelper.g = 20;
            customInfoEditDialogHelper.h = true;
            customInfoEditDialogHelper.m = nVar;
            customInfoEditDialogHelper.n = null;
            customInfoEditDialogHelper.j = true;
            customInfoEditDialogHelper.i = true;
            customInfoEditDialogHelper.k = true;
            this.B0 = customInfoEditDialogHelper;
            customInfoEditDialogHelper.show();
        }
    }

    public final void V0(COUIButton cOUIButton, boolean z) {
        TextPaint textPaint = null;
        if (z) {
            if (cOUIButton != null) {
                cOUIButton.setDrawableColor(this.V);
            }
            if (cOUIButton != null) {
                cOUIButton.setTextColor(this.W);
            }
            if (cOUIButton != null) {
                textPaint = cOUIButton.getPaint();
            }
            if (textPaint != null) {
                textPaint.setStrokeWidth(1.0f);
            }
            if (textPaint != null) {
                textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
                return;
            }
            return;
        }
        if (cOUIButton != null) {
            cOUIButton.setDrawableColor(this.X);
        }
        if (cOUIButton != null) {
            cOUIButton.setTextColor(this.Y);
        }
        if (cOUIButton != null) {
            textPaint = cOUIButton.getPaint();
        }
        if (textPaint != null) {
            textPaint.setStrokeWidth(0.0f);
        }
        if (textPaint != null) {
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
    }

    public final void W0(int i2) {
        TextView textView;
        if (i2 == 0) {
            TextView textView2 = this.g0;
            if (textView2 != null) {
                textView2.setText(R$string.picture_editor_text_watermark_font_size_small);
            }
        } else if (i2 == 1) {
            TextView textView3 = this.g0;
            if (textView3 != null) {
                textView3.setText(R$string.picture_editor_text_watermark_font_size_medium);
            }
        } else if (i2 == 2 && (textView = this.g0) != null) {
            textView.setText(R$string.picture_editor_text_watermark_font_size_large);
        }
    }

    public final void X0(SelectedType selectedType, String str) {
        boolean z;
        ViewGroup viewGroup;
        int i2;
        int i3;
        ValueAnimator valueAnimator;
        int i4;
        int i5;
        ValueAnimator valueAnimator2;
        ViewTreeObserver viewTreeObserver;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i6;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i7;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int i8;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        int i9;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        int i10;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        int i11;
        AnimatorSet animatorSet;
        ViewGroup O0 = O0(this.C0, str);
        ViewGroup O02 = O0(selectedType, str);
        if (!(O02 == null && O0 == null) && !Intrinsics.areEqual(O0, O02)) {
            AnimatorSet animatorSet2 = this.D0;
            if (animatorSet2 == null || !animatorSet2.isRunning()) {
                z = false;
            } else {
                z = true;
            }
            if (z && (animatorSet = this.D0) != null) {
                animatorSet.cancel();
            }
            RectF rectF = null;
            if (O02 == null) {
                viewGroup = null;
            } else {
                ViewParent parent = O02.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                viewGroup = (ViewGroup) parent;
            }
            if (O02 != null) {
                O02.setAlpha(0.0f);
            }
            if (O02 != null) {
                O02.setVisibility(0);
            }
            if (O0 == null) {
                i2 = 0;
            } else {
                int height = O0.getHeight();
                ViewGroup.LayoutParams layoutParams = O0.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams5 = null;
                }
                if (marginLayoutParams5 != null) {
                    i10 = marginLayoutParams5.topMargin;
                } else {
                    i10 = 0;
                }
                int i12 = height + i10;
                ViewGroup.LayoutParams layoutParams2 = O0.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams2;
                } else {
                    marginLayoutParams6 = null;
                }
                if (marginLayoutParams6 != null) {
                    i11 = marginLayoutParams6.bottomMargin;
                } else {
                    i11 = 0;
                }
                i2 = i12 + i11;
            }
            if (!(viewGroup == null || O02 == null)) {
                int width = viewGroup.getWidth();
                ViewGroup.LayoutParams layoutParams3 = O02.getLayoutParams();
                if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                } else {
                    marginLayoutParams3 = null;
                }
                if (marginLayoutParams3 != null) {
                    i8 = marginLayoutParams3.leftMargin;
                } else {
                    i8 = 0;
                }
                int i13 = width - i8;
                ViewGroup.LayoutParams layoutParams4 = O02.getLayoutParams();
                if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                } else {
                    marginLayoutParams4 = null;
                }
                if (marginLayoutParams4 != null) {
                    i9 = marginLayoutParams4.rightMargin;
                } else {
                    i9 = 0;
                }
                O02.measure(View.MeasureSpec.makeMeasureSpec(i13 - i9, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
            if (O02 == null) {
                i3 = 0;
            } else {
                int measuredHeight = O02.getMeasuredHeight();
                ViewGroup.LayoutParams layoutParams5 = O02.getLayoutParams();
                if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5;
                } else {
                    marginLayoutParams = null;
                }
                if (marginLayoutParams != null) {
                    i6 = marginLayoutParams.topMargin;
                } else {
                    i6 = 0;
                }
                int i14 = measuredHeight + i6;
                ViewGroup.LayoutParams layoutParams6 = O02.getLayoutParams();
                if (layoutParams6 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams6;
                } else {
                    marginLayoutParams2 = null;
                }
                if (marginLayoutParams2 != null) {
                    i7 = marginLayoutParams2.bottomMargin;
                } else {
                    i7 = 0;
                }
                i3 = i14 + i7;
            }
            int i15 = i2 - i3;
            if (i15 > 0) {
                valueAnimator = ValueAnimator.ofInt(0, i15);
            } else {
                valueAnimator = ValueAnimator.ofInt(-i15, 0);
            }
            valueAnimator.addUpdateListener(new twn(viewGroup, 0));
            Intrinsics.checkNotNull(valueAnimator);
            int C = C(this.c.Y().k());
            ImageView imageView = this.y;
            if (imageView != null) {
                i4 = imageView.getHeight();
            } else {
                i4 = 0;
            }
            RelativeLayout relativeLayout = this.F;
            if (relativeLayout != null) {
                i5 = relativeLayout.getHeight();
            } else {
                i5 = 0;
            }
            if (!this.X0 || C != i1) {
                valueAnimator2 = null;
            } else {
                T0(i4);
                valueAnimator2 = ValueAnimator.ofInt(i4, i5 - i3);
                valueAnimator2.addUpdateListener(new kk2(this, 2));
            }
            cxn cxn = new cxn(viewGroup, valueAnimator);
            if (!(viewGroup == null || (viewTreeObserver = viewGroup.getViewTreeObserver()) == null)) {
                viewTreeObserver.addOnPreDrawListener(cxn);
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(O0, "alpha", 1.0f, 0.0f);
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(new COUIMoveEaseInterpolator());
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(O02, "alpha", 0.0f, 1.0f);
            ofFloat2.setDuration(300L);
            ofFloat2.setInterpolator(new COUIInEaseInterpolator());
            valueAnimator.setDuration(350L);
            valueAnimator.setInterpolator(new COUIMoveEaseInterpolator());
            if (valueAnimator2 != null) {
                valueAnimator2.setDuration(350L);
            }
            if (valueAnimator2 != null) {
                valueAnimator2.setInterpolator(new COUIMoveEaseInterpolator());
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.D0 = animatorSet3;
            FrameLayout frameLayout = this.m0;
            if (frameLayout != null) {
                frameLayout.setOnClickListener(null);
            }
            FrameLayout frameLayout2 = this.o0;
            if (frameLayout2 != null) {
                frameLayout2.setOnClickListener(null);
            }
            FrameLayout frameLayout3 = this.q0;
            if (frameLayout3 != null) {
                frameLayout3.setOnClickListener(null);
            }
            WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter = this.e0;
            if (watermarkPersonalizedEditPictureAdapter != null) {
                watermarkPersonalizedEditPictureAdapter.f = null;
            }
            WatermarkPersonalizedEditSection$initCompositionEditLayout$3 watermarkPersonalizedEditSection$initCompositionEditLayout$3 = this.j0;
            if (watermarkPersonalizedEditSection$initCompositionEditLayout$3 != null) {
                watermarkPersonalizedEditSection$initCompositionEditLayout$3.f = null;
            }
            if (valueAnimator2 != null) {
                animatorSet3.play(valueAnimator2);
            }
            animatorSet3.playTogether(ofFloat, valueAnimator);
            animatorSet3.play(ofFloat2).after(133);
            animatorSet3.addListener(new o(valueAnimator2, this, O02, O0, viewGroup, cxn, selectedType));
            int i16 = i3 - i2;
            gmd<Unit> gmd = this.s;
            if (gmd != null) {
                gmd.a(Boolean.TRUE);
            }
            gmd<Unit> gmd2 = this.t;
            if (gmd2 != null) {
                gmd2.a(LayoutChaneAnimationType.REVERT);
            }
            mth mth = (mth) han.b(this.j, "PreviewVM/PreviewAnimationProperties");
            if (mth != null) {
                rectF = mth.i;
            }
            RectF rectF2 = new RectF(rectF);
            rectF2.bottom -= (float) i16;
            gmd<Unit> gmd3 = this.r;
            if (gmd3 != null) {
                gmd3.a(rectF2);
            }
            animatorSet3.start();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        AppUiResponder.b bVar = pd6.f8441a;
        AppUiResponder.b bVar2 = this.U0;
        if (bVar2 != null && bVar.c(bVar2)) {
            kg8.c("WatermarkPersonalizedEditSection", 3, l.INSTANCE);
            I0();
            View b2 = this.k.b(i2);
            if (b2 == null) {
                b2 = n0().inflate(i2, this.e, false);
            }
            this.d = b2;
            if (b2 != null) {
                f0(b2, null);
            }
            this.I0 = true;
            P0();
            gmd<Unit> gmd = this.q;
            if (gmd != null) {
                gmd.a(new rxn(WatermarkPersonalizedEditUiBeanId.INIT_DATA, 67108862));
            }
        }
        this.U0 = bVar;
        A0(i2);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section
    public final void c0() {
        boolean z;
        boolean z2;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        boolean z3;
        AnimatorSet animatorSet3;
        if (this.X0) {
            AnimatorSet animatorSet4 = this.G0;
            if (animatorSet4 == null || !animatorSet4.isRunning()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3 && (animatorSet3 = this.G0) != null) {
                animatorSet3.cancel();
            }
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                View view = this.d;
                if (view != null) {
                    view.setVisibility(0);
                    view.setTranslationX((float) viewGroup.getWidth());
                    ObjectAnimator a2 = nd6.a(view, true, 350, new COUIInEaseInterpolator(), 0);
                    ObjectAnimator b2 = nd6.b(view, viewGroup.getWidth(), 0, 350, new COUIInEaseInterpolator());
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.G0 = animatorSet5;
                    animatorSet5.playTogether(a2, b2);
                    animatorSet5.addListener(new dxn(view));
                    animatorSet5.start();
                    if (Unit.INSTANCE == null) {
                        view.setAlpha(1.0f);
                        view.setTranslationX(0.0f);
                    }
                }
                ObjectAnimator a3 = nd6.a(this.y, true, 350, new COUIInEaseInterpolator(), 0);
                this.H0 = a3;
                if (a3 != null) {
                    a3.addListener(new exn(this));
                    return;
                }
                return;
            }
            return;
        }
        AnimatorSet animatorSet6 = this.E0;
        if (animatorSet6 == null || !animatorSet6.isRunning()) {
            z = false;
        } else {
            z = true;
        }
        if (z && (animatorSet2 = this.E0) != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet7 = this.F0;
        if (animatorSet7 == null || !animatorSet7.isRunning()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && (animatorSet = this.F0) != null) {
            animatorSet.cancel();
        }
        int C = C(this.c.Y().k());
        ValueAnimator valueAnimator = null;
        ObjectAnimator E0 = E0(null);
        ObjectAnimator E02 = E0(this.B);
        ObjectAnimator E03 = E0(this.E);
        ObjectAnimator E04 = E0(this.D);
        ObjectAnimator F0 = F0(C, this.B);
        ObjectAnimator F02 = F0(C, this.D);
        View view2 = this.B;
        if (C == j1 || C == k1) {
            valueAnimator = ValueAnimator.ofInt(this.f.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_personalise_page_transform_translation_x_offset), 0);
            valueAnimator.setDuration(450L);
            valueAnimator.setInterpolator(new COUIMoveEaseInterpolator());
            valueAnimator.addUpdateListener(new hl2(view2, 1));
            valueAnimator.addListener(new bxn(view2));
        }
        AnimatorSet animatorSet8 = new AnimatorSet();
        this.E0 = animatorSet8;
        animatorSet8.play(E0).with(E02).with(E03).after(180);
        animatorSet8.play(E04).after(180);
        if (F0 != null) {
            animatorSet8.play(F0);
        }
        if (F02 != null) {
            animatorSet8.play(F02);
        }
        if (valueAnimator != null) {
            animatorSet8.play(valueAnimator);
        }
        AnimatorSet animatorSet9 = this.E0;
        if (animatorSet9 != null) {
            animatorSet9.start();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section
    public final void d0() {
        boolean z;
        boolean z2;
        ValueAnimator valueAnimator;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        boolean z3;
        View view;
        AnimatorSet animatorSet3;
        this.M0 = false;
        if (this.X0) {
            AnimatorSet animatorSet4 = this.G0;
            if (animatorSet4 == null || !animatorSet4.isRunning()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3 && (animatorSet3 = this.G0) != null) {
                animatorSet3.cancel();
            }
            ViewGroup viewGroup = this.e;
            if (viewGroup != null && (view = this.d) != null) {
                ObjectAnimator a2 = nd6.a(view, false, 250, new COUIOutEaseInterpolator(), 0);
                ObjectAnimator b2 = nd6.b(view, 0, viewGroup.getWidth(), 250, new COUIOutEaseInterpolator());
                AnimatorSet animatorSet5 = new AnimatorSet();
                this.G0 = animatorSet5;
                animatorSet5.playTogether(a2, b2);
                animatorSet5.addListener(new fxn(view));
                animatorSet5.start();
                if (Unit.INSTANCE == null) {
                    view.setVisibility(4);
                    return;
                }
                return;
            }
            return;
        }
        rxn rxn = new rxn(WatermarkPersonalizedEditUiBeanId.OPERATING_ANIMATOR_UPDATE, 67108862);
        rxn.s = new rde(AnimatorUpdateType.ENTERING, 250, new COUIInEaseInterpolator(), 180);
        AnimatorSet animatorSet6 = this.E0;
        if (animatorSet6 == null || !animatorSet6.isRunning()) {
            z = false;
        } else {
            z = true;
        }
        if (z && (animatorSet2 = this.E0) != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet7 = this.F0;
        if (animatorSet7 == null || !animatorSet7.isRunning()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && (animatorSet = this.F0) != null) {
            animatorSet.cancel();
        }
        int C = C(this.c.Y().k());
        ObjectAnimator G0 = G0(null);
        ObjectAnimator G02 = G0(this.B);
        ObjectAnimator G03 = G0(this.E);
        ObjectAnimator G04 = G0(this.D);
        ObjectAnimator H0 = H0(C, this.B);
        ObjectAnimator H02 = H0(C, this.D);
        View view2 = this.B;
        if (C == j1 || C == k1) {
            ValueAnimator ofInt = ValueAnimator.ofInt(0, this.f.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_personalise_page_transform_translation_x_offset));
            ofInt.setDuration(450L);
            ofInt.setInterpolator(new COUIMoveEaseInterpolator());
            ofInt.addUpdateListener(new uwn(view2, 0));
            valueAnimator = ofInt;
        } else {
            valueAnimator = null;
        }
        AnimatorSet animatorSet8 = new AnimatorSet();
        this.F0 = animatorSet8;
        animatorSet8.playTogether(G0, G02, G03, G04);
        if (H0 != null) {
            animatorSet8.play(H0);
        }
        if (H02 != null) {
            animatorSet8.play(H02);
        }
        if (valueAnimator != null) {
            animatorSet8.play(valueAnimator);
        }
        animatorSet8.addListener(new k(this, H0, H02, valueAnimator, rxn));
        animatorSet8.start();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.photo_editor_ui_framework;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.pv0
    public final boolean m() {
        AnimatorSet animatorSet = this.F0;
        if (animatorSet != null) {
            return animatorSet.isRunning();
        }
        AnimatorSet animatorSet2 = this.G0;
        if (animatorSet2 != null) {
            return animatorSet2.isRunning();
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        FrameBackgroundColor frameBackgroundColor;
        boolean z7;
        String str;
        Intrinsics.checkNotNullParameter(view, "v");
        int id = view.getId();
        int i2 = R$id.btn_picture;
        boolean z8 = true;
        if (id == i2 || id == R$id.btn_text) {
            z = true;
        } else {
            z = false;
        }
        if (!z && id != R$id.btn_background_color) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && id != R$id.btn_texture) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            int id2 = view.getId();
            SelectedType M0 = M0(id2);
            if (this.C0 == M0 || Q0()) {
                kg8.c("WatermarkPersonalizedEditSection", 3, new ywn(this, M0));
                return;
            }
            V0(this.H, false);
            V0(this.O, false);
            V0(this.P, false);
            V0(this.Q, false);
            X0(M0, this.W0);
            if (id2 == i2) {
                V0(this.H, true);
                this.C0 = SelectedType.PICTURE;
            } else if (id2 == R$id.btn_text) {
                V0(this.O, true);
                this.C0 = SelectedType.TEXT;
            } else if (id2 == R$id.btn_background_color) {
                V0(this.P, true);
                this.C0 = SelectedType.BACKGROUND_COLOR;
            } else if (id2 == R$id.btn_texture) {
                V0(this.Q, true);
                this.C0 = SelectedType.TEXTURE;
            }
        } else {
            int i3 = R$id.btn_picture_edit;
            if (id == i3 || id == R$id.btn_text_edit) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z4 && id != R$id.btn_composition_edit) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5) {
                int id3 = view.getId();
                SelectedType M02 = M0(id3);
                if (this.C0 == M02 || Q0()) {
                    kg8.c("WatermarkPersonalizedEditSection", 3, new zwn(this, M02));
                    return;
                }
                V0(this.S, false);
                V0(this.T, false);
                V0(this.U, false);
                X0(M02, this.W0);
                if (id3 == i3) {
                    V0(this.S, true);
                    this.C0 = SelectedType.PICTURE;
                } else if (id3 == R$id.btn_text_edit) {
                    V0(this.T, true);
                    this.C0 = SelectedType.TEXT;
                } else if (id3 == R$id.btn_composition_edit) {
                    V0(this.U, true);
                    this.C0 = SelectedType.COMPOSITION;
                }
            } else {
                int i4 = R$id.fl_white_color;
                if (id == i4 || id == R$id.fl_black_color) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6 && id != R$id.fl_colorful_color) {
                    z8 = false;
                }
                if (z8) {
                    int id4 = view.getId();
                    if (id4 == i4) {
                        frameBackgroundColor = FrameBackgroundColor.WHITE;
                    } else if (id4 == R$id.fl_black_color) {
                        frameBackgroundColor = FrameBackgroundColor.BLACK;
                    } else if (id4 == R$id.fl_colorful_color) {
                        frameBackgroundColor = FrameBackgroundColor.BLUR;
                    } else {
                        frameBackgroundColor = FrameBackgroundColor.WHITE;
                    }
                    Boolean bool = (Boolean) han.b(this.j, "WatermarkPersonalizedEditVM/AddWatermarkUnderway");
                    if (bool != null) {
                        z7 = bool.booleanValue();
                    } else {
                        z7 = false;
                    }
                    if (e8k.g() || z7) {
                        kg8.c("WatermarkPersonalizedEditSection", 3, new xwn(z7));
                        return;
                    }
                    ImageView imageView = this.n0;
                    if (imageView != null) {
                        imageView.setVisibility(4);
                    }
                    ImageView imageView2 = this.p0;
                    if (imageView2 != null) {
                        imageView2.setVisibility(4);
                    }
                    ImageView imageView3 = this.r0;
                    if (imageView3 != null) {
                        imageView3.setVisibility(4);
                    }
                    int ordinal = frameBackgroundColor.ordinal();
                    if (ordinal == FrameBackgroundColor.WHITE.ordinal()) {
                        WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter = this.e0;
                        if (watermarkPersonalizedEditPictureAdapter != null) {
                            watermarkPersonalizedEditPictureAdapter.R(BackgroundType.LIGHT);
                        }
                        ImageView imageView4 = this.n0;
                        if (imageView4 != null) {
                            imageView4.setVisibility(0);
                        }
                    } else if (ordinal == FrameBackgroundColor.BLACK.ordinal()) {
                        WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter2 = this.e0;
                        if (watermarkPersonalizedEditPictureAdapter2 != null) {
                            watermarkPersonalizedEditPictureAdapter2.R(BackgroundType.DARK);
                        }
                        ImageView imageView5 = this.p0;
                        if (imageView5 != null) {
                            imageView5.setVisibility(0);
                        }
                    } else if (ordinal == FrameBackgroundColor.BLUR.ordinal()) {
                        WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter3 = this.e0;
                        if (watermarkPersonalizedEditPictureAdapter3 != null) {
                            watermarkPersonalizedEditPictureAdapter3.R(BackgroundType.DARK);
                        }
                        ImageView imageView6 = this.r0;
                        if (imageView6 != null) {
                            imageView6.setVisibility(0);
                        }
                    }
                    rxn rxn = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, 67108862);
                    String K0 = K0(this.W0, "");
                    if (K0 == null) {
                        str = "";
                    } else {
                        str = K0;
                    }
                    rxn.t = new vsn(-1, EditAction.CHANGE_BACKGROUND, null, null, null, str, null, null, frameBackgroundColor, null, null, null, null, null, null, null, null, null, 1048028);
                    Intrinsics.checkNotNullParameter(frameBackgroundColor, "<set-?>");
                    rxn.c = frameBackgroundColor;
                    gmd<Unit> gmd = this.q;
                    if (gmd != null) {
                        gmd.a(rxn);
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        String str;
        Resources resources;
        ImageView imageView;
        String a2;
        ala<EditingFragment, EditingVM> ala = this.c;
        this.U0 = ala.Y().k();
        super.onCreate();
        this.J0 = true;
        vpa vpa = this.j;
        this.q = han.h(vpa, "WatermarkPersonalizedEditVM/UiBean", this.f1);
        this.r = han.k(vpa, "PreviewVM/DisplayRectChangedWithAnimator");
        this.s = han.k(vpa, "PreviewVM/PreviewAnimate");
        this.t = han.k(vpa, "PreviewVM/PreviewExeType");
        this.u = han.k(vpa, "WatermarkPersonalizedEditVM/styleData");
        this.v = han.k(vpa, "WatermarkMasterVM/TextSourceMap");
        this.x = han.k(vpa, "WatermarkPersonalizedEditVM/ActionTopics");
        this.w = han.k(vpa, "WatermarkMasterVM/StyleGreetingTitle");
        han.l(vpa, "WatermarkPersonalizedEditVM/AddWatermarkUnderway", this.g1);
        gmd<String> gmd = this.w;
        if (!(gmd == null || (a2 = gmd.a(new Object[0])) == null)) {
            this.S0 = a2;
        }
        P0();
        boolean z = this.X0;
        if (z && (imageView = this.y) != null) {
            imageView.post(new vwn(0, imageView, this));
        }
        A0(C(ala.Y().k()));
        gmd<Unit> gmd2 = this.q;
        if (gmd2 != null) {
            gmd2.a(new rxn(WatermarkPersonalizedEditUiBeanId.INIT_DATA, 67108862));
        }
        TextView textView = (TextView) ((RelativeLayout) ala.e().findViewById(R$id.title_bar_container)).findViewById(R$id.editor_id_text_action_done);
        if (!z) {
            Context context = this.h;
            if (context == null || (resources = context.getResources()) == null) {
                str = null;
            } else {
                str = resources.getString(com.oplus.gallery.basebiz.R$string.common_save);
            }
            textView.setText(str);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        if (J0().b()) {
            J0().a(0);
        }
        q0(0);
        gmd<Unit> gmd = this.q;
        vpa vpa = this.j;
        han.q(vpa, "WatermarkPersonalizedEditVM/UiBean", gmd, this.f1);
        han.s(vpa, "PreviewVM/DisplayRectChangedWithAnimator", this.r);
        han.s(vpa, "PreviewVM/PreviewAnimate", this.s);
        han.s(vpa, "PreviewVM/PreviewExeType", this.t);
        han.s(vpa, "WatermarkPersonalizedEditVM/styleData", this.u);
        han.s(vpa, "WatermarkMasterVM/TextSourceMap", this.v);
        han.s(vpa, "WatermarkPersonalizedEditVM/ActionTopics", this.x);
        han.s(vpa, "WatermarkMasterVM/StyleGreetingTitle", this.w);
        vpa.h("WatermarkPersonalizedEditVM/AddWatermarkUnderway", this.g1);
        I0();
        Lazy lazy = this.Z0;
        lu7 lu7 = this.b1;
        if (((Handler) lazy.getValue()).hasCallbacks(lu7)) {
            ((Handler) lazy.getValue()).removeCallbacks(lu7);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        gmd<Unit> gmd = this.x;
        if (gmd != null) {
            gmd.a(Boolean.FALSE);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        gmd<Unit> gmd = this.x;
        if (gmd != null) {
            gmd.a(Boolean.TRUE);
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class n implements CustomInfoEditDialogHelper.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkPersonalizedEditSection f15117a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;
        public final /* synthetic */ int d;

        public n(int i, int i2, WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, String str) {
            this.f15117a = watermarkPersonalizedEditSection;
            this.b = i;
            this.c = str;
            this.d = i2;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
        public final void a() {
            CustomInfoEditDialogHelper customInfoEditDialogHelper = this.f15117a.B0;
            if (customInfoEditDialogHelper != null) {
                customInfoEditDialogHelper.a();
            }
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
        public final void c(String str) {
            List<T> list;
            Map.Entry<Integer, Pair<String, String>> a2;
            WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.f15117a;
            WatermarkPersonalizedEditSection$initTextEditLayout$1 watermarkPersonalizedEditSection$initTextEditLayout$1 = watermarkPersonalizedEditSection.b0;
            if (watermarkPersonalizedEditSection$initTextEditLayout$1 != null && (list = watermarkPersonalizedEditSection$initTextEditLayout$1.c) != 0) {
                int i = this.b;
                oxn oxn = (oxn) list.get(i);
                if (oxn != null) {
                    String str2 = this.c;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    oxn.b = str2;
                    WatermarkPersonalizedEditSection$initTextEditLayout$1 watermarkPersonalizedEditSection$initTextEditLayout$12 = watermarkPersonalizedEditSection.b0;
                    if (watermarkPersonalizedEditSection$initTextEditLayout$12 != null) {
                        watermarkPersonalizedEditSection$initTextEditLayout$12.notifyItemChanged(i);
                    }
                    CustomInfoEditDialogHelper customInfoEditDialogHelper = watermarkPersonalizedEditSection.B0;
                    if (customInfoEditDialogHelper != null) {
                        customInfoEditDialogHelper.a();
                    }
                    gmd<Map.Entry<Integer, Pair<String, String>>> gmd = watermarkPersonalizedEditSection.v;
                    if (gmd != null && (a2 = gmd.a(oxn.b)) != null) {
                        if (str == null) {
                            str = "";
                        }
                        Intrinsics.checkNotNullParameter(str, "<set-?>");
                        oxn.c = str;
                        watermarkPersonalizedEditSection.C0(this.d, a2.getKey().intValue(), oxn.c);
                    }
                }
            }
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
        public final void b(String str) {
        }
    }
}
