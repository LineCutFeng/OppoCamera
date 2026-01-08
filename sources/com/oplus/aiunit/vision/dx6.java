package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.vrf;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.PrivacyWatermarkStyleAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.SpringFestivalWatermarkStyleAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkMenuAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkStyleAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import com.oplus.gallery.pictureeditorpage.app.watermark.EditorWatermarkUIController$initFontSizeData$1;
import com.oplus.gallery.pictureeditorpage.app.watermark.EditorWatermarkUIController$initPositionData$1;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import com.support.appcompat.R$style;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorWatermarkUIController.kt */
@SourceDebugExtension({"SMAP\nEditorWatermarkUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorWatermarkUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/EditorWatermarkUIController\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1883:1\n29#2:1884\n29#2:1886\n29#2:1888\n29#2:1891\n81#3:1885\n81#3:1887\n81#3:1889\n81#3:1892\n1#4:1890\n*S KotlinDebug\n*F\n+ 1 EditorWatermarkUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/EditorWatermarkUIController\n*L\n809#1:1884\n998#1:1886\n1014#1:1888\n1306#1:1891\n809#1:1885\n998#1:1887\n1014#1:1889\n1306#1:1892\n*E\n"})
/* loaded from: classes10.dex */
public final class dx6 extends pe6 implements View.OnClickListener, PhotoEditorView.b {
    public static final PathInterpolator B0 = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public static final int C0 = R$id.picture3d_editor_id_watermark_none;
    public static final int D0 = R$id.picture3d_editor_id_watermark_spring_festival;
    public static final int E0 = R$id.picture3d_editor_id_watermark_common;
    public static final int F0 = R$id.picture3d_editor_id_watermark_hasselblad;
    public static final int G0 = R$id.picture3d_editor_id_watermark_privacy;
    public static final int H0 = R$id.picture3d_editor_id_watermark_frame;
    public static final int I0 = R$id.picture3d_editor_id_watermark_street;
    public static final int J0 = R$id.picture3d_editor_id_watermark_lonely_planet;
    public static final int K0 = R$id.picture3d_editor_id_watermark_color;
    public static final int L0 = R$id.picture_editor_privacy_watermark_custom;
    public static final int M0 = R$id.picture_editor_spring_watermark_custom;
    public static final int N0 = R$id.picture_editor_spring_watermark_random;
    public boolean A;
    public boolean C;
    public Bitmap D;
    public yyl E;
    public yyl F;
    public Bitmap G;
    public yyl H;
    public ClipFrameView P;
    public WatermarkMenuAdapter Q;
    public EditorWatermarkUIController$initFontSizeData$1 R;
    public EditorWatermarkUIController$initPositionData$1 S;
    public WatermarkStyleAdapter T;
    public PrivacyWatermarkStyleAdapter U;
    public SpringFestivalWatermarkStyleAdapter V;
    public x9e W;
    public ConstraintLayout X;
    public EditorLinearListView Y;
    public EditorLinearListView Z;
    public EditorLinearListView a0;
    public EditorLinearListView b0;
    public RelativeLayout c0;
    public LinearLayout d0;
    public LinearLayout e0;
    public View f0;
    public View g0;
    public View h0;
    public ImageView i0;
    public SuitableSizeTextView j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public CustomInfoEditDialogHelper p0;
    public CustomInfoEditDialogHelper q0;
    public CustomInfoEditDialogHelper r0;
    public ObjectAnimator s0;
    public a t0;
    public yyl u0;
    public boolean v0;
    public boolean w0;
    public PhotoEditorView.e x0;
    public ArrayList<sl6> z0;
    public int B = -1;
    public final Lazy O = LazyKt.lazy(k.INSTANCE);
    public boolean n0 = true;
    public ArrayList<sl6> o0 = new ArrayList<>();
    public int y0 = -1;
    public final Lazy A0 = LazyKt.lazy(new j(this));

    /* compiled from: EditorWatermarkUIController.kt */
    /* loaded from: classes10.dex */
    public final class b implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            x9e x9e = null;
            sum.a("onItemUnSelected position: ", i, "EditorWatermarkUIController", null);
            x9e x9e2 = dx6.this.W;
            if (x9e2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onEditorStateIconListener");
            } else {
                x9e = x9e2;
            }
            x9e.g(view);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            x9e x9e = null;
            sum.a("onItemSelected position: ", i, "EditorWatermarkUIController", null);
            x9e x9e2 = dx6.this.W;
            if (x9e2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onEditorStateIconListener");
            } else {
                x9e = x9e2;
            }
            x9e.b(i, view);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            Integer num;
            sl6 sl62 = sl6;
            Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
            WatermarkMenuAdapter watermarkMenuAdapter = null;
            kg8.e("EditorWatermarkUIController", "onItemClick position: " + i, null);
            if (view != null) {
                num = Integer.valueOf(view.getId());
            } else {
                num = null;
            }
            int i2 = R$id.picture3d_editor_id_watermark_location;
            dx6 dx6 = dx6.this;
            if (num != null && num.intValue() == i2) {
                dx6.getClass();
                if (sl62.isSelected() || dx6.I0()) {
                    WatermarkMenuAdapter watermarkMenuAdapter2 = dx6.Q;
                    if (watermarkMenuAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWatermarkDisplayInfoAdapter");
                    } else {
                        watermarkMenuAdapter = watermarkMenuAdapter2;
                    }
                    watermarkMenuAdapter.T(i, view);
                    return;
                }
                Context context = dx6.c;
                if (context != null) {
                    mwe.f(context, new kx6(context, dx6), new lx6(dx6));
                    return;
                }
                return;
            }
            int i3 = R$id.picture3d_editor_id_watermark_custom_info;
            if (num != null && num.intValue() == i3) {
                dx6.getClass();
                if (!sl62.isSelected()) {
                    Context context2 = dx6.c;
                    if (context2 != null) {
                        String str = "";
                        String i4 = bq4.i("watermark_custom_info_key", str);
                        if (i4 == null) {
                            i4 = str;
                        }
                        Intrinsics.checkNotNullParameter(context2, "context");
                        String string = context2.getString(R$string.picture_editor_text_watermark_diy_info);
                        if (string == null) {
                            string = str;
                        }
                        String string2 = context2.getString(R$string.picture3d_editor_text_doodle_text_drawable_hint_text);
                        if (string2 != null) {
                            str = string2;
                        }
                        jx6 jx6 = new jx6(dx6, view, i);
                        CustomInfoEditDialogHelper customInfoEditDialogHelper = new CustomInfoEditDialogHelper(context2, R$style.Theme_COUI_Dark_Yellow, com.support.dialog.R$style.COUIAlertDialog_BottomWarning);
                        customInfoEditDialogHelper.c = string;
                        customInfoEditDialogHelper.d = i4;
                        customInfoEditDialogHelper.e = str;
                        customInfoEditDialogHelper.f = true;
                        customInfoEditDialogHelper.g = 20;
                        customInfoEditDialogHelper.h = false;
                        customInfoEditDialogHelper.m = jx6;
                        customInfoEditDialogHelper.n = null;
                        customInfoEditDialogHelper.j = true;
                        customInfoEditDialogHelper.i = true;
                        customInfoEditDialogHelper.k = true;
                        dx6.p0 = customInfoEditDialogHelper;
                        customInfoEditDialogHelper.show();
                        return;
                    }
                    return;
                }
                WatermarkMenuAdapter watermarkMenuAdapter3 = dx6.Q;
                if (watermarkMenuAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWatermarkDisplayInfoAdapter");
                } else {
                    watermarkMenuAdapter = watermarkMenuAdapter3;
                }
                watermarkMenuAdapter.T(i, view);
                return;
            }
            WatermarkMenuAdapter watermarkMenuAdapter4 = dx6.Q;
            if (watermarkMenuAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatermarkDisplayInfoAdapter");
            } else {
                watermarkMenuAdapter = watermarkMenuAdapter4;
            }
            watermarkMenuAdapter.T(i, view);
        }
    }

    /* compiled from: EditorWatermarkUIController.kt */
    /* loaded from: classes10.dex */
    public final class c implements BaseRecyclerAdapter.a<tyl> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void H(View view, int i, tyl tyl) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, tyl tyl) {
            x9e x9e = dx6.this.W;
            if (x9e == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onEditorStateIconListener");
                x9e = null;
            }
            x9e.b(i, view);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void i(View view, int i, tyl tyl) {
        }
    }

    /* compiled from: EditorWatermarkUIController.kt */
    /* loaded from: classes10.dex */
    public final class d implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d() {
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
            x9e x9e = dx6.this.W;
            if (x9e == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onEditorStateIconListener");
                x9e = null;
            }
            x9e.h(i);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            dx6 dx6;
            Context context;
            int i2;
            boolean z;
            zw6 zw6;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
            if (view.getId() == dx6.L0 && (context = (dx6 = dx6.this).c) != null) {
                PrivacyWatermarkStyleAdapter privacyWatermarkStyleAdapter = dx6.U;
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
                String str = "";
                String i3 = bq4.i("privacy_watermark_custom_info_key", str);
                if (i3 == null) {
                    i3 = str;
                }
                Intrinsics.checkNotNullParameter(context, "context");
                String string = context.getString(R$string.picture_editor_privacy_watermark_diy_title);
                if (string == null) {
                    string = str;
                }
                String string2 = context.getResources().getString(R$string.picture_editor_privacy_watermark_for_certificate);
                if (string2 != null) {
                    str = string2;
                }
                mx6 mx6 = new mx6(dx6, z, i3, i2);
                nx6 nx6 = new nx6(context, dx6);
                CustomInfoEditDialogHelper customInfoEditDialogHelper = new CustomInfoEditDialogHelper(context, R$style.Theme_COUI_Dark_Yellow, com.support.dialog.R$style.COUIAlertDialog_BottomWarning);
                customInfoEditDialogHelper.c = string;
                customInfoEditDialogHelper.d = i3;
                customInfoEditDialogHelper.e = str;
                customInfoEditDialogHelper.f = true;
                customInfoEditDialogHelper.g = 30;
                customInfoEditDialogHelper.h = true;
                customInfoEditDialogHelper.m = mx6;
                customInfoEditDialogHelper.n = nx6;
                customInfoEditDialogHelper.j = true;
                customInfoEditDialogHelper.i = true;
                customInfoEditDialogHelper.k = false;
                dx6.q0 = customInfoEditDialogHelper;
                customInfoEditDialogHelper.show();
                zd6 zd6 = dx6.p;
                if (zd6 instanceof zw6) {
                    zw6 = (zw6) zd6;
                } else {
                    zw6 = null;
                }
                if (zw6 != null) {
                    zw6.T(i3);
                }
            }
        }
    }

    /* compiled from: EditorWatermarkUIController.kt */
    /* loaded from: classes10.dex */
    public final class e implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public e() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            StringBuilder sb = new StringBuilder("OnSpringItemClickListener onItemUnselected position:");
            sb.append(i);
            sb.append(",LOTS.ordinal:");
            SpringFestivalStyle springFestivalStyle = SpringFestivalStyle.LOTS;
            sb.append(springFestivalStyle.ordinal());
            kg8.e("EditorWatermarkUIController", sb.toString(), null);
            if (i == springFestivalStyle.ordinal()) {
                dx6 dx6 = dx6.this;
                ArrayList<sl6> arrayList = dx6.z0;
                if (arrayList != null) {
                    arrayList.get(i).setTextId(R$string.picture_editor_text_watermark_spring_festival_lots);
                }
                SpringFestivalWatermarkStyleAdapter springFestivalWatermarkStyleAdapter = dx6.V;
                if (springFestivalWatermarkStyleAdapter != null) {
                    springFestivalWatermarkStyleAdapter.Q(i);
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            x9e x9e = null;
            kg8.e("EditorWatermarkUIController", "OnSpringItemClickListener onItemSelected position:" + i, null);
            if (view.getId() != dx6.M0) {
                x9e x9e2 = dx6.this.W;
                if (x9e2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onEditorStateIconListener");
                } else {
                    x9e = x9e2;
                }
                x9e.f(i);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            Lazy lazy;
            int nextInt;
            Integer num;
            String str;
            String str2;
            jsn jsn;
            k4l k4l;
            jsn jsn2;
            k4l k4l2;
            jsn jsn3;
            jsn jsn4;
            k4l k4l3;
            k4l g;
            int i2;
            sl6 sl62 = sl6;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
            kg8.e("EditorWatermarkUIController", "OnSpringItemClickListener position:" + i + ",isSelected:" + sl62.isSelected(), null);
            int id = view.getId();
            int i3 = dx6.M0;
            dx6 dx6 = dx6.this;
            if (id == i3) {
                Context context = dx6.c;
                if (context != null) {
                    SpringFestivalWatermarkStyleAdapter springFestivalWatermarkStyleAdapter = dx6.V;
                    if (springFestivalWatermarkStyleAdapter != null) {
                        i2 = springFestivalWatermarkStyleAdapter.F();
                    } else {
                        i2 = -1;
                    }
                    String string = context.getString(R$string.picture_editor_text_watermark_spring_festival_custom);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = context.getResources().getString(R$string.picture_editor_text_watermark_spring_festival_custom_tint);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (string == null) {
                        string = "";
                    }
                    if (string2 == null) {
                        string2 = "";
                    }
                    ox6 ox6 = new ox6(dx6, i2);
                    CustomInfoEditDialogHelper customInfoEditDialogHelper = new CustomInfoEditDialogHelper(context, R$style.Theme_COUI_Dark_Yellow, com.support.dialog.R$style.COUIAlertDialog_BottomWarning);
                    customInfoEditDialogHelper.c = string;
                    customInfoEditDialogHelper.d = "";
                    customInfoEditDialogHelper.e = string2;
                    customInfoEditDialogHelper.f = true;
                    customInfoEditDialogHelper.g = 10;
                    customInfoEditDialogHelper.h = true;
                    customInfoEditDialogHelper.m = ox6;
                    customInfoEditDialogHelper.n = null;
                    customInfoEditDialogHelper.j = true;
                    customInfoEditDialogHelper.i = true;
                    customInfoEditDialogHelper.k = true;
                    dx6.r0 = customInfoEditDialogHelper;
                    customInfoEditDialogHelper.show();
                }
            } else if (view.getId() == dx6.N0) {
                dx6.getClass();
                Random random = new Random();
                do {
                    lazy = dx6.A0;
                    nextInt = random.nextInt(((String[]) lazy.getValue()).length);
                } while (nextInt == dx6.y0);
                dx6.y0 = nextInt;
                StringBuilder a2 = be8.a("random index:", nextInt, ", size:");
                String[] strArr = (String[]) lazy.getValue();
                if (strArr != null) {
                    num = Integer.valueOf(strArr.length);
                } else {
                    num = null;
                }
                a2.append(num);
                kg8.e("EditorWatermarkUIController", a2.toString(), null);
                String str3 = ((String[]) lazy.getValue())[nextInt];
                Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                SpringFestivalStyle.LOTS.ordinal();
                isn C0 = dx6.C0();
                if (C0 != null) {
                    isn C02 = dx6.C0();
                    if (C02 == null || (jsn4 = C02.e) == null) {
                        jsn3 = null;
                    } else {
                        isn C03 = dx6.C0();
                        if (C03 == null || (g = C03.g()) == null) {
                            k4l3 = null;
                        } else {
                            k4l3 = new k4l(g.f6150a, g.b, str3);
                        }
                        jsn3 = jsn.a(jsn4, null, null, null, null, null, null, null, k4l3, null, null, null, false, 8063);
                    }
                    C0.e = jsn3;
                }
                StringBuilder sb = new StringBuilder("[setSpringWatermarkLots] customInfo");
                isn C04 = dx6.C0();
                if (C04 == null || (jsn2 = C04.e) == null || (k4l2 = jsn2.h) == null) {
                    str = null;
                } else {
                    str = k4l2.c;
                }
                zr2.e(sb, str, "EditorWatermarkUIController", null);
                ArrayList<sl6> arrayList = dx6.z0;
                if (arrayList != null) {
                    arrayList.get(i).setTextId(R$string.picture_editor_text_watermark_spring_festival_lots_again);
                }
                SpringFestivalWatermarkStyleAdapter springFestivalWatermarkStyleAdapter2 = dx6.V;
                if (springFestivalWatermarkStyleAdapter2 != null) {
                    springFestivalWatermarkStyleAdapter2.Q(i);
                }
                if (sl62.isSelected()) {
                    x9e x9e = dx6.W;
                    if (x9e == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onEditorStateIconListener");
                        x9e = null;
                    }
                    x9e.f(i);
                }
                StringBuilder sb2 = new StringBuilder("Greeting content: ");
                isn C05 = dx6.C0();
                if (C05 == null || (jsn = C05.e) == null || (k4l = jsn.h) == null) {
                    str2 = null;
                } else {
                    str2 = k4l.c;
                }
                zr2.e(sb2, str2, "EditorWatermarkUIController", null);
            }
        }
    }

    /* compiled from: EditorWatermarkUIController.kt */
    /* loaded from: classes10.dex */
    public final class f implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public f() {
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
            x9e x9e = dx6.this.W;
            if (x9e == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onEditorStateIconListener");
                x9e = null;
            }
            x9e.a(view);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            sl6 sl62 = sl6;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
            if (view.getId() == dx6.F0 && !sl62.isSelectable()) {
                dx6 dx6 = dx6.this;
                if (dx6.v0) {
                    kim.g(R$string.picture_editor_text_watermark_panorama_limit_toast);
                    return;
                } else if (dx6.w0) {
                    kim.g(R$string.picture_editor_text_watermark_shoot_info_limit_toast);
                    return;
                }
            }
            if (view.getId() == dx6.D0 && !sl62.isSelectable()) {
                kim.g(R$string.picture_editor_text_watermark_shoot_info_limit_toast);
            } else if (view.getId() == dx6.H0 && !sl62.isSelectable()) {
                kim.g(R$string.picture_editor_text_watermark_shoot_info_limit_toast);
            }
        }
    }

    /* compiled from: EditorWatermarkUIController.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        final /* synthetic */ boolean $watermarkAnimationState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z) {
            super(0);
            this.$watermarkAnimationState = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.$watermarkAnimationState);
        }
    }

    /* compiled from: EditorWatermarkUIController.kt */
    /* loaded from: classes10.dex */
    public static final class h extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dx6 f3461a;
        public final /* synthetic */ boolean b;

        public h(dx6 dx6, boolean z) {
            this.f3461a = dx6;
            this.b = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f;
            int i;
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator);
            dx6 dx6 = this.f3461a;
            if (dx6.k0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            RelativeLayout relativeLayout = dx6.c0;
            RelativeLayout relativeLayout2 = null;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInfoMenuLayout");
                relativeLayout = null;
            }
            relativeLayout.setAlpha(f);
            RelativeLayout relativeLayout3 = dx6.c0;
            if (relativeLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInfoMenuLayout");
            } else {
                relativeLayout2 = relativeLayout3;
            }
            if (dx6.k0) {
                i = 0;
            } else {
                i = 8;
            }
            relativeLayout2.setVisibility(i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationStart(animator);
            boolean z = this.b;
            dx6 dx6 = this.f3461a;
            if (z) {
                dx6.k0 = true;
                RelativeLayout relativeLayout = dx6.c0;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInfoMenuLayout");
                    relativeLayout = null;
                }
                relativeLayout.setVisibility(0);
                return;
            }
            dx6.k0 = false;
        }
    }

    /* compiled from: EditorWatermarkUIController.kt */
    /* loaded from: classes10.dex */
    public static final class i extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dx6 f3462a;
        public final /* synthetic */ boolean b;

        public i(dx6 dx6, boolean z) {
            this.f3462a = dx6;
            this.b = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f;
            int i;
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator);
            dx6 dx6 = this.f3462a;
            if (dx6.l0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            LinearLayout linearLayout = dx6.d0;
            LinearLayout linearLayout2 = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNormalMenuLayout");
                linearLayout = null;
            }
            linearLayout.setAlpha(f);
            LinearLayout linearLayout3 = dx6.d0;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNormalMenuLayout");
            } else {
                linearLayout2 = linearLayout3;
            }
            if (dx6.l0) {
                i = 0;
            } else {
                i = 8;
            }
            linearLayout2.setVisibility(i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationStart(animator);
            boolean z = this.b;
            dx6 dx6 = this.f3462a;
            if (z) {
                dx6.l0 = true;
                LinearLayout linearLayout = dx6.d0;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNormalMenuLayout");
                    linearLayout = null;
                }
                linearLayout.setVisibility(0);
                return;
            }
            dx6.l0 = false;
        }
    }

    /* compiled from: EditorWatermarkUIController.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String[]> {
        final /* synthetic */ dx6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(dx6 dx6) {
            super(0);
            this.this$0 = dx6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            dx6 dx6 = this.this$0;
            PathInterpolator pathInterpolator = dx6.B0;
            return dx6.c.getResources().getStringArray(R$array.picture3d_editor_array_spring_watermark_greetings);
        }
    }

    /* compiled from: EditorWatermarkUIController.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<PathInterpolator> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PathInterpolator invoke() {
            return new PathInterpolator(0.17f, 0.17f, 0.0f, 1.0f);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dx6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        Intrinsics.checkNotNullParameter(zd6, "state");
    }

    public static final void z0(dx6 dx6, PhotoEditorView.e eVar) {
        yyl yyl = dx6.E;
        if (yyl != null) {
            zd6 zd6 = dx6.p;
            zd6.c.e0(yyl);
            Size size = new Size(yyl.f(), yyl.d());
            PhotoEditorView photoEditorView = zd6.c;
            photoEditorView.i0(size);
            PhotoEditorView.e eVar2 = dx6.x0;
            CopyOnWriteArrayList<PhotoEditorView.e> copyOnWriteArrayList = photoEditorView.b0;
            if (eVar2 != null) {
                copyOnWriteArrayList.remove(eVar2);
            }
            dx6.x0 = eVar;
            copyOnWriteArrayList.add(eVar);
        }
    }

    public final void A0(boolean z) {
        this.C = z;
        PrivacyWatermarkStyleAdapter privacyWatermarkStyleAdapter = this.U;
        if (privacyWatermarkStyleAdapter != null) {
            g gVar = new g(z);
            Intrinsics.checkNotNullParameter(gVar, "<set-?>");
            privacyWatermarkStyleAdapter.o = gVar;
        }
    }

    public final Pair B0(int i2, List list) {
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

    public final isn C0() {
        return G0().U();
    }

    public final int D0(int i2) {
        WatermarkMenuAdapter watermarkMenuAdapter = this.Q;
        if (watermarkMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWatermarkDisplayInfoAdapter");
            watermarkMenuAdapter = null;
        }
        int size = watermarkMenuAdapter.c.size();
        for (int i3 = 0; i3 < size; i3++) {
            WatermarkMenuAdapter watermarkMenuAdapter2 = this.Q;
            if (watermarkMenuAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatermarkDisplayInfoAdapter");
                watermarkMenuAdapter2 = null;
            }
            if (i2 == ((sl6) watermarkMenuAdapter2.c.get(i3)).getTextId()) {
                return i3;
            }
        }
        return -1;
    }

    public final ValueAnimator E0(boolean z) {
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
        ofFloat.setInterpolator(B0);
        ofFloat.addListener(new h(this, z));
        ofFloat.addUpdateListener(new sm2(this, 2));
        return ofFloat;
    }

    public final ValueAnimator F0(boolean z) {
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
        ofFloat.setInterpolator(B0);
        ofFloat.addListener(new i(this, z));
        ofFloat.addUpdateListener(new qm2(this, 2));
        return ofFloat;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        ConstraintLayout constraintLayout = this.X;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbarLayout");
            constraintLayout = null;
        }
        constraintLayout.setBackgroundResource(17170445);
        this.h.setBackgroundResource(17170445);
        ConstraintLayout constraintLayout3 = this.X;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbarLayout");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        i0(constraintLayout2, false);
        J0();
        super.G();
        CustomInfoEditDialogHelper customInfoEditDialogHelper = this.p0;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        CustomInfoEditDialogHelper customInfoEditDialogHelper2 = this.q0;
        if (customInfoEditDialogHelper2 != null) {
            customInfoEditDialogHelper2.a();
        }
        CustomInfoEditDialogHelper customInfoEditDialogHelper3 = this.r0;
        if (customInfoEditDialogHelper3 != null) {
            customInfoEditDialogHelper3.a();
        }
        zd6 zd6 = this.p;
        zd6.c.P(this.t0);
        zd6.c.b0.remove(this.x0);
        Bitmap bitmap = this.G;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    public final zw6 G0() {
        zd6 zd6 = this.p;
        Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.EditorWatermarkState");
        return (zw6) zd6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x013a, code lost:
        if (r5 != false) goto L_0x013c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x013c, code lost:
        if (r6 != false) goto L_0x013e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x013e, code lost:
        r13.remove();
        r16 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0158, code lost:
        if (com.oplus.aiunit.vision.bq4.e("feature_is_support_lonely_planet_watermark", false, 6) == false) goto L_0x015d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01de, code lost:
        if (r6 == false) goto L_0x01e3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void H0() {
        /*
        // Method dump skipped, instructions count: 1136
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dx6.H0():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    public final boolean I0() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        boolean z;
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
            autoCloseable = galleryApplication.a(bja.class);
        } else {
            autoCloseable = th;
        }
        bja bja = (bja) autoCloseable;
        if (bja == null) {
            return true;
        }
        try {
            Boolean A1 = bja.A1("authorize_location_resolve");
            if (A1 != null) {
                z = A1.booleanValue();
            } else {
                kg8.e("EditorWatermarkUIController", "isPrivacyAuthorized, isPrivacyAuthorized get null", th);
                z = false;
            }
            return z;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final void J0() {
        if (this.A) {
            Context context = this.c;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).runOnUiThread(new dnj(this, 7));
        }
    }

    public final void K0(int i2) {
        WatermarkStyleAdapter watermarkStyleAdapter = this.T;
        WatermarkStyleAdapter watermarkStyleAdapter2 = null;
        if (watermarkStyleAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeAdapter");
            watermarkStyleAdapter = null;
        }
        List list = watermarkStyleAdapter.c;
        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
        Pair B02 = B0(i2, list);
        sl6 sl6 = (sl6) B02.getSecond();
        if (sl6 != null && sl6.isEnable()) {
            sl6.setEnable(false);
            WatermarkStyleAdapter watermarkStyleAdapter3 = this.T;
            if (watermarkStyleAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeAdapter");
            } else {
                watermarkStyleAdapter2 = watermarkStyleAdapter3;
            }
            watermarkStyleAdapter2.Q(((Number) B02.getFirst()).intValue());
        }
    }

    public final void L0(int i2, boolean z) {
        WatermarkStyleAdapter watermarkStyleAdapter = this.T;
        WatermarkStyleAdapter watermarkStyleAdapter2 = null;
        if (watermarkStyleAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeAdapter");
            watermarkStyleAdapter = null;
        }
        List list = watermarkStyleAdapter.c;
        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
        Pair B02 = B0(i2, list);
        sl6 sl6 = (sl6) B02.getSecond();
        if (sl6 != null) {
            sl6.setSelectable(z);
            WatermarkStyleAdapter watermarkStyleAdapter3 = this.T;
            if (watermarkStyleAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeAdapter");
            } else {
                watermarkStyleAdapter2 = watermarkStyleAdapter3;
            }
            watermarkStyleAdapter2.Q(((Number) B02.getFirst()).intValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    public final void M0(String str) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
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
                yla.A3(str);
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

    public final void N0() {
        A0(true);
        g0(new fnj(this, 6));
    }

    public final void O0(boolean z, boolean z2) {
        ValueAnimator F02 = F0(z);
        ValueAnimator E02 = E0(z2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(F02, E02);
        animatorSet.start();
    }

    public final void P0(boolean z) {
        if (!this.k0) {
            F0(z).start();
        } else {
            E0(false).start();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture_editor_text_watermark;
    }

    public final void Q0(yyl yyl) {
        if (yyl != null) {
            zd6 zd6 = this.p;
            zd6.c.e0(yyl);
            zd6.c.i0(new Size(yyl.f(), yyl.d()));
            zd6.c.Z(false);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        return R$dimen.picture3d_watermark_container_bar_height;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return 0;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final boolean X() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        if (!pd6.b && pd6.f8441a.b()) {
            this.k0 = false;
            this.l0 = false;
            this.m0 = false;
            this.n0 = true;
            ConstraintLayout constraintLayout = this.X;
            ConstraintLayout constraintLayout2 = null;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToolbarLayout");
                constraintLayout = null;
            }
            i0(constraintLayout, false);
            H0();
            ConstraintLayout constraintLayout3 = this.X;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToolbarLayout");
            } else {
                constraintLayout2 = constraintLayout3;
            }
            constraintLayout2.postDelayed(new w8b(this, 6), 100);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        boolean z;
        H0();
        this.t0 = new a();
        float f2 = wp4.d.e;
        float f3 = wp4.d.d;
        int i2 = wp4.d.f;
        vrf.b bVar = vrf.l;
        l5j l5j = new l5j(f2, f3, i2, new Function1<ViewParent, Rect>(bVar) { // from class: com.oplus.aiunit.vision.hx6
            public final Rect invoke(ViewParent viewParent) {
                ((vrf.b) this.receiver).getClass();
                return vrf.b.b(viewParent instanceof View ? (View) viewParent : null);
            }
        }, new Function1<Context, Boolean>(bVar) { // from class: com.oplus.aiunit.vision.ix6
            public final Boolean invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "p0");
                ((vrf.b) this.receiver).getClass();
                return Boolean.valueOf(vrf.b.c(context));
            }
        });
        Context context = this.c;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        ClipFrameView clipFrameView = new ClipFrameView(context, l5j);
        this.P = clipFrameView;
        zd6 zd6 = this.p;
        cy8 cy8 = zd6.b.O;
        Intrinsics.checkNotNullExpressionValue(cy8, "getGestureAnimator(...)");
        clipFrameView.setGestureAnimator(cy8);
        zd6.c.M(this);
        ClipFrameView clipFrameView2 = this.P;
        hzn hzn = null;
        if (clipFrameView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClipFrameView");
            clipFrameView2 = null;
        }
        clipFrameView2.setAnimateListener(new gx6(this));
        ClipFrameView clipFrameView3 = this.P;
        if (clipFrameView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClipFrameView");
            clipFrameView3 = null;
        }
        boolean z2 = false;
        clipFrameView3.setForceDarkAllowed(false);
        ljk ljk = G0().g;
        if (ljk instanceof hzn) {
            hzn = (hzn) ljk;
        }
        if (hzn != null) {
            nwn i3 = hzn.y().i();
            if (i3 == null || !i3.c) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                z2 = true;
            }
        }
        if (z2 && !I0()) {
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            mwe.f(context, new kx6(context, this), new lx6(this));
        }
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
    public final void onAnimationEnd(int i2) {
        hzn hzn;
        boolean z;
        WatermarkPattern watermarkPattern;
        WatermarkPattern watermarkPattern2;
        Bitmap bitmap;
        hzn hzn2;
        jsn jsn;
        nwn nwn;
        jsn jsn2;
        nwn nwn2;
        if (!this.u) {
            ljk ljk = G0().g;
            Bitmap bitmap2 = null;
            if (ljk instanceof hzn) {
                hzn = (hzn) ljk;
            } else {
                hzn = null;
            }
            if (hzn != null) {
                z = hzn.u;
            } else {
                z = false;
            }
            if (!z) {
                isn C02 = C0();
                if (C02 == null || (jsn2 = C02.e) == null || (nwn2 = jsn2.b) == null) {
                    watermarkPattern = null;
                } else {
                    watermarkPattern = nwn2.f7819a;
                }
                if (ssn.b(watermarkPattern)) {
                    Q0(this.H);
                } else {
                    isn C03 = C0();
                    if (C03 == null || (jsn = C03.e) == null || (nwn = jsn.b) == null) {
                        watermarkPattern2 = null;
                    } else {
                        watermarkPattern2 = nwn.f7819a;
                    }
                    if (ssn.a(watermarkPattern2)) {
                        yyl yyl = this.F;
                        if (yyl != null && ((bitmap = yyl.d) == null || bitmap.isRecycled())) {
                            Bitmap bitmap3 = this.G;
                            if (bitmap3 != null) {
                                bitmap3.recycle();
                            }
                            zd6 zd6 = this.p;
                            Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.EditorWatermarkState");
                            ljk ljk2 = ((zw6) zd6).g;
                            if (ljk2 instanceof hzn) {
                                hzn2 = (hzn) ljk2;
                            } else {
                                hzn2 = null;
                            }
                            if (hzn2 != null) {
                                bitmap2 = hzn2.v();
                            }
                            this.G = bitmap2;
                            yyl.l(bitmap2);
                        }
                        Q0(this.F);
                    }
                }
            }
            A0(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i2;
        Intrinsics.checkNotNullParameter(view, "v");
        int id = view.getId();
        int i3 = R$id.watermark_position_view;
        if (id == i3 || id == R$id.watermark_font_size_view) {
            z = true;
        } else {
            z = false;
        }
        if (!z && id != R$id.watermark_display_info_view) {
            z2 = false;
        } else {
            z2 = true;
        }
        ImageView imageView = null;
        if (z2) {
            if (!this.l0) {
                kg8.o("EditorWatermarkUIController", "onClick Do not display list when not in general watermark.", null);
                return;
            }
            int id2 = view.getId();
            if (id2 == R$id.watermark_display_info_view) {
                if (this.m0) {
                    LinearLayout linearLayout = this.e0;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWatermarkInfoMissTipLayout");
                        linearLayout = null;
                    }
                    linearLayout.setVisibility(0);
                } else {
                    LinearLayout linearLayout2 = this.e0;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWatermarkInfoMissTipLayout");
                        linearLayout2 = null;
                    }
                    linearLayout2.setVisibility(8);
                }
                EditorLinearListView editorLinearListView = this.b0;
                if (editorLinearListView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInfoMenuListView");
                    editorLinearListView = null;
                }
                WatermarkMenuAdapter watermarkMenuAdapter = this.Q;
                if (watermarkMenuAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWatermarkDisplayInfoAdapter");
                    watermarkMenuAdapter = null;
                }
                editorLinearListView.setAdapter(watermarkMenuAdapter);
            } else if (id2 == i3) {
                LinearLayout linearLayout3 = this.e0;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWatermarkInfoMissTipLayout");
                    linearLayout3 = null;
                }
                linearLayout3.setVisibility(8);
                EditorLinearListView editorLinearListView2 = this.b0;
                if (editorLinearListView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInfoMenuListView");
                    editorLinearListView2 = null;
                }
                EditorWatermarkUIController$initPositionData$1 editorWatermarkUIController$initPositionData$1 = this.S;
                if (editorWatermarkUIController$initPositionData$1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWatermarkPositionAdapter");
                    editorWatermarkUIController$initPositionData$1 = null;
                }
                editorLinearListView2.setAdapter(editorWatermarkUIController$initPositionData$1);
            } else if (id2 == R$id.watermark_font_size_view) {
                LinearLayout linearLayout4 = this.e0;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWatermarkInfoMissTipLayout");
                    linearLayout4 = null;
                }
                linearLayout4.setVisibility(8);
                EditorLinearListView editorLinearListView3 = this.b0;
                if (editorLinearListView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInfoMenuListView");
                    editorLinearListView3 = null;
                }
                EditorWatermarkUIController$initFontSizeData$1 editorWatermarkUIController$initFontSizeData$1 = this.R;
                if (editorWatermarkUIController$initFontSizeData$1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWatermarkFontSizeAdapter");
                    editorWatermarkUIController$initFontSizeData$1 = null;
                }
                editorLinearListView3.setAdapter(editorWatermarkUIController$initFontSizeData$1);
            }
            ImageView imageView2 = this.i0;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatermarkMenuReturnImage");
                imageView2 = null;
            }
            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            EditorLinearListView editorLinearListView4 = this.b0;
            if (editorLinearListView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInfoMenuListView");
                editorLinearListView4 = null;
            }
            editorLinearListView4.measure(makeMeasureSpec, makeMeasureSpec2);
            ImageView imageView3 = this.i0;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatermarkMenuReturnImage");
                imageView3 = null;
            }
            int width = imageView3.getWidth();
            EditorLinearListView editorLinearListView5 = this.b0;
            if (editorLinearListView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInfoMenuListView");
                editorLinearListView5 = null;
            }
            int measuredWidth = editorLinearListView5.getMeasuredWidth();
            Context context = this.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            int i4 = lm5.b(cu.a(context)).x;
            float dimension = context.getResources().getDimension(R$dimen.watermark_menu_return_image_margin_start);
            float dimension2 = context.getResources().getDimension(R$dimen.watermark_menu_return_image_margin_end);
            float dimension3 = context.getResources().getDimension(R$dimen.watermark_menu_return_image_not_margin);
            if (((float) width) + dimension2 + ((float) measuredWidth) + dimension >= ((float) i4)) {
                i2 = (int) dimension;
            } else {
                i2 = (int) dimension3;
            }
            layoutParams2.setMarginStart(i2);
            ImageView imageView4 = this.i0;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatermarkMenuReturnImage");
            } else {
                imageView = imageView4;
            }
            imageView.setLayoutParams(layoutParams2);
            O0(false, true);
        } else if (id != R$id.watermark_menu_return_image) {
        } else {
            if (!this.k0) {
                kg8.o("EditorWatermarkUIController", "onClick Don't show the menu when not in the list.", null);
            } else {
                O0(true, false);
            }
        }
    }

    /* compiled from: EditorWatermarkUIController.kt */
    /* loaded from: classes10.dex */
    public final class a implements PhotoEditorView.b {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
        public final void onAnimationEnd(int i) {
            dx6 dx6 = dx6.this;
            yyl yyl = dx6.u0;
            if (yyl != null) {
                PhotoEditorView photoEditorView = dx6.p.c;
                photoEditorView.e0(yyl);
                photoEditorView.i0(new Size(yyl.f(), yyl.d()));
                photoEditorView.Z(false);
                photoEditorView.P(dx6.t0);
            }
            dx6.A0(false);
        }

        @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
        public final void n() {
        }

        @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
        public final void onAnimationStart(int i) {
        }
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
    public final void n() {
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
    public final void onAnimationStart(int i2) {
    }
}
