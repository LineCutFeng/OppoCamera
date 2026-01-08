package com.oplus.gallery.photoeditor.editingvvm.watermark;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.platform.comapi.map.MapController;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.azn;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bzn;
import com.oplus.aiunit.vision.czn;
import com.oplus.aiunit.vision.dl3;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.dzn;
import com.oplus.aiunit.vision.ezn;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.jsh;
import com.oplus.aiunit.vision.jsn;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.tyl;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.w0o;
import com.oplus.aiunit.vision.wyn;
import com.oplus.aiunit.vision.xyn;
import com.oplus.aiunit.vision.z0o;
import com.oplus.aiunit.vision.z86;
import com.oplus.aiunit.vision.zyn;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.PrivacyWatermarkStyleAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.SpringFestivalWatermarkStyleAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkMenuAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkStyleAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import com.support.appcompat.R$style;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkSection.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0005\t\n\u000b\f\rB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Landroid/view/View$OnClickListener;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "e", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkSection\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1392:1\n29#2:1393\n81#3:1394\n1#4:1395\n*S KotlinDebug\n*F\n+ 1 WatermarkSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkSection\n*L\n720#1:1393\n720#1:1394\n*E\n"})
/* loaded from: classes10.dex */
public final class WatermarkSection extends BaseEditingSection implements View.OnClickListener {
    public static final doj X = new doj(WatermarkSection.class);
    public static final PathInterpolator Y = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public static final int Z = R$id.picture_editor_privacy_watermark_custom;
    public static final int a0 = R$id.picture_editor_spring_watermark_custom;
    public static final int b0 = R$id.picture_editor_spring_watermark_random;
    public EditorLinearListView A;
    public RelativeLayout B;
    public LinearLayout C;
    public LinearLayout D;
    public View E;
    public View F;
    public View G;
    public ImageView H;
    public SuitableSizeTextView O;
    public CustomInfoEditDialogHelper P;
    public CustomInfoEditDialogHelper Q;
    public CustomInfoEditDialogHelper R;
    public ObjectAnimator S;
    public gmd<Unit> T;
    public final Lazy U = LazyKt.lazy(new h(this));
    public final j V = new j(this);
    public final i W = new i(this);
    public WatermarkMenuAdapter q;
    public WatermarkSection$initFontSizeData$1 r;
    public WatermarkSection$initPositionData$1 s;
    public WatermarkStyleAdapter t;
    public PrivacyWatermarkStyleAdapter u;
    public SpringFestivalWatermarkStyleAdapter v;
    public ConstraintLayout w;
    public EditorLinearListView x;
    public EditorLinearListView y;
    public EditorLinearListView z;

    /* compiled from: WatermarkSection.kt */
    /* loaded from: classes10.dex */
    public final class a implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            int i2;
            sum.a("onItemUnSelected position: ", i, "WatermarkSection", null);
            gmd<Unit> gmd = WatermarkSection.this.T;
            if (gmd != null) {
                Object[] objArr = new Object[1];
                WatermarkUiBeanId watermarkUiBeanId = WatermarkUiBeanId.ON_EDITOR_STATE_ICON_UNSELECTED;
                if (view != null) {
                    i2 = view.getId();
                } else {
                    i2 = 0;
                }
                objArr[0] = new w0o(watermarkUiBeanId, null, 0, 0, null, false, 0, 0, null, i2, i, 0, 0, 0, false, false, false, 134214654);
                gmd.a(objArr);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            int i2;
            sum.a("onItemSelected position: ", i, "WatermarkSection", null);
            gmd<Unit> gmd = WatermarkSection.this.T;
            if (gmd != null) {
                Object[] objArr = new Object[1];
                WatermarkUiBeanId watermarkUiBeanId = WatermarkUiBeanId.ON_EDITOR_STATE_ICON_SELECTED;
                if (view != null) {
                    i2 = view.getId();
                } else {
                    i2 = 0;
                }
                objArr[0] = new w0o(watermarkUiBeanId, null, 0, 0, null, false, i2, i, null, 0, 0, 0, 0, 0, false, false, false, 134217342);
                gmd.a(objArr);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            Integer num;
            sl6 sl62 = sl6;
            Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
            kg8.e("WatermarkSection", "onItemClick position: " + i, null);
            if (view != null) {
                num = Integer.valueOf(view.getId());
            } else {
                num = null;
            }
            int i2 = R$id.picture3d_editor_id_watermark_location;
            boolean z = true;
            WatermarkSection watermarkSection = WatermarkSection.this;
            if (num != null && num.intValue() == i2) {
                gmd<Unit> gmd = watermarkSection.T;
                if (gmd != null) {
                    gmd.a(new w0o(WatermarkUiBeanId.CHECK_PRIVACY_AUTHORIZE, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217726));
                }
                w0o w0o = (w0o) han.b(watermarkSection.j, "WatermarkVM/UiBean");
                if (!sl62.isSelected()) {
                    if (w0o == null || !w0o.b) {
                        z = false;
                    }
                    if (z) {
                        mwe.f(watermarkSection.f, new azn(watermarkSection), new bzn(watermarkSection));
                        return;
                    }
                }
                WatermarkMenuAdapter watermarkMenuAdapter = watermarkSection.q;
                if (watermarkMenuAdapter != null) {
                    watermarkMenuAdapter.T(i, view);
                    return;
                }
                return;
            }
            int i3 = R$id.picture3d_editor_id_watermark_custom_info;
            if (num != null && num.intValue() == i3) {
                doj doj = WatermarkSection.X;
                watermarkSection.getClass();
                if (!sl62.isSelected()) {
                    String str = (String) han.d(watermarkSection.j, "WatermarkVM/GetWatermarkCustomInfo", new Object[0]);
                    BaseActivity baseActivity = watermarkSection.f;
                    Intrinsics.checkNotNullParameter(baseActivity, "context");
                    String string = baseActivity.getString(R$string.picture_editor_text_watermark_diy_info);
                    if (string == null) {
                        string = "";
                    }
                    String string2 = baseActivity.getString(R$string.picture3d_editor_text_doodle_text_drawable_hint_text);
                    if (string2 == null) {
                        string2 = "";
                    }
                    if (str == null) {
                        str = "";
                    }
                    zyn zyn = new zyn(watermarkSection, view, i);
                    CustomInfoEditDialogHelper customInfoEditDialogHelper = new CustomInfoEditDialogHelper(baseActivity, R$style.Theme_COUI_Dark_Yellow, com.support.dialog.R$style.COUIAlertDialog_BottomWarning);
                    customInfoEditDialogHelper.c = string;
                    customInfoEditDialogHelper.d = str;
                    customInfoEditDialogHelper.e = string2;
                    customInfoEditDialogHelper.f = true;
                    customInfoEditDialogHelper.g = 20;
                    customInfoEditDialogHelper.h = false;
                    customInfoEditDialogHelper.m = zyn;
                    customInfoEditDialogHelper.n = null;
                    customInfoEditDialogHelper.j = true;
                    customInfoEditDialogHelper.i = true;
                    customInfoEditDialogHelper.k = true;
                    watermarkSection.P = customInfoEditDialogHelper;
                    customInfoEditDialogHelper.show();
                    return;
                }
                WatermarkMenuAdapter watermarkMenuAdapter2 = watermarkSection.q;
                if (watermarkMenuAdapter2 != null) {
                    watermarkMenuAdapter2.T(i, view);
                    return;
                }
                return;
            }
            WatermarkMenuAdapter watermarkMenuAdapter3 = watermarkSection.q;
            if (watermarkMenuAdapter3 != null) {
                watermarkMenuAdapter3.T(i, view);
            }
        }
    }

    /* compiled from: WatermarkSection.kt */
    /* loaded from: classes10.dex */
    public final class b implements BaseRecyclerAdapter.a<tyl> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void H(View view, int i, tyl tyl) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, tyl tyl) {
            int i2;
            gmd<Unit> gmd = WatermarkSection.this.T;
            if (gmd != null) {
                Object[] objArr = new Object[1];
                WatermarkUiBeanId watermarkUiBeanId = WatermarkUiBeanId.ON_EDITOR_STATE_ICON_SELECTED;
                if (view != null) {
                    i2 = view.getId();
                } else {
                    i2 = 0;
                }
                objArr[0] = new w0o(watermarkUiBeanId, null, 0, 0, null, false, i2, i, null, 0, 0, 0, 0, 0, false, false, false, 134217342);
                gmd.a(objArr);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void i(View view, int i, tyl tyl) {
        }
    }

    /* compiled from: WatermarkSection.kt */
    /* loaded from: classes10.dex */
    public final class c implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            gmd<Unit> gmd = WatermarkSection.this.T;
            if (gmd != null) {
                gmd.a(new w0o(WatermarkUiBeanId.ON_PRIVACY_WATERMARK_STYLE_SELECTED, null, i, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217718));
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            int i2;
            boolean z;
            String str;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
            if (view.getId() == WatermarkSection.Z) {
                WatermarkSection watermarkSection = WatermarkSection.this;
                BaseActivity baseActivity = watermarkSection.f;
                PrivacyWatermarkStyleAdapter privacyWatermarkStyleAdapter = watermarkSection.u;
                if (privacyWatermarkStyleAdapter != null) {
                    i2 = privacyWatermarkStyleAdapter.F();
                } else {
                    i2 = -1;
                }
                if (i2 == PrivacyWatermarkStyle.CUSTOM.ordinal()) {
                    z = true;
                } else {
                    z = false;
                }
                String str2 = "";
                String i3 = bq4.i("privacy_watermark_custom_info_key", str2);
                if (i3 == null) {
                    str = str2;
                } else {
                    str = i3;
                }
                Intrinsics.checkNotNullParameter(baseActivity, "context");
                String string = baseActivity.getString(R$string.picture_editor_privacy_watermark_diy_title);
                if (string == null) {
                    string = str2;
                }
                String string2 = baseActivity.getResources().getString(R$string.picture_editor_privacy_watermark_for_certificate);
                if (string2 != null) {
                    str2 = string2;
                }
                czn czn = new czn(watermarkSection, z, str, i2);
                dzn dzn = new dzn(watermarkSection, baseActivity);
                CustomInfoEditDialogHelper customInfoEditDialogHelper = new CustomInfoEditDialogHelper(baseActivity, R$style.Theme_COUI_Dark_Yellow, com.support.dialog.R$style.COUIAlertDialog_BottomWarning);
                customInfoEditDialogHelper.c = string;
                customInfoEditDialogHelper.d = str;
                customInfoEditDialogHelper.e = str2;
                customInfoEditDialogHelper.f = true;
                customInfoEditDialogHelper.g = 30;
                customInfoEditDialogHelper.h = true;
                customInfoEditDialogHelper.m = czn;
                customInfoEditDialogHelper.n = dzn;
                customInfoEditDialogHelper.j = true;
                customInfoEditDialogHelper.i = true;
                customInfoEditDialogHelper.k = false;
                watermarkSection.Q = customInfoEditDialogHelper;
                customInfoEditDialogHelper.show();
                gmd<Unit> gmd = watermarkSection.T;
                if (gmd != null) {
                    gmd.a(new w0o(WatermarkUiBeanId.CHANGE_PRIVACY_WATERMARK_CUSTOM_INFO, str, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217722));
                }
            }
        }
    }

    /* compiled from: WatermarkSection.kt */
    /* loaded from: classes10.dex */
    public final class d implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            WatermarkSection watermarkSection;
            Intrinsics.checkNotNullParameter(view, "view");
            StringBuilder sb = new StringBuilder("OnSpringItemClickListener onItemUnselected position:");
            sb.append(i);
            sb.append(",LOTS.ordinal:");
            SpringFestivalStyle springFestivalStyle = SpringFestivalStyle.LOTS;
            sb.append(springFestivalStyle.ordinal());
            kg8.e("WatermarkSection", sb.toString(), null);
            if (i == springFestivalStyle.ordinal()) {
                WatermarkSection watermarkSection2 = WatermarkSection.this;
                gmd<Unit> gmd = watermarkSection2.T;
                if (gmd != null) {
                    gmd.a(new w0o(WatermarkUiBeanId.SET_SPRING_ITEM_TEXT, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, i, R$string.picture_editor_text_watermark_spring_festival_lots, false, false, false, 121634814));
                    watermarkSection = watermarkSection2;
                } else {
                    watermarkSection = watermarkSection2;
                }
                SpringFestivalWatermarkStyleAdapter springFestivalWatermarkStyleAdapter = watermarkSection.v;
                if (springFestivalWatermarkStyleAdapter != null) {
                    springFestivalWatermarkStyleAdapter.Q(i);
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            gmd<Unit> gmd;
            Intrinsics.checkNotNullParameter(view, "view");
            kg8.e("WatermarkSection", "OnSpringItemClickListener onItemSelected position:" + i, null);
            if (view.getId() != WatermarkSection.a0 && (gmd = WatermarkSection.this.T) != null) {
                gmd.a(new w0o(WatermarkUiBeanId.ON_SPRING_WATERMARK_STYLE_SELECTED, null, 0, i, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217710));
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            WatermarkSection watermarkSection;
            int i2;
            sl6 sl62 = sl6;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
            kg8.e("WatermarkSection", "OnSpringItemClickListener position:" + i + ",isSelected:" + sl62.isSelected(), null);
            int id = view.getId();
            int i3 = WatermarkSection.a0;
            WatermarkSection watermarkSection2 = WatermarkSection.this;
            if (id == i3) {
                BaseActivity baseActivity = watermarkSection2.f;
                SpringFestivalWatermarkStyleAdapter springFestivalWatermarkStyleAdapter = watermarkSection2.v;
                if (springFestivalWatermarkStyleAdapter != null) {
                    i2 = springFestivalWatermarkStyleAdapter.F();
                } else {
                    i2 = -1;
                }
                String string = baseActivity.getString(R$string.picture_editor_text_watermark_spring_festival_custom);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = baseActivity.getResources().getString(R$string.picture_editor_text_watermark_spring_festival_custom_tint);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Intrinsics.checkNotNullParameter(baseActivity, "context");
                if (string == null) {
                    string = "";
                }
                if (string2 == null) {
                    string2 = "";
                }
                ezn ezn = new ezn(watermarkSection2, i2);
                CustomInfoEditDialogHelper customInfoEditDialogHelper = new CustomInfoEditDialogHelper(baseActivity, R$style.Theme_COUI_Dark_Yellow, com.support.dialog.R$style.COUIAlertDialog_BottomWarning);
                customInfoEditDialogHelper.c = string;
                customInfoEditDialogHelper.d = "";
                customInfoEditDialogHelper.e = string2;
                customInfoEditDialogHelper.f = true;
                customInfoEditDialogHelper.g = 10;
                customInfoEditDialogHelper.h = true;
                customInfoEditDialogHelper.m = ezn;
                customInfoEditDialogHelper.n = null;
                customInfoEditDialogHelper.j = true;
                customInfoEditDialogHelper.i = true;
                customInfoEditDialogHelper.k = true;
                watermarkSection2.R = customInfoEditDialogHelper;
                customInfoEditDialogHelper.show();
            } else if (view.getId() == WatermarkSection.b0) {
                gmd<Unit> gmd = watermarkSection2.T;
                if (gmd != null) {
                    gmd.a(new w0o(WatermarkUiBeanId.SET_SPRING_WATERMARK_LOTS, null, 0, SpringFestivalStyle.LOTS.ordinal(), null, sl62.isSelected(), 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217646));
                }
                gmd<Unit> gmd2 = watermarkSection2.T;
                if (gmd2 != null) {
                    gmd2.a(new w0o(WatermarkUiBeanId.SET_SPRING_ITEM_TEXT, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, i, R$string.picture_editor_text_watermark_spring_festival_lots_again, false, false, false, 121634814));
                    watermarkSection = watermarkSection2;
                } else {
                    watermarkSection = watermarkSection2;
                }
                SpringFestivalWatermarkStyleAdapter springFestivalWatermarkStyleAdapter2 = watermarkSection.v;
                if (springFestivalWatermarkStyleAdapter2 != null) {
                    springFestivalWatermarkStyleAdapter2.Q(i);
                }
            }
        }
    }

    /* compiled from: WatermarkSection.kt */
    /* loaded from: classes10.dex */
    public final class e implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public e() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            gmd<Unit> gmd = WatermarkSection.this.T;
            if (gmd != null) {
                gmd.a(new w0o(WatermarkUiBeanId.ON_EDITOR_STATE_ICON_CLICK, null, 0, 0, null, false, 0, 0, null, 0, 0, view.getId(), 0, 0, false, false, false, 134213630));
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            boolean z;
            jsn jsn;
            sl6 sl62 = sl6;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
            if (view.getId() == z0o.G && !sl62.isSelectable()) {
                doj doj = WatermarkSection.X;
                WatermarkSection watermarkSection = WatermarkSection.this;
                w0o w0o = (w0o) han.b(watermarkSection.j, "WatermarkVM/UiBean");
                boolean z2 = false;
                if (w0o == null || w0o.n) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    kim.g(R$string.picture_editor_text_watermark_panorama_limit_toast);
                    return;
                }
                if (w0o == null || (jsn = w0o.o) == null) {
                    z86 z86 = (z86) han.b(watermarkSection.j, "OperatingVM/ImagePack");
                    if (z86 != null) {
                        jsn = z86.b;
                    } else {
                        jsn = null;
                    }
                }
                if (jsn != null && jsn.l()) {
                    z2 = true;
                }
                boolean z3 = !z2;
                kg8.c("WatermarkSection", 3, new a(z3, jsn));
                if (z3) {
                    kim.g(R$string.picture_editor_text_watermark_shoot_info_limit_toast);
                    return;
                }
            }
            if (view.getId() == z0o.E && !sl62.isSelectable()) {
                kim.g(R$string.picture_editor_text_watermark_shoot_info_limit_toast);
            } else if (view.getId() == z0o.O && !sl62.isSelectable()) {
                kim.g(R$string.picture_editor_text_watermark_shoot_info_limit_toast);
            }
        }
    }

    /* compiled from: WatermarkSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkSection f15054a;
        public final /* synthetic */ boolean b;

        public f(WatermarkSection watermarkSection, boolean z) {
            this.f15054a = watermarkSection;
            this.b = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f;
            int i;
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator);
            doj doj = WatermarkSection.X;
            WatermarkSection watermarkSection = this.f15054a;
            w0o w0o = (w0o) han.b(watermarkSection.j, "WatermarkVM/UiBean");
            if (w0o == null) {
                w0o = new w0o(null, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217727);
            }
            if (w0o.y) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            RelativeLayout relativeLayout = watermarkSection.B;
            if (relativeLayout != null) {
                relativeLayout.setAlpha(f);
            }
            RelativeLayout relativeLayout2 = watermarkSection.B;
            if (relativeLayout2 != null) {
                if (w0o.y) {
                    i = 0;
                } else {
                    i = 8;
                }
                relativeLayout2.setVisibility(i);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationStart(animator);
            boolean z = this.b;
            WatermarkSection watermarkSection = this.f15054a;
            if (z) {
                gmd<Unit> gmd = watermarkSection.T;
                if (gmd != null) {
                    gmd.a(new w0o(WatermarkUiBeanId.SET_IS_NORMAL_LIST_VISIBLE, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, true, false, false, 117440510));
                }
                RelativeLayout relativeLayout = watermarkSection.B;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                    return;
                }
                return;
            }
            gmd<Unit> gmd2 = watermarkSection.T;
            if (gmd2 != null) {
                gmd2.a(new w0o(WatermarkUiBeanId.SET_IS_NORMAL_LIST_VISIBLE, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 117440510));
            }
        }
    }

    /* compiled from: WatermarkSection.kt */
    /* loaded from: classes10.dex */
    public static final class g extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkSection f15055a;
        public final /* synthetic */ boolean b;

        public g(WatermarkSection watermarkSection, boolean z) {
            this.f15055a = watermarkSection;
            this.b = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f;
            int i;
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator);
            doj doj = WatermarkSection.X;
            WatermarkSection watermarkSection = this.f15055a;
            w0o w0o = (w0o) han.b(watermarkSection.j, "WatermarkVM/UiBean");
            if (w0o == null) {
                w0o = new w0o(null, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217727);
            }
            if (w0o.z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            LinearLayout linearLayout = watermarkSection.C;
            if (linearLayout != null) {
                linearLayout.setAlpha(f);
            }
            LinearLayout linearLayout2 = watermarkSection.C;
            if (linearLayout2 != null) {
                if (w0o.z) {
                    i = 0;
                } else {
                    i = 8;
                }
                linearLayout2.setVisibility(i);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            LinearLayout linearLayout;
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationStart(animator);
            WatermarkSection watermarkSection = this.f15055a;
            gmd<Unit> gmd = watermarkSection.T;
            if (gmd != null) {
                gmd.a(new w0o(WatermarkUiBeanId.SET_IS_NORMAL_WATERMARK_VISIBLE, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, this.b, false, 100663294));
            }
            if (this.b && (linearLayout = watermarkSection.C) != null) {
                linearLayout.setVisibility(0);
            }
        }
    }

    /* compiled from: WatermarkSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        final /* synthetic */ WatermarkSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(WatermarkSection watermarkSection) {
            super(0);
            this.this$0 = watermarkSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String tag = PhotoEditorType.PRIVACY_WATERMARK.getTag();
            WatermarkSection watermarkSection = this.this$0;
            doj doj = WatermarkSection.X;
            return Boolean.valueOf(Intrinsics.areEqual(tag, han.b(watermarkSection.j, "InputArgumentsVM/EditType")));
        }
    }

    /* compiled from: WatermarkSection.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<PrivacyDataStatus, Unit> {
        final /* synthetic */ WatermarkSection this$0;

        /* compiled from: WatermarkSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15056a;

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
                f15056a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(WatermarkSection watermarkSection) {
            super(1);
            this.this$0 = watermarkSection;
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
            int i = a.f15056a[privacyDataStatus.ordinal()];
            if (i == 1) {
                EditorLinearListView editorLinearListView = this.this$0.y;
                if (editorLinearListView != null) {
                    editorLinearListView.setClickable(false);
                    editorLinearListView.setEnabled(false);
                }
                this.this$0.v0(500);
            } else if (i == 2) {
                this.this$0.q0(500);
                EditorLinearListView editorLinearListView2 = this.this$0.y;
                if (editorLinearListView2 != null) {
                    editorLinearListView2.setClickable(true);
                    editorLinearListView2.setEnabled(true);
                }
            }
        }
    }

    /* compiled from: WatermarkSection.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<w0o, Unit> {
        final /* synthetic */ WatermarkSection this$0;

        /* compiled from: WatermarkSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15057a;

            static {
                int[] iArr = new int[WatermarkUiBeanId.values().length];
                try {
                    iArr[WatermarkUiBeanId.CHECK_PRIVACY_AUTHORIZE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WatermarkUiBeanId.REFRESH_BUTTON_STATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WatermarkUiBeanId.INIT_DATA.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f15057a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(WatermarkSection watermarkSection) {
            super(1);
            this.this$0 = watermarkSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(w0o w0o) {
            invoke(w0o);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r12v0 */
        /* JADX WARN: Type inference failed for: r13v0 */
        /* JADX WARN: Type inference failed for: r14v0 */
        /* JADX WARN: Type inference failed for: r15v1 */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v104 */
        /* JADX WARN: Type inference failed for: r1v109 */
        /* JADX WARN: Type inference failed for: r1v112 */
        /* JADX WARN: Type inference failed for: r1v113 */
        /* JADX WARN: Type inference failed for: r1v114 */
        /* JADX WARN: Type inference failed for: r1v115 */
        /* JADX WARN: Type inference failed for: r3v35 */
        /* JADX WARN: Type inference failed for: r1v117 */
        /* JADX WARN: Type inference failed for: r1v135 */
        /* JADX WARN: Type inference failed for: r1v137 */
        /* JADX WARN: Type inference failed for: r1v138 */
        /* JADX WARN: Type inference failed for: r1v139 */
        /* JADX WARN: Type inference failed for: r1v140 */
        /* JADX WARN: Type inference failed for: r3v36 */
        /* JADX WARN: Type inference failed for: r3v38 */
        /* JADX WARN: Type inference failed for: r3v39 */
        /* JADX WARN: Type inference failed for: r3v40 */
        /* JADX WARN: Type inference failed for: r3v41 */
        /* JADX WARN: Type inference failed for: r1v158 */
        /* JADX WARN: Type inference failed for: r1v160 */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v22 */
        /* JADX WARN: Type inference failed for: r15v5 */
        /* JADX WARN: Type inference failed for: r15v8 */
        /* JADX WARN: Type inference failed for: r15v9 */
        /* JADX WARN: Type inference failed for: r15v10 */
        /* JADX WARN: Type inference failed for: r15v11 */
        /* JADX WARN: Type inference failed for: r14v4 */
        /* JADX WARN: Type inference failed for: r14v9 */
        /* JADX WARN: Type inference failed for: r13v4 */
        /* JADX WARN: Type inference failed for: r13v7 */
        /* JADX WARN: Type inference failed for: r12v4 */
        /* JADX WARN: Type inference failed for: r12v7 */
        /* JADX WARN: Type inference failed for: r11v5 */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARNING: Removed duplicated region for block: B:119:0x01eb  */
        /* JADX WARNING: Removed duplicated region for block: B:120:0x01f1  */
        /* JADX WARNING: Removed duplicated region for block: B:144:0x0250  */
        /* JADX WARNING: Removed duplicated region for block: B:154:0x0271  */
        /* JADX WARNING: Removed duplicated region for block: B:220:0x0376  */
        /* JADX WARNING: Removed duplicated region for block: B:228:0x0386 A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:235:0x039c  */
        /* JADX WARNING: Removed duplicated region for block: B:291:0x046f  */
        /* JADX WARNING: Removed duplicated region for block: B:292:0x0479  */
        /* JADX WARNING: Removed duplicated region for block: B:505:0x07c3  */
        /* JADX WARNING: Removed duplicated region for block: B:513:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Unknown variable types count: 8 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.w0o r51) {
            /*
            // Method dump skipped, instructions count: 2032
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkSection.j.invoke(com.oplus.aiunit.vision.w0o):void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public final ValueAnimator A0(boolean z) {
        float f2;
        long j2;
        float[] fArr = new float[2];
        float f3 = 0.0f;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        fArr[0] = f2;
        if (z) {
            f3 = 1.0f;
        }
        fArr[1] = f3;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        if (z) {
            j2 = 250;
        } else {
            j2 = 200;
        }
        ofFloat.setDuration(j2);
        ofFloat.setInterpolator(Y);
        ofFloat.addListener(new g(this, z));
        ofFloat.addUpdateListener(new xyn(this, 0));
        return ofFloat;
    }

    public final void B0() {
        ImageView imageView;
        SuitableSizeTextView suitableSizeTextView;
        View view;
        ImageView imageView2;
        View view2;
        ImageView imageView3;
        View view3;
        ImageView imageView4;
        RelativeLayout.LayoutParams layoutParams;
        ala<EditingFragment, EditingVM> ala = this.c;
        View e2 = ala.e();
        int i2 = R$id.title_bar_container;
        View findViewById = e2.findViewById(i2);
        int i3 = R$color.picture3d_editor_watermark_title_bar_bg_color;
        findViewById.setBackgroundResource(i3);
        View view4 = this.w;
        if (view4 != null) {
            u0(view4);
        }
        View inflate = n0().inflate(R$layout.picture3d_editor_hasselblad_watermark_toolbar, (RelativeLayout) ala.e().findViewById(R$id.photo_editor_ui_framework), false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.w = constraintLayout;
        View view5 = null;
        if (constraintLayout != null) {
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.addRule(2, i2);
            }
            f0(constraintLayout, null);
            constraintLayout.setBackgroundResource(i3);
            this.B = (RelativeLayout) constraintLayout.findViewById(R$id.watermark_normal_tool_layout);
            this.C = (LinearLayout) constraintLayout.findViewById(R$id.watermark_normal_menu_layout);
            this.D = (LinearLayout) constraintLayout.findViewById(R$id.watermark_info_miss_tip_layout);
            RelativeLayout relativeLayout = this.B;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            LinearLayout linearLayout = this.C;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        }
        ConstraintLayout constraintLayout2 = this.w;
        if (constraintLayout2 != null) {
            imageView = (ImageView) constraintLayout2.findViewById(R$id.watermark_menu_return_image);
        } else {
            imageView = null;
        }
        this.H = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ConstraintLayout constraintLayout3 = this.w;
        if (constraintLayout3 != null) {
            suitableSizeTextView = (SuitableSizeTextView) constraintLayout3.findViewById(R$id.watermark_info_missing_tv);
        } else {
            suitableSizeTextView = null;
        }
        this.O = suitableSizeTextView;
        ConstraintLayout constraintLayout4 = this.w;
        if (constraintLayout4 != null) {
            view = constraintLayout4.findViewById(R$id.watermark_display_info_view);
        } else {
            view = null;
        }
        this.E = view;
        if (view != null) {
            view.setOnClickListener(this);
        }
        View view6 = this.E;
        if (view6 != null) {
            imageView2 = (ImageView) view6.findViewById(R$id.display_info_image);
        } else {
            imageView2 = null;
        }
        if (imageView2 != null) {
            imageView2.setBackground(new jsh());
        }
        ConstraintLayout constraintLayout5 = this.w;
        if (constraintLayout5 != null) {
            view2 = constraintLayout5.findViewById(R$id.watermark_position_view);
        } else {
            view2 = null;
        }
        this.F = view2;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        View view7 = this.F;
        if (view7 != null) {
            imageView3 = (ImageView) view7.findViewById(R$id.position_image);
        } else {
            imageView3 = null;
        }
        if (imageView3 != null) {
            imageView3.setBackground(new jsh());
        }
        ConstraintLayout constraintLayout6 = this.w;
        if (constraintLayout6 != null) {
            view3 = constraintLayout6.findViewById(R$id.watermark_font_size_view);
        } else {
            view3 = null;
        }
        this.G = view3;
        if (view3 != null) {
            view3.setOnClickListener(this);
        }
        View view8 = this.G;
        if (view8 != null) {
            imageView4 = (ImageView) view8.findViewById(R$id.font_size_image);
        } else {
            imageView4 = null;
        }
        if (imageView4 != null) {
            imageView4.setBackground(new jsh());
        }
        BaseActivity baseActivity = this.f;
        int calculateGridWidth = (new ResponsiveUIModel((Context) baseActivity, baseActivity.getResources().getDisplayMetrics().widthPixels, 0).chooseMargin(MarginType.MARGIN_LARGE).calculateGridWidth(baseActivity.getResources().getInteger(R$integer.picture_watermark_info_miss_tip_column)) - ((int) baseActivity.getResources().getDimension(R$dimen.watermark_info_miss_tip_layout_width))) - ((int) baseActivity.getResources().getDimension(R$dimen.watermark_info_miss_icon_layout_margin_end));
        SuitableSizeTextView suitableSizeTextView2 = this.O;
        if (suitableSizeTextView2 != null) {
            suitableSizeTextView2.setMaxWidth(calculateGridWidth);
        }
        if (kw6.t(baseActivity.k())) {
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        } else {
            ViewGroup viewGroup2 = this.e;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
        }
        if (C0()) {
            ConstraintLayout constraintLayout7 = this.w;
            if (constraintLayout7 != null) {
                view5 = constraintLayout7.findViewById(R$id.watermark_list);
            }
            if (view5 != null) {
                view5.setVisibility(8);
            }
        }
    }

    public final boolean C0() {
        return ((Boolean) this.U.getValue()).booleanValue();
    }

    public final void D0(int i2) {
        List list;
        WatermarkStyleAdapter watermarkStyleAdapter = this.t;
        if (watermarkStyleAdapter != null) {
            list = watermarkStyleAdapter.c;
        } else {
            list = null;
        }
        Pair x0 = x0(i2, list);
        sl6 sl6 = (sl6) x0.getSecond();
        if (sl6 != null && sl6.isEnable()) {
            sl6.setEnable(false);
            WatermarkStyleAdapter watermarkStyleAdapter2 = this.t;
            if (watermarkStyleAdapter2 != null) {
                watermarkStyleAdapter2.Q(((Number) x0.getFirst()).intValue());
            }
        }
    }

    public final void E0(int i2, boolean z) {
        List list;
        WatermarkStyleAdapter watermarkStyleAdapter = this.t;
        if (watermarkStyleAdapter != null) {
            list = watermarkStyleAdapter.c;
        } else {
            list = null;
        }
        Pair x0 = x0(i2, list);
        sl6 sl6 = (sl6) x0.getSecond();
        if (sl6 != null) {
            sl6.setSelectable(z);
            WatermarkStyleAdapter watermarkStyleAdapter2 = this.t;
            if (watermarkStyleAdapter2 != null) {
                watermarkStyleAdapter2.Q(((Number) x0.getFirst()).intValue());
            }
        }
    }

    public final void F0(boolean z) {
        gmd<Unit> gmd = this.T;
        if (gmd != null) {
            gmd.a(new w0o(WatermarkUiBeanId.SET_IS_DEFAULT_NORMAL_WATERMARK, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, z, 67108862));
        }
    }

    public final void G0(boolean z, boolean z2) {
        ValueAnimator A0 = A0(z);
        ValueAnimator z0 = z0(z2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(A0, z0);
        animatorSet.start();
    }

    public final void H0(boolean z) {
        w0o w0o = (w0o) han.b(this.j, "WatermarkVM/UiBean");
        if (w0o == null) {
            w0o = new w0o(null, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217727);
        }
        if (!w0o.y) {
            A0(z).start();
        } else {
            z0(false).start();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        if (!pd6.b && pd6.f8441a.b()) {
            gmd<Unit> gmd = this.T;
            if (gmd != null) {
                gmd.a(new w0o(WatermarkUiBeanId.SET_IS_NORMAL_LIST_VISIBLE, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 117440510));
            }
            gmd<Unit> gmd2 = this.T;
            if (gmd2 != null) {
                gmd2.a(new w0o(WatermarkUiBeanId.SET_IS_NORMAL_WATERMARK_VISIBLE, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 100663294));
            }
            F0(true);
            B0();
            gmd<Unit> gmd3 = this.T;
            if (gmd3 != null) {
                gmd3.a(new w0o(WatermarkUiBeanId.INIT_DATA, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217726));
            }
            ConstraintLayout constraintLayout = this.w;
            if (constraintLayout != null) {
                constraintLayout.postDelayed(new dl3(this, 1), 100);
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        if (C0()) {
            return R$dimen.picture3d_bottom_container_bar_height;
        }
        return R$dimen.picture3d_watermark_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        if (C0()) {
            return R$dimen.picture3d_gl_action_bar_menu_items_default_top_margin;
        }
        return R$dimen.picture3d_editor_toolbar_width_landscape_default;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i2;
        int i3;
        boolean z3;
        Intrinsics.checkNotNullParameter(view, "v");
        int id = view.getId();
        int i4 = R$id.watermark_position_view;
        if (id == i4 || id == R$id.watermark_font_size_view) {
            z = true;
        } else {
            z = false;
        }
        if (!z && id != R$id.watermark_display_info_view) {
            z2 = false;
        } else {
            z2 = true;
        }
        CharSequence charSequence = null;
        vpa vpa = this.j;
        if (z2) {
            w0o w0o = (w0o) han.b(vpa, "WatermarkVM/UiBean");
            if (w0o == null) {
                w0o = new w0o(null, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217727);
            }
            if (!w0o.z) {
                kg8.o("WatermarkSection", "onClick Do not display list when not in general watermark.", null);
                return;
            }
            int id2 = view.getId();
            if (id2 == R$id.watermark_display_info_view) {
                SuitableSizeTextView suitableSizeTextView = this.O;
                if (suitableSizeTextView != null) {
                    charSequence = suitableSizeTextView.getText();
                }
                if (charSequence == null || charSequence.length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    LinearLayout linearLayout = this.D;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                } else {
                    LinearLayout linearLayout2 = this.D;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                }
                EditorLinearListView editorLinearListView = this.A;
                if (editorLinearListView != null) {
                    editorLinearListView.setAdapter(this.q);
                }
            } else if (id2 == i4) {
                LinearLayout linearLayout3 = this.D;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
                EditorLinearListView editorLinearListView2 = this.A;
                if (editorLinearListView2 != null) {
                    editorLinearListView2.setAdapter(this.s);
                }
            } else if (id2 == R$id.watermark_font_size_view) {
                LinearLayout linearLayout4 = this.D;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(8);
                }
                EditorLinearListView editorLinearListView3 = this.A;
                if (editorLinearListView3 != null) {
                    editorLinearListView3.setAdapter(this.r);
                }
            }
            ImageView imageView = this.H;
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                EditorLinearListView editorLinearListView4 = this.A;
                if (editorLinearListView4 != null) {
                    editorLinearListView4.measure(makeMeasureSpec, makeMeasureSpec2);
                }
                int width = imageView.getWidth();
                EditorLinearListView editorLinearListView5 = this.A;
                if (editorLinearListView5 != null) {
                    i2 = editorLinearListView5.getMeasuredWidth();
                } else {
                    i2 = 0;
                }
                BaseActivity baseActivity = this.f;
                int i5 = lm5.b(baseActivity).x;
                float dimension = baseActivity.getResources().getDimension(R$dimen.watermark_menu_return_image_margin_start);
                float dimension2 = baseActivity.getResources().getDimension(R$dimen.watermark_menu_return_image_margin_end);
                float dimension3 = baseActivity.getResources().getDimension(R$dimen.watermark_menu_return_image_not_margin);
                if (((float) width) + dimension2 + ((float) i2) + dimension >= ((float) i5)) {
                    i3 = (int) dimension;
                } else {
                    i3 = (int) dimension3;
                }
                layoutParams2.setMarginStart(i3);
                imageView.setLayoutParams(layoutParams2);
            }
            G0(false, true);
        } else if (id == R$id.watermark_menu_return_image) {
            w0o w0o2 = (w0o) han.b(vpa, "WatermarkVM/UiBean");
            if (w0o2 == null) {
                w0o2 = new w0o(null, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217727);
            }
            if (!w0o2.y) {
                kg8.o("WatermarkSection", "onClick Don't show the menu when not in the list.", null);
            } else {
                G0(true, false);
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        vpa vpa = this.j;
        this.T = han.h(vpa, "WatermarkVM/UiBean", this.V);
        han.l(vpa, "WatermarkVM/PrivacyWatermarkDataStatus", this.W);
        B0();
        gmd<Unit> gmd = this.T;
        if (gmd != null) {
            gmd.a(new w0o(WatermarkUiBeanId.INIT_DATA, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217726));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        this.c.e().findViewById(R$id.title_bar_container).setBackgroundResource(17170445);
        ConstraintLayout constraintLayout = this.w;
        if (constraintLayout != null) {
            u0(constraintLayout);
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            viewGroup.setVisibility(0);
        }
        CustomInfoEditDialogHelper customInfoEditDialogHelper = this.P;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        CustomInfoEditDialogHelper customInfoEditDialogHelper2 = this.Q;
        if (customInfoEditDialogHelper2 != null) {
            customInfoEditDialogHelper2.a();
        }
        CustomInfoEditDialogHelper customInfoEditDialogHelper3 = this.R;
        if (customInfoEditDialogHelper3 != null) {
            customInfoEditDialogHelper3.a();
        }
        gmd<Unit> gmd = this.T;
        vpa vpa = this.j;
        han.q(vpa, "WatermarkVM/UiBean", gmd, this.V);
        vpa.h("WatermarkVM/PrivacyWatermarkDataStatus", this.W);
    }

    public final Pair x0(int i2, List list) {
        if (list == null) {
            return new Pair(-1, null);
        }
        Iterator withIndex = CollectionsKt.withIndex(list.iterator());
        while (withIndex.hasNext()) {
            IndexedValue indexedValue = (IndexedValue) withIndex.next();
            sl6 sl6 = (sl6) indexedValue.getValue();
            if (sl6.getViewId() == i2) {
                return new Pair(Integer.valueOf(indexedValue.getIndex()), sl6);
            }
        }
        return new Pair(-1, null);
    }

    public final int y0(int i2) {
        List list;
        WatermarkMenuAdapter watermarkMenuAdapter = this.q;
        if (watermarkMenuAdapter != null) {
            list = watermarkMenuAdapter.c;
        } else {
            list = null;
        }
        if (list == null) {
            return -1;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i2 == ((sl6) list.get(i3)).getTextId()) {
                return i3;
            }
        }
        return -1;
    }

    public final ValueAnimator z0(boolean z) {
        float f2;
        long j2;
        float[] fArr = new float[2];
        float f3 = 0.0f;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        fArr[0] = f2;
        if (z) {
            f3 = 1.0f;
        }
        fArr[1] = f3;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        if (z) {
            j2 = 250;
        } else {
            j2 = 200;
        }
        ofFloat.setDuration(j2);
        ofFloat.setInterpolator(Y);
        ofFloat.addListener(new f(this, z));
        ofFloat.addUpdateListener(new wyn(this, 0));
        return ofFloat;
    }
}
