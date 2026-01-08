package com.oplus.gallery.photoeditor.editingvvm.doodle;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.ar5;
import com.oplus.aiunit.vision.br5;
import com.oplus.aiunit.vision.cr5;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.dr5;
import com.oplus.aiunit.vision.dre;
import com.oplus.aiunit.vision.er5;
import com.oplus.aiunit.vision.f9a;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.ir5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.ski;
import com.oplus.aiunit.vision.tr5;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.xq5;
import com.oplus.aiunit.vision.yq5;
import com.oplus.aiunit.vision.zq5;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.BallPenView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.EraserView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.GeometryView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.LassoView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.MarkView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.PenView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.PencilView;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: DoodleSection.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/doodle/DoodleSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/f9a;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDoodleSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoodleSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/doodle/DoodleSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,653:1\n1#2:654\n379#3,2:655\n350#3:657\n392#3,2:658\n*S KotlinDebug\n*F\n+ 1 DoodleSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/doodle/DoodleSection\n*L\n599#1:655,2\n600#1:657\n601#1:658,2\n*E\n"})
/* loaded from: classes10.dex */
public class DoodleSection extends BaseEditingSection implements f9a {
    public static final doj D = new doj(DoodleSection.class);
    public PaintView q;
    public volatile boolean r;
    public Job s;
    public Toolkit t;
    public yq5 u;
    public float w;
    public float x;
    public boolean y;
    public gmd<Unit> z;
    public float v = 1.0f;
    public final e A = new e(this);
    public final b B = new b(this);
    public final c C = new c(this);

    /* compiled from: DoodleSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14800a;

        static {
            int[] iArr = new int[WindowSizeForm.values().length];
            try {
                iArr[WindowSizeForm.STANDARD_LANDSCAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WindowSizeForm.TABLET_LANDSCAPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14800a = iArr;
        }
    }

    /* compiled from: DoodleSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.d, Unit> {
        final /* synthetic */ DoodleSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(DoodleSection doodleSection) {
            super(1);
            this.this$0 = doodleSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.d dVar) {
            invoke(dVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "it");
            if (Intrinsics.areEqual(dVar, d.b.f14999a)) {
                DoodleSection doodleSection = this.this$0;
                doj doj = DoodleSection.D;
                doodleSection.getClass();
                kg8.i("DoodleSection", br5.INSTANCE, 2);
                if (doodleSection.q != null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(doodleSection), Dispatchers.getMain(), null, new cr5(doodleSection, null), 2, null);
                }
            } else if (Intrinsics.areEqual(dVar, d.c.f15000a)) {
                DoodleSection doodleSection2 = this.this$0;
                doj doj2 = DoodleSection.D;
                doodleSection2.getClass();
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(doodleSection2), Dispatchers.getMain(), null, new dr5(doodleSection2, null), 2, null);
            } else if (Intrinsics.areEqual(dVar, d.a.f14998a)) {
                DoodleSection doodleSection3 = this.this$0;
                doj doj3 = DoodleSection.D;
                doodleSection3.getClass();
                Job unused3 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(doodleSection3), Dispatchers.getMain(), null, new ar5(doodleSection3, null), 2, null);
            }
        }
    }

    /* compiled from: DoodleSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDestroy] paintView is not init!";
        }
    }

    /* compiled from: DoodleSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<f, Unit> {
        final /* synthetic */ DoodleSection this$0;

        /* compiled from: DoodleSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ f $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(f fVar) {
                super(0);
                this.$it = fVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[previewRenderObserver] " + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(DoodleSection doodleSection) {
            super(1);
            this.this$0 = doodleSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(f fVar) {
            invoke(fVar);
            return Unit.INSTANCE;
        }

        public final void invoke(f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "it");
            if (fVar instanceof f.a) {
                DoodleSection doodleSection = this.this$0;
                if (doodleSection.y) {
                    DoodleSection.x0(doodleSection);
                    return;
                }
                return;
            }
            kg8.i("DoodleSection", new a(fVar), 2);
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        Paint.Type type = Paint.Type.BALLPEN;
        Paint.Stroke stroke = Paint.Stroke.TYPE3;
        arrayList.add(new Paint(type, stroke.ordinal(), 0.93f, 0.25f, 0.25f, 1.0f));
        arrayList.add(new Paint(Paint.Type.PEN, stroke.ordinal(), 0.0f, 0.0f, 0.0f, 1.0f));
        Toolkit.a aVar = Toolkit.Companion;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        aVar.getClass();
        Toolkit.a.e(context, arrayList, type);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DoodleSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public static final void x0(DoodleSection doodleSection) {
        Matrix affine = doodleSection.i0().d.a().affine();
        gmd<Unit> gmd = doodleSection.z;
        if (gmd != null) {
            gmd.a(new tr5(DoodleBeanId.RENDER_END, false, new dre(false, false, affine, 63), false, null, false, 3966));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_doodle_toolbar_landscape;
        }
        return R$layout.picture3d_editor_doodle_toolbar;
    }

    @Override // com.oplus.aiunit.vision.f9a
    public final void K() {
        s0(new ski(this, 5));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        boolean z;
        int i2;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        vpa vpa = this.j;
        tr5 tr5 = (tr5) han.b(vpa, "DoodleVM/UiState");
        boolean z2 = false;
        if (tr5 != null) {
            z = tr5.i;
        } else {
            z = false;
        }
        if (!z) {
            gmd<Unit> gmd = this.z;
            if (gmd != null) {
                gmd.a(new tr5(DoodleBeanId.CHANGE_UI_CONFIG, false, null, true, null, false, 3838));
                return;
            }
            return;
        }
        if (!pd6.b) {
            Toolkit toolkit = this.t;
            if (toolkit != null) {
                toolkit.popupWindowDismiss();
            }
            Toolkit toolkit2 = this.t;
            if (toolkit2 != null) {
                toolkit2.setToolkitOrientation(kw6.i(pd6.f8441a));
            }
            this.y = true;
        }
        tr5 tr52 = (tr5) han.b(vpa, "DoodleVM/UiState");
        if (tr52 != null) {
            z2 = tr52.g;
        }
        if (z2) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new ir5(this, null), 2, null);
        }
        boolean t = kw6.t(pd6.f8441a);
        Toolkit toolkit3 = this.t;
        if (toolkit3 != null) {
            if (t) {
                i2 = 5;
            } else {
                i2 = 80;
            }
            toolkit3.setGravity(i2);
        }
        y0();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_doodle_text_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_doodle_toolbar_width_landscape;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        vpa vpa = this.j;
        this.z = han.h(vpa, "DoodleVM/UiState", this.C);
        han.l(vpa, "PreviewVM/PreviewRenderState", this.A);
        han.l(vpa, "PreviewVM/PreviewAnimationState", this.B);
        Matrix affine = i0().d.a().affine();
        gmd<Unit> gmd = this.z;
        if (gmd != null) {
            gmd.a(new tr5(DoodleBeanId.INIT, false, new dre(false, false, affine, 63), false, null, false, 3966));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        int i;
        int i2;
        super.onDestroy();
        this.r = true;
        Job job = this.s;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        PaintView paintView = this.q;
        if (paintView != null) {
            u0(paintView);
            paintView.removeListener(this.u);
            paintView.removeZoomListener();
            paintView.onDestroy();
        } else {
            kg8.c("DoodleSection", 3, d.INSTANCE);
        }
        this.u = null;
        ((RelativeLayout) this.c.e().findViewById(R$id.title_bar_container)).setBackgroundColor(17170445);
        this.c.e().findViewById(R$id.toolbar_container).setBackgroundColor(17170445);
        View findViewById = this.c.e().findViewById(R$id.right_masking);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        Toolkit toolkit = this.t;
        if (toolkit != null) {
            int paddingLeft = toolkit.getPaddingLeft();
            Toolkit toolkit2 = this.t;
            int i3 = 0;
            if (toolkit2 != null) {
                i = toolkit2.getPaddingTop();
            } else {
                i = 0;
            }
            Toolkit toolkit3 = this.t;
            if (toolkit3 != null) {
                i2 = toolkit3.getPaddingRight();
            } else {
                i2 = 0;
            }
            Toolkit toolkit4 = this.t;
            if (toolkit4 != null) {
                i3 = toolkit4.getPaddingBottom();
            }
            toolkit.setPadding(paddingLeft, i, i2, i3);
        }
        gmd<Unit> gmd = this.z;
        c cVar = this.C;
        vpa vpa = this.j;
        han.q(vpa, "DoodleVM/UiState", gmd, cVar);
        vpa.h("PreviewVM/PreviewRenderState", this.A);
        vpa.h("PreviewVM/PreviewAnimationState", this.B);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        PaintView paintView = this.q;
        if (paintView != null) {
            paintView.onPause();
        }
        gmd<Unit> gmd = this.z;
        if (gmd != null) {
            gmd.a(new tr5(DoodleBeanId.REFRESH_DATA, false, null, false, null, false, 4030));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        PaintView paintView = this.q;
        if (paintView != null) {
            paintView.onResume();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onStart() {
        super.onStart();
        PaintView paintView = this.q;
        if (paintView != null) {
            paintView.onStart();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onStop() {
        super.onStop();
        PaintView paintView = this.q;
        if (paintView != null) {
            paintView.onStop();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void y0() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.ala<com.oplus.gallery.photoeditor.EditingFragment, com.oplus.gallery.photoeditor.editingvvm.EditingVM> r0 = r5.c
            com.oplus.gallery.photoeditor.EditingFragment r1 = r0.Y()
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b r1 = r1.k()
            android.view.View r0 = r0.e()
            android.content.res.Resources r0 = r0.getResources()
            com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm$a r2 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.Companion
            r2.getClass()
            com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm r1 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.a.a(r1)
            int[] r2 = com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection.a.f14800a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            r3 = 0
            if (r1 == r2) goto L_0x003a
            r2 = 2
            if (r1 == r2) goto L_0x0033
            int r1 = com.oplus.gallery.photoeditor.R$dimen.picture3d_editor_preview_margin_top
            int r0 = r0.getDimensionPixelOffset(r1)
            r1 = r0
            r0 = r3
            goto L_0x0041
        L_0x0033:
            int r1 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_40_dp
            int r0 = r0.getDimensionPixelOffset(r1)
            goto L_0x0040
        L_0x003a:
            int r1 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_24_dp
            int r0 = r0.getDimensionPixelOffset(r1)
        L_0x0040:
            r1 = r3
        L_0x0041:
            android.view.ViewGroup r5 = r5.e
            if (r5 == 0) goto L_0x0089
            int r2 = r5.getPaddingTop()
            int r4 = r5.getPaddingBottom()
            r5.setPadding(r3, r2, r3, r4)
            android.view.ViewGroup$LayoutParams r2 = r5.getLayoutParams()
            boolean r4 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L_0x005f
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r2 = androidx.core.view.MarginLayoutParamsCompat.getMarginStart(r2)
            goto L_0x0060
        L_0x005f:
            r2 = r3
        L_0x0060:
            if (r2 != r0) goto L_0x0076
            android.view.ViewGroup$LayoutParams r2 = r5.getLayoutParams()
            boolean r4 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L_0x006d
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            goto L_0x006e
        L_0x006d:
            r2 = 0
        L_0x006e:
            if (r2 == 0) goto L_0x0073
            int r2 = r2.topMargin
            goto L_0x0074
        L_0x0073:
            r2 = r3
        L_0x0074:
            if (r2 == r1) goto L_0x0089
        L_0x0076:
            android.view.ViewGroup$LayoutParams r2 = r5.getLayoutParams()
            boolean r4 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L_0x0085
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r2 = androidx.core.view.MarginLayoutParamsCompat.getMarginEnd(r2)
            goto L_0x0086
        L_0x0085:
            r2 = r3
        L_0x0086:
            com.oplus.aiunit.vision.zln.q(r5, r0, r1, r2, r3)
        L_0x0089:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection.y0():void");
    }

    /* compiled from: DoodleSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<tr5, Unit> {
        final /* synthetic */ DoodleSection this$0;

        /* compiled from: DoodleSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ tr5 $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(tr5 tr5) {
                super(0);
                this.$it = tr5;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doodleObserver] init: " + this.$it.h + " originBitmap: " + this.$it.d;
            }
        }

        /* compiled from: DoodleSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ tr5 $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(tr5 tr5) {
                super(0);
                this.$it = tr5;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doodleObserver] refresh paint view: " + this.$it.g;
            }
        }

        /* compiled from: DoodleSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection$c$c  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0923c extends Lambda implements Function0<String> {
            public static final C0923c INSTANCE = new C0923c();

            public C0923c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doodleObserver] operating redo";
            }
        }

        /* compiled from: DoodleSection.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doodleObserver] operating undo";
            }
        }

        /* compiled from: DoodleSection.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doodleObserver] generate bitmap";
            }
        }

        /* compiled from: DoodleSection.kt */
        /* loaded from: classes10.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doodleObserver] paintView not init, generate null bitmap";
            }
        }

        /* compiled from: DoodleSection.kt */
        /* loaded from: classes10.dex */
        public static final class g extends Lambda implements Function0<String> {
            public static final g INSTANCE = new g();

            public g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doodleObserver] render end";
            }
        }

        /* compiled from: DoodleSection.kt */
        /* loaded from: classes10.dex */
        public static final class h extends Lambda implements Function0<String> {
            public static final h INSTANCE = new h();

            public h() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doodleObserver] start init";
            }
        }

        /* compiled from: DoodleSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class i {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14801a;

            static {
                int[] iArr = new int[DoodleBeanId.values().length];
                try {
                    iArr[DoodleBeanId.INIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DoodleBeanId.REFRESH_PAINT_VIEW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DoodleBeanId.OPERATING_REDO.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DoodleBeanId.OPERATING_UNDO.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DoodleBeanId.GENERATE_BITMAP.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[DoodleBeanId.RENDER_END.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[DoodleBeanId.START_INIT.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f14801a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(DoodleSection doodleSection) {
            super(1);
            this.this$0 = doodleSection;
        }

        public final void invoke(tr5 tr5) {
            Toolkit toolkit;
            Toolkit toolkit2;
            Toolkit toolkit3;
            Toolkit toolkit4;
            Toolkit toolkit5;
            Toolkit toolkit6;
            Toolkit toolkit7;
            Resources resources;
            Unit unit;
            Float f2;
            Float f3;
            Float f4;
            Intrinsics.checkNotNullParameter(tr5, "it");
            GeometryView geometryView = null;
            float[] fArr = null;
            switch (i.f14801a[tr5.f10481a.ordinal()]) {
                case 1:
                    kg8.i("DoodleSection", new a(tr5), 2);
                    DoodleSection doodleSection = this.this$0;
                    doj doj = DoodleSection.D;
                    if (doodleSection.u != null) {
                        kg8.c("DoodleSection", 3, xq5.INSTANCE);
                    } else {
                        doodleSection.u = new yq5(doodleSection);
                    }
                    DoodleSection doodleSection2 = this.this$0;
                    ViewGroup viewGroup = doodleSection2.e;
                    doodleSection2.t = viewGroup != null ? (Toolkit) viewGroup.findViewById(R$id.doodle_toolkit) : null;
                    doodleSection2.s0(new ski(doodleSection2, 5));
                    ala<EditingFragment, EditingVM> ala = doodleSection2.c;
                    Context context = ala.Y().getContext();
                    if (!(context == null || (resources = context.getResources()) == null)) {
                        int intValue = Integer.valueOf(resources.getColor(R$color.picture3d_editor_title_bar_background, null)).intValue();
                        Toolkit toolkit8 = doodleSection2.t;
                        if (toolkit8 != null) {
                            toolkit8.setBackground(intValue);
                        }
                        ((RelativeLayout) ala.e().findViewById(R$id.title_bar_container)).setBackgroundColor(intValue);
                        ala.e().findViewById(R$id.toolbar_container).setBackgroundColor(intValue);
                    }
                    Toolkit toolkit9 = doodleSection2.t;
                    Context context2 = toolkit9 != null ? toolkit9.getContext() : null;
                    BallPenView ballPenView = context2 != null ? new BallPenView(context2, null) : null;
                    if (!(ballPenView == null || (toolkit7 = doodleSection2.t) == null)) {
                        toolkit7.addPenView(ballPenView, false);
                    }
                    PencilView pencilView = context2 != null ? new PencilView(context2, null) : null;
                    if (!(pencilView == null || (toolkit6 = doodleSection2.t) == null)) {
                        toolkit6.addPenView(pencilView, false);
                    }
                    MarkView markView = context2 != null ? new MarkView(context2, null) : null;
                    if (!(markView == null || (toolkit5 = doodleSection2.t) == null)) {
                        toolkit5.addPenView(markView, false);
                    }
                    PenView penView = context2 != null ? new PenView(context2, null) : null;
                    if (!(penView == null || (toolkit4 = doodleSection2.t) == null)) {
                        toolkit4.addPenView(penView, false);
                    }
                    EraserView eraserView = context2 != null ? new EraserView(context2, null) : null;
                    if (!(eraserView == null || (toolkit3 = doodleSection2.t) == null)) {
                        toolkit3.addPenView(eraserView, false);
                    }
                    LassoView lassoView = context2 != null ? new LassoView(context2, null) : null;
                    if (!(lassoView == null || (toolkit2 = doodleSection2.t) == null)) {
                        toolkit2.addPenView(lassoView, false);
                    }
                    if (context2 != null) {
                        geometryView = new GeometryView(context2, null);
                    }
                    if (!(geometryView == null || (toolkit = doodleSection2.t) == null)) {
                        toolkit.addPenView(geometryView, true);
                    }
                    doodleSection2.y0();
                    View view = this.this$0.d;
                    if (view != null) {
                        view.setClickable(true);
                        return;
                    }
                    return;
                case 2:
                    kg8.i("DoodleSection", new b(tr5), 2);
                    PaintView paintView = this.this$0.q;
                    if (paintView != null) {
                        paintView.onPause();
                    }
                    PaintView paintView2 = this.this$0.q;
                    if (paintView2 != null) {
                        paintView2.onResume();
                        return;
                    }
                    return;
                case 3:
                    kg8.i("DoodleSection", C0923c.INSTANCE, 2);
                    PaintView paintView3 = this.this$0.q;
                    if (paintView3 != null) {
                        paintView3.redo();
                        return;
                    }
                    return;
                case 4:
                    kg8.i("DoodleSection", d.INSTANCE, 2);
                    PaintView paintView4 = this.this$0.q;
                    if (paintView4 != null) {
                        paintView4.undo();
                        return;
                    }
                    return;
                case 5:
                    kg8.i("DoodleSection", e.INSTANCE, 2);
                    PaintView paintView5 = this.this$0.q;
                    if (paintView5 != null) {
                        paintView5.readCanvasData();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        DoodleSection doodleSection3 = this.this$0;
                        kg8.i("DoodleSection", f.INSTANCE, 2);
                        doodleSection3.getClass();
                        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(doodleSection3), Dispatchers.getMain(), null, new er5(doodleSection3, null), 2, null);
                        return;
                    }
                    return;
                case 6:
                    kg8.i("DoodleSection", g.INSTANCE, 2);
                    DoodleSection doodleSection4 = this.this$0;
                    dre dre = tr5.h;
                    doodleSection4.v = (dre == null || (f4 = dre.b) == null) ? 1.0f : f4.floatValue();
                    DoodleSection doodleSection5 = this.this$0;
                    dre dre2 = tr5.h;
                    float f5 = 0.0f;
                    doodleSection5.w = (dre2 == null || (f3 = dre2.c) == null) ? 0.0f : f3.floatValue();
                    DoodleSection doodleSection6 = this.this$0;
                    dre dre3 = tr5.h;
                    if (!(dre3 == null || (f2 = dre3.d) == null)) {
                        f5 = f2.floatValue();
                    }
                    doodleSection6.x = f5;
                    PaintView paintView6 = this.this$0.q;
                    if (paintView6 != null) {
                        dre dre4 = tr5.h;
                        if (dre4 != null) {
                            fArr = dre4.f3386a;
                        }
                        paintView6.updateCanvas(fArr);
                    }
                    this.this$0.y = false;
                    return;
                case 7:
                    kg8.c("DoodleSection", 3, h.INSTANCE);
                    if (tr5.d != null) {
                        DoodleSection.x0(this.this$0);
                        DoodleSection doodleSection7 = this.this$0;
                        doodleSection7.getClass();
                        doodleSection7.s = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(doodleSection7), null, null, new zq5(doodleSection7, tr5, null), 3, null);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tr5 tr5) {
            invoke(tr5);
            return Unit.INSTANCE;
        }
    }
}
