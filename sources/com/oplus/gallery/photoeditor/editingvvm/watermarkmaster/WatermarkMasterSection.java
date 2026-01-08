package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bc4;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.htn;
import com.oplus.aiunit.vision.jh2;
import com.oplus.aiunit.vision.jsn;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.ktn;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.ltn;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pun;
import com.oplus.aiunit.vision.pzn;
import com.oplus.aiunit.vision.qj2;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.r0o;
import com.oplus.aiunit.vision.rbb;
import com.oplus.aiunit.vision.rzi;
import com.oplus.aiunit.vision.sj2;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.tyl;
import com.oplus.aiunit.vision.tzn;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.z86;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.ui.widget.GalleryLineTextView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.watermark.conifg.WatermarkStyleUserConfig;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseWatermarkSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.preview.LayoutChaneAnimationType;
import com.oplus.gallery.photoeditor.editingvvm.watermark.PrivacyDataStatus;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.PrivacyMenuAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterStyleAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkSeriesTitleAdapter;
import com.oplus.gallery.photoeditor.widget.PrimaryAndSubTitleView;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import com.support.appcompat.R$style;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkMasterSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseWatermarkSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", com.baidu.mapauto.auth.net.a.b, "b", "c", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkMasterSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,2489:1\n1#2:2490\n288#3,2:2491\n1864#3,3:2496\n1864#3,3:2502\n288#3,2:2505\n766#3:2507\n857#3,2:2508\n1855#3:2510\n766#3:2511\n857#3,2:2512\n1856#3:2514\n288#3,2:2515\n288#3,2:2517\n766#3:2519\n857#3,2:2520\n766#3:2522\n857#3,2:2523\n1855#3,2:2525\n819#3:2527\n847#3,2:2528\n1855#3,2:2530\n1549#3:2532\n1620#3,3:2533\n819#3:2536\n847#3,2:2537\n1855#3,2:2539\n1855#3,2:2541\n1855#3,2:2543\n350#3,7:2545\n13404#4,3:2493\n13404#4,3:2499\n337#5:2552\n337#5:2553\n337#5:2554\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterSection\n*L\n1126#1:2491,2\n1211#1:2496,3\n1270#1:2502,3\n1559#1:2505,2\n1561#1:2507\n1561#1:2508,2\n1566#1:2510\n1567#1:2511\n1567#1:2512,2\n1566#1:2514\n1576#1:2515,2\n1580#1:2517,2\n1928#1:2519\n1928#1:2520,2\n2006#1:2522\n2006#1:2523,2\n2010#1:2525,2\n2023#1:2527\n2023#1:2528,2\n2024#1:2530,2\n2030#1:2532\n2030#1:2533,3\n2032#1:2536\n2032#1:2537,2\n2033#1:2539,2\n2053#1:2541,2\n2056#1:2543,2\n2061#1:2545,7\n1193#1:2493,3\n1252#1:2499,3\n484#1:2552\n487#1:2553\n490#1:2554\n*E\n"})
/* loaded from: classes10.dex */
public final class WatermarkMasterSection extends BaseWatermarkSection {
    public static final int F0 = R$layout.picture3d_editor_watermark_master_toolbar;
    public static final int G0 = R$layout.picture3d_editor_watermark_master_toolbar_landscape;
    public static final doj H0 = new doj(WatermarkMasterSection.class);
    public GalleryLineTextView A;
    public WatermarkMasterTypeAdapter B;
    public WatermarkMasterStyleAdapter C;
    public PrivacyMenuAdapter D;
    public final htn D0;
    public WatermarkSeriesTitleAdapter E;
    public gmd<Unit> F;
    public gmd<Unit> G;
    public gmd<Unit> H;
    public gmd<Unit> O;
    public gmd<List<pzn>> P;
    public gmd<Unit> Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public AnimatorSet V;
    public AnimatorSet W;
    public AppUiResponder.b X;
    public int Y;
    public boolean a0;
    public String b0;
    public String c0;
    public boolean d0;
    public boolean e0;
    public int g0;
    public int h0;
    public String i0;
    public String j0;
    public String k0;
    public String l0;
    public boolean n0;
    public sl6 p0;
    public gmd<Unit> q0;
    public View r;
    public EditorLinearListView s;
    public EditorLinearListView t;
    public int t0;
    public EditorLinearListView u;
    public ktn u0;
    public PrimaryAndSubTitleView v;
    public EditorLinearListView w;
    public View x;
    public View y;
    public View z;
    public int Z = -1;
    public String f0 = "";
    public final Lazy m0 = LazyKt.lazy(j.INSTANCE);
    public boolean o0 = true;
    public final o r0 = new o(this);
    public final WatermarkMasterSection$smoothScroller$1 s0 = new WatermarkMasterSection$smoothScroller$1(this, this.h);
    public final e v0 = new e(this);
    public final g w0 = new g(this);
    public final i x0 = new i(this);
    public final Lazy y0 = LazyKt.lazy(new h(this));
    public final n z0 = new n(this);
    public final r A0 = new r(this);
    public final s B0 = new s(this);
    public final d C0 = new d(this);
    public final l E0 = new l(this);

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public final class a implements BaseRecyclerAdapter.a<tyl> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, tyl tyl) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(tyl, MapController.ITEM_LAYER_TAG);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, tyl tyl) {
            Integer S;
            RecyclerView.LayoutManager layoutManager;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(tyl, MapController.ITEM_LAYER_TAG);
            WatermarkMasterSection watermarkMasterSection = WatermarkMasterSection.this;
            WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = watermarkMasterSection.C;
            if (watermarkMasterStyleAdapter != null && (S = watermarkMasterStyleAdapter.S(WatermarkMasterStyle.Companion.getSERIES_ARRAY()[i])) != null) {
                int intValue = S.intValue();
                watermarkMasterSection.n0 = true;
                WatermarkMasterSection$smoothScroller$1 watermarkMasterSection$smoothScroller$1 = watermarkMasterSection.s0;
                watermarkMasterSection$smoothScroller$1.setTargetPosition(intValue);
                EditorLinearListView editorLinearListView = watermarkMasterSection.t;
                if (editorLinearListView != null && (layoutManager = editorLinearListView.getLayoutManager()) != null) {
                    layoutManager.startSmoothScroll(watermarkMasterSection$smoothScroller$1);
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, tyl tyl) {
            tyl tyl2 = tyl;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(tyl2, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkMasterSection", 5, new a(tyl2));
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public final class b implements BaseRecyclerAdapter.a<pzn> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, pzn pzn) {
            pzn pzn2 = pzn;
            Intrinsics.checkNotNullParameter(pzn2, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkMasterSection", 5, new d(pzn2));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, pzn pzn) {
            pzn pzn2 = pzn;
            Intrinsics.checkNotNullParameter(view, "view");
            WatermarkMasterSection watermarkMasterSection = WatermarkMasterSection.this;
            watermarkMasterSection.n0 = true;
            watermarkMasterSection.i0 = pzn2.b;
            watermarkMasterSection.j0 = pzn2.c;
            watermarkMasterSection.k0 = pzn2.d;
            watermarkMasterSection.l0 = pzn2.e;
            watermarkMasterSection.N0(pzn2.f8760a);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, pzn pzn) {
            pzn pzn2 = pzn;
            Intrinsics.checkNotNullParameter(pzn2, MapController.ITEM_LAYER_TAG);
            kg8.c("WatermarkMasterSection", 5, new b(pzn2, i));
            boolean z = pzn2.h;
            WatermarkMasterSection watermarkMasterSection = WatermarkMasterSection.this;
            if (!z) {
                kg8.c("WatermarkMasterSection", 5, c.INSTANCE);
                int i2 = WatermarkMasterSection.F0;
                han.e(watermarkMasterSection.j, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Integer.valueOf(R$string.pitcure_edtior_text_watermark_master_not_shooting_params_tip), null, null, 6));
                return;
            }
            int i3 = WatermarkMasterSection.F0;
            watermarkMasterSection.M0(i);
            if (pzn2.getStatus() == ItemStatus.DEFAULT && pzn2.isSelected()) {
                WatermarkMasterSection.x0(watermarkMasterSection, pzn2);
            }
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public final class c implements BaseRecyclerAdapter.a<r0o> {

        /* compiled from: WatermarkMasterSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $deviceNameValid;
            final /* synthetic */ boolean $isNotSupportAddHasselAndFrame;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2) {
                super(0);
                this.$isNotSupportAddHasselAndFrame = z;
                this.$deviceNameValid = z2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onItemClick] isNotSupportAddHasselAndFrame=" + this.$isNotSupportAddHasselAndFrame + ", deviceNameValid=" + this.$deviceNameValid;
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, r0o r0o) {
            kg8.c("WatermarkMasterSection", 5, new f(r0o));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, r0o r0o) {
            PrimaryAndSubTitleView primaryAndSubTitleView;
            boolean z;
            Intrinsics.checkNotNullParameter(view, "view");
            WatermarkMasterSection watermarkMasterSection = WatermarkMasterSection.this;
            watermarkMasterSection.o0 = false;
            watermarkMasterSection.p0 = r0o;
            watermarkMasterSection.c0 = null;
            if (view.getId() == g.A0) {
                EditorLinearListView editorLinearListView = watermarkMasterSection.t;
                if (editorLinearListView != null) {
                    editorLinearListView.setVisibility(8);
                }
                EditorLinearListView editorLinearListView2 = watermarkMasterSection.w;
                if (editorLinearListView2 != null) {
                    editorLinearListView2.setVisibility(0);
                }
                EditorLinearListView editorLinearListView3 = watermarkMasterSection.w;
                if (editorLinearListView3 != null) {
                    editorLinearListView3.requestLayout();
                }
                PrivacyMenuAdapter privacyMenuAdapter = watermarkMasterSection.D;
                if (privacyMenuAdapter != null) {
                    privacyMenuAdapter.L(watermarkMasterSection.Y);
                }
            } else {
                if (view.getId() == g.v0) {
                    WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = watermarkMasterSection.C;
                    if (watermarkMasterStyleAdapter != null) {
                        watermarkMasterStyleAdapter.B();
                    }
                    watermarkMasterSection.f0 = "";
                }
                EditorLinearListView editorLinearListView4 = watermarkMasterSection.w;
                if (editorLinearListView4 == null || editorLinearListView4.getVisibility() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    EditorLinearListView editorLinearListView5 = watermarkMasterSection.t;
                    if (editorLinearListView5 != null) {
                        editorLinearListView5.setVisibility(8);
                    }
                } else {
                    EditorLinearListView editorLinearListView6 = watermarkMasterSection.t;
                    if (editorLinearListView6 != null) {
                        editorLinearListView6.setVisibility(0);
                    }
                }
            }
            EditorLinearListView editorLinearListView7 = watermarkMasterSection.u;
            if (editorLinearListView7 != null) {
                editorLinearListView7.setVisibility(8);
            }
            if (view.getId() == g.v0 && (primaryAndSubTitleView = watermarkMasterSection.v) != null) {
                primaryAndSubTitleView.a(false);
            }
            gmd<Unit> gmd = watermarkMasterSection.F;
            if (gmd != null) {
                gmd.a(new pun(WatermarkMasterUiBeanId.ON_WATERMARK_TYPE_SELECTED, null, 0, view.getId(), null, null, null, null, false, 1073741566));
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:28:0x004a  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x004d  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(com.oplus.aiunit.vision.pun r4, com.oplus.aiunit.vision.jsn r5) {
            /*
                r3 = this;
                r0 = 1
                r1 = 0
                if (r4 == 0) goto L_0x0010
                java.lang.Boolean r4 = r4.f
                if (r4 == 0) goto L_0x0010
                boolean r4 = r4.booleanValue()
                if (r4 != 0) goto L_0x0010
                r4 = r0
                goto L_0x0011
            L_0x0010:
                r4 = r1
            L_0x0011:
                if (r4 == 0) goto L_0x0019
                int r3 = com.oplus.gallery.photoeditor.R$string.picture_editor_text_watermark_panorama_limit_toast
                com.oplus.aiunit.vision.kim.g(r3)
                return
            L_0x0019:
                if (r5 == 0) goto L_0x0029
                int r4 = com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection.F0
                com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection r3 = com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection.this
                android.content.Context r3 = r3.h
                boolean r3 = r5.m(r3)
                if (r3 != 0) goto L_0x0029
                r3 = r0
                goto L_0x002a
            L_0x0029:
                r3 = r1
            L_0x002a:
                if (r5 == 0) goto L_0x003c
                com.oplus.aiunit.vision.rpn r4 = r5.f6031a
                if (r4 == 0) goto L_0x003c
                java.lang.String r4 = r4.b
                if (r4 == 0) goto L_0x003c
                boolean r4 = kotlin.text.StringsKt.isBlank(r4)
                r4 = r4 ^ r0
                if (r4 != r0) goto L_0x003c
                goto L_0x003d
            L_0x003c:
                r0 = r1
            L_0x003d:
                com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection$c$a r4 = new com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection$c$a
                r4.<init>(r3, r0)
                java.lang.String r5 = "WatermarkMasterSection"
                r2 = 3
                com.oplus.aiunit.vision.kg8.c(r5, r2, r4)
                if (r0 != 0) goto L_0x004d
                int r3 = com.oplus.gallery.photoeditor.R$string.picture3d_editor_toast_photo_detail_info_not_acquired
                goto L_0x006a
            L_0x004d:
                java.lang.String r4 = "is_oneplus_brand"
                r5 = 4
                boolean r4 = com.oplus.aiunit.vision.bq4.e(r4, r1, r5)
                if (r4 == 0) goto L_0x005b
                if (r3 == 0) goto L_0x005b
                int r3 = com.oplus.gallery.photoeditor.R$string.picture3d_editor_only_support_oneplus_device_shoot
                goto L_0x006a
            L_0x005b:
                java.lang.String r4 = "is_oppo_brand"
                boolean r4 = com.oplus.aiunit.vision.bq4.e(r4, r1, r5)
                if (r4 == 0) goto L_0x0068
                if (r3 == 0) goto L_0x0068
                int r3 = com.oplus.gallery.photoeditor.R$string.picture3d_editor_only_support_oppo_device_shoot
                goto L_0x006a
            L_0x0068:
                int r3 = com.oplus.gallery.photoeditor.R$string.picture3d_editor_toast_photo_detail_info_not_acquired
            L_0x006a:
                com.oplus.aiunit.vision.kim.g(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection.c.a(com.oplus.aiunit.vision.pun, com.oplus.aiunit.vision.jsn):void");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, r0o r0o) {
            int i2;
            jsn jsn;
            boolean z;
            jsn jsn2;
            r0o r0o2 = r0o;
            Intrinsics.checkNotNullParameter(view, "view");
            kg8.c("WatermarkMasterSection", 5, new e(r0o2));
            int id = view.getId();
            int i3 = g.w0;
            jsn jsn3 = null;
            boolean z2 = false;
            boolean z3 = true;
            WatermarkMasterSection watermarkMasterSection = WatermarkMasterSection.this;
            if (id == i3) {
                if (r0o2 == null || !(!r0o2.isSelectable())) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    int i4 = WatermarkMasterSection.F0;
                    pun pun = (pun) han.b(watermarkMasterSection.j, "WatermarkMasterVM/UiBean");
                    if (pun == null || (jsn2 = pun.g) == null) {
                        z86 z86 = (z86) han.b(watermarkMasterSection.j, "OperatingVM/ImagePack");
                        if (z86 != null) {
                            jsn3 = z86.b;
                        }
                    } else {
                        jsn3 = jsn2;
                    }
                    if (jsn3 != null && jsn3.l()) {
                        z2 = true;
                    }
                    if (z2) {
                        a(pun, jsn3);
                        return;
                    } else {
                        kim.g(R$string.picture_editor_text_watermark_hasselblad_limit_toast);
                        return;
                    }
                }
            }
            if (view.getId() == g.x0 || g.F0.contains(Integer.valueOf(view.getId()))) {
                if (r0o2 == null || !(!r0o2.isSelectable())) {
                    z3 = false;
                }
                if (z3) {
                    int i5 = WatermarkMasterSection.F0;
                    pun pun2 = (pun) han.b(watermarkMasterSection.j, "WatermarkMasterVM/UiBean");
                    if (pun2 == null || (jsn = pun2.g) == null) {
                        z86 z862 = (z86) han.b(watermarkMasterSection.j, "OperatingVM/ImagePack");
                        if (z862 != null) {
                            jsn3 = z862.b;
                        }
                    } else {
                        jsn3 = jsn;
                    }
                    a(pun2, jsn3);
                    return;
                }
            }
            int id2 = view.getId();
            int i6 = g.v0;
            if (id2 != i6) {
                int id3 = view.getId();
                watermarkMasterSection.g0 = id3;
                watermarkMasterSection.h0 = id3;
                if (view.getId() != g.A0) {
                    EditorLinearListView editorLinearListView = watermarkMasterSection.t;
                    if (editorLinearListView != null) {
                        editorLinearListView.setVisibility(0);
                    }
                    EditorLinearListView editorLinearListView2 = watermarkMasterSection.w;
                    if (editorLinearListView2 != null) {
                        editorLinearListView2.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            }
            watermarkMasterSection.g0 = i6;
            WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = watermarkMasterSection.C;
            if (!(watermarkMasterStyleAdapter == null || -1 == (i2 = watermarkMasterStyleAdapter.x))) {
                watermarkMasterStyleAdapter.y = i2;
                watermarkMasterStyleAdapter.x = -1;
            }
            watermarkMasterSection.Y = -1;
            PrivacyMenuAdapter privacyMenuAdapter = watermarkMasterSection.D;
            if (privacyMenuAdapter != null) {
                privacyMenuAdapter.B();
            }
            PrivacyMenuAdapter privacyMenuAdapter2 = watermarkMasterSection.D;
            if (privacyMenuAdapter2 != null) {
                privacyMenuAdapter2.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Pair<? extends Boolean, ? extends Long>, Unit> {
        final /* synthetic */ WatermarkMasterSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(WatermarkMasterSection watermarkMasterSection) {
            super(1);
            this.this$0 = watermarkMasterSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Boolean, ? extends Long> pair) {
            invoke((Pair<Boolean, Long>) pair);
            return Unit.INSTANCE;
        }

        public final void invoke(Pair<Boolean, Long> pair) {
            Intrinsics.checkNotNullParameter(pair, "it");
            boolean booleanValue = pair.getFirst().booleanValue();
            if (booleanValue) {
                WatermarkMasterSection watermarkMasterSection = this.this$0;
                long longValue = pair.getSecond().longValue();
                int i = WatermarkMasterSection.F0;
                watermarkMasterSection.v0(longValue);
            } else if (!booleanValue) {
                WatermarkMasterSection watermarkMasterSection2 = this.this$0;
                long longValue2 = pair.getSecond().longValue();
                int i2 = WatermarkMasterSection.F0;
                watermarkMasterSection2.q0(longValue2);
            }
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class e implements CustomInfoEditDialogHelper.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkMasterSection f15080a;

        /* compiled from: WatermarkMasterSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ WatermarkMasterSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(WatermarkMasterSection watermarkMasterSection) {
                super(0);
                this.this$0 = watermarkMasterSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onCancelled lastPositionIsCustom=" + this.this$0.a0 + ", lastPosition=" + this.this$0.Z;
            }
        }

        public e(WatermarkMasterSection watermarkMasterSection) {
            this.f15080a = watermarkMasterSection;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
        public final void a() {
            boolean z;
            WatermarkMasterSection watermarkMasterSection = this.f15080a;
            kg8.c("WatermarkMasterSection", 3, new a(watermarkMasterSection));
            CustomInfoEditDialogHelper customInfoEditDialogHelper = watermarkMasterSection.q;
            if (customInfoEditDialogHelper != null) {
                customInfoEditDialogHelper.a();
            }
            if (watermarkMasterSection.a0) {
                gmd<Unit> gmd = watermarkMasterSection.F;
                if (gmd != null) {
                    gmd.a(new pun(WatermarkMasterUiBeanId.CHANGE_PRIVACY_WATERMARK_CUSTOM_INFO, watermarkMasterSection.b0, 0, 0, null, null, null, null, false, 1073741814));
                    return;
                }
                return;
            }
            int i = watermarkMasterSection.Z;
            if (i != -1) {
                PrivacyMenuAdapter privacyMenuAdapter = watermarkMasterSection.D;
                if (privacyMenuAdapter != null) {
                    privacyMenuAdapter.L(i);
                }
                int i2 = watermarkMasterSection.Z;
                watermarkMasterSection.Y = i2;
                gmd<Unit> gmd2 = watermarkMasterSection.F;
                if (gmd2 != null) {
                    gmd2.a(new pun(WatermarkMasterUiBeanId.ON_PRIVACY_WATERMARK_STYLE_SELECTED, null, i2, 0, null, null, null, null, false, 1073741806));
                    return;
                }
                return;
            }
            PrivacyMenuAdapter privacyMenuAdapter2 = watermarkMasterSection.D;
            if (privacyMenuAdapter2 != null) {
                privacyMenuAdapter2.B();
            }
            watermarkMasterSection.Y = -1;
            if (watermarkMasterSection.f0.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                gmd<Unit> gmd3 = watermarkMasterSection.F;
                if (gmd3 != null) {
                    gmd3.a(new pun(WatermarkMasterUiBeanId.REMOVE_WATERMARK, null, 0, 0, null, null, null, null, false, 1073741822));
                    return;
                }
                return;
            }
            watermarkMasterSection.N0(watermarkMasterSection.f0);
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
        public final void b(String str) {
            gmd<Unit> gmd = this.f15080a.F;
            if (gmd != null) {
                gmd.a(new pun(WatermarkMasterUiBeanId.CHANGE_PRIVACY_WATERMARK_CUSTOM_INFO, str, 0, 0, null, null, null, null, false, 1073741814));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
        @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
        public final void c(String str) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            WatermarkMasterSection watermarkMasterSection = this.f15080a;
            watermarkMasterSection.f0 = "";
            WatermarkMasterSection.y0(watermarkMasterSection.h0, watermarkMasterSection);
            CustomInfoEditDialogHelper customInfoEditDialogHelper = watermarkMasterSection.q;
            if (customInfoEditDialogHelper != null) {
                customInfoEditDialogHelper.a();
            }
            watermarkMasterSection.getClass();
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(yla.class);
            } else {
                autoCloseable = th;
            }
            yla yla = (yla) autoCloseable;
            if (yla != null) {
                try {
                    yla.O0(str);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th);
                    }
                }
            }
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ List<pzn> $styleListViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(List<pzn> list) {
            super(0);
            this.$styleListViewData = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$styleListViewData, new StringBuilder("[downloadRestrictWatermark] initNoSeriesWatermarkStyleList:"));
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class g implements CustomInfoEditDialogHelper.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkMasterSection f15081a;

        public g(WatermarkMasterSection watermarkMasterSection) {
            this.f15081a = watermarkMasterSection;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.b
        public final void a(int i) {
            CustomInfoEditDialogHelper customInfoEditDialogHelper;
            if (i == 1) {
                int i2 = WatermarkMasterSection.F0;
                WatermarkMasterSection watermarkMasterSection = this.f15081a;
                Context context = watermarkMasterSection.h;
                if (context != null && (customInfoEditDialogHelper = watermarkMasterSection.q) != null) {
                    String string = context.getString(R$string.picture_editor_privacy_watermark_diy_input_invalid);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    customInfoEditDialogHelper.b(string);
                }
            }
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        final /* synthetic */ WatermarkMasterSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(WatermarkMasterSection watermarkMasterSection) {
            super(0);
            this.this$0 = watermarkMasterSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String tag = PhotoEditorType.PRIVACY_WATERMARK.getTag();
            WatermarkMasterSection watermarkMasterSection = this.this$0;
            int i = WatermarkMasterSection.F0;
            return Boolean.valueOf(Intrinsics.areEqual(tag, han.b(watermarkMasterSection.j, "InputArgumentsVM/EditType")));
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class i implements rbb {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkMasterSection f15082a;

        public i(WatermarkMasterSection watermarkMasterSection) {
            this.f15082a = watermarkMasterSection;
        }

        @Override // com.oplus.aiunit.vision.rbb
        public final void a(pzn pzn) {
            Intrinsics.checkNotNullParameter(pzn, MapController.ITEM_LAYER_TAG);
            if (pzn.getStatus() == ItemStatus.DEFAULT) {
                kg8.G(3, "WatermarkMasterSection", "[onItemMaskClick] item.status is DEFAULT no need response, return");
                return;
            }
            ItemStatus status = pzn.getStatus();
            ItemStatus itemStatus = ItemStatus.READY_LOAD;
            WatermarkMasterSection watermarkMasterSection = this.f15082a;
            if (status == itemStatus) {
                watermarkMasterSection.c0 = pzn.f8760a;
            }
            WatermarkMasterSection.x0(watermarkMasterSection, pzn);
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Boolean> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            WatermarkStyleUserConfig c = tzn.h.a().c("last_save_style_key", false);
            return Boolean.valueOf(Intrinsics.areEqual(c != null ? c.getStyleId() : null, "none"));
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class k extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkMasterSection f15085a;
        public final /* synthetic */ ObjectAnimator b;

        public k(WatermarkMasterSection watermarkMasterSection, ObjectAnimator objectAnimator) {
            this.f15085a = watermarkMasterSection;
            this.b = objectAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            EditorLinearListView editorLinearListView;
            Intrinsics.checkNotNullParameter(animator, "animation");
            WatermarkMasterSection watermarkMasterSection = this.f15085a;
            EditorLinearListView editorLinearListView2 = watermarkMasterSection.t;
            if (editorLinearListView2 != null) {
                editorLinearListView2.setVisibility(8);
            }
            EditorLinearListView editorLinearListView3 = watermarkMasterSection.s;
            if (editorLinearListView3 != null) {
                editorLinearListView3.setVisibility(8);
            }
            PrimaryAndSubTitleView primaryAndSubTitleView = watermarkMasterSection.v;
            if (primaryAndSubTitleView != null) {
                primaryAndSubTitleView.setVisibility(8);
            }
            if (!(this.b == null || (editorLinearListView = watermarkMasterSection.t) == null)) {
                editorLinearListView.setTranslationX(0.0f);
            }
            View view = watermarkMasterSection.r;
            if (view != null) {
                view.setClipBounds(null);
            }
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class l implements BaseRecyclerAdapter.a<sl6> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkMasterSection f15086a;

        public l(WatermarkMasterSection watermarkMasterSection) {
            this.f15086a = watermarkMasterSection;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            gmd<Unit> gmd;
            Intrinsics.checkNotNullParameter(view, "view");
            int id = view.getId();
            int i2 = g.B0;
            WatermarkMasterSection watermarkMasterSection = this.f15086a;
            if (!(id == i2 || (gmd = watermarkMasterSection.F) == null)) {
                gmd.a(new pun(WatermarkMasterUiBeanId.ON_PRIVACY_WATERMARK_STYLE_SELECTED, null, i, 0, null, null, null, null, false, 1073741806));
            }
            watermarkMasterSection.Y = i;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            int i2;
            boolean z;
            Intrinsics.checkNotNullParameter(view, "view");
            int id = view.getId();
            int i3 = g.B0;
            String str = "";
            WatermarkMasterSection watermarkMasterSection = this.f15086a;
            if (id == i3) {
                PrivacyMenuAdapter privacyMenuAdapter = watermarkMasterSection.D;
                if (privacyMenuAdapter != null) {
                    i2 = privacyMenuAdapter.F();
                } else {
                    i2 = -1;
                }
                watermarkMasterSection.Z = i2;
                if (i2 == PrivacyWatermarkStyle.CUSTOM.ordinal()) {
                    z = true;
                } else {
                    z = false;
                }
                watermarkMasterSection.a0 = z;
                String i4 = bq4.i("privacy_watermark_custom_info_key", str);
                if (i4 == null) {
                    i4 = str;
                }
                watermarkMasterSection.b0 = i4;
                BaseActivity baseActivity = watermarkMasterSection.f;
                Intrinsics.checkNotNullParameter(baseActivity, "context");
                e eVar = watermarkMasterSection.v0;
                Intrinsics.checkNotNullParameter(eVar, "confirmListener");
                g gVar = watermarkMasterSection.w0;
                Intrinsics.checkNotNullParameter(gVar, "inputListener");
                String i5 = bq4.i("privacy_watermark_custom_info_key", str);
                if (i5 == null) {
                    i5 = str;
                }
                Intrinsics.checkNotNullParameter(baseActivity, "context");
                String string = baseActivity.getString(R$string.picture_editor_privacy_watermark_diy_title);
                if (string == null) {
                    string = str;
                }
                String string2 = baseActivity.getResources().getString(R$string.picture_editor_privacy_watermark_for_certificate);
                if (string2 != null) {
                    str = string2;
                }
                CustomInfoEditDialogHelper customInfoEditDialogHelper = new CustomInfoEditDialogHelper(baseActivity, R$style.Theme_COUI_Dark_Yellow, com.support.dialog.R$style.COUIAlertDialog_BottomWarning);
                customInfoEditDialogHelper.c = string;
                customInfoEditDialogHelper.d = i5;
                customInfoEditDialogHelper.e = str;
                customInfoEditDialogHelper.f = true;
                customInfoEditDialogHelper.g = 20;
                customInfoEditDialogHelper.h = true;
                customInfoEditDialogHelper.m = eVar;
                customInfoEditDialogHelper.n = gVar;
                customInfoEditDialogHelper.j = true;
                customInfoEditDialogHelper.i = true;
                customInfoEditDialogHelper.k = false;
                watermarkMasterSection.q = customInfoEditDialogHelper;
                customInfoEditDialogHelper.show();
                gmd<Unit> gmd = watermarkMasterSection.F;
                if (gmd != null) {
                    gmd.a(new pun(WatermarkMasterUiBeanId.CHANGE_PRIVACY_WATERMARK_CUSTOM_INFO, watermarkMasterSection.b0, 0, 0, null, null, null, null, false, 1073741814));
                    return;
                }
                return;
            }
            watermarkMasterSection.f0 = str;
            WatermarkMasterSection.y0(watermarkMasterSection.h0, watermarkMasterSection);
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ WatermarkMasterSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(WatermarkMasterSection watermarkMasterSection) {
            super(0);
            this.this$0 = watermarkMasterSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onResume currentSelectedTypeId=" + this.this$0.g0;
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function1<PrivacyDataStatus, Unit> {
        final /* synthetic */ WatermarkMasterSection this$0;

        /* compiled from: WatermarkMasterSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15087a;

            static {
                int[] iArr = new int[PrivacyDataStatus.values().length];
                try {
                    iArr[PrivacyDataStatus.LOADING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PrivacyDataStatus.READY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f15087a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(WatermarkMasterSection watermarkMasterSection) {
            super(1);
            this.this$0 = watermarkMasterSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivacyDataStatus privacyDataStatus) {
            invoke(privacyDataStatus);
            return Unit.INSTANCE;
        }

        public final void invoke(PrivacyDataStatus privacyDataStatus) {
            Intrinsics.checkNotNullParameter(privacyDataStatus, "it");
            int i = a.f15087a[privacyDataStatus.ordinal()];
            if (i == 1) {
                EditorLinearListView editorLinearListView = this.this$0.w;
                if (editorLinearListView != null) {
                    editorLinearListView.setClickable(false);
                    editorLinearListView.setEnabled(false);
                }
                this.this$0.v0(500);
            } else if (i == 2) {
                WatermarkMasterSection watermarkMasterSection = this.this$0;
                int i2 = WatermarkMasterSection.F0;
                watermarkMasterSection.q0(0);
                EditorLinearListView editorLinearListView2 = this.this$0.w;
                if (editorLinearListView2 != null) {
                    editorLinearListView2.setClickable(true);
                    editorLinearListView2.setEnabled(true);
                }
            }
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function1<Pair<? extends Boolean, ? extends Boolean>, Unit> {
        final /* synthetic */ WatermarkMasterSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(WatermarkMasterSection watermarkMasterSection) {
            super(1);
            this.this$0 = watermarkMasterSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Boolean, ? extends Boolean> pair) {
            invoke((Pair<Boolean, Boolean>) pair);
            return Unit.INSTANCE;
        }

        public final void invoke(Pair<Boolean, Boolean> pair) {
            Intrinsics.checkNotNullParameter(pair, "it");
            WatermarkMasterSection watermarkMasterSection = this.this$0;
            int i = WatermarkMasterSection.F0;
            watermarkMasterSection.H0();
            WatermarkMasterSection watermarkMasterSection2 = this.this$0;
            watermarkMasterSection2.R0(watermarkMasterSection2.X);
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFromWatermarkDownloadLoader;
        final /* synthetic */ WatermarkMasterSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(boolean z, WatermarkMasterSection watermarkMasterSection) {
            super(0);
            this.$isFromWatermarkDownloadLoader = z;
            this.this$0 = watermarkMasterSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[downloadRestrictWatermark] updateUiWhenRestrictWatermark: isFromWatermarkDownloadLoader");
            sb.append(this.$isFromWatermarkDownloadLoader);
            sb.append(", currentSelectedTypeId");
            int i = this.this$0.g0;
            int i2 = g.v0;
            sb.append(i == g.C0);
            sb.append(", currentSelectedStyleId");
            sb.append(this.this$0.f0);
            return sb.toString();
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ List<pzn> $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(List<pzn> list) {
            super(0);
            this.$it = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$it, new StringBuilder("[downloadRestrictWatermark] updateUiWhenRestrictWatermark:"));
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ WatermarkMasterSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(WatermarkMasterSection watermarkMasterSection) {
            super(1);
            this.this$0 = watermarkMasterSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke(str);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            WatermarkMasterSection watermarkMasterSection = this.this$0;
            int i = WatermarkMasterSection.F0;
            watermarkMasterSection.W0(str);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkMasterSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        this.D0 = new htn(this, ala);
    }

    public static /* synthetic */ void Q0(WatermarkMasterSection watermarkMasterSection, int i2, boolean z, int i3, int i4, int i5, int i6) {
        boolean z2;
        int i7;
        if ((i6 & 2) != 0) {
            z2 = false;
        } else {
            z2 = z;
        }
        if ((i6 & 4) != 0) {
            i7 = 0;
        } else {
            i7 = i3;
        }
        if ((i6 & 8) != 0) {
            i4 = -1;
        }
        if ((i6 & 16) != 0) {
            i5 = 1;
        }
        watermarkMasterSection.P0(i2, i7, i4, i5, z2, false);
    }

    public static final void x0(WatermarkMasterSection watermarkMasterSection, pzn pzn) {
        watermarkMasterSection.getClass();
        if (!TextUtils.isEmpty(pzn.f8760a) && pzn.getStatus() == ItemStatus.DEFAULT) {
            watermarkMasterSection.e0 = true;
        }
        gmd<Unit> gmd = watermarkMasterSection.F;
        if (gmd != null) {
            gmd.a(new pun(WatermarkMasterUiBeanId.ON_WATERMARK_STYLE_MASK_CLICK, null, 0, 0, pzn.f8760a, pzn.getStatus(), null, null, false, 1073594366));
        }
    }

    public static final void y0(int i2, WatermarkMasterSection watermarkMasterSection) {
        int i3;
        WatermarkMasterTypeAdapter watermarkMasterTypeAdapter = watermarkMasterSection.B;
        if (watermarkMasterTypeAdapter != null) {
            watermarkMasterTypeAdapter.U(i2);
        }
        WatermarkMasterTypeAdapter watermarkMasterTypeAdapter2 = watermarkMasterSection.B;
        if (watermarkMasterTypeAdapter2 != null) {
            i3 = watermarkMasterTypeAdapter2.F();
        } else {
            i3 = -1;
        }
        EditorLinearListView editorLinearListView = watermarkMasterSection.s;
        if (editorLinearListView != null) {
            editorLinearListView.scrollToPosition(i3 + 1);
        }
        watermarkMasterSection.g0 = i2;
    }

    public static final void z0(WatermarkMasterSection watermarkMasterSection, String str) {
        watermarkMasterSection.getClass();
        WatermarkMasterStyle.Companion companion = WatermarkMasterStyle.Companion;
        if ((companion.isHasselFrame(str) || companion.isHasselText(str)) && !bq4.e("is_realme_brand", false, 6)) {
            PrimaryAndSubTitleView primaryAndSubTitleView = watermarkMasterSection.v;
            if (primaryAndSubTitleView != null) {
                PrimaryAndSubTitleView.d(primaryAndSubTitleView, R$string.pitcure_edtior_text_watermark_hasselblad_image, R$string.pitcure_edtior_text_watermark_hasselblad_image_description);
            }
        } else if (companion.isTextStyle(str)) {
            PrimaryAndSubTitleView primaryAndSubTitleView2 = watermarkMasterSection.v;
            if (primaryAndSubTitleView2 != null) {
                PrimaryAndSubTitleView.d(primaryAndSubTitleView2, R$string.pitcure_edtior_text_watermark_text, R$string.pitcure_edtior_text_watermark_text_description);
            }
        } else if (companion.isPersonalizeFrame(str)) {
            String series = companion.getSeries(str);
            if (series != null) {
                switch (series.hashCode()) {
                    case -2072249809:
                        if (series.equals(WatermarkMasterStyle.SERIES_BRAND)) {
                            PrimaryAndSubTitleView primaryAndSubTitleView3 = watermarkMasterSection.v;
                            if (primaryAndSubTitleView3 != null) {
                                PrimaryAndSubTitleView.d(primaryAndSubTitleView3, R$string.pitcure_edtior_text_watermark_brand_power, R$string.pitcure_edtior_text_watermark_brand_power_description);
                                return;
                            }
                            return;
                        }
                        break;
                    case -1503765264:
                        if (series.equals(WatermarkMasterStyle.SERIES_RETRO_CAMERA)) {
                            PrimaryAndSubTitleView primaryAndSubTitleView4 = watermarkMasterSection.v;
                            if (primaryAndSubTitleView4 != null) {
                                PrimaryAndSubTitleView.d(primaryAndSubTitleView4, R$string.pitcure_edtior_text_watermark_classic_camera, R$string.pitcure_edtior_text_watermark_classic_camera_description);
                                return;
                            }
                            return;
                        }
                        break;
                    case -1200649838:
                        if (series.equals(WatermarkMasterStyle.SERIES_FILM)) {
                            PrimaryAndSubTitleView primaryAndSubTitleView5 = watermarkMasterSection.v;
                            if (primaryAndSubTitleView5 != null) {
                                PrimaryAndSubTitleView.d(primaryAndSubTitleView5, R$string.pitcure_edtior_text_watermark_retro_film, R$string.pitcure_edtior_text_watermark_retro_film_description);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1187685596:
                        if (series.equals(WatermarkMasterStyle.SERIES_MASTER_SIGN)) {
                            PrimaryAndSubTitleView primaryAndSubTitleView6 = watermarkMasterSection.v;
                            if (primaryAndSubTitleView6 != null) {
                                PrimaryAndSubTitleView.d(primaryAndSubTitleView6, R$string.pitcure_edtior_text_watermark_master_seal, R$string.pitcure_edtior_text_watermark_master_seal_description2);
                                return;
                            }
                            return;
                        }
                        break;
                }
            }
            PrimaryAndSubTitleView primaryAndSubTitleView7 = watermarkMasterSection.v;
            if (primaryAndSubTitleView7 != null) {
                int i2 = PrimaryAndSubTitleView.k;
                primaryAndSubTitleView7.a(true);
            }
        } else if (companion.isRealmeBrandImprint(str)) {
            String series2 = companion.getSeries(str);
            if (series2 != null) {
                int hashCode = series2.hashCode();
                if (hashCode != 206207787) {
                    if (hashCode != 1130144792) {
                        if (hashCode == 1234031700 && series2.equals(WatermarkMasterStyle.REALME_INSPIRATION_PHOTO)) {
                            PrimaryAndSubTitleView primaryAndSubTitleView8 = watermarkMasterSection.v;
                            if (primaryAndSubTitleView8 != null) {
                                PrimaryAndSubTitleView.d(primaryAndSubTitleView8, R$string.pitcure_edtior_text_watermark_inspiration_photo, R$string.pitcure_edtior_text_watermark_inspiration_photo_description);
                                return;
                            }
                            return;
                        }
                    } else if (series2.equals(WatermarkMasterStyle.REALME_SERIES_BRAND)) {
                        PrimaryAndSubTitleView primaryAndSubTitleView9 = watermarkMasterSection.v;
                        if (primaryAndSubTitleView9 != null) {
                            PrimaryAndSubTitleView.d(primaryAndSubTitleView9, R$string.pitcure_edtior_text_watermark_realme_brand_power, R$string.pitcure_edtior_text_watermark_realme_brand_power_description);
                            return;
                        }
                        return;
                    }
                } else if (series2.equals(WatermarkMasterStyle.REALME_EXCLUSIVE_MEMORY)) {
                    PrimaryAndSubTitleView primaryAndSubTitleView10 = watermarkMasterSection.v;
                    if (primaryAndSubTitleView10 != null) {
                        PrimaryAndSubTitleView.d(primaryAndSubTitleView10, R$string.pitcure_edtior_text_watermark_exclusive_memory, R$string.pitcure_edtior_text_watermark_exclusive_memory_description);
                        return;
                    }
                    return;
                }
            }
            PrimaryAndSubTitleView primaryAndSubTitleView11 = watermarkMasterSection.v;
            if (primaryAndSubTitleView11 != null) {
                int i3 = PrimaryAndSubTitleView.k;
                primaryAndSubTitleView11.a(true);
            }
        } else if (companion.isRestrictStyle(str)) {
            PrimaryAndSubTitleView primaryAndSubTitleView12 = watermarkMasterSection.v;
            if (primaryAndSubTitleView12 != null) {
                String str2 = watermarkMasterSection.i0;
                String str3 = watermarkMasterSection.j0;
                String str4 = watermarkMasterSection.k0;
                String str5 = watermarkMasterSection.l0;
                int i4 = PrimaryAndSubTitleView.k;
                primaryAndSubTitleView12.c(str2, str3, true, true, str4, str5);
            }
        } else {
            PrimaryAndSubTitleView primaryAndSubTitleView13 = watermarkMasterSection.v;
            if (primaryAndSubTitleView13 != null) {
                int i5 = PrimaryAndSubTitleView.k;
                primaryAndSubTitleView13.a(true);
            }
        }
    }

    public final void A0() {
        ViewGroup.LayoutParams layoutParams;
        int k1 = this.c.Y().k1(false);
        View view = this.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = k1;
            View view2 = this.d;
            if (view2 != null) {
                view2.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public final void B0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (!z ? J0().getFirst().booleanValue() || this.u0 == null : J0().getFirst().booleanValue() && this.u0 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        vpa vpa = this.j;
        if (z2) {
            Object[] objArr = new Object[1];
            if (z || !J0().getFirst().booleanValue()) {
                z3 = false;
            }
            objArr[0] = new Pair(Boolean.valueOf(z3), this.u0);
            han.d(vpa, "PreviewVM/PreviewAddOrRemoveTransformChangeListener", objArr);
        }
        if (z) {
            han.d(vpa, "PreviewVM/PreviewAddOrRemoveTransformChangeListener", new Pair(Boolean.FALSE, null));
            this.u0 = null;
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        boolean t = kw6.t(bVar);
        boolean booleanValue = bVar.i.f14056a.booleanValue();
        boolean booleanValue2 = bVar.h.f14056a.booleanValue();
        gmd<Unit> gmd = this.q0;
        if (gmd != null) {
            boolean z = true;
            Object[] objArr = new Object[1];
            if (!t || booleanValue || booleanValue2) {
                z = false;
            }
            objArr[0] = Boolean.valueOf(z);
            gmd.a(objArr);
        }
        int i2 = F0;
        if (booleanValue || booleanValue2 || !t) {
            return i2;
        }
        return G0;
    }

    public final Pair C0(int i2, List list) {
        if (list == null) {
            return new Pair(-1, null);
        }
        Iterator withIndex = CollectionsKt.withIndex(list.iterator());
        while (withIndex.hasNext()) {
            IndexedValue indexedValue = (IndexedValue) withIndex.next();
            r0o r0o = (r0o) indexedValue.getValue();
            if (r0o.f9230a == i2) {
                return new Pair(Integer.valueOf(indexedValue.getIndex()), r0o);
            }
        }
        return new Pair(-1, null);
    }

    public final int D0(AppUiResponder.b bVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        AppUiResponder.c<Boolean> cVar;
        AppUiResponder.c<Boolean> cVar2;
        boolean t = kw6.t(bVar);
        Context context = this.h;
        if (context == null || !t || !ogj.k(context) || !ogj.n(context)) {
            z = false;
        } else {
            z = true;
        }
        if (context == null || !t || !ogj.k(context) || !ogj.j(context)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (bVar == null || (cVar2 = bVar.i) == null || !cVar2.f14056a.booleanValue()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (bVar == null || (cVar = bVar.h) == null || !cVar.f14056a.booleanValue()) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z3 || z4) {
            return 3;
        }
        if (z2) {
            return 2;
        }
        if (z) {
            return 1;
        }
        return 0;
    }

    public final void E0(List<pzn> list) {
        int i2;
        int i3;
        kg8.x("WatermarkMasterSection", 3, new f(list));
        ala<EditingFragment, EditingVM> ala = this.c;
        int C = C(ala.Y().k());
        int i4 = G0;
        if (C == i4) {
            i2 = R$layout.picture3d_editor_watermark_master_style_item_land_layout;
        } else {
            i2 = R$layout.picture3d_editor_watermark_master_style_item_layout;
        }
        if (C(ala.Y().k()) == i4) {
            i3 = R$layout.picture3d_editor_watermark_master_style_xpan_item_land_layout;
        } else if (J0().getFirst().booleanValue() || !J0().getSecond().booleanValue()) {
            i3 = R$layout.picture3d_editor_watermark_master_style_xpan_item_layout;
        } else {
            i3 = R$layout.picture3d_editor_watermark_master_style_item_layout;
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = new WatermarkMasterStyleAdapter(this.f, i2, R$drawable.watermark_master_style_list_item_background, CollectionsKt.toMutableList((Collection) list), null, false, Integer.valueOf(i3), 48);
        watermarkMasterStyleAdapter.f = new b();
        i iVar = this.x0;
        Intrinsics.checkNotNullParameter(iVar, "listener");
        watermarkMasterStyleAdapter.t = iVar;
        watermarkMasterStyleAdapter.l = false;
        this.C = watermarkMasterStyleAdapter;
        EditorLinearListView editorLinearListView = this.t;
        if (editorLinearListView != null) {
            editorLinearListView.setAdapter(watermarkMasterStyleAdapter);
        }
        O0(this.f0);
        W0(this.f0);
        EditorLinearListView editorLinearListView2 = this.t;
        if (editorLinearListView2 != null) {
            editorLinearListView2.clearOnScrollListeners();
        }
        EditorLinearListView editorLinearListView3 = this.u;
        if (editorLinearListView3 != null) {
            editorLinearListView3.setVisibility(8);
        }
    }

    public final void F0() {
        ConstraintLayout constraintLayout;
        int i2;
        ala<EditingFragment, EditingVM> ala = this.c;
        View e2 = ala.e();
        int i3 = R$id.title_bar_container;
        View findViewById = e2.findViewById(i3);
        RelativeLayout.LayoutParams layoutParams = null;
        if (findViewById != null) {
            findViewById.setBackgroundResource(R$color.picture3d_editor_watermark_title_bar_bg_color);
        } else {
            findViewById = null;
        }
        this.z = findViewById;
        View findViewById2 = ala.e().findViewById(R$id.right_masking);
        if (findViewById2 != null) {
            findViewById2.setVisibility(0);
        }
        ViewGroup viewGroup = this.e;
        if (!(viewGroup == null || (constraintLayout = (ConstraintLayout) viewGroup.findViewById(R$id.watermark_master_layout)) == null)) {
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            }
            if (layoutParams != null) {
                layoutParams.addRule(2, i3);
            }
            H0();
            View findViewById3 = constraintLayout.findViewById(R$id.watermark_master_preview_area);
            findViewById3.addOnLayoutChangeListener(this.D0);
            this.x = findViewById3;
            R0(this.X);
            this.r = constraintLayout.findViewById(R$id.watermark_master_type_list_layout);
            EditorLinearListView editorLinearListView = (EditorLinearListView) constraintLayout.findViewById(R$id.watermark_master_type_list);
            editorLinearListView.setVisibility(0);
            this.s = editorLinearListView;
            EditorLinearListView editorLinearListView2 = this.t;
            if (editorLinearListView2 != null) {
                editorLinearListView2.clearOnScrollListeners();
            }
            this.t = (EditorLinearListView) constraintLayout.findViewById(R$id.watermark_master_style_list);
            AppUiResponder.b k2 = ala.Y().k();
            int C = C(k2);
            EditorLinearListView editorLinearListView3 = this.t;
            int i4 = F0;
            if (editorLinearListView3 != null) {
                if (C == i4) {
                    editorLinearListView3.setLayoutManager(new LinearLayoutManager(C, editorLinearListView3.getContext()) { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection$initToolbar$1$3$1
                        public final /* synthetic */ int b;

                        {
                            this.b = r2;
                        }

                        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                        public final boolean canScrollHorizontally() {
                            int i5;
                            List<T> list;
                            WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = WatermarkMasterSection.this.C;
                            if (watermarkMasterStyleAdapter == null || (list = watermarkMasterStyleAdapter.c) == 0) {
                                i5 = 0;
                            } else {
                                i5 = list.size();
                            }
                            if (this.b != WatermarkMasterSection.F0 || i5 <= 3) {
                                return false;
                            }
                            return true;
                        }

                        @Override // androidx.recyclerview.widget.LinearLayoutManager
                        public final void setOrientation(int i5) {
                            super.setOrientation(0);
                        }
                    });
                }
                if (C == G0) {
                    if (D0(k2) == 2) {
                        i2 = editorLinearListView3.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_watermark_master_style_first_item_margin_top_land_large);
                    } else {
                        i2 = editorLinearListView3.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_watermark_master_style_first_item_margin_top_land);
                    }
                    if (i2 >= 0) {
                        editorLinearListView3.w = i2;
                    }
                    if (i2 >= 0) {
                        editorLinearListView3.e();
                    }
                }
            }
            this.u = (EditorLinearListView) constraintLayout.findViewById(R$id.watermark_master_series_title_list);
            PrimaryAndSubTitleView primaryAndSubTitleView = (PrimaryAndSubTitleView) constraintLayout.findViewById(R$id.watermark_master_series_title_layout);
            primaryAndSubTitleView.setOnTouchListener(new bc4(1));
            this.v = primaryAndSubTitleView;
            EditorLinearListView editorLinearListView4 = (EditorLinearListView) constraintLayout.findViewById(R$id.watermark_master_privacy_list);
            this.w = editorLinearListView4;
            if (editorLinearListView4 != null && C == i4) {
                editorLinearListView4.setLayoutManager(new LinearLayoutManager(C, editorLinearListView4.getContext()) { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection$initToolbar$1$5$1
                    public final /* synthetic */ int b;

                    {
                        this.b = r2;
                    }

                    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    public final boolean canScrollHorizontally() {
                        int i5;
                        List<T> list;
                        PrivacyMenuAdapter privacyMenuAdapter = WatermarkMasterSection.this.D;
                        if (privacyMenuAdapter == null || (list = privacyMenuAdapter.c) == 0) {
                            i5 = 0;
                        } else {
                            i5 = list.size();
                        }
                        if (this.b != WatermarkMasterSection.F0 || i5 <= 3) {
                            return false;
                        }
                        return true;
                    }

                    @Override // androidx.recyclerview.widget.LinearLayoutManager
                    public final void setOrientation(int i5) {
                        super.setOrientation(0);
                    }
                });
            }
            if (!I0()) {
                EditorLinearListView editorLinearListView5 = this.t;
                if (editorLinearListView5 != null) {
                    editorLinearListView5.setVisibility(0);
                }
                EditorLinearListView editorLinearListView6 = this.w;
                if (editorLinearListView6 != null) {
                    editorLinearListView6.setVisibility(4);
                }
            } else {
                EditorLinearListView editorLinearListView7 = this.t;
                if (editorLinearListView7 != null) {
                    editorLinearListView7.setVisibility(8);
                }
            }
            View findViewById4 = constraintLayout.findViewById(R$id.watermark_master_toolbar_layout);
            this.y = findViewById4;
            if (findViewById4 != null) {
                findViewById4.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.itn
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        boolean z;
                        boolean z2;
                        int i5 = WatermarkMasterSection.F0;
                        WatermarkMasterSection watermarkMasterSection = WatermarkMasterSection.this;
                        Intrinsics.checkNotNullParameter(watermarkMasterSection, "this$0");
                        EditorLinearListView editorLinearListView8 = watermarkMasterSection.w;
                        if (editorLinearListView8 == null || editorLinearListView8.getVisibility() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            Rect rect = new Rect();
                            EditorLinearListView editorLinearListView9 = watermarkMasterSection.w;
                            if (editorLinearListView9 != null) {
                                editorLinearListView9.getGlobalVisibleRect(rect);
                            }
                            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                return true;
                            }
                        }
                        EditorLinearListView editorLinearListView10 = watermarkMasterSection.t;
                        if (editorLinearListView10 == null || editorLinearListView10.getVisibility() != 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            Rect rect2 = new Rect();
                            EditorLinearListView editorLinearListView11 = watermarkMasterSection.t;
                            if (editorLinearListView11 != null) {
                                editorLinearListView11.getGlobalVisibleRect(rect2);
                            }
                            if (!rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                return true;
                            }
                        }
                        return false;
                    }
                });
            }
        }
        ControlledRelativeLayout controlledRelativeLayout = (ControlledRelativeLayout) ala.e().findViewById(R$id.toolbar_container);
        if (controlledRelativeLayout != null && controlledRelativeLayout.getVisibility() == 0) {
            controlledRelativeLayout.setVisibility(8);
        }
        gmd<Unit> gmd = this.F;
        if (gmd != null) {
            gmd.a(new pun(WatermarkMasterUiBeanId.INIT_DATA, null, 0, 0, null, null, null, null, false, 1073741822));
        }
        if (I0()) {
            EditorLinearListView editorLinearListView8 = this.s;
            if (editorLinearListView8 != null) {
                editorLinearListView8.setVisibility(4);
            }
            EditorLinearListView editorLinearListView9 = this.t;
            if (editorLinearListView9 != null) {
                editorLinearListView9.getLayoutParams().height = 0;
            }
        }
    }

    public final void G0(List<pzn> list) {
        String str;
        int i2;
        int i3;
        String str2;
        int i4;
        int i5;
        WatermarkSeriesTitleAdapter watermarkSeriesTitleAdapter;
        String str3;
        pzn pzn = (pzn) CollectionsKt.getOrNull(list, 0);
        if (pzn != null && (str = pzn.f8760a) != null) {
            WatermarkMasterStyle.Companion companion = WatermarkMasterStyle.Companion;
            boolean isPersonalizeFrame = companion.isPersonalizeFrame(str);
            i iVar = this.x0;
            int i6 = G0;
            int i7 = F0;
            ala<EditingFragment, EditingVM> ala = this.c;
            if (isPersonalizeFrame) {
                EditorLinearListView editorLinearListView = this.u;
                if (editorLinearListView != null) {
                    ArrayList arrayList = new ArrayList();
                    int[] b2 = ResourceUtils.b(R$array.picture3d_editor_array_series_text_array, editorLinearListView.getContext());
                    Intrinsics.checkNotNullExpressionValue(b2, "getResourceIdArrays(...)");
                    int length = b2.length;
                    int i8 = 0;
                    int i9 = 0;
                    while (i8 < length) {
                        arrayList.add(new tyl(i9, true, true, false, 0, null, b2[i8], 0, null, 0, 952, null));
                        i8++;
                        i9++;
                    }
                    WatermarkSeriesTitleAdapter watermarkSeriesTitleAdapter2 = new WatermarkSeriesTitleAdapter(editorLinearListView.getContext(), arrayList);
                    watermarkSeriesTitleAdapter2.l = false;
                    watermarkSeriesTitleAdapter2.f13607a = true;
                    watermarkSeriesTitleAdapter2.f = new a();
                    this.E = watermarkSeriesTitleAdapter2;
                    editorLinearListView.setAdapter(watermarkSeriesTitleAdapter2);
                    editorLinearListView.setVisibility(8);
                }
                EditorLinearListView editorLinearListView2 = this.t;
                if (editorLinearListView2 != null) {
                    editorLinearListView2.clearOnScrollListeners();
                }
                if (C(ala.Y().k()) == i7) {
                    this.n0 = false;
                    EditorLinearListView editorLinearListView3 = this.t;
                    if (editorLinearListView3 != null) {
                        editorLinearListView3.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection$addOnScrollListenerIfNeeded$1
                            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                            public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
                                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                                if (i10 == 0 || i10 == 1) {
                                    WatermarkMasterSection.this.n0 = false;
                                }
                            }

                            /* JADX WARNING: Code restructure failed: missing block: B:5:0x0010, code lost:
                                if (r2.G() == true) goto L_0x0014;
                             */
                            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                            /* Code decompiled incorrectly, please refer to instructions dump. */
                            public final void onScrolled(androidx.recyclerview.widget.RecyclerView r2, int r3, int r4) {
                                /*
                                    r1 = this;
                                    java.lang.String r3 = "recyclerView"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
                                    com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection r1 = com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection.this
                                    com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterStyleAdapter r2 = r1.C
                                    if (r2 == 0) goto L_0x0013
                                    boolean r2 = r2.G()
                                    r3 = 1
                                    if (r2 != r3) goto L_0x0013
                                    goto L_0x0014
                                L_0x0013:
                                    r3 = 0
                                L_0x0014:
                                    boolean r2 = r1.n0
                                    if (r2 != 0) goto L_0x00b1
                                    if (r3 != 0) goto L_0x00b1
                                    com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r2 = r1.t
                                    if (r2 == 0) goto L_0x00b1
                                    androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r2.getLayoutManager()
                                    r4 = 0
                                    if (r3 == 0) goto L_0x0031
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                                    int r3 = com.oplus.aiunit.vision.qmi.a(r3)
                                    java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                                    goto L_0x0032
                                L_0x0031:
                                    r3 = r4
                                L_0x0032:
                                    androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = r2.getLayoutManager()
                                    if (r2 == 0) goto L_0x0044
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                                    int r2 = com.oplus.aiunit.vision.qmi.b(r2)
                                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                                    goto L_0x0045
                                L_0x0044:
                                    r2 = r4
                                L_0x0045:
                                    com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterStyleAdapter r0 = r1.C
                                    if (r0 == 0) goto L_0x0059
                                    java.util.List<T extends com.oplus.aiunit.vision.fy1> r0 = r0.c
                                    if (r0 == 0) goto L_0x0059
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                                    int r0 = kotlin.collections.CollectionsKt.getLastIndex(r0)
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                    goto L_0x005a
                                L_0x0059:
                                    r0 = r4
                                L_0x005a:
                                    boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                                    if (r2 == 0) goto L_0x0074
                                    com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterStyleAdapter r2 = r1.C
                                    if (r2 == 0) goto L_0x0073
                                    java.util.List<T extends com.oplus.aiunit.vision.fy1> r2 = r2.c
                                    if (r2 == 0) goto L_0x0073
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                                    int r2 = kotlin.collections.CollectionsKt.getLastIndex(r2)
                                    java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                                L_0x0073:
                                    r3 = r4
                                L_0x0074:
                                    if (r3 != 0) goto L_0x0077
                                    goto L_0x007e
                                L_0x0077:
                                    int r2 = r3.intValue()
                                    r4 = -1
                                    if (r2 == r4) goto L_0x00b1
                                L_0x007e:
                                    if (r3 == 0) goto L_0x00b1
                                    com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterStyleAdapter r2 = r1.C
                                    if (r2 == 0) goto L_0x00b1
                                    java.util.List<T extends com.oplus.aiunit.vision.fy1> r2 = r2.c
                                    if (r2 == 0) goto L_0x00b1
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                                    int r3 = r3.intValue()
                                    java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r2, r3)
                                    com.oplus.aiunit.vision.pzn r2 = (com.oplus.aiunit.vision.pzn) r2
                                    if (r2 != 0) goto L_0x0098
                                    goto L_0x00b1
                                L_0x0098:
                                    com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$Companion r3 = com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle.Companion
                                    java.lang.String r2 = r2.f8760a
                                    java.lang.String r2 = r3.getSeries(r2)
                                    if (r2 == 0) goto L_0x00b1
                                    com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkSeriesTitleAdapter r1 = r1.E
                                    if (r1 == 0) goto L_0x00b1
                                    java.lang.String[] r3 = r3.getSERIES_ARRAY()
                                    int r2 = kotlin.collections.ArraysKt.m(r3, r2)
                                    r1.L(r2)
                                L_0x00b1:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection$addOnScrollListenerIfNeeded$1.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
                            }
                        });
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int i10 = 0;
                for (Object obj : list) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    WatermarkMasterStyle.Companion companion2 = WatermarkMasterStyle.Companion;
                    String series = companion2.getSeries(((pzn) obj).f8760a);
                    pzn pzn2 = (pzn) CollectionsKt.getOrNull(list, i10 - 1);
                    if (pzn2 != null) {
                        str3 = pzn2.f8760a;
                    } else {
                        str3 = null;
                    }
                    String series2 = companion2.getSeries(str3);
                    if (series2 == null) {
                        series2 = series;
                    }
                    if (!Intrinsics.areEqual(series2, series)) {
                        linkedHashSet.add(Integer.valueOf(i10));
                    }
                    i10 = i11;
                }
                if (C(ala.Y().k()) == i6) {
                    i4 = R$layout.picture3d_editor_watermark_master_style_item_land_layout;
                } else {
                    i4 = R$layout.picture3d_editor_watermark_master_style_item_layout;
                }
                if (C(ala.Y().k()) == i6) {
                    i5 = R$layout.picture3d_editor_watermark_master_style_xpan_item_land_layout;
                } else {
                    i5 = R$layout.picture3d_editor_watermark_master_style_xpan_item_layout;
                }
                WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = new WatermarkMasterStyleAdapter(this.f, i4, R$drawable.watermark_master_style_list_item_background, CollectionsKt.toMutableList((Collection) list), linkedHashSet, false, Integer.valueOf(i5), 32);
                watermarkMasterStyleAdapter.f = new b();
                Intrinsics.checkNotNullParameter(iVar, "listener");
                watermarkMasterStyleAdapter.t = iVar;
                watermarkMasterStyleAdapter.l = false;
                this.C = watermarkMasterStyleAdapter;
                EditorLinearListView editorLinearListView4 = this.t;
                if (editorLinearListView4 != null) {
                    editorLinearListView4.setAdapter(watermarkMasterStyleAdapter);
                }
                O0(this.f0);
                String str4 = this.f0;
                WatermarkMasterStyle.Companion companion3 = WatermarkMasterStyle.Companion;
                String series3 = companion3.getSeries(str4);
                if (!(series3 == null || (watermarkSeriesTitleAdapter = this.E) == null)) {
                    watermarkSeriesTitleAdapter.L(ArraysKt___ArraysKt.indexOf((String[]) ((Serializable[]) companion3.getSERIES_ARRAY()), series3));
                }
            } else if (!companion.isRealmeBrandImprint(str)) {
                E0(list);
            } else if (bq4.e("is_realme_brand", false, 6)) {
                EditorLinearListView editorLinearListView5 = this.t;
                if (editorLinearListView5 != null) {
                    editorLinearListView5.clearOnScrollListeners();
                }
                if (C(ala.Y().k()) == i7) {
                    this.n0 = false;
                    EditorLinearListView editorLinearListView6 = this.t;
                    if (editorLinearListView6 != null) {
                        editorLinearListView6.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection$addOnRealmeBrandScrollListenerIfNeeded$1
                            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                            public final void onScrollStateChanged(RecyclerView recyclerView, int i12) {
                                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                                if (i12 == 0 || i12 == 1) {
                                    WatermarkMasterSection.this.n0 = false;
                                }
                            }

                            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                            public final void onScrolled(RecyclerView recyclerView, int i12, int i13) {
                                EditorLinearListView editorLinearListView7;
                                Integer num;
                                Integer num2;
                                Integer num3;
                                WatermarkMasterStyleAdapter watermarkMasterStyleAdapter2;
                                List<T> list2;
                                List<T> list3;
                                List<T> list4;
                                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                                WatermarkMasterSection watermarkMasterSection = WatermarkMasterSection.this;
                                WatermarkMasterStyleAdapter watermarkMasterStyleAdapter3 = watermarkMasterSection.C;
                                boolean z = false;
                                if (watermarkMasterStyleAdapter3 != null && watermarkMasterStyleAdapter3.G()) {
                                    z = true;
                                }
                                if (!watermarkMasterSection.n0 && !z && (editorLinearListView7 = watermarkMasterSection.t) != null) {
                                    RecyclerView.LayoutManager layoutManager = editorLinearListView7.getLayoutManager();
                                    Integer num4 = null;
                                    if (layoutManager != null) {
                                        Intrinsics.checkNotNull(layoutManager);
                                        num = Integer.valueOf(qmi.a(layoutManager));
                                    } else {
                                        num = null;
                                    }
                                    RecyclerView.LayoutManager layoutManager2 = editorLinearListView7.getLayoutManager();
                                    if (layoutManager2 != null) {
                                        Intrinsics.checkNotNull(layoutManager2);
                                        num2 = Integer.valueOf(qmi.b(layoutManager2));
                                    } else {
                                        num2 = null;
                                    }
                                    WatermarkMasterStyleAdapter watermarkMasterStyleAdapter4 = watermarkMasterSection.C;
                                    if (watermarkMasterStyleAdapter4 == null || (list4 = watermarkMasterStyleAdapter4.c) == 0) {
                                        num3 = null;
                                    } else {
                                        Intrinsics.checkNotNull(list4);
                                        num3 = Integer.valueOf(CollectionsKt.getLastIndex(list4));
                                    }
                                    if (Intrinsics.areEqual(num2, num3)) {
                                        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter5 = watermarkMasterSection.C;
                                        if (!(watermarkMasterStyleAdapter5 == null || (list3 = watermarkMasterStyleAdapter5.c) == 0)) {
                                            Intrinsics.checkNotNull(list3);
                                            num4 = Integer.valueOf(CollectionsKt.getLastIndex(list3));
                                        }
                                        num = num4;
                                    }
                                    if ((num == null || num.intValue() != -1) && num != null && (watermarkMasterStyleAdapter2 = watermarkMasterSection.C) != null && (list2 = watermarkMasterStyleAdapter2.c) != 0) {
                                        Intrinsics.checkNotNull(list2);
                                        pzn pzn3 = (pzn) CollectionsKt.getOrNull(list2, num.intValue());
                                        if (pzn3 != null) {
                                            WatermarkMasterStyle.Companion.getSeries(pzn3.f8760a);
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int i12 = 0;
                for (Object obj2 : list) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    WatermarkMasterStyle.Companion companion4 = WatermarkMasterStyle.Companion;
                    String series4 = companion4.getSeries(((pzn) obj2).f8760a);
                    pzn pzn3 = (pzn) CollectionsKt.getOrNull(list, i12 - 1);
                    if (pzn3 != null) {
                        str2 = pzn3.f8760a;
                    } else {
                        str2 = null;
                    }
                    String series5 = companion4.getSeries(str2);
                    if (series5 == null) {
                        series5 = series4;
                    }
                    if (!Intrinsics.areEqual(series5, series4)) {
                        linkedHashSet2.add(Integer.valueOf(i12));
                    }
                    i12 = i13;
                }
                if (C(ala.Y().k()) == i6) {
                    i2 = R$layout.picture3d_editor_watermark_master_style_item_land_layout;
                } else {
                    i2 = R$layout.picture3d_editor_watermark_master_style_item_layout;
                }
                if (C(ala.Y().k()) == i6) {
                    i3 = R$layout.picture3d_editor_watermark_master_style_xpan_item_land_layout;
                } else {
                    i3 = R$layout.picture3d_editor_watermark_master_style_xpan_item_layout;
                }
                WatermarkMasterStyleAdapter watermarkMasterStyleAdapter2 = new WatermarkMasterStyleAdapter(this.f, i2, R$drawable.watermark_master_style_list_item_background, list, linkedHashSet2, false, Integer.valueOf(i3), 32);
                watermarkMasterStyleAdapter2.f = new b();
                Intrinsics.checkNotNullParameter(iVar, "listener");
                watermarkMasterStyleAdapter2.t = iVar;
                watermarkMasterStyleAdapter2.l = false;
                this.C = watermarkMasterStyleAdapter2;
                O0(this.f0);
                WatermarkMasterStyle.Companion.getSeries(this.f0);
                EditorLinearListView editorLinearListView7 = this.t;
                if (editorLinearListView7 != null) {
                    editorLinearListView7.setAdapter(this.C);
                }
            }
        }
    }

    public final void H0() {
        GalleryLineTextView galleryLineTextView;
        int i2;
        boolean booleanValue = J0().getFirst().booleanValue();
        ViewGroup viewGroup = this.e;
        if (viewGroup == null || (galleryLineTextView = (GalleryLineTextView) viewGroup.findViewById(R$id.watermark_master_xpan_title)) == null) {
            galleryLineTextView = null;
        } else {
            if (booleanValue) {
                i2 = 0;
            } else if (!booleanValue) {
                i2 = 8;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            galleryLineTextView.setVisibility(i2);
        }
        this.A = galleryLineTextView;
        if (booleanValue && this.u0 == null) {
            this.u0 = new ktn(this, 0);
        }
        B0(false);
    }

    public final boolean I0() {
        return ((Boolean) this.y0.getValue()).booleanValue();
    }

    public final Pair<Boolean, Boolean> J0() {
        Pair<Boolean, Boolean> pair = (Pair) han.b(this.j, "WatermarkMasterVM/ShowHasselXpanStyle");
        if (pair != null) {
            return pair;
        }
        Boolean bool = Boolean.FALSE;
        return new Pair<>(bool, bool);
    }

    public final void K0(boolean z) {
        if (!this.o0 || z) {
            this.o0 = true;
            return;
        }
        WatermarkMasterTypeAdapter watermarkMasterTypeAdapter = this.B;
        if (watermarkMasterTypeAdapter != null) {
            int intValue = Integer.valueOf(watermarkMasterTypeAdapter.F()).intValue();
            EditorLinearListView editorLinearListView = this.s;
            if (editorLinearListView != null) {
                editorLinearListView.scrollToPosition(intValue + 1);
            }
        }
    }

    public final void L0(RectF rectF) {
        gmd<Unit> gmd = this.H;
        if (gmd != null) {
            gmd.a(Boolean.TRUE);
        }
        gmd<Unit> gmd2 = this.O;
        if (gmd2 != null) {
            gmd2.a(LayoutChaneAnimationType.REVERT);
        }
        gmd<Unit> gmd3 = this.G;
        if (gmd3 != null) {
            gmd3.a(rectF);
        }
    }

    public final void M0(int i2) {
        int i3;
        int i4;
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = this.C;
        if (!(watermarkMasterStyleAdapter == null || i2 == (i4 = watermarkMasterStyleAdapter.x))) {
            watermarkMasterStyleAdapter.y = i4;
            watermarkMasterStyleAdapter.x = i2;
        }
        WatermarkMasterTypeAdapter watermarkMasterTypeAdapter = this.B;
        if (watermarkMasterTypeAdapter != null) {
            watermarkMasterTypeAdapter.U(this.h0);
        }
        WatermarkMasterTypeAdapter watermarkMasterTypeAdapter2 = this.B;
        if (watermarkMasterTypeAdapter2 != null) {
            i3 = watermarkMasterTypeAdapter2.F();
        } else {
            i3 = -1;
        }
        EditorLinearListView editorLinearListView = this.s;
        if (editorLinearListView != null) {
            editorLinearListView.scrollToPosition(i3 + 1);
        }
        int i5 = this.h0;
        this.g0 = i5;
        if (i5 != g.A0) {
            this.Y = -1;
            PrivacyMenuAdapter privacyMenuAdapter = this.D;
            if (privacyMenuAdapter != null) {
                privacyMenuAdapter.B();
            }
            PrivacyMenuAdapter privacyMenuAdapter2 = this.D;
            if (privacyMenuAdapter2 != null) {
                privacyMenuAdapter2.notifyDataSetChanged();
            }
        }
    }

    public final void N0(String str) {
        String str2;
        WatermarkSeriesTitleAdapter watermarkSeriesTitleAdapter;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.f0 = str2;
        WatermarkMasterStyle.Companion companion = WatermarkMasterStyle.Companion;
        String series = companion.getSeries(str2);
        if (!(series == null || (watermarkSeriesTitleAdapter = this.E) == null)) {
            watermarkSeriesTitleAdapter.L(ArraysKt___ArraysKt.indexOf((String[]) ((Serializable[]) companion.getSERIES_ARRAY()), series));
        }
        this.c0 = null;
        gmd<Unit> gmd = this.F;
        if (gmd != null) {
            gmd.a(new pun(WatermarkMasterUiBeanId.ON_WATERMARK_STYLE_SELECTED, null, 0, 0, str, null, null, null, false, 1073725438));
        }
    }

    public final void O0(String str) {
        int i2;
        int i3;
        boolean z;
        Object obj;
        RecyclerView.Adapter adapter;
        this.f0 = str;
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = this.C;
        if (watermarkMasterStyleAdapter != null) {
            watermarkMasterStyleAdapter.U(str);
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter2 = this.C;
        if (watermarkMasterStyleAdapter2 != null) {
            i2 = watermarkMasterStyleAdapter2.R(str);
        } else {
            i2 = -1;
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter3 = this.C;
        if (watermarkMasterStyleAdapter3 != null) {
            watermarkMasterStyleAdapter3.x = i2;
            watermarkMasterStyleAdapter3.y = i2;
        }
        EditorLinearListView editorLinearListView = this.t;
        int i4 = 0;
        if (editorLinearListView == null || (adapter = editorLinearListView.getAdapter()) == null) {
            i3 = 0;
        } else {
            i3 = adapter.getItemCount();
        }
        if (i2 >= i3) {
            i2 = -1;
        }
        String str2 = (String) han.b(this.j, "WatermarkMasterVM/RestrictWatermarkSeriesStyleId");
        if (str2 != null) {
            if (Intrinsics.areEqual(this.f0, "")) {
                WatermarkMasterStyleAdapter watermarkMasterStyleAdapter4 = this.C;
                if (watermarkMasterStyleAdapter4 != null) {
                    i2 = watermarkMasterStyleAdapter4.R(str2);
                } else {
                    i2 = -1;
                }
            }
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if ((z || WatermarkMasterStyle.Companion.isRestrictStyle(str)) && this.p0 == null) {
                String b2 = rzi.b(str2);
                Iterator it = g.E0.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    jh2 jh2 = ((r0o) next).d;
                    if (jh2 != null) {
                        obj = jh2.f5895a;
                    }
                    if (Intrinsics.areEqual(obj, b2)) {
                        obj = next;
                        break;
                    }
                }
                r0o r0o = (r0o) obj;
                if (r0o != null) {
                    int i5 = r0o.f9230a;
                    WatermarkMasterTypeAdapter watermarkMasterTypeAdapter = this.B;
                    if (watermarkMasterTypeAdapter != null) {
                        watermarkMasterTypeAdapter.U(i5);
                    }
                    this.g0 = i5;
                    Q0(this, i5, false, 0, 0, 0, 62);
                }
                this.p0 = r0o;
            }
        }
        EditorLinearListView editorLinearListView2 = this.t;
        if (editorLinearListView2 != null) {
            if (i2 > -1) {
                i4 = i2;
            }
            editorLinearListView2.scrollToPosition(i4);
        }
    }

    public final void P0(int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        int i6;
        EditorLinearListView editorLinearListView;
        WatermarkMasterTypeAdapter watermarkMasterTypeAdapter = this.B;
        if (watermarkMasterTypeAdapter != null) {
            i6 = watermarkMasterTypeAdapter.F();
        } else {
            i6 = -1;
        }
        if (!(i4 == i6 || z2 || (editorLinearListView = this.s) == null)) {
            editorLinearListView.scrollToPosition(i6 + i5);
        }
        gmd<Unit> gmd = this.F;
        if (gmd != null) {
            gmd.a(new pun(WatermarkMasterUiBeanId.ON_WATERMARK_TYPE_SELECTED, null, 0, i2, null, null, null, null, false, 1073741566));
        }
        if (z && i4 >= i3) {
            if (i4 == i6 && z2) {
                WatermarkMasterTypeAdapter watermarkMasterTypeAdapter2 = this.B;
                if (watermarkMasterTypeAdapter2 != null) {
                    watermarkMasterTypeAdapter2.k = i6;
                }
                if (watermarkMasterTypeAdapter2 != null) {
                    watermarkMasterTypeAdapter2.notifyDataSetChanged();
                }
            } else if (i5 > 0) {
                WatermarkMasterTypeAdapter watermarkMasterTypeAdapter3 = this.B;
                if (watermarkMasterTypeAdapter3 != null) {
                    watermarkMasterTypeAdapter3.k = i4 + i5;
                }
            } else {
                WatermarkMasterTypeAdapter watermarkMasterTypeAdapter4 = this.B;
                if (watermarkMasterTypeAdapter4 != null) {
                    watermarkMasterTypeAdapter4.k = i4 - Math.abs(i5);
                }
            }
        }
    }

    public final void R0(AppUiResponder.b bVar) {
        int i2;
        boolean z;
        AppUiResponder.ScreenMode screenMode;
        int i3;
        ViewGroup.LayoutParams layoutParams;
        AppUiResponder.c<AppUiResponder.ScreenMode> cVar;
        AppUiResponder.c<Integer> cVar2;
        Resources resources = this.c.e().getResources();
        int D0 = D0(bVar);
        if (D0 == 2) {
            i2 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_master_style_first_item_margin_top_land_large);
        } else {
            i2 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_master_style_first_item_margin_top_land);
        }
        boolean z2 = true;
        if (bVar == null || (cVar2 = bVar.e) == null || cVar2.f14056a.intValue() != 2) {
            z = false;
        } else {
            z = true;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (bVar == null || (cVar = bVar.g) == null) {
            screenMode = null;
        } else {
            screenMode = cVar.f14056a;
        }
        if (screenMode != AppUiResponder.ScreenMode.SMALL) {
            z2 = false;
        }
        if (J0().getFirst().booleanValue() && z && z2) {
            i3 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_toolbar_container_margin_top);
        } else if (J0().getFirst().booleanValue()) {
            i3 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_master_style_first_item_margin_top_land);
        } else if (D0 == 0) {
            i3 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_personalise_preview_margin_top);
        } else {
            i3 = i2;
        }
        View view = this.x;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(i2, i3, i2, marginLayoutParams.bottomMargin);
            View view2 = this.x;
            if (view2 != null) {
                view2.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public final void S0(String str, boolean z) {
        List<pzn> a2;
        Object obj;
        if (!z) {
            WatermarkMasterTypeAdapter watermarkMasterTypeAdapter = this.B;
            if (watermarkMasterTypeAdapter != null) {
                int i2 = g.v0;
                watermarkMasterTypeAdapter.U(g.x0);
            }
            int i3 = g.v0;
            int i4 = g.x0;
            this.g0 = i4;
            this.h0 = i4;
            K0(z);
        }
        if (z && WatermarkMasterStyle.Companion.isPersonalizeFrame(this.f0)) {
            int i5 = this.g0;
            int i6 = g.v0;
            if (i5 != g.x0) {
                return;
            }
        }
        gmd<List<pzn>> gmd = this.P;
        if (gmd != null && (a2 = gmd.a(Integer.valueOf(R$string.picture_editor_text_watermark_master_frame))) != null) {
            Iterator<T> it = a2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((pzn) obj).f8760a, str)) {
                    break;
                }
            }
            pzn pzn = (pzn) obj;
            if (pzn != null) {
                pzn.setSelected(true);
            }
            G0(a2);
        }
    }

    public final void T0(String str, boolean z) {
        List<pzn> a2;
        Object obj;
        if (!z) {
            WatermarkMasterTypeAdapter watermarkMasterTypeAdapter = this.B;
            if (watermarkMasterTypeAdapter != null) {
                int i2 = g.v0;
                watermarkMasterTypeAdapter.U(g.w0);
            }
            int i3 = g.v0;
            int i4 = g.w0;
            this.g0 = i4;
            this.h0 = i4;
            K0(z);
        }
        if (z) {
            WatermarkMasterStyle.Companion companion = WatermarkMasterStyle.Companion;
            if (companion.isHasselFrame(this.f0) || companion.isHasselText(this.f0)) {
                int i5 = this.g0;
                int i6 = g.v0;
                if (i5 != g.w0) {
                    return;
                }
            }
        }
        gmd<List<pzn>> gmd = this.P;
        if (gmd != null && (a2 = gmd.a(Integer.valueOf(R$string.picture_editor_text_watermark_master_hasselblad), Boolean.FALSE, J0().getFirst())) != null) {
            Iterator<T> it = a2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((pzn) obj).f8760a, str)) {
                    break;
                }
            }
            pzn pzn = (pzn) obj;
            if (pzn != null) {
                pzn.setSelected(true);
            }
            G0(a2);
        }
    }

    public final void U0(String str, boolean z) {
        gmd<List<pzn>> gmd;
        List<pzn> a2;
        Object obj;
        if (!z) {
            sl6 sl6 = this.p0;
            if (sl6 != null) {
                WatermarkMasterTypeAdapter watermarkMasterTypeAdapter = this.B;
                if (watermarkMasterTypeAdapter != null) {
                    watermarkMasterTypeAdapter.U(sl6.getViewId());
                }
                this.g0 = sl6.getViewId();
            } else {
                Integer num = (Integer) CollectionsKt.firstOrNull((List<? extends Object>) g.F0);
                if (num != null) {
                    int intValue = num.intValue();
                    WatermarkMasterTypeAdapter watermarkMasterTypeAdapter2 = this.B;
                    if (watermarkMasterTypeAdapter2 != null) {
                        watermarkMasterTypeAdapter2.U(intValue);
                    }
                    this.g0 = intValue;
                }
            }
            this.h0 = this.g0;
            K0(z);
        }
        kg8.x("WatermarkMasterSection", 3, new p(z, this));
        if (!((z && WatermarkMasterStyle.Companion.isRestrictStyle(this.f0) && !g.F0.contains(Integer.valueOf(this.g0))) || (gmd = this.P) == null || (a2 = gmd.a(Integer.valueOf(R$string.picture_editor_text_watermark_master_restrict))) == null)) {
            List<pzn> list = a2;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((pzn) obj).f8760a, str)) {
                    break;
                }
            }
            pzn pzn = (pzn) obj;
            if (pzn != null) {
                pzn.setSelected(true);
            }
            String str2 = (String) han.b(this.j, "WatermarkMasterVM/CurrentSeriesId");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (Intrinsics.areEqual(((pzn) obj2).g, str2)) {
                    arrayList.add(obj2);
                }
            }
            kg8.x("WatermarkMasterSection", 3, new q(a2));
            G0(CollectionsKt.toMutableList((Collection) arrayList));
        }
    }

    public final void V0(String str, boolean z) {
        List<pzn> a2;
        Object obj;
        if (!z) {
            WatermarkMasterTypeAdapter watermarkMasterTypeAdapter = this.B;
            if (watermarkMasterTypeAdapter != null) {
                int i2 = g.v0;
                watermarkMasterTypeAdapter.U(g.z0);
            }
            int i3 = g.v0;
            int i4 = g.z0;
            this.g0 = i4;
            this.h0 = i4;
            K0(z);
        }
        if (z && WatermarkMasterStyle.Companion.isTextStyle(this.f0)) {
            int i5 = this.g0;
            int i6 = g.v0;
            if (i5 != g.z0) {
                return;
            }
        }
        gmd<List<pzn>> gmd = this.P;
        if (gmd != null && (a2 = gmd.a(Integer.valueOf(R$string.picture_editor_text_watermark_master_text))) != null) {
            Iterator<T> it = a2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((pzn) obj).f8760a, str)) {
                    break;
                }
            }
            pzn pzn = (pzn) obj;
            if (pzn != null) {
                pzn.setSelected(true);
            }
            G0(a2);
        }
    }

    public final void W0(String str) {
        GalleryLineTextView galleryLineTextView;
        int i2;
        if (J0().getFirst().booleanValue() && (galleryLineTextView = this.A) != null) {
            if (WatermarkMasterStyle.Companion.isHasselXPANFrame(str)) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            galleryLineTextView.setVisibility(i2);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        AppUiResponder.b bVar = pd6.f8441a;
        AppUiResponder.b bVar2 = this.X;
        if (bVar2 != null && bVar.c(bVar2)) {
            this.d0 = true;
            this.t0 = 0;
            View view = this.d;
            if (view != null) {
                u0(view);
            }
            View b2 = this.k.b(i2);
            if (b2 == null) {
                b2 = n0().inflate(i2, this.e, false);
            }
            if (b2 instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) b2;
            } else {
                constraintLayout = null;
            }
            this.d = constraintLayout;
            if (constraintLayout != null) {
                f0(constraintLayout, null);
                this.S = true;
                constraintLayout.setAlpha(1.0f);
            }
            F0();
        }
        this.X = bVar;
        R0(bVar);
        A0();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section
    public final void c0() {
        boolean z;
        boolean z2;
        boolean z3;
        long j2;
        ObjectAnimator objectAnimator;
        int i2;
        ValueAnimator valueAnimator;
        View view;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        this.R = false;
        AnimatorSet animatorSet3 = this.V;
        if (animatorSet3 == null || !animatorSet3.isRunning()) {
            z = false;
        } else {
            z = true;
        }
        if (z && (animatorSet2 = this.V) != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet4 = this.W;
        if (animatorSet4 == null || !animatorSet4.isRunning()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && (animatorSet = this.W) != null) {
            animatorSet.cancel();
        }
        boolean z4 = this.T;
        ala<EditingFragment, EditingVM> ala = this.c;
        if (z4) {
            this.T = false;
            z3 = false;
        } else {
            this.S = true;
            this.U = true;
            a(ala.Y().k());
            z3 = true;
        }
        if (!I0()) {
            EditorLinearListView editorLinearListView = this.t;
            if (editorLinearListView != null) {
                editorLinearListView.setVisibility(0);
            }
            EditorLinearListView editorLinearListView2 = this.s;
            if (editorLinearListView2 != null) {
                editorLinearListView2.setVisibility(0);
            }
            PrimaryAndSubTitleView primaryAndSubTitleView = this.v;
            if (primaryAndSubTitleView != null) {
                primaryAndSubTitleView.setVisibility(0);
            }
        }
        int C = C(ala.Y().k());
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (view2 != null) {
            view2.setAlpha(0.0f);
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        if (z3) {
            j2 = 250;
        } else {
            j2 = 180;
        }
        ofFloat.setDuration(j2);
        ofFloat.setInterpolator(new COUIInEaseInterpolator());
        Intrinsics.checkNotNull(ofFloat);
        EditorLinearListView editorLinearListView3 = this.t;
        int i3 = G0;
        if (!z3 || C != i3) {
            objectAnimator = null;
        } else {
            float f2 = (float) (-this.f.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_personalise_page_transform_translation_x_offset));
            if (editorLinearListView3 != null) {
                editorLinearListView3.setTranslationX(f2);
            }
            objectAnimator = ObjectAnimator.ofFloat(editorLinearListView3, "translationX", f2, 0.0f);
            objectAnimator.setDuration(450L);
            objectAnimator.setInterpolator(new COUIMoveEaseInterpolator());
        }
        View view3 = this.r;
        if (view3 == null || (view = this.z) == null) {
            i2 = 0;
        } else {
            i2 = view.getHeight() + view3.getHeight();
        }
        View view4 = this.r;
        if (!z3 || C != i3 || view4 == null) {
            valueAnimator = null;
        } else {
            valueAnimator = ValueAnimator.ofInt(i2, 0);
            if (valueAnimator != null) {
                valueAnimator.setDuration(250L);
                valueAnimator.setInterpolator(new COUIInEaseInterpolator());
                valueAnimator.addUpdateListener(new sj2(view4, 1));
                valueAnimator.addListener(new ltn(view4));
            }
        }
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.V = animatorSet5;
        animatorSet5.play(ofFloat).after(180);
        if (valueAnimator != null) {
            animatorSet5.play(valueAnimator).after(180);
        }
        if (objectAnimator != null) {
            animatorSet5.play(objectAnimator);
        }
        animatorSet5.start();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section
    public final void d0() {
        boolean z;
        boolean z2;
        ObjectAnimator objectAnimator;
        int i2;
        View view;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        this.R = true;
        AnimatorSet animatorSet3 = this.V;
        if (animatorSet3 == null || !animatorSet3.isRunning()) {
            z = false;
        } else {
            z = true;
        }
        if (z && (animatorSet2 = this.V) != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet4 = this.W;
        if (animatorSet4 == null || !animatorSet4.isRunning()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && (animatorSet = this.W) != null) {
            animatorSet.cancel();
        }
        int C = C(this.c.Y().k());
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.d, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(180L);
        ofFloat.setInterpolator(new COUIOutEaseInterpolator());
        Intrinsics.checkNotNull(ofFloat);
        EditorLinearListView editorLinearListView = this.t;
        ValueAnimator valueAnimator = null;
        int i3 = G0;
        if (C == i3) {
            float f2 = (float) (-this.f.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_personalise_page_transform_translation_x_offset));
            if (editorLinearListView != null) {
                editorLinearListView.setTranslationX(0.0f);
            }
            objectAnimator = ObjectAnimator.ofFloat(editorLinearListView, "translationX", 0.0f, f2);
            objectAnimator.setDuration(450L);
            objectAnimator.setInterpolator(new COUIMoveEaseInterpolator());
        } else {
            objectAnimator = null;
        }
        View view2 = this.r;
        if (view2 == null || (view = this.z) == null) {
            i2 = 0;
        } else {
            i2 = view.getHeight() + view2.getHeight();
        }
        View view3 = this.r;
        if (C == i3 && view3 != null) {
            valueAnimator = ValueAnimator.ofInt(0, i2);
            if (valueAnimator != null) {
                valueAnimator.setDuration(180L);
            }
            if (valueAnimator != null) {
                valueAnimator.setInterpolator(new COUIOutEaseInterpolator());
            }
            if (valueAnimator != null) {
                valueAnimator.addUpdateListener(new qj2(view3, 1));
            }
        }
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.W = animatorSet5;
        animatorSet5.play(ofFloat);
        if (this.e0) {
            if (valueAnimator != null) {
                animatorSet5.play(valueAnimator);
            }
            this.e0 = false;
        }
        if (objectAnimator != null) {
            animatorSet5.play(objectAnimator);
        }
        animatorSet5.addListener(new k(this, objectAnimator));
        animatorSet5.start();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.photo_editor_ui_framework;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        this.X = this.c.Y().k();
        this.o0 = true;
        super.onCreate();
        this.T = true;
        vpa vpa = this.j;
        this.F = han.h(vpa, "WatermarkMasterVM/UiBean", this.B0);
        han.l(vpa, "WatermarkMasterVM/PrivacyWatermarkDataStatus", this.z0);
        this.G = han.k(vpa, "PreviewVM/DisplayRectChangedWithAnimator");
        this.H = han.k(vpa, "PreviewVM/PreviewAnimate");
        this.O = han.k(vpa, "PreviewVM/PreviewExeType");
        this.P = han.k(vpa, "WatermarkMasterVM/StyleViewData");
        this.Q = han.k(vpa, "WatermarkMasterVM/ActionTopics");
        this.q0 = han.k(vpa, "WatermarkEditingVM/WatermarkLayoutLandscape");
        han.l(vpa, "WatermarkMasterVM/AddWatermarkLoading", this.C0);
        han.l(vpa, "WatermarkMasterVM/ShowHasselXpanStyle", this.r0);
        han.l(vpa, "WatermarkMasterVM/UpdateXpanTitleVisibility", this.A0);
        F0();
        A0();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        q0(0);
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = this.C;
        if (watermarkMasterStyleAdapter != null) {
            AnimatorSet animatorSet = watermarkMasterStyleAdapter.u;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            watermarkMasterStyleAdapter.u = null;
            AnimatorSet animatorSet2 = watermarkMasterStyleAdapter.v;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            watermarkMasterStyleAdapter.v = null;
        }
        PrimaryAndSubTitleView primaryAndSubTitleView = this.v;
        if (primaryAndSubTitleView != null) {
            primaryAndSubTitleView.g.cancel();
            primaryAndSubTitleView.h.cancel();
            primaryAndSubTitleView.i.cancel();
            primaryAndSubTitleView.j.cancel();
        }
        View view = this.x;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.D0);
        }
        B0(true);
        View view2 = this.d;
        if (view2 != null) {
            u0(view2);
        }
        ala<EditingFragment, EditingVM> ala = this.c;
        ControlledRelativeLayout controlledRelativeLayout = (ControlledRelativeLayout) ala.e().findViewById(R$id.toolbar_container);
        if (controlledRelativeLayout != null && controlledRelativeLayout.getVisibility() == 8) {
            controlledRelativeLayout.setVisibility(0);
        }
        View findViewById = ala.e().findViewById(R$id.right_masking);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        gmd<Unit> gmd = this.F;
        vpa vpa = this.j;
        han.q(vpa, "WatermarkMasterVM/UiBean", gmd, this.B0);
        vpa.h("WatermarkMasterVM/PrivacyWatermarkDataStatus", this.z0);
        han.s(vpa, "PreviewVM/DisplayRectChangedWithAnimator", this.G);
        han.s(vpa, "PreviewVM/PreviewAnimate", this.H);
        han.s(vpa, "PreviewVM/PreviewExeType", this.O);
        han.s(vpa, "WatermarkMasterVM/StyleViewData", this.P);
        han.s(vpa, "WatermarkMasterVM/ActionTopics", this.Q);
        han.s(vpa, "WatermarkEditingVM/WatermarkLayoutLandscape", this.q0);
        vpa.h("WatermarkMasterVM/AddWatermarkLoading", this.C0);
        vpa.h("WatermarkMasterVM/ShowHasselXpanStyle", this.r0);
        vpa.h("WatermarkMasterVM/UpdateXpanTitleVisibility", this.A0);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        gmd<Unit> gmd = this.Q;
        if (gmd != null) {
            gmd.a(Boolean.FALSE);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        gmd<Unit> gmd = this.Q;
        if (gmd != null) {
            gmd.a(Boolean.TRUE);
        }
        kg8.c("WatermarkMasterSection", 3, new m(this));
        gmd<Unit> gmd2 = this.F;
        if (gmd2 != null) {
            gmd2.a(new pun(WatermarkMasterUiBeanId.ON_WATERMARK_TYPE_SELECTED, null, 0, this.g0, null, null, null, null, false, 1073741566));
        }
    }

    /* compiled from: WatermarkMasterSection.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function1<pun, Unit> {
        final /* synthetic */ WatermarkMasterSection this$0;

        /* compiled from: WatermarkMasterSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15088a;

            static {
                int[] iArr = new int[WatermarkMasterUiBeanId.values().length];
                try {
                    iArr[WatermarkMasterUiBeanId.CHECK_PRIVACY_AUTHORIZE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.INIT_DATA.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.REFRESH_WATERMARK_TYPE_STATE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.START_SCALE_ANIMATION.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.ON_SCALE_ANIMATION_STOPPED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.REFRESH_WATERMARK_STYLE_STATE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.RESTRICT_TYPE_VISIBILITY_CHANGED.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.UPDATE_STYLE_ITEM_STATUS.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.UPDATE_STYLE_ITEM_LOADING_PROGRESS.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.RESET_CURRENT_SELECTED_STYLE_ID.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.REFRESH_RESTRICT_WATERMARK_STYLE.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.CHANGE_SERIES_TITLE_VISIBILITY.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                f15088a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(WatermarkMasterSection watermarkMasterSection) {
            super(1);
            this.this$0 = watermarkMasterSection;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r13v1, resolved type: java.lang.Object */
        /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: java.lang.Object */
        /* JADX DEBUG: Multi-variable search result rejected for r8v10, resolved type: java.lang.Object */
        /* JADX DEBUG: Multi-variable search result rejected for r4v99, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:101:0x01c7  */
        /* JADX WARNING: Removed duplicated region for block: B:105:0x01cf  */
        /* JADX WARNING: Removed duplicated region for block: B:108:0x01de  */
        /* JADX WARNING: Removed duplicated region for block: B:546:0x087e  */
        /* JADX WARNING: Removed duplicated region for block: B:624:0x0188 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:675:0x08de A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:717:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:80:0x0169  */
        /* JADX WARNING: Removed duplicated region for block: B:92:0x018c  */
        /* JADX WARNING: Removed duplicated region for block: B:96:0x0194  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.pun r25) {
            /*
            // Method dump skipped, instructions count: 2496
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection.s.invoke(com.oplus.aiunit.vision.pun):void");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(pun pun) {
            invoke(pun);
            return Unit.INSTANCE;
        }
    }
}
