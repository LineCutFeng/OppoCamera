package com.oplus.gallery.videoeditorpage.video.business.transform;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.aql;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.cz0;
import com.oplus.aiunit.vision.dfi;
import com.oplus.aiunit.vision.dth;
import com.oplus.aiunit.vision.e84;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.gth;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.jkd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ku6;
import com.oplus.aiunit.vision.lu6;
import com.oplus.aiunit.vision.mu6;
import com.oplus.aiunit.vision.mx0;
import com.oplus.aiunit.vision.nm2;
import com.oplus.aiunit.vision.nu6;
import com.oplus.aiunit.vision.nv6;
import com.oplus.aiunit.vision.om2;
import com.oplus.aiunit.vision.ou6;
import com.oplus.aiunit.vision.ov6;
import com.oplus.aiunit.vision.pu6;
import com.oplus.aiunit.vision.qu6;
import com.oplus.aiunit.vision.rsh;
import com.oplus.aiunit.vision.ru6;
import com.oplus.aiunit.vision.su6;
import com.oplus.aiunit.vision.tu6;
import com.oplus.aiunit.vision.uu6;
import com.oplus.aiunit.vision.zx0;
import com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.gallery.videoeditorpage.widget.AnimatableStateImageView;
import com.oplus.gallery.videoeditorpage.widget.RuleScrollerView;
import com.oplus.gallery.videoeditorpage.widget.ratioselector.RatioSelectorView;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.Typography;

/* compiled from: EditorTransformUIController.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/transform/EditorTransformUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorBaseUIController;", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorTransformUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorTransformUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/transform/EditorTransformUIController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,348:1\n1#2:349\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorTransformUIController extends EditorBaseUIController<Unit> {
    public final Lazy A;
    public final EditorPreviewView s;
    public final ipa t;
    public final Lazy u;
    public final Lazy v = LazyKt.lazy(new lu6(this));
    public final Lazy w = LazyKt.lazy(new qu6(this));
    public final Lazy x = LazyKt.lazy(new nu6(this));
    public final Lazy y = LazyKt.lazy(new tu6(this));
    public final Lazy z = LazyKt.lazy(new su6(this));
    public final ru6 B = new ru6(this);
    public final Lazy C = LazyKt.lazy(new pu6(this));
    public final ou6 D = new ou6(this);

    /* compiled from: EditorTransformUIController.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<RectF, Unit> {
        final /* synthetic */ EditorTransformUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorTransformUIController editorTransformUIController) {
            super(1);
            this.this$0 = editorTransformUIController;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RectF rectF) {
            invoke(rectF);
            return Unit.INSTANCE;
        }

        public final void invoke(RectF rectF) {
            RotateClipFrameView k0 = this.this$0.k0();
            Intrinsics.checkNotNull(rectF);
            k0.getClass();
            Intrinsics.checkNotNullParameter(rectF, "rect");
            k0.B(rectF);
            k0.postInvalidate();
        }
    }

    /* compiled from: EditorTransformUIController.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function1<dfi, Unit> {
        final /* synthetic */ EditorTransformUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditorTransformUIController editorTransformUIController) {
            super(1);
            this.this$0 = editorTransformUIController;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(dfi dfi) {
            invoke(dfi);
            return Unit.INSTANCE;
        }

        public final void invoke(dfi dfi) {
            ((RatioSelectorView) this.this$0.C.getValue()).setSelected(dfi != null ? Integer.valueOf(dfi.f3248a) : null);
        }
    }

    /* compiled from: EditorTransformUIController.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function1<Float, Unit> {
        final /* synthetic */ EditorTransformUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditorTransformUIController editorTransformUIController) {
            super(1);
            this.this$0 = editorTransformUIController;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f);
            return Unit.INSTANCE;
        }

        public final void invoke(Float f) {
            RotateClipFrameView k0 = this.this$0.k0();
            Intrinsics.checkNotNull(f);
            k0.setFrameRatio(f.floatValue());
        }
    }

    /* compiled from: EditorTransformUIController.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function1<EditorTransformVMState, Unit> {
        final /* synthetic */ EditorTransformUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditorTransformUIController editorTransformUIController) {
            super(1);
            this.this$0 = editorTransformUIController;
        }

        public static final void invoke$lambda$0(EditorTransformUIController editorTransformUIController) {
            Intrinsics.checkNotNullParameter(editorTransformUIController, "this$0");
            ee6 ee6 = editorTransformUIController.e;
            ee6.c.getEditorStateManager().b(ee6);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EditorTransformVMState editorTransformVMState) {
            invoke(editorTransformVMState);
            return Unit.INSTANCE;
        }

        public final void invoke(EditorTransformVMState editorTransformVMState) {
            EditorTransformUIController editorTransformUIController;
            ViewGroup viewGroup;
            boolean z = true;
            boolean z2 = editorTransformVMState == EditorTransformVMState.RUNNING;
            this.this$0.k0().setEnabled(z2);
            this.this$0.l0().setEnabled(z2);
            EditorTransformUIController editorTransformUIController2 = this.this$0;
            ImageView imageView = editorTransformUIController2.n;
            if (imageView != null) {
                if (!z2 || !Intrinsics.areEqual(editorTransformUIController2.m0().p.getValue(), Boolean.TRUE)) {
                    z = false;
                }
                imageView.setEnabled(z);
            }
            ((AnimatableStateImageView) this.this$0.w.getValue()).setEnabled(z2);
            ((AnimatableStateImageView) this.this$0.x.getValue()).setEnabled(z2);
            ((RatioSelectorView) this.this$0.C.getValue()).setEnabled(z2);
            rsh rsh = (rsh) this.this$0.s.getAnimController();
            rsh.getClass();
            kg8.c("PreviewAnimControllerImpl", 3, new gth(z2));
            rsh.c.setValue(Boolean.valueOf(z2));
            if (editorTransformVMState == EditorTransformVMState.STOPPED && (viewGroup = (editorTransformUIController = this.this$0).j) != null) {
                viewGroup.post(new aql(editorTransformUIController, 9));
            }
        }
    }

    /* compiled from: EditorTransformUIController.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ EditorTransformUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(EditorTransformUIController editorTransformUIController) {
            super(0);
            this.this$0 = editorTransformUIController;
        }

        /* JADX WARNING: Removed duplicated region for block: B:35:0x0164  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 438
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController.e.invoke():void");
        }
    }

    /* compiled from: EditorTransformUIController.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ ImageView $this_run;
        final /* synthetic */ EditorTransformUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ImageView imageView, EditorTransformUIController editorTransformUIController) {
            super(1);
            this.$this_run = imageView;
            this.this$0 = editorTransformUIController;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            ImageView imageView = this.$this_run;
            Intrinsics.checkNotNull(bool);
            imageView.setEnabled(bool.booleanValue() && this.this$0.m0().e.getValue() == EditorTransformVMState.RUNNING);
        }
    }

    /* compiled from: EditorTransformUIController.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function1<dfi, Unit> {
        final /* synthetic */ EditorTransformUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(EditorTransformUIController editorTransformUIController) {
            super(1);
            this.this$0 = editorTransformUIController;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(dfi dfi) {
            invoke(dfi);
            return Unit.INSTANCE;
        }

        public final void invoke(dfi dfi) {
            Intrinsics.checkNotNullParameter(dfi, "it");
            this.this$0.l0().n();
            EditorTransformVM m0 = this.this$0.m0();
            m0.getClass();
            Intrinsics.checkNotNullParameter(dfi, "ratioOption");
            if (!m0.E()) {
                kg8.H("EditorTransformVM", 3, new nv6(m0));
                return;
            }
            kg8.c("EditorTransformVM", 3, new ov6(dfi));
            MutableLiveData<dfi> mutableLiveData = m0.l;
            if (!Intrinsics.areEqual(mutableLiveData.getValue(), dfi)) {
                mutableLiveData.setValue(dfi);
            }
        }
    }

    /* compiled from: EditorTransformUIController.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function1<RotationOrientation, Unit> {
        final /* synthetic */ EditorTransformUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(EditorTransformUIController editorTransformUIController) {
            super(1);
            this.this$0 = editorTransformUIController;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RotationOrientation rotationOrientation) {
            invoke(rotationOrientation);
            return Unit.INSTANCE;
        }

        public final void invoke(RotationOrientation rotationOrientation) {
            int i = (rotationOrientation == RotationOrientation.TOP || rotationOrientation == RotationOrientation.BOTTOM) ? 1 : 0;
            AnimatableStateImageView animatableStateImageView = (AnimatableStateImageView) this.this$0.w.getValue();
            int i2 = i ^ 1;
            if (animatableStateImageView.f15869a != i2) {
                animatableStateImageView.f15869a = i2;
                animatableStateImageView.d(true);
            }
        }
    }

    /* compiled from: EditorTransformUIController.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ EditorTransformUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(EditorTransformUIController editorTransformUIController) {
            super(1);
            this.this$0 = editorTransformUIController;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            AnimatableStateImageView animatableStateImageView = (AnimatableStateImageView) this.this$0.x.getValue();
            Intrinsics.checkNotNull(bool);
            boolean booleanValue = bool.booleanValue();
            if (animatableStateImageView.f15869a != booleanValue) {
                animatableStateImageView.f15869a = booleanValue ? 1 : 0;
                animatableStateImageView.d(true);
            }
        }
    }

    /* compiled from: EditorTransformUIController.kt */
    /* loaded from: classes11.dex */
    public static final class j extends Lambda implements Function1<Double, Unit> {
        final /* synthetic */ EditorTransformUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(EditorTransformUIController editorTransformUIController) {
            super(1);
            this.this$0 = editorTransformUIController;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Double d) {
            invoke(d);
            return Unit.INSTANCE;
        }

        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r0v3 int), (wrap: char : ?: SGET   kotlin.text.Typography.degree char)] */
        public final void invoke(Double d) {
            Intrinsics.checkNotNull(d);
            int roundToInt = MathKt.roundToInt(Math.abs(d.doubleValue())) * ((int) Math.signum(d.doubleValue()));
            StringBuilder sb = new StringBuilder();
            sb.append(roundToInt);
            sb.append(Typography.degree);
            ((COUITextView) this.this$0.y.getValue()).setText(sb.toString());
            if (this.this$0.l0().getCurrentValue() != roundToInt) {
                this.this$0.l0().setCurrentValue(roundToInt);
            }
        }
    }

    /* compiled from: EditorTransformUIController.kt */
    /* loaded from: classes11.dex */
    public static final class k implements Observer, FunctionAdapter {

        /* renamed from: a */
        public final /* synthetic */ Function1 f15833a;

        public k(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15833a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15833a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15833a;
        }

        public final int hashCode() {
            return this.f15833a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15833a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorTransformUIController(Context context, EditorControlView editorControlView, ku6 ku6, ch6 ch6, EditorPreviewView editorPreviewView, ipa ipa) {
        super(context, editorControlView, ku6);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "rootView");
        Intrinsics.checkNotNullParameter(ku6, "state");
        Intrinsics.checkNotNullParameter(ch6, "engine");
        Intrinsics.checkNotNullParameter(editorPreviewView, "previewView");
        Intrinsics.checkNotNullParameter(ipa, "videoClip");
        this.s = editorPreviewView;
        this.t = ipa;
        this.u = LazyKt.lazy(new uu6(ch6, this));
        this.A = LazyKt.lazy(new mu6(context));
    }

    public static final View j0(EditorTransformUIController editorTransformUIController, int i2) {
        View findViewById = editorTransformUIController.j.findViewById(i2);
        if (findViewById != null) {
            return findViewById;
        }
        throw new IllegalStateException(bic.a("No child found for id ", i2).toString());
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
        return R$layout.videoeditor_transform_menu_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void L() {
        ImageView imageView = this.n;
        if (imageView != null) {
            cz0.c(imageView, false, true);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        PointF pointF;
        super.O();
        ((jkd) this.A.getValue()).e(300);
        EditorPreviewView editorPreviewView = this.s;
        rsh rsh = (rsh) editorPreviewView.getAnimController();
        rsh.getClass();
        ou6 ou6 = this.D;
        Intrinsics.checkNotNullParameter(ou6, "listener");
        mx0 mx0 = rsh.d;
        mx0.getClass();
        Intrinsics.checkNotNullParameter(ou6, "listener");
        zx0.a(mx0.m, ou6);
        ViewGroup liveWindow = editorPreviewView.getLiveWindow();
        if (!(liveWindow instanceof ViewGroup)) {
            liveWindow = null;
        }
        if (liveWindow != null) {
            liveWindow.addView(k0());
        }
        RotateClipFrameView k0 = k0();
        boolean z = false;
        k0.A(false, false);
        k0.A(true, true);
        ImageView imageView = this.n;
        if (imageView != null) {
            imageView.setOnClickListener(new nm2(this, 4));
            m0().p.observe(this, new k(new f(imageView, this)));
        }
        ((AnimatableStateImageView) this.w.getValue()).setOnClickListener(new om2(this, 2));
        ((AnimatableStateImageView) this.x.getValue()).setOnClickListener(new e84(this, 3));
        RuleScrollerView l0 = l0();
        l0.setStartValue(-45);
        l0.setEndValue(45);
        l0.setNeedHighPrecision(true);
        l0.setDefaultIndex(15);
        l0.setOnSelectValueChangeListener(this.B);
        RatioSelectorView ratioSelectorView = (RatioSelectorView) this.C.getValue();
        ratioSelectorView.setRatioOptions(m0().k);
        ratioSelectorView.setOnRatioSelectedListener(new g(this));
        m0().g.observe(this, new k(new h(this)));
        m0().h.observe(this, new k(new i(this)));
        m0().f.observe(this, new k(new j(this)));
        m0().o.observe(this, new k(new a(this)));
        m0().l.observe(this, new k(new b(this)));
        m0().m.observe(this, new k(new c(this)));
        m0().e.observe(this, new k(new d(this)));
        rsh rsh2 = (rsh) editorPreviewView.getAnimController();
        RectF value = rsh2.m.getValue();
        if (value != null) {
            pointF = new PointF(value.centerX(), value.centerY());
        } else {
            pointF = new PointF(0.0f, 0.0f);
        }
        e eVar = new e(this);
        float D = m0().D();
        if (D == 1.0f) {
            z = true;
        }
        if (z) {
            eVar.invoke();
            return;
        }
        float f2 = pointF.x;
        float f3 = pointF.y;
        rsh2.getClass();
        kg8.c("PreviewAnimControllerImpl", 3, new dth(D, f2, f3, true));
        rsh2.d.m(D, f2, f3);
        rsh2.b(eVar);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        ((jkd) this.A.getValue()).a(0);
        ViewGroup viewGroup = null;
        k0().setClipOperationListener(null);
        EditorPreviewView editorPreviewView = this.s;
        ViewGroup liveWindow = editorPreviewView.getLiveWindow();
        if (liveWindow instanceof ViewGroup) {
            viewGroup = liveWindow;
        }
        if (viewGroup != null) {
            viewGroup.removeView(k0());
        }
        rsh rsh = (rsh) editorPreviewView.getAnimController();
        rsh.getClass();
        ou6 ou6 = this.D;
        Intrinsics.checkNotNullParameter(ou6, "listener");
        mx0 mx0 = rsh.d;
        mx0.getClass();
        Intrinsics.checkNotNullParameter(ou6, "listener");
        zx0.c(mx0.m, ou6);
        super.P();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.overlap_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int T() {
        return R$string.videoeditor_video_tailor;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean U() {
        return true;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean Y() {
        return true;
    }

    public final RotateClipFrameView k0() {
        return (RotateClipFrameView) this.v.getValue();
    }

    public final RuleScrollerView l0() {
        return (RuleScrollerView) this.z.getValue();
    }

    public final EditorTransformVM m0() {
        return (EditorTransformVM) this.u.getValue();
    }
}
