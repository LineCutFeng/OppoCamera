package com.oplus.gallery.photoeditor.editingvvm.watermarkCamera;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.atn;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e84;
import com.oplus.aiunit.vision.f84;
import com.oplus.aiunit.vision.fqa;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.jh2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.nm2;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pun;
import com.oplus.aiunit.vision.pzn;
import com.oplus.aiunit.vision.q0o;
import com.oplus.aiunit.vision.r0o;
import com.oplus.aiunit.vision.rbb;
import com.oplus.aiunit.vision.son;
import com.oplus.aiunit.vision.ton;
import com.oplus.aiunit.vision.tpe;
import com.oplus.aiunit.vision.tzn;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.w2n;
import com.oplus.aiunit.vision.w8k;
import com.oplus.aiunit.vision.won;
import com.oplus.aiunit.vision.xon;
import com.oplus.aiunit.vision.xxb;
import com.oplus.aiunit.vision.yon;
import com.oplus.aiunit.vision.zn1;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.watermark.conifg.WatermarkStyleUserConfig;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.R$style;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection$horizontalMarginItemDecoration$2;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterUiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterStyleAdapter;
import com.oplus.gallery.photoeditor.widget.CameraListNestedScrollView;
import com.oplus.gallery.photoeditor.widget.CameraNestedRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: WatermarkCameraSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\b\tB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", com.baidu.mapauto.auth.net.a.b, "b", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkCameraSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkCameraSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraSection\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 7 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1979:1\n1477#2:1980\n1502#2,3:1981\n1505#2,3:1991\n1855#2:2009\n766#2:2010\n857#2,2:2011\n1856#2:2013\n766#2:2016\n857#2,2:2017\n1855#2,2:2019\n1855#2,2:2021\n1855#2,2:2023\n1855#2,2:2025\n1855#2,2:2027\n372#3,7:1984\n1#4:1994\n95#5,14:1995\n29#6:2014\n81#7:2015\n*S KotlinDebug\n*F\n+ 1 WatermarkCameraSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraSection\n*L\n439#1:1980\n439#1:1981,3\n439#1:1991,3\n1066#1:2009\n1067#1:2010\n1067#1:2011,2\n1066#1:2013\n1316#1:2016\n1316#1:2017,2\n1404#1:2019,2\n1439#1:2021,2\n1497#1:2023,2\n1518#1:2025,2\n1844#1:2027,2\n439#1:1984,7\n504#1:1995,14\n1261#1:2014\n1261#1:2015\n*E\n"})
/* loaded from: classes10.dex */
public final class WatermarkCameraSection extends BaseEditingSection {
    public static final int a1 = R$layout.picture3d_editor_watermark_camera;
    public static final doj b1 = new doj(WatermarkCameraSection.class);
    public COUIToolTips A;
    public gmd<Unit> A0;
    public Map<String, Object> B0;
    public boolean C0;
    public boolean D0;
    public ObjectAnimator E0;
    public ObjectAnimator F0;
    public AnimatorSet G0;
    public COUICardView H0;
    public ImageView I0;
    public TextView J0;
    public TextView K0;
    public TextView L0;
    public TextView M0;
    public TextView N0;
    public CameraNestedRecyclerView O;
    public TextView O0;
    public WatermarkMasterStyleAdapter P;
    public TextView P0;
    public LinearLayout Q;
    public TextView Q0;
    public CameraNestedRecyclerView R;
    public volatile boolean R0;
    public WatermarkMasterStyleAdapter S;
    public TextView T;
    public CameraNestedRecyclerView V;
    public WatermarkMasterStyleAdapter W;
    public CameraNestedRecyclerView X;
    public WatermarkMasterStyleAdapter Y;
    public CameraNestedRecyclerView Z;
    public WatermarkMasterStyleAdapter a0;
    public CameraNestedRecyclerView b0;
    public WatermarkMasterStyleAdapter c0;
    public CameraNestedRecyclerView d0;
    public WatermarkMasterStyleAdapter e0;
    public CameraNestedRecyclerView f0;
    public WatermarkMasterStyleAdapter g0;
    public CameraNestedRecyclerView h0;
    public WatermarkMasterStyleAdapter i0;
    public CameraNestedRecyclerView j0;
    public WatermarkMasterStyleAdapter k0;
    public LinearLayout n0;
    public ConstraintLayout q;
    public boolean q0;
    public COUIChip r;
    public String r0;
    public COUIChip s;
    public String s0;
    public COUIChipGroup t;
    public String t0;
    public COUISwitch u;
    public String u0;
    public String v0;
    public boolean w;
    public AppUiResponder.b w0;
    public TextView x;
    public AppUiResponder.b x0;
    public View y;
    public gmd<Unit> y0;
    public CameraListNestedScrollView z;
    public gmd<List<pzn>> z0;
    public boolean v = true;
    public final Lazy B = LazyKt.lazy(new s(this));
    public final Lazy C = LazyKt.lazy(new o(this));
    public final Lazy D = LazyKt.lazy(new n(this));
    public final Lazy E = LazyKt.lazy(new m(this));
    public final Lazy F = LazyKt.lazy(new g(this));
    public final Lazy G = LazyKt.lazy(new h(this));
    public final Lazy H = LazyKt.lazy(new Function0<WatermarkCameraSection$horizontalMarginItemDecoration$2.AnonymousClass1>(this) { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection$horizontalMarginItemDecoration$2
        final /* synthetic */ WatermarkCameraSection this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            final WatermarkCameraSection watermarkCameraSection = this.this$0;
            return new RecyclerView.ItemDecoration() { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection$horizontalMarginItemDecoration$2.1
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                    boolean z;
                    int i2;
                    int i3;
                    Configuration configuration;
                    boolean z2;
                    Intrinsics.checkNotNullParameter(rect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(recyclerView, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(rect, view, recyclerView, state);
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        int itemCount = adapter.getItemCount();
                        if (childAdapterPosition == 0 || childAdapterPosition == itemCount - 1) {
                            int i4 = WatermarkCameraSection.a1;
                            WatermarkCameraSection watermarkCameraSection2 = watermarkCameraSection;
                            Context context = watermarkCameraSection2.h;
                            boolean z3 = false;
                            if (context != null) {
                                z = ogj.o(context);
                            } else {
                                z = false;
                            }
                            if (!z) {
                                Context context2 = watermarkCameraSection2.h;
                                if (context2 != null) {
                                    z2 = ogj.i(context2);
                                } else {
                                    z2 = false;
                                }
                                if (!z2 && kw6.t(watermarkCameraSection2.w0)) {
                                    rect.left = 0;
                                    rect.right = 0;
                                    return;
                                }
                            }
                            int D0 = watermarkCameraSection2.D0(watermarkCameraSection2.w0);
                            Integer num = null;
                            if (D0 == 0) {
                                Resources resources = watermarkCameraSection2.g;
                                if (resources != null) {
                                    num = Integer.valueOf(resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_camera_type_list_padding_horizontal));
                                }
                            } else if (D0 == 1) {
                                Resources resources2 = watermarkCameraSection2.g;
                                if (resources2 != null) {
                                    num = Integer.valueOf(resources2.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_camera_type_list_padding_horizontal_medium));
                                }
                            } else if (D0 != 2) {
                                Resources resources3 = watermarkCameraSection2.g;
                                if (resources3 != null) {
                                    num = Integer.valueOf(resources3.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_camera_type_list_padding_horizontal));
                                }
                            } else {
                                Resources resources4 = watermarkCameraSection2.g;
                                if (resources4 != null) {
                                    num = Integer.valueOf(resources4.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_camera_type_list_padding_horizontal_large));
                                }
                            }
                            if (num != null) {
                                int intValue = num.intValue();
                                Resources resources5 = watermarkCameraSection2.g;
                                if (!(resources5 == null || (configuration = resources5.getConfiguration()) == null || configuration.getLayoutDirection() != 0)) {
                                    z3 = true;
                                }
                                if (z3) {
                                    i2 = rect.left;
                                } else {
                                    i2 = rect.right;
                                }
                                if (z3) {
                                    i3 = rect.right;
                                } else {
                                    i3 = rect.left;
                                }
                                if (childAdapterPosition == 0) {
                                    i2 = intValue;
                                }
                                if (childAdapterPosition != itemCount - 1) {
                                    intValue = i3;
                                }
                                if (z3) {
                                    rect.left = i2;
                                    rect.right = intValue;
                                    return;
                                }
                                rect.right = i2;
                                rect.left = intValue;
                            }
                        }
                    }
                }
            };
        }
    });
    public final Lazy U = LazyKt.lazy(new w(this));
    public final ArrayList l0 = new ArrayList();
    public final ArrayList m0 = new ArrayList();
    public final ArrayList o0 = new ArrayList();
    public final ArrayList p0 = new ArrayList();
    public final nm2 S0 = new nm2(this, 1);
    public final Lazy T0 = LazyKt.lazy(k.INSTANCE);
    public final u U0 = new u(this);
    public final Lazy V0 = LazyKt.lazy(c.INSTANCE);
    public final Lazy W0 = LazyKt.lazy(j.INSTANCE);
    public final v X0 = new v(this);
    public final l Y0 = new l(this);
    public final son Z0 = new son(this);

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public final class a implements BaseRecyclerAdapter.a<pzn> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, pzn pzn) {
            kg8.c("WatermarkCameraSection", 5, new d(pzn));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, pzn pzn) {
            Intrinsics.checkNotNullParameter(view, "view");
            kg8.c("WatermarkCameraSection", 5, new c(pzn));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, pzn pzn) {
            String str;
            pzn pzn2 = pzn;
            kg8.c("WatermarkCameraSection", 5, new a(pzn2));
            if (WatermarkCameraSection.this.R0) {
                kg8.H("WatermarkCameraSection", 5, new b(WatermarkCameraSection.this));
            } else if (pzn2 != null && (str = pzn2.f8760a) != null) {
                WatermarkCameraSection watermarkCameraSection = WatermarkCameraSection.this;
                if (!TextUtils.isEmpty(str) && pzn2.getStatus() == ItemStatus.DEFAULT) {
                    watermarkCameraSection.D0 = true;
                    gmd<Unit> gmd = watermarkCameraSection.y0;
                    if (gmd != null) {
                        gmd.a(new pun(WatermarkMasterUiBeanId.ON_WATERMARK_STYLE_MASK_CLICK, null, 0, 0, pzn2.f8760a, pzn2.getStatus(), null, null, false, 1073594366));
                    }
                }
            }
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    @SourceDebugExtension({"SMAP\nWatermarkCameraSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkCameraSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraSection$OnWatermarkSwitchCheckedChange\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1979:1\n1#2:1980\n*E\n"})
    /* loaded from: classes10.dex */
    public final class b implements CompoundButton.OnCheckedChangeListener {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11;
            boolean z12;
            Intrinsics.checkNotNullParameter(compoundButton, "buttonView");
            tzn.a aVar = tzn.h;
            boolean z13 = false;
            WatermarkCameraSection watermarkCameraSection = WatermarkCameraSection.this;
            if (z) {
                View view = watermarkCameraSection.y;
                if (view != null) {
                    view.setVisibility(8);
                }
                COUIChip cOUIChip = watermarkCameraSection.r;
                if (cOUIChip == null || !cOUIChip.isChecked()) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                vpa vpa = watermarkCameraSection.j;
                if (z6) {
                    String str = watermarkCameraSection.r0;
                    if (str == null) {
                        str = watermarkCameraSection.t0;
                    }
                    if (str == null || !Intrinsics.areEqual(han.d(vpa, "WatermarkMasterVM/IsStyleInvalid", str), Boolean.TRUE)) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (str == null || StringsKt.isBlank(str)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12 || z11) {
                        if (watermarkCameraSection.O0()) {
                            str = "hassel_style_1";
                        } else {
                            str = "personalize_masterSign_1";
                        }
                    }
                    watermarkCameraSection.r0 = str;
                    if (!watermarkCameraSection.v || z11) {
                        z13 = true;
                    }
                    watermarkCameraSection.T0(str, true, z13, true);
                    String str2 = watermarkCameraSection.r0;
                    if (str2 != null) {
                        aVar.a().d(str2, true);
                    }
                    watermarkCameraSection.b1(watermarkCameraSection.r0, true);
                    return;
                }
                COUIChip cOUIChip2 = watermarkCameraSection.s;
                if (cOUIChip2 == null || !cOUIChip2.isChecked()) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (z7) {
                    String str3 = watermarkCameraSection.s0;
                    if (str3 == null) {
                        str3 = watermarkCameraSection.u0;
                    }
                    if (str3 == null || !Intrinsics.areEqual(han.d(vpa, "WatermarkMasterVM/IsStyleInvalid", str3), Boolean.TRUE)) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (str3 == null || StringsKt.isBlank(str3)) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (z9 || z8) {
                        if (watermarkCameraSection.O0()) {
                            str3 = "video_hassel_text_style_2";
                        } else {
                            str3 = "video_text_style_2";
                        }
                    }
                    watermarkCameraSection.s0 = str3;
                    if (!watermarkCameraSection.v || z8) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    watermarkCameraSection.T0(str3, true, z10, true);
                    String str4 = watermarkCameraSection.s0;
                    if (str4 != null) {
                        aVar.a().d(str4, true);
                    }
                    watermarkCameraSection.b1(watermarkCameraSection.s0, false);
                    return;
                }
                return;
            }
            COUIChip cOUIChip3 = watermarkCameraSection.r;
            if (cOUIChip3 == null || !cOUIChip3.isChecked()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                String str5 = watermarkCameraSection.r0;
                if (str5 != null) {
                    aVar.a().d(str5, true);
                }
                String str6 = watermarkCameraSection.r0;
                if (str6 == null || StringsKt.isBlank(str6)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    String str7 = watermarkCameraSection.t0;
                    if (str7 != null) {
                        WatermarkCameraSection.U0(watermarkCameraSection, str7, true, false, 8);
                    }
                } else {
                    watermarkCameraSection.t0 = watermarkCameraSection.r0;
                    watermarkCameraSection.r0 = null;
                }
                watermarkCameraSection.b1(watermarkCameraSection.r0, true);
            }
            COUIChip cOUIChip4 = watermarkCameraSection.s;
            if (cOUIChip4 == null || !cOUIChip4.isChecked()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                String str8 = watermarkCameraSection.s0;
                if (str8 != null) {
                    aVar.a().d(str8, true);
                }
                String str9 = watermarkCameraSection.s0;
                if (str9 == null || StringsKt.isBlank(str9)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    String str10 = watermarkCameraSection.u0;
                    if (str10 != null) {
                        WatermarkCameraSection.U0(watermarkCameraSection, str10, true, false, 8);
                    }
                } else {
                    watermarkCameraSection.u0 = watermarkCameraSection.s0;
                    watermarkCameraSection.s0 = null;
                }
                watermarkCameraSection.b1(watermarkCameraSection.s0, false);
            }
            if (!watermarkCameraSection.v) {
                watermarkCameraSection.Q0(true);
            }
            View view2 = watermarkCameraSection.y;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(((Number) atn.b.getValue()).intValue());
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $styleId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.$styleId = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("checkAndReturnValidStyleId: styleId("), this.$styleId, ") is invalid, close switch and notify camera to remove it");
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "chipGroupCheckedStateChangeListener checkedIds is null";
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ WatermarkCameraSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(WatermarkCameraSection watermarkCameraSection) {
            super(0);
            this.this$0 = watermarkCameraSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            WatermarkCameraSection watermarkCameraSection = this.this$0;
            int i = WatermarkCameraSection.a1;
            watermarkCameraSection.B0();
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Float> {
        final /* synthetic */ WatermarkCameraSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(WatermarkCameraSection watermarkCameraSection) {
            super(0);
            this.this$0 = watermarkCameraSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            WatermarkCameraSection watermarkCameraSection = this.this$0;
            int i = WatermarkCameraSection.a1;
            Resources resources = watermarkCameraSection.g;
            return Float.valueOf(resources != null ? resources.getDimension(R$dimen.picture3d_editor_watermark_camera_switch_margin_horizontal_edge) : 0.0f);
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Float> {
        final /* synthetic */ WatermarkCameraSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(WatermarkCameraSection watermarkCameraSection) {
            super(0);
            this.this$0 = watermarkCameraSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            WatermarkCameraSection watermarkCameraSection = this.this$0;
            int i = WatermarkCameraSection.a1;
            Resources resources = watermarkCameraSection.g;
            return Float.valueOf(resources != null ? resources.getDimension(R$dimen.picture3d_editor_watermark_camera_switch_margin_horizontal_gap) : 0.0f);
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onTouchEvent] is on touch event";
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Boolean> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.d("is_realme_brand", false, false));
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<Boolean> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.d("feature_is_support_hassel_watermark", false, false));
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class l implements rbb {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkCameraSection f15070a;

        public l(WatermarkCameraSection watermarkCameraSection) {
            this.f15070a = watermarkCameraSection;
        }

        @Override // com.oplus.aiunit.vision.rbb
        public final void a(pzn pzn) {
            Intrinsics.checkNotNullParameter(pzn, MapController.ITEM_LAYER_TAG);
            if (this.f15070a.R0) {
                kg8.H("WatermarkCameraSection", 5, new e(this.f15070a));
                return;
            }
            ItemStatus status = pzn.getStatus();
            ItemStatus itemStatus = ItemStatus.DEFAULT;
            if (status == itemStatus) {
                kg8.G(3, "WatermarkCameraSection", "[onItemMaskClick] item.status is DEFAULT no need response, return");
                return;
            }
            if (pzn.getStatus() == ItemStatus.READY_LOAD) {
                this.f15070a.v0 = pzn.f8760a;
            }
            if (!TextUtils.isEmpty(pzn.f8760a) && pzn.getStatus() == itemStatus) {
                this.f15070a.D0 = true;
            }
            gmd<Unit> gmd = this.f15070a.y0;
            if (gmd != null) {
                gmd.a(new pun(WatermarkMasterUiBeanId.ON_WATERMARK_STYLE_MASK_CLICK, null, 0, 0, pzn.f8760a, pzn.getStatus(), null, null, false, 1073594366));
            }
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Integer> {
        final /* synthetic */ WatermarkCameraSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(WatermarkCameraSection watermarkCameraSection) {
            super(0);
            this.this$0 = watermarkCameraSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            WatermarkCameraSection watermarkCameraSection = this.this$0;
            int i = WatermarkCameraSection.a1;
            Resources resources = watermarkCameraSection.g;
            return Integer.valueOf(resources != null ? resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_camera_style_list_item_padding) : 0);
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<Integer> {
        final /* synthetic */ WatermarkCameraSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(WatermarkCameraSection watermarkCameraSection) {
            super(0);
            this.this$0 = watermarkCameraSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            WatermarkCameraSection watermarkCameraSection = this.this$0;
            int i = WatermarkCameraSection.a1;
            Resources resources = watermarkCameraSection.g;
            return Integer.valueOf(resources != null ? resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_camera_title_margin_horizontal_large) : 0);
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<Integer> {
        final /* synthetic */ WatermarkCameraSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(WatermarkCameraSection watermarkCameraSection) {
            super(0);
            this.this$0 = watermarkCameraSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            WatermarkCameraSection watermarkCameraSection = this.this$0;
            int i = WatermarkCameraSection.a1;
            Resources resources = watermarkCameraSection.g;
            return Integer.valueOf(resources != null ? resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_camera_title_margin_horizontal_medium) : 0);
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class p extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f15071a;

        public p(View view) {
            this.f15071a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            View view = this.f15071a;
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class q extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f15072a;

        public q(View view) {
            this.f15072a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            View view = this.f15072a;
            view.setVisibility(4);
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onUiConfigChanged]: change config";
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<Integer> {
        final /* synthetic */ WatermarkCameraSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(WatermarkCameraSection watermarkCameraSection) {
            super(0);
            this.this$0 = watermarkCameraSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            WatermarkCameraSection watermarkCameraSection = this.this$0;
            int i = WatermarkCameraSection.a1;
            Resources resources = watermarkCameraSection.g;
            return Integer.valueOf(resources != null ? resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_camera_title_margin_horizontal) : 0);
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class t implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CameraListNestedScrollView f15073a;
        public final /* synthetic */ EditorLinearListView b;
        public final /* synthetic */ WatermarkCameraSection c;

        public t(CameraListNestedScrollView cameraListNestedScrollView, CameraNestedRecyclerView cameraNestedRecyclerView, WatermarkCameraSection watermarkCameraSection) {
            this.f15073a = cameraListNestedScrollView;
            this.b = cameraNestedRecyclerView;
            this.c = watermarkCameraSection;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            boolean z;
            CameraListNestedScrollView cameraListNestedScrollView = this.f15073a;
            cameraListNestedScrollView.getViewTreeObserver().removeOnPreDrawListener(this);
            int[] iArr = new int[2];
            cameraListNestedScrollView.getLocationOnScreen(iArr);
            int i = iArr[1];
            int height = cameraListNestedScrollView.getHeight() + i;
            int[] iArr2 = new int[2];
            EditorLinearListView editorLinearListView = this.b;
            editorLinearListView.getLocationOnScreen(iArr2);
            int i2 = iArr2[1];
            int height2 = editorLinearListView.getHeight() + i2;
            if (i2 < i || height2 > height) {
                WatermarkCameraSection watermarkCameraSection = this.c;
                if (editorLinearListView == watermarkCameraSection.V || editorLinearListView == watermarkCameraSection.X || editorLinearListView == watermarkCameraSection.Z || editorLinearListView == watermarkCameraSection.b0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ViewParent parent = editorLinearListView.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) parent;
                    ViewParent parent2 = viewGroup.getParent();
                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                    cameraListNestedScrollView.smoothScrollTo(0, viewGroup.getTop() + ((ViewGroup) parent2).getTop());
                } else {
                    ViewParent parent3 = editorLinearListView.getParent();
                    Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type android.view.ViewGroup");
                    cameraListNestedScrollView.smoothScrollTo(0, ((ViewGroup) parent3).getTop());
                }
            }
            return true;
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function1<Pair<? extends Boolean, ? extends Boolean>, Unit> {
        final /* synthetic */ WatermarkCameraSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(WatermarkCameraSection watermarkCameraSection) {
            super(1);
            this.this$0 = watermarkCameraSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Boolean, ? extends Boolean> pair) {
            invoke((Pair<Boolean, Boolean>) pair);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
            if (r3.isChecked() == true) goto L_0x001f;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(kotlin.Pair<java.lang.Boolean, java.lang.Boolean> r3) {
            /*
                r2 = this;
                java.lang.String r0 = "it"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection r3 = r2.this$0
                int r0 = com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection.a1
                boolean r3 = r3.O0()
                if (r3 == 0) goto L_0x0029
                com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection r3 = r2.this$0
                com.coui.appcompat.chip.COUIChip r3 = r3.r
                r0 = 0
                if (r3 == 0) goto L_0x001e
                boolean r3 = r3.isChecked()
                r1 = 1
                if (r3 != r1) goto L_0x001e
                goto L_0x001f
            L_0x001e:
                r1 = r0
            L_0x001f:
                if (r1 == 0) goto L_0x0029
                com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection r2 = r2.this$0
                r2.L0()
                r2.S0(r0)
            L_0x0029:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection.u.invoke(kotlin.Pair):void");
        }
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class w extends Lambda implements Function0<Float> {
        final /* synthetic */ WatermarkCameraSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(WatermarkCameraSection watermarkCameraSection) {
            super(0);
            this.this$0 = watermarkCameraSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            WatermarkCameraSection watermarkCameraSection = this.this$0;
            int i = WatermarkCameraSection.a1;
            Resources resources = watermarkCameraSection.g;
            return Float.valueOf(resources != null ? resources.getFloat(R$dimen.photo_editor_xpan_watermark_camera_desc_letter_spacing) : 0.5f);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkCameraSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public static WatermarkMasterStyleAdapter J0(WatermarkCameraSection watermarkCameraSection, int i2, boolean z, boolean z2, int i3) {
        gmd<List<pzn>> gmd;
        List<pzn> a2;
        if ((i3 & 2) != 0) {
            z = false;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        if (watermarkCameraSection.h == null || (gmd = watermarkCameraSection.z0) == null || (a2 = gmd.a(Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2))) == null) {
            return null;
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = new WatermarkMasterStyleAdapter(watermarkCameraSection.h, R$layout.picture3d_editor_watermark_camera_style_list_item_layout, 17170445, a2, null, true, Integer.valueOf(R$layout.picture3d_editor_watermark_camera_style_list_xpan_item_layout), 16);
        l lVar = watermarkCameraSection.Y0;
        Intrinsics.checkNotNullParameter(lVar, "listener");
        watermarkMasterStyleAdapter.t = lVar;
        watermarkMasterStyleAdapter.l = false;
        watermarkMasterStyleAdapter.f = new a();
        watermarkMasterStyleAdapter.f13607a = true;
        return watermarkMasterStyleAdapter;
    }

    public static /* synthetic */ void U0(WatermarkCameraSection watermarkCameraSection, String str, boolean z, boolean z2, int i2) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        watermarkCameraSection.T0(str, z, z2, false);
    }

    public static void Z0(int i2, View view) {
        ViewGroup.LayoutParams layoutParams;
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
            marginLayoutParams.rightMargin = i2;
            marginLayoutParams.leftMargin = i2;
        }
    }

    public final void A0() {
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = this.P;
        if (watermarkMasterStyleAdapter != null) {
            watermarkMasterStyleAdapter.B();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter2 = this.P;
        if (watermarkMasterStyleAdapter2 != null) {
            watermarkMasterStyleAdapter2.notifyDataSetChanged();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter3 = this.S;
        if (watermarkMasterStyleAdapter3 != null) {
            watermarkMasterStyleAdapter3.B();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter4 = this.S;
        if (watermarkMasterStyleAdapter4 != null) {
            watermarkMasterStyleAdapter4.notifyDataSetChanged();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter5 = this.W;
        if (watermarkMasterStyleAdapter5 != null) {
            watermarkMasterStyleAdapter5.B();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter6 = this.W;
        if (watermarkMasterStyleAdapter6 != null) {
            watermarkMasterStyleAdapter6.notifyDataSetChanged();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter7 = this.Y;
        if (watermarkMasterStyleAdapter7 != null) {
            watermarkMasterStyleAdapter7.B();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter8 = this.Y;
        if (watermarkMasterStyleAdapter8 != null) {
            watermarkMasterStyleAdapter8.notifyDataSetChanged();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter9 = this.a0;
        if (watermarkMasterStyleAdapter9 != null) {
            watermarkMasterStyleAdapter9.B();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter10 = this.a0;
        if (watermarkMasterStyleAdapter10 != null) {
            watermarkMasterStyleAdapter10.notifyDataSetChanged();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter11 = this.c0;
        if (watermarkMasterStyleAdapter11 != null) {
            watermarkMasterStyleAdapter11.B();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter12 = this.c0;
        if (watermarkMasterStyleAdapter12 != null) {
            watermarkMasterStyleAdapter12.notifyDataSetChanged();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter13 = this.e0;
        if (watermarkMasterStyleAdapter13 != null) {
            watermarkMasterStyleAdapter13.B();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter14 = this.e0;
        if (watermarkMasterStyleAdapter14 != null) {
            watermarkMasterStyleAdapter14.notifyDataSetChanged();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter15 = this.g0;
        if (watermarkMasterStyleAdapter15 != null) {
            watermarkMasterStyleAdapter15.B();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter16 = this.g0;
        if (watermarkMasterStyleAdapter16 != null) {
            watermarkMasterStyleAdapter16.notifyDataSetChanged();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter17 = this.i0;
        if (watermarkMasterStyleAdapter17 != null) {
            watermarkMasterStyleAdapter17.B();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter18 = this.i0;
        if (watermarkMasterStyleAdapter18 != null) {
            watermarkMasterStyleAdapter18.notifyDataSetChanged();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter19 = this.k0;
        if (watermarkMasterStyleAdapter19 != null) {
            watermarkMasterStyleAdapter19.B();
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter20 = this.k0;
        if (watermarkMasterStyleAdapter20 != null) {
            watermarkMasterStyleAdapter20.notifyDataSetChanged();
        }
        Iterator it = this.l0.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            WatermarkMasterStyleAdapter watermarkMasterStyleAdapter21 = (WatermarkMasterStyleAdapter) pair.getSecond();
            if (watermarkMasterStyleAdapter21 != null) {
                watermarkMasterStyleAdapter21.B();
            }
            WatermarkMasterStyleAdapter watermarkMasterStyleAdapter22 = (WatermarkMasterStyleAdapter) pair.getSecond();
            if (watermarkMasterStyleAdapter22 != null) {
                watermarkMasterStyleAdapter22.notifyDataSetChanged();
            }
        }
        this.v0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    public final void B0() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        kg8.b("WatermarkCameraSection", 3, "MasterStyleDebug:[closeCameraSection] back pressed");
        this.R0 = true;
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
            autoCloseable = galleryApplication.a(fqa.class);
        } else {
            autoCloseable = th;
        }
        fqa fqa = (fqa) autoCloseable;
        if (fqa != null) {
            try {
                fqa.clearCache();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(fqa, th);
                }
            }
        }
        gmd<Unit> gmd = this.y0;
        if (gmd != null) {
            gmd.a(new pun(WatermarkMasterUiBeanId.WATERMARK_CAMERA_FINISH, null, 0, 0, null, null, null, null, false, 1073741822));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return a1;
    }

    public final void C0() {
        boolean z;
        vpa vpa = this.j;
        Boolean bool = (Boolean) han.b(vpa, "WatermarkMasterVM/IsSendingData");
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        if (z) {
            han.m(vpa, "WatermarkMasterVM/IsSendingData", true, new xon(this, new f(this)));
        } else {
            B0();
        }
    }

    public final int D0(AppUiResponder.b bVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        AppUiResponder.c<Boolean> cVar;
        AppUiResponder.c<Boolean> cVar2;
        boolean t2 = kw6.t(bVar);
        Context context = this.h;
        if (context != null) {
            z = ogj.o(context);
        } else {
            z = false;
        }
        if (context != null) {
            z2 = ogj.i(context);
        } else {
            z2 = false;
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
            return 0;
        }
        if (z2) {
            return 2;
        }
        if (z) {
            return 1;
        }
        if (t2) {
            return 3;
        }
        return 0;
    }

    public final WatermarkCameraSection$horizontalMarginItemDecoration$2.AnonymousClass1 E0() {
        return (WatermarkCameraSection$horizontalMarginItemDecoration$2.AnonymousClass1) this.H.getValue();
    }

    public final int F0() {
        return ((Number) this.E.getValue()).intValue();
    }

    public final int G0() {
        return ((Number) this.D.getValue()).intValue();
    }

    public final int H0() {
        return ((Number) this.C.getValue()).intValue();
    }

    public final int I0() {
        return ((Number) this.B.getValue()).intValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0145, code lost:
        if (r1 != false) goto L_0x0149;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0162, code lost:
        if (r2 != false) goto L_0x0166;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004e, code lost:
        if (r1 != false) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x006d, code lost:
        if (r1 != false) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x008c, code lost:
        if (r1 != false) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00ab, code lost:
        if (r1 != false) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00ca, code lost:
        if (r1 != false) goto L_0x00ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00e9, code lost:
        if (r1 != false) goto L_0x00ed;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0108, code lost:
        if (r1 != false) goto L_0x010c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0127, code lost:
        if (r1 != false) goto L_0x012b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterStyleAdapter K0(java.lang.String r8) {
        /*
        // Method dump skipped, instructions count: 363
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection.K0(java.lang.String):com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterStyleAdapter");
    }

    public final void L0() {
        CameraNestedRecyclerView cameraNestedRecyclerView;
        Object[] objArr;
        AppUiResponder.ScreenMode screenMode;
        Object[] objArr2;
        Object[] objArr3;
        float f2;
        CameraNestedRecyclerView cameraNestedRecyclerView2;
        AppUiResponder.c<AppUiResponder.ScreenMode> cVar;
        AppUiResponder.c<Integer> cVar2;
        ConstraintLayout constraintLayout = this.q;
        if (constraintLayout != null) {
            LinearLayout linearLayout = (LinearLayout) constraintLayout.findViewById(R$id.camera_hassel_style_layout);
            ConstraintLayout constraintLayout2 = this.q;
            LinearLayout linearLayout2 = null;
            TextView textView = null;
            if (constraintLayout2 != null) {
                cameraNestedRecyclerView = (CameraNestedRecyclerView) constraintLayout2.findViewById(R$id.camera_hassel_style_list);
            } else {
                cameraNestedRecyclerView = null;
            }
            this.O = cameraNestedRecyclerView;
            if (cameraNestedRecyclerView != null) {
                Context context = constraintLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                cameraNestedRecyclerView.setLayoutManager(new GalleryLinearLayoutManager(context, 0, false));
            }
            CameraNestedRecyclerView cameraNestedRecyclerView3 = this.O;
            if (cameraNestedRecyclerView3 != null) {
                cameraNestedRecyclerView3.removeItemDecoration(E0());
                cameraNestedRecyclerView3.addItemDecoration(E0());
            }
            AppUiResponder.b bVar = this.x0;
            boolean z = true;
            if (bVar == null || (cVar2 = bVar.e) == null || cVar2.f14056a.intValue() != 2) {
                objArr = null;
            } else {
                objArr = 1;
            }
            AppUiResponder.b bVar2 = this.x0;
            if (bVar2 == null || (cVar = bVar2.g) == null) {
                screenMode = null;
            } else {
                screenMode = cVar.f14056a;
            }
            if (screenMode == AppUiResponder.ScreenMode.SMALL) {
                objArr2 = 1;
            } else {
                objArr2 = null;
            }
            if (objArr == null || objArr2 == null) {
                objArr3 = null;
            } else {
                objArr3 = 1;
            }
            int i2 = R$string.picture_editor_text_watermark_master_hasselblad;
            if (!P0().getFirst().booleanValue() || objArr3 == null) {
                z = false;
            }
            WatermarkMasterStyleAdapter J0 = J0(this, i2, false, z, 2);
            this.P = J0;
            CameraNestedRecyclerView cameraNestedRecyclerView4 = this.O;
            if (cameraNestedRecyclerView4 != null) {
                cameraNestedRecyclerView4.setAdapter(J0);
            }
            if (!P0().getFirst().booleanValue() || objArr3 != null) {
                ConstraintLayout constraintLayout3 = this.q;
                if (constraintLayout3 != null) {
                    linearLayout2 = (LinearLayout) constraintLayout3.findViewById(R$id.camera_hassel_xpan_style_layout);
                }
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout4 = this.q;
            if (constraintLayout4 != null) {
                LinearLayout linearLayout3 = (LinearLayout) constraintLayout4.findViewById(R$id.camera_hassel_xpan_style_layout);
                this.Q = linearLayout3;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(0);
                }
                ConstraintLayout constraintLayout5 = this.q;
                if (constraintLayout5 != null) {
                    cameraNestedRecyclerView2 = (CameraNestedRecyclerView) constraintLayout5.findViewById(R$id.camera_hassel_xpan_style_list);
                } else {
                    cameraNestedRecyclerView2 = null;
                }
                this.R = cameraNestedRecyclerView2;
                if (cameraNestedRecyclerView2 != null) {
                    Context context2 = constraintLayout4.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    cameraNestedRecyclerView2.setLayoutManager(new GalleryLinearLayoutManager(context2, 0, false));
                }
                WatermarkMasterStyleAdapter J02 = J0(this, R$id.picture3d_editor_id_watermark_master_hassel_xpan, false, false, 6);
                this.S = J02;
                CameraNestedRecyclerView cameraNestedRecyclerView5 = this.R;
                if (cameraNestedRecyclerView5 != null) {
                    cameraNestedRecyclerView5.setAdapter(J02);
                }
                ConstraintLayout constraintLayout6 = this.q;
                if (constraintLayout6 != null) {
                    textView = (TextView) constraintLayout6.findViewById(R$id.camera_hassel_xpan_desc_tv);
                }
                this.T = textView;
            }
            Context context3 = this.h;
            if (context3 != null) {
                boolean f3 = xxb.f(context3);
                Lazy lazy = this.U;
                if (f3 || xxb.e(context3)) {
                    f2 = ((Number) lazy.getValue()).floatValue();
                } else {
                    f2 = ((Number) lazy.getValue()).floatValue() * 0.5f;
                }
                kg8.c("WatermarkCameraSection", 3, new won(f2));
                TextView textView2 = this.T;
                if (textView2 != null) {
                    textView2.setLetterSpacing(f2);
                }
            }
        }
    }

    public final void M0(pun pun) {
        List<pzn> list;
        boolean z;
        boolean z2;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter;
        gmd<List<pzn>> gmd;
        List<pzn> a2;
        List<r0o> list2 = pun.k;
        if (!(list2 == null || (list = pun.l) == null)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                String str = ((pzn) obj).g;
                Object obj2 = linkedHashMap.get(str);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap.put(str, obj2);
                }
                ((List) obj2).add(obj);
            }
            ArrayList arrayList = this.m0;
            arrayList.clear();
            Iterator<r0o> it = list2.iterator();
            while (true) {
                boolean z3 = false;
                z = true;
                jh2 jh2 = null;
                if (!it.hasNext()) {
                    break;
                }
                r0o next = it.next();
                jh2 jh22 = next.d;
                if (jh22 != null) {
                    if (jh22.c.length() > 0) {
                        z3 = true;
                    }
                    if (z3) {
                        jh2 = jh22;
                    }
                    if (jh2 != null) {
                        String str2 = jh2.c;
                        List list3 = (List) linkedHashMap.get(str2);
                        if (list3 != null) {
                            arrayList.add(new q0o(str2, jh2.f5895a, next.c, list3));
                        }
                    }
                }
            }
            ConstraintLayout constraintLayout = this.q;
            if (constraintLayout != null) {
                this.n0 = (LinearLayout) constraintLayout.findViewById(R$id.sv_style_list_container);
                z0();
                if (arrayList.isEmpty()) {
                    W0(false);
                    a1();
                }
                W0(true);
                List<q0o> asReversedMutable = CollectionsKt.asReversedMutable(arrayList);
                han.d(this.j, "WatermarkMasterVM/LoadRestrictStyleList", new Object[0]);
                int i3 = 0;
                for (q0o q0o : asReversedMutable) {
                    int i4 = i3 + 1;
                    Context context = constraintLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    WatermarkCameraSection$horizontalMarginItemDecoration$2.AnonymousClass1 E0 = E0();
                    if (i3 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    View inflate = LayoutInflater.from(context).inflate(R$layout.picture3d_editor_watermark_camera_restrict_item, (ViewGroup) null, false);
                    if (z2) {
                        inflate.setPadding(inflate.getPaddingLeft(), inflate.getPaddingTop(), inflate.getPaddingRight(), 0);
                    }
                    TextView textView = (TextView) inflate.findViewById(R$id.camera_restrict_item_style_title);
                    int i5 = R$id.camera_restrict_item_style_list;
                    CameraNestedRecyclerView cameraNestedRecyclerView = (CameraNestedRecyclerView) inflate.findViewById(i5);
                    cameraNestedRecyclerView.setLayoutManager(new GalleryLinearLayoutManager(context, 0, false));
                    cameraNestedRecyclerView.removeItemDecoration(E0);
                    cameraNestedRecyclerView.addItemDecoration(E0);
                    CharSequence charSequence = q0o.c;
                    if (charSequence == null) {
                        charSequence = context.getText(R$string.picture_editor_text_watermark_master_restrict);
                    }
                    textView.setText(charSequence);
                    int D0 = D0(this.w0);
                    if (D0 == 1) {
                        i2 = H0();
                    } else if (D0 == 2) {
                        i2 = G0();
                    } else if (D0 != 3) {
                        i2 = I0();
                    } else {
                        i2 = F0();
                    }
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = null;
                    }
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMarginStart(i2);
                        marginLayoutParams.setMarginEnd(i2);
                        marginLayoutParams2 = marginLayoutParams;
                    } else {
                        marginLayoutParams2 = textView.getLayoutParams();
                    }
                    textView.setLayoutParams(marginLayoutParams2);
                    Intrinsics.checkNotNull(inflate);
                    CameraNestedRecyclerView cameraNestedRecyclerView2 = (CameraNestedRecyclerView) inflate.findViewById(i5);
                    int i6 = R$string.picture_editor_text_watermark_master_restrict;
                    Context context2 = this.h;
                    String str3 = q0o.f8772a;
                    if (context2 == null || (gmd = this.z0) == null || (a2 = gmd.a(Integer.valueOf(i6), Boolean.FALSE)) == null) {
                        watermarkMasterStyleAdapter = null;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : a2) {
                            if (Intrinsics.areEqual(((pzn) obj3).g, str3)) {
                                arrayList2.add(obj3);
                            }
                        }
                        watermarkMasterStyleAdapter = new WatermarkMasterStyleAdapter(this.h, R$layout.picture3d_editor_watermark_camera_style_list_item_layout, 17170445, CollectionsKt.toMutableList((Collection) arrayList2), null, true, null, 80);
                        l lVar = this.Y0;
                        Intrinsics.checkNotNullParameter(lVar, "listener");
                        watermarkMasterStyleAdapter.t = lVar;
                        watermarkMasterStyleAdapter.l = false;
                        watermarkMasterStyleAdapter.f = new a();
                        watermarkMasterStyleAdapter.f13607a = true;
                    }
                    this.l0.add(new Pair(str3, watermarkMasterStyleAdapter));
                    cameraNestedRecyclerView2.setAdapter(watermarkMasterStyleAdapter);
                    ArrayList arrayList3 = this.p0;
                    Intrinsics.checkNotNull(cameraNestedRecyclerView2);
                    arrayList3.add(cameraNestedRecyclerView2);
                    LinearLayout linearLayout = this.n0;
                    if (linearLayout != null) {
                        linearLayout.addView(inflate, 1);
                    }
                    this.o0.add(inflate);
                    i3 = i4;
                }
            }
            String str4 = this.r0;
            if (str4 == null) {
                str4 = this.t0;
            }
            if (str4 != null) {
                U0(this, str4, !this.w, false, 8);
            }
            COUIChip cOUIChip = this.s;
            if (cOUIChip == null || !cOUIChip.isChecked()) {
                z = false;
            }
            if (z) {
                X0(false);
            }
            a1();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.pv0
    public final void N(tpe.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "func");
        AnimatorSet animatorSet = this.G0;
        if (animatorSet != null) {
            animatorSet.addListener(new yon(cVar));
        }
    }

    public final void N0() {
        ConstraintLayout constraintLayout;
        Context context;
        Context context2;
        ViewGroup viewGroup = this.e;
        ConstraintLayout constraintLayout2 = null;
        r1 = null;
        Resources.Theme theme = null;
        r1 = null;
        Resources.Theme theme2 = null;
        constraintLayout2 = null;
        if (!(viewGroup == null || (constraintLayout = (ConstraintLayout) viewGroup.findViewById(R$id.camera_layout)) == null)) {
            ((ImageView) constraintLayout.findViewById(R$id.watermark_camera_back_btn)).setOnClickListener(this.S0);
            this.x = (TextView) constraintLayout.findViewById(R$id.watermark_camera_switch_tv);
            COUIChipGroup cOUIChipGroup = (COUIChipGroup) constraintLayout.findViewById(R$id.camera_chip_group);
            this.t = cOUIChipGroup;
            if (cOUIChipGroup != null) {
                cOUIChipGroup.setOnCheckedStateChangeListener(this.Z0);
            }
            COUIChip cOUIChip = (COUIChip) constraintLayout.findViewById(R$id.watermark_camera_pic_chip);
            cOUIChip.setOnClickListener(new e84(this, 2));
            this.r = cOUIChip;
            COUIChip cOUIChip2 = (COUIChip) constraintLayout.findViewById(R$id.watermark_camera_video_chip);
            cOUIChip2.setOnClickListener(new f84(this, 2));
            this.s = cOUIChip2;
            COUISwitch cOUISwitch = (COUISwitch) constraintLayout.findViewById(R$id.watermark_camera_switch);
            cOUISwitch.setOnCheckedChangeListener(new b());
            this.u = cOUISwitch;
            if (!O0()) {
                COUISwitch cOUISwitch2 = this.u;
                if (!(cOUISwitch2 == null || (context2 = cOUISwitch2.getContext()) == null)) {
                    theme = context2.getTheme();
                }
                if (theme != null) {
                    theme.applyStyle(R$style.WatermarkCameraSwitchThemeNoHassel, true);
                }
            } else {
                COUISwitch cOUISwitch3 = this.u;
                if (!(cOUISwitch3 == null || (context = cOUISwitch3.getContext()) == null)) {
                    theme2 = context.getTheme();
                }
                if (theme2 != null) {
                    theme2.applyStyle(R$style.WatermarkCameraSwitchTheme, true);
                }
            }
            COUISwitch cOUISwitch4 = this.u;
            if (cOUISwitch4 != null) {
                cOUISwitch4.refresh();
            }
            View findViewById = constraintLayout.findViewById(R$id.watermark_camera_type_list_mask);
            findViewById.setOnClickListener(new ton());
            this.y = findViewById;
            CameraListNestedScrollView cameraListNestedScrollView = (CameraListNestedScrollView) constraintLayout.findViewById(R$id.sv_style_list);
            this.z = cameraListNestedScrollView;
            if (cameraListNestedScrollView != null) {
                cameraListNestedScrollView.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.uon
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        int i2 = WatermarkCameraSection.a1;
                        WatermarkCameraSection watermarkCameraSection = WatermarkCameraSection.this;
                        Intrinsics.checkNotNullParameter(watermarkCameraSection, "this$0");
                        if (motionEvent.getAction() != 0) {
                            return false;
                        }
                        kg8.c("WatermarkCameraSection", 3, WatermarkCameraSection.i.INSTANCE);
                        CameraListNestedScrollView cameraListNestedScrollView2 = watermarkCameraSection.z;
                        if (cameraListNestedScrollView2 != null) {
                            cameraListNestedScrollView2.setOnTouchListener(null);
                        }
                        watermarkCameraSection.w = true;
                        return false;
                    }
                });
            }
            ImageView imageView = (ImageView) constraintLayout.findViewById(R$id.title_right_icon);
            if (((Boolean) this.W0.getValue()).booleanValue()) {
                imageView.setVisibility(8);
            }
            imageView.setOnClickListener(new zn1(1, this, imageView));
            constraintLayout2 = constraintLayout;
        }
        this.q = constraintLayout2;
        gmd<Unit> gmd = this.y0;
        if (gmd != null) {
            gmd.a(new pun(WatermarkMasterUiBeanId.INIT_DATA, null, 0, 0, null, null, null, null, false, 1073741822));
        }
    }

    public final boolean O0() {
        return ((Boolean) this.T0.getValue()).booleanValue();
    }

    public final Pair<Boolean, Boolean> P0() {
        Pair<Boolean, Boolean> pair = (Pair) han.b(this.j, "WatermarkMasterVM/ShowHasselXpanStyle");
        if (pair == null) {
            return new Pair<>(Boolean.FALSE, Boolean.TRUE);
        }
        return pair;
    }

    public final void Q0(boolean z) {
        gmd<Unit> gmd = this.y0;
        if (gmd != null) {
            gmd.a(new pun(WatermarkMasterUiBeanId.BROADCAST_CURRENT_SELECTED_STYLE, null, 0, 0, this.r0, null, this.s0, null, z, 536330238));
        }
    }

    public final void R0(String str) {
        if (bi8.e()) {
            w8k.a("MasterStyleDebug:[notifyStyleSelected] styleId:", str, "WatermarkCameraSection", 3);
        }
        gmd<Unit> gmd = this.y0;
        if (gmd != null) {
            gmd.a(new pun(WatermarkMasterUiBeanId.ON_WATERMARK_STYLE_SELECTED, null, 0, 0, str, null, null, null, false, 1073725438));
        }
    }

    public final void S0(boolean z) {
        String str;
        String str2;
        if (z) {
            str = "last_save_camera_video_style_key";
        } else {
            str = "last_save_camera_style_key";
        }
        WatermarkStyleUserConfig c2 = tzn.h.a().c(str, true);
        if (c2 != null) {
            str2 = c2.getStyleId();
        } else {
            str2 = null;
        }
        Pair<Boolean, String> y0 = y0(str2);
        boolean booleanValue = y0.component1().booleanValue();
        String component2 = y0.component2();
        if (component2 != null) {
            if (z) {
                this.u0 = component2;
            } else {
                this.t0 = component2;
            }
            han.e(this.j, "WatermarkMasterVM/UpdateOperatorByStyleId", component2);
            U0(this, component2, true, booleanValue, 8);
        }
    }

    public final void T0(String str, boolean z, boolean z2, boolean z3) {
        RecyclerView.Adapter adapter;
        RecyclerView.Adapter adapter2;
        RecyclerView.Adapter adapter3;
        RecyclerView.Adapter adapter4;
        RecyclerView.Adapter adapter5;
        RecyclerView.Adapter adapter6;
        RecyclerView.Adapter adapter7;
        RecyclerView.Adapter adapter8;
        RecyclerView.Adapter adapter9;
        CameraNestedRecyclerView cameraNestedRecyclerView;
        CameraNestedRecyclerView cameraNestedRecyclerView2;
        WatermarkMasterStyleAdapter K0 = K0(str);
        if (K0 != null) {
            K0.U(str);
            if (z) {
                Iterator it = this.p0.iterator();
                while (true) {
                    if (it.hasNext()) {
                        cameraNestedRecyclerView = (CameraNestedRecyclerView) it.next();
                        if (cameraNestedRecyclerView.getAdapter() == K0) {
                            break;
                        }
                    } else {
                        CameraNestedRecyclerView cameraNestedRecyclerView3 = this.O;
                        if (cameraNestedRecyclerView3 != null) {
                            adapter = cameraNestedRecyclerView3.getAdapter();
                        } else {
                            adapter = null;
                        }
                        if (adapter == K0) {
                            cameraNestedRecyclerView2 = this.O;
                        } else {
                            CameraNestedRecyclerView cameraNestedRecyclerView4 = this.V;
                            if (cameraNestedRecyclerView4 != null) {
                                adapter2 = cameraNestedRecyclerView4.getAdapter();
                            } else {
                                adapter2 = null;
                            }
                            if (adapter2 == K0) {
                                cameraNestedRecyclerView2 = this.V;
                            } else {
                                CameraNestedRecyclerView cameraNestedRecyclerView5 = this.X;
                                if (cameraNestedRecyclerView5 != null) {
                                    adapter3 = cameraNestedRecyclerView5.getAdapter();
                                } else {
                                    adapter3 = null;
                                }
                                if (adapter3 == K0) {
                                    cameraNestedRecyclerView2 = this.X;
                                } else {
                                    CameraNestedRecyclerView cameraNestedRecyclerView6 = this.Z;
                                    if (cameraNestedRecyclerView6 != null) {
                                        adapter4 = cameraNestedRecyclerView6.getAdapter();
                                    } else {
                                        adapter4 = null;
                                    }
                                    if (adapter4 == K0) {
                                        cameraNestedRecyclerView2 = this.Z;
                                    } else {
                                        CameraNestedRecyclerView cameraNestedRecyclerView7 = this.b0;
                                        if (cameraNestedRecyclerView7 != null) {
                                            adapter5 = cameraNestedRecyclerView7.getAdapter();
                                        } else {
                                            adapter5 = null;
                                        }
                                        if (adapter5 == K0) {
                                            cameraNestedRecyclerView2 = this.b0;
                                        } else {
                                            CameraNestedRecyclerView cameraNestedRecyclerView8 = this.d0;
                                            if (cameraNestedRecyclerView8 != null) {
                                                adapter6 = cameraNestedRecyclerView8.getAdapter();
                                            } else {
                                                adapter6 = null;
                                            }
                                            if (adapter6 == K0) {
                                                cameraNestedRecyclerView2 = this.d0;
                                            } else {
                                                CameraNestedRecyclerView cameraNestedRecyclerView9 = this.f0;
                                                if (cameraNestedRecyclerView9 != null) {
                                                    adapter7 = cameraNestedRecyclerView9.getAdapter();
                                                } else {
                                                    adapter7 = null;
                                                }
                                                if (adapter7 == K0) {
                                                    cameraNestedRecyclerView2 = this.f0;
                                                } else {
                                                    CameraNestedRecyclerView cameraNestedRecyclerView10 = this.h0;
                                                    if (cameraNestedRecyclerView10 != null) {
                                                        adapter8 = cameraNestedRecyclerView10.getAdapter();
                                                    } else {
                                                        adapter8 = null;
                                                    }
                                                    if (adapter8 == K0) {
                                                        cameraNestedRecyclerView2 = this.h0;
                                                    } else {
                                                        CameraNestedRecyclerView cameraNestedRecyclerView11 = this.j0;
                                                        if (cameraNestedRecyclerView11 != null) {
                                                            adapter9 = cameraNestedRecyclerView11.getAdapter();
                                                        } else {
                                                            adapter9 = null;
                                                        }
                                                        if (adapter9 == K0) {
                                                            cameraNestedRecyclerView2 = this.j0;
                                                        } else {
                                                            cameraNestedRecyclerView = null;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        cameraNestedRecyclerView = cameraNestedRecyclerView2;
                    }
                }
                if (cameraNestedRecyclerView != null) {
                    cameraNestedRecyclerView.scrollToPosition(K0.F());
                    CameraListNestedScrollView cameraListNestedScrollView = this.z;
                    if (cameraListNestedScrollView != null) {
                        cameraListNestedScrollView.getViewTreeObserver().addOnPreDrawListener(new t(cameraListNestedScrollView, cameraNestedRecyclerView, this));
                    }
                }
            }
        }
        this.v0 = null;
        if (z2) {
            Q0(z3);
        }
    }

    public final void V0() {
        COUICardView cOUICardView;
        ImageView imageView;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        LinearLayout linearLayout;
        TextView textView8;
        ViewGroup.LayoutParams layoutParams;
        AppUiResponder.c<Integer> cVar;
        int i2;
        ViewGroup.LayoutParams layoutParams2;
        AppUiResponder.c<Integer> cVar2;
        ViewGroup.LayoutParams layoutParams3;
        AppUiResponder.c<Integer> cVar3;
        ConstraintLayout constraintLayout = this.q;
        ViewGroup.LayoutParams layoutParams4 = null;
        if (constraintLayout != null) {
            cOUICardView = (COUICardView) constraintLayout.findViewById(R$id.watermark_camera_switch_card_view);
        } else {
            cOUICardView = null;
        }
        this.H0 = cOUICardView;
        ConstraintLayout constraintLayout2 = this.q;
        if (constraintLayout2 != null) {
            imageView = (ImageView) constraintLayout2.findViewById(R$id.camera_style_item_title_image);
        } else {
            imageView = null;
        }
        this.I0 = imageView;
        ConstraintLayout constraintLayout3 = this.q;
        if (constraintLayout3 != null) {
            textView = (TextView) constraintLayout3.findViewById(R$id.camera_frame_style_title);
        } else {
            textView = null;
        }
        this.J0 = textView;
        ConstraintLayout constraintLayout4 = this.q;
        if (constraintLayout4 != null) {
            textView2 = (TextView) constraintLayout4.findViewById(R$id.camera_series_master_sign_title);
        } else {
            textView2 = null;
        }
        this.K0 = textView2;
        ConstraintLayout constraintLayout5 = this.q;
        if (constraintLayout5 != null) {
            textView3 = (TextView) constraintLayout5.findViewById(R$id.camera_series_retro_camera_title);
        } else {
            textView3 = null;
        }
        this.L0 = textView3;
        ConstraintLayout constraintLayout6 = this.q;
        if (constraintLayout6 != null) {
            textView4 = (TextView) constraintLayout6.findViewById(R$id.camera_series_film_title);
        } else {
            textView4 = null;
        }
        this.M0 = textView4;
        ConstraintLayout constraintLayout7 = this.q;
        if (constraintLayout7 != null) {
            textView5 = (TextView) constraintLayout7.findViewById(R$id.camera_series_brand_title);
        } else {
            textView5 = null;
        }
        this.N0 = textView5;
        ConstraintLayout constraintLayout8 = this.q;
        if (constraintLayout8 != null) {
            textView6 = (TextView) constraintLayout8.findViewById(R$id.camera_text_style_title);
        } else {
            textView6 = null;
        }
        this.O0 = textView6;
        ConstraintLayout constraintLayout9 = this.q;
        if (constraintLayout9 != null) {
            textView7 = (TextView) constraintLayout9.findViewById(R$id.camera_restrict_style_title);
        } else {
            textView7 = null;
        }
        this.P0 = textView7;
        ConstraintLayout constraintLayout10 = this.q;
        if (constraintLayout10 != null) {
            linearLayout = (LinearLayout) constraintLayout10.findViewById(R$id.camera_hassel_xpan_style_layout);
        } else {
            linearLayout = null;
        }
        this.Q = linearLayout;
        ConstraintLayout constraintLayout11 = this.q;
        if (constraintLayout11 != null) {
            textView8 = (TextView) constraintLayout11.findViewById(R$id.camera_restrict_style_group_title);
        } else {
            textView8 = null;
        }
        this.Q0 = textView8;
        int D0 = D0(this.w0);
        int i3 = 0;
        if (D0 == 1) {
            AppUiResponder.b bVar = this.w0;
            if (!(bVar == null || (cVar = bVar.f14055a) == null)) {
                i3 = cVar.f14056a.intValue();
            }
            COUICardView cOUICardView2 = this.H0;
            if (cOUICardView2 != null) {
                layoutParams = cOUICardView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.width = -1;
            }
            CameraListNestedScrollView cameraListNestedScrollView = this.z;
            if (cameraListNestedScrollView != null) {
                layoutParams4 = cameraListNestedScrollView.getLayoutParams();
            }
            if (layoutParams4 != null) {
                layoutParams4.width = i3;
            }
            Z0(H0(), this.H0);
            Z0(H0(), this.I0);
            Z0(H0(), this.J0);
            Z0(H0(), this.K0);
            Z0(H0(), this.L0);
            Z0(H0(), this.M0);
            Z0(H0(), this.N0);
            Z0(H0(), this.O0);
            Z0(H0(), this.P0);
            Z0(H0(), this.Q);
            Z0(H0(), this.Q0);
        } else if (D0 == 2) {
            Z0(G0(), this.H0);
            Z0(G0(), this.I0);
            Z0(G0(), this.J0);
            Z0(G0(), this.K0);
            Z0(G0(), this.L0);
            Z0(G0(), this.M0);
            Z0(G0(), this.N0);
            Z0(G0(), this.O0);
            Z0(G0(), this.P0);
            Z0(G0(), this.Q);
            Z0(G0(), this.Q0);
        } else if (D0 != 3) {
            AppUiResponder.b bVar2 = this.w0;
            if (!(bVar2 == null || (cVar3 = bVar2.f14055a) == null)) {
                i3 = cVar3.f14056a.intValue();
            }
            COUICardView cOUICardView3 = this.H0;
            if (cOUICardView3 != null) {
                layoutParams3 = cOUICardView3.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if (layoutParams3 != null) {
                layoutParams3.width = -1;
            }
            CameraListNestedScrollView cameraListNestedScrollView2 = this.z;
            if (cameraListNestedScrollView2 != null) {
                layoutParams4 = cameraListNestedScrollView2.getLayoutParams();
            }
            if (layoutParams4 != null) {
                layoutParams4.width = i3;
            }
            Z0(I0(), this.H0);
            Z0(I0(), this.I0);
            Z0(I0(), this.J0);
            Z0(I0(), this.K0);
            Z0(I0(), this.L0);
            Z0(I0(), this.M0);
            Z0(I0(), this.N0);
            Z0(I0(), this.O0);
            Z0(I0(), this.P0);
            Z0(I0(), this.Q);
            Z0(I0(), this.Q0);
            ConstraintLayout constraintLayout12 = this.q;
            if (constraintLayout12 != null) {
                constraintLayout12.requestLayout();
            }
        } else {
            AppUiResponder.b bVar3 = this.w0;
            if (bVar3 == null || (cVar2 = bVar3.f14055a) == null) {
                i2 = 0;
            } else {
                i2 = cVar2.f14056a.intValue();
            }
            int b2 = (int) w2n.b((float) i2, ((Number) this.F.getValue()).floatValue(), ((Number) this.G.getValue()).floatValue(), 8, 6);
            COUICardView cOUICardView4 = this.H0;
            if (cOUICardView4 != null) {
                layoutParams2 = cOUICardView4.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 != null) {
                layoutParams2.width = b2;
            }
            CameraListNestedScrollView cameraListNestedScrollView3 = this.z;
            if (cameraListNestedScrollView3 != null) {
                layoutParams4 = cameraListNestedScrollView3.getLayoutParams();
            }
            if (layoutParams4 != null) {
                Resources resources = this.g;
                if (resources != null) {
                    i3 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_camera_type_list_padding_horizontal_land);
                }
                layoutParams4.width = b2 + i3;
            }
            Z0(F0(), this.H0);
            Z0(F0(), this.I0);
            Z0(F0(), this.J0);
            Z0(F0(), this.K0);
            Z0(F0(), this.L0);
            Z0(F0(), this.M0);
            Z0(F0(), this.N0);
            Z0(F0(), this.O0);
            Z0(F0(), this.P0);
            Z0(F0(), this.Q);
            Z0(F0(), this.Q0);
            ConstraintLayout constraintLayout13 = this.q;
            if (constraintLayout13 != null) {
                constraintLayout13.requestLayout();
            }
        }
    }

    public final void W0(boolean z) {
        TextView textView;
        int i2;
        ConstraintLayout constraintLayout = this.q;
        if (constraintLayout != null) {
            textView = (TextView) constraintLayout.findViewById(R$id.camera_restrict_style_group_title);
        } else {
            textView = null;
        }
        if (textView != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
        }
    }

    public final void X0(boolean z) {
        int i2;
        boolean z2 = true;
        if (!(!this.m0.isEmpty()) || !z) {
            z2 = false;
        }
        W0(z2);
        Iterator it = this.o0.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    public final void Y0(Context context, boolean z) {
        COUIToolTips cOUIToolTips = this.A;
        if (cOUIToolTips == null) {
            return;
        }
        if (!z) {
            cOUIToolTips.setContent(context.getResources().getString(R$string.picture3d_editor_personalise_not_support_watermark_hdr_60_frames_and_above));
        } else if (bq4.d("is_region_cn", false, false)) {
            cOUIToolTips.setContent(context.getResources().getString(R$string.picture3d_editor_personalise_not_support_watermark));
        } else {
            cOUIToolTips.setContent(context.getResources().getString(R$string.picture3d_editor_personalise_not_support_watermark_not_domestic));
        }
    }

    public final void a1() {
        String str;
        boolean z;
        COUISwitch cOUISwitch;
        Map<String, Object> map = this.B0;
        if (map != null) {
            Object orDefault = map.getOrDefault("camera_watermark_photo_style_id", null);
            if (orDefault instanceof String) {
                str = (String) orDefault;
            } else {
                str = null;
            }
            if (str == null || !(!StringsKt.isBlank(str))) {
                str = null;
            }
            Pair<Boolean, String> y0 = y0(str);
            boolean booleanValue = y0.component1().booleanValue();
            String component2 = y0.component2();
            if (booleanValue) {
                COUIChip cOUIChip = this.r;
                boolean z2 = false;
                if (cOUIChip == null || !cOUIChip.isChecked()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && (cOUISwitch = this.u) != null) {
                    if (component2 == null || StringsKt.isBlank(component2)) {
                        z2 = true;
                    }
                    cOUISwitch.setChecked(!z2);
                }
                this.r0 = null;
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        boolean z;
        boolean z2;
        boolean z3;
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        AppUiResponder.b bVar = pd6.f8441a;
        this.x0 = bVar;
        AppUiResponder.b bVar2 = this.w0;
        if (bVar2 != null) {
            if (bVar == null || !bVar.c(bVar2)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                kg8.c("WatermarkCameraSection", 3, r.INSTANCE);
                COUIChip cOUIChip = this.r;
                if (cOUIChip == null || !cOUIChip.isChecked()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                COUIChip cOUIChip2 = this.s;
                if (cOUIChip2 == null || !cOUIChip2.isChecked()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                View view = this.d;
                if (view != null) {
                    u0(view);
                    this.d = null;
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
                }
                N0();
                A0();
                if (z2) {
                    String str = this.r0;
                    if (str == null) {
                        str = this.t0;
                    }
                    if (str != null) {
                        U0(this, str, true, false, 8);
                    }
                }
                if (z3) {
                    String str2 = this.s0;
                    if (str2 == null) {
                        str2 = this.u0;
                    }
                    if (str2 != null) {
                        U0(this, str2, true, false, 8);
                    }
                }
                COUIChip cOUIChip3 = this.r;
                if (cOUIChip3 != null) {
                    cOUIChip3.setChecked(z2);
                }
                COUIChip cOUIChip4 = this.s;
                if (cOUIChip4 != null) {
                    cOUIChip4.setChecked(z3);
                }
                if (z2 && O0() && P0().getFirst().booleanValue()) {
                    L0();
                    S0(false);
                }
            }
        }
        this.w0 = this.x0;
        V0();
        x0();
    }

    public final void b1(String str, boolean z) {
        BaseActivity baseActivity = this.f;
        if (z) {
            baseActivity.getIntent().putExtra("camera_watermark_photo_style_id", str);
        } else {
            baseActivity.getIntent().putExtra("camera_watermark_video_style_id", str);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section
    public final void c0() {
        boolean z;
        View view;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.G0;
        if (animatorSet2 == null || !animatorSet2.isRunning()) {
            z = false;
        } else {
            z = true;
        }
        if (z && (animatorSet = this.G0) != null) {
            animatorSet.cancel();
        }
        if (this.C0) {
            this.C0 = false;
            super.c0();
            return;
        }
        a(this.c.Y().k());
        ViewGroup viewGroup = this.e;
        if (viewGroup != null && (view = this.d) != null) {
            view.setVisibility(0);
            view.setTranslationX(-((float) viewGroup.getWidth()));
            this.E0 = nd6.a(view, true, 350, new COUIInEaseInterpolator(), 0);
            this.F0 = nd6.b(view, -viewGroup.getWidth(), 0, 350, new COUIInEaseInterpolator());
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.G0 = animatorSet3;
            animatorSet3.playTogether(this.E0, this.F0);
            animatorSet3.addListener(new p(view));
            animatorSet3.start();
            if (Unit.INSTANCE == null) {
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section
    public final void d0() {
        boolean z;
        View view;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.G0;
        if (animatorSet2 == null || !animatorSet2.isRunning()) {
            z = false;
        } else {
            z = true;
        }
        if (z && (animatorSet = this.G0) != null) {
            animatorSet.cancel();
        }
        if (this.D0) {
            this.D0 = false;
            ViewGroup viewGroup = this.e;
            if (viewGroup != null && (view = this.d) != null) {
                this.E0 = nd6.a(view, false, 250, new COUIOutEaseInterpolator(), 0);
                this.F0 = nd6.b(view, 0, -viewGroup.getWidth(), 250, new COUIOutEaseInterpolator());
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.G0 = animatorSet3;
                animatorSet3.playTogether(this.E0, this.F0);
                animatorSet3.addListener(new q(view));
                animatorSet3.start();
                if (Unit.INSTANCE == null) {
                    view.setVisibility(4);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                }
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.photo_editor_ui_framework;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.pv0
    public final boolean m() {
        AnimatorSet animatorSet = this.G0;
        if (animatorSet != null) {
            return animatorSet.isRunning();
        }
        return false;
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.wna
    public final boolean o(boolean z) {
        C0();
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:109:0x0209  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0222  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x0248  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x025b  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01eb  */
    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate() {
        /*
        // Method dump skipped, instructions count: 653
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection.onCreate():void");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        gmd<Unit> gmd = this.y0;
        vpa vpa = this.j;
        han.q(vpa, "WatermarkMasterVM/UiBean", gmd, this.X0);
        han.s(vpa, "WatermarkMasterVM/StyleViewData", this.z0);
        han.s(vpa, "WatermarkMasterVM/CameraAutoTest", this.A0);
        vpa.h("WatermarkMasterVM/ShowHasselXpanStyle", this.U0);
    }

    public final void x0() {
        ViewGroup.LayoutParams layoutParams;
        BaseActivity baseActivity = this.f;
        baseActivity.q(false);
        baseActivity.y(0);
        ala<EditingFragment, EditingVM> ala = this.c;
        int k1 = ala.Y().k1(false);
        int O0 = ala.Y().O0(false);
        ConstraintLayout constraintLayout = this.q;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (constraintLayout != null) {
            layoutParams = constraintLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = O0;
            marginLayoutParams.rightMargin = k1;
            ConstraintLayout constraintLayout2 = this.q;
            if (constraintLayout2 != null) {
                constraintLayout2.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public final Pair<Boolean, String> y0(String str) {
        boolean z;
        boolean z2 = true;
        if (str == null || StringsKt.isBlank(str)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new Pair<>(Boolean.FALSE, null);
        }
        Boolean bool = (Boolean) han.d(this.j, "WatermarkMasterVM/IsStyleInvalid", str);
        if (bool != null) {
            z2 = bool.booleanValue();
        }
        if (z2) {
            kg8.c("WatermarkCameraSection", 3, new d(str));
        }
        Boolean valueOf = Boolean.valueOf(z2);
        if (z2) {
            str = null;
        }
        return new Pair<>(valueOf, str);
    }

    public final void z0() {
        ArrayList arrayList = this.o0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            LinearLayout linearLayout = this.n0;
            if (linearLayout != null) {
                linearLayout.removeView(view);
            }
        }
        this.l0.clear();
        arrayList.clear();
        this.p0.clear();
    }

    /* compiled from: WatermarkCameraSection.kt */
    /* loaded from: classes10.dex */
    public static final class v extends Lambda implements Function1<pun, Unit> {
        final /* synthetic */ WatermarkCameraSection this$0;

        /* compiled from: WatermarkCameraSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15074a;

            static {
                int[] iArr = new int[WatermarkMasterUiBeanId.values().length];
                try {
                    iArr[WatermarkMasterUiBeanId.INIT_DATA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.PERSONALIZED_EDIT_DONE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.UPDATE_STYLE_ITEM_STATUS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.UPDATE_STYLE_ITEM_LOADING_PROGRESS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.RESTRICT_TYPE_VISIBILITY_CHANGED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.REFRESH_RESTRICT_WATERMARK_STYLE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f15074a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(WatermarkCameraSection watermarkCameraSection) {
            super(1);
            this.this$0 = watermarkCameraSection;
        }

        public final void invoke(pun pun) {
            String str;
            List<pzn> a2;
            WatermarkMasterStyleAdapter watermarkMasterStyleAdapter;
            Intrinsics.checkNotNullParameter(pun, "it");
            boolean z = false;
            switch (a.f15074a[pun.f8696a.ordinal()]) {
                case 1:
                    WatermarkCameraSection watermarkCameraSection = this.this$0;
                    int i = WatermarkCameraSection.a1;
                    watermarkCameraSection.M0(pun);
                    return;
                case 2:
                    WatermarkCameraSection watermarkCameraSection2 = this.this$0;
                    String str2 = pun.x;
                    int i2 = WatermarkCameraSection.a1;
                    watermarkCameraSection2.getClass();
                    if (WatermarkMasterStyle.Companion.isVideoStyle(str2)) {
                        watermarkCameraSection2.s0 = str2;
                    } else {
                        watermarkCameraSection2.r0 = str2;
                    }
                    COUIChip cOUIChip = watermarkCameraSection2.r;
                    if (cOUIChip != null && cOUIChip.isChecked()) {
                        String str3 = watermarkCameraSection2.r0;
                        if (!(str3 == null || StringsKt.isBlank(str3))) {
                            watermarkCameraSection2.R0(watermarkCameraSection2.r0);
                            String str4 = watermarkCameraSection2.r0;
                            if (str4 != null) {
                                watermarkCameraSection2.A0();
                                WatermarkCameraSection.U0(watermarkCameraSection2, str4, true, false, 12);
                            }
                            watermarkCameraSection2.b1(watermarkCameraSection2.r0, true);
                            return;
                        }
                    }
                    COUIChip cOUIChip2 = watermarkCameraSection2.s;
                    if (cOUIChip2 != null && cOUIChip2.isChecked()) {
                        String str5 = watermarkCameraSection2.s0;
                        if (!(str5 == null || StringsKt.isBlank(str5))) {
                            watermarkCameraSection2.R0(watermarkCameraSection2.s0);
                            String str6 = watermarkCameraSection2.s0;
                            if (str6 != null) {
                                watermarkCameraSection2.A0();
                                WatermarkCameraSection.U0(watermarkCameraSection2, str6, true, false, 12);
                            }
                            watermarkCameraSection2.b1(watermarkCameraSection2.s0, false);
                            return;
                        }
                        return;
                    }
                    return;
                case 3:
                    String str7 = pun.o;
                    if (str7 != null) {
                        WatermarkCameraSection watermarkCameraSection3 = this.this$0;
                        ItemStatus itemStatus = pun.r;
                        int i3 = WatermarkCameraSection.a1;
                        watermarkCameraSection3.getClass();
                        if (itemStatus == ItemStatus.DEFAULT && (str = watermarkCameraSection3.v0) != null && Intrinsics.areEqual(str7, str)) {
                            watermarkCameraSection3.A0();
                            COUIChip cOUIChip3 = watermarkCameraSection3.r;
                            if (cOUIChip3 != null && cOUIChip3.isChecked()) {
                                watermarkCameraSection3.r0 = str7;
                            } else {
                                COUIChip cOUIChip4 = watermarkCameraSection3.s;
                                if (cOUIChip4 != null && cOUIChip4.isChecked()) {
                                    watermarkCameraSection3.s0 = str7;
                                }
                            }
                            WatermarkCameraSection.U0(watermarkCameraSection3, str7, true, false, 12);
                        }
                        WatermarkMasterStyleAdapter K0 = watermarkCameraSection3.K0(str7);
                        if (K0 != null) {
                            K0.W(str7, itemStatus);
                            return;
                        }
                        return;
                    }
                    return;
                case 4:
                    String str8 = pun.o;
                    if (str8 != null) {
                        WatermarkCameraSection watermarkCameraSection4 = this.this$0;
                        float f = pun.s;
                        int i4 = WatermarkCameraSection.a1;
                        WatermarkMasterStyleAdapter K02 = watermarkCameraSection4.K0(str8);
                        if (K02 != null) {
                            K02.V(f, str8);
                            return;
                        }
                        return;
                    }
                    return;
                case 5:
                    WatermarkCameraSection watermarkCameraSection5 = this.this$0;
                    boolean z2 = pun.c;
                    if (!watermarkCameraSection5.q0 || !z2) {
                        watermarkCameraSection5.X0(false);
                        return;
                    }
                    gmd<List<pzn>> gmd = watermarkCameraSection5.z0;
                    if (!(gmd == null || (a2 = gmd.a(Integer.valueOf(R$string.picture_editor_text_watermark_master_restrict), Boolean.FALSE)) == null)) {
                        Iterator it = watermarkCameraSection5.l0.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            WatermarkMasterStyleAdapter watermarkMasterStyleAdapter2 = (WatermarkMasterStyleAdapter) pair.getSecond();
                            if (watermarkMasterStyleAdapter2 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : a2) {
                                    if (Intrinsics.areEqual(((pzn) obj).g, pair.getFirst())) {
                                        arrayList.add(obj);
                                    }
                                }
                                watermarkMasterStyleAdapter2.O(arrayList);
                            }
                            String str9 = watermarkCameraSection5.r0;
                            if (!(str9 == null || (watermarkMasterStyleAdapter = (WatermarkMasterStyleAdapter) pair.getSecond()) == null)) {
                                watermarkMasterStyleAdapter.U(str9);
                            }
                        }
                    }
                    COUIChip cOUIChip5 = watermarkCameraSection5.r;
                    if (cOUIChip5 != null && cOUIChip5.isChecked()) {
                        z = true;
                    }
                    if (z) {
                        watermarkCameraSection5.X0(true);
                        return;
                    }
                    return;
                case 6:
                    WatermarkCameraSection watermarkCameraSection6 = this.this$0;
                    int i5 = WatermarkCameraSection.a1;
                    watermarkCameraSection6.getClass();
                    List<pzn> list = pun.l;
                    if (list != null && (list.isEmpty() ^ true)) {
                        watermarkCameraSection6.M0(pun);
                    } else {
                        watermarkCameraSection6.m0.clear();
                        watermarkCameraSection6.X0(false);
                        watermarkCameraSection6.z0();
                    }
                    String str10 = watermarkCameraSection6.r0;
                    if (str10 == null) {
                        str10 = watermarkCameraSection6.t0;
                    }
                    if (str10 != null) {
                        WatermarkCameraSection.U0(watermarkCameraSection6, str10, !watermarkCameraSection6.w, false, 8);
                    }
                    watermarkCameraSection6.a1();
                    return;
                default:
                    return;
            }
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
