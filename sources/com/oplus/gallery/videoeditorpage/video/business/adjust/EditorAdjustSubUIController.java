package com.oplus.gallery.videoeditorpage.video.business.adjust;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.av;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.fb6;
import com.oplus.aiunit.vision.fv;
import com.oplus.aiunit.vision.fvh;
import com.oplus.aiunit.vision.gb6;
import com.oplus.aiunit.vision.hb6;
import com.oplus.aiunit.vision.ib6;
import com.oplus.aiunit.vision.jb6;
import com.oplus.aiunit.vision.jv;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pv;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.sv;
import com.oplus.aiunit.vision.tb6;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tv;
import com.oplus.aiunit.vision.um2;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.ui.widget.GallerySeekbar;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$font;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorAdjustSubUIController.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/adjust/EditorAdjustSubUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseUIController;", "", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView$d;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView$e;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorAdjustSubUIController extends EditorTrackBaseUIController<Object> implements EditorLinearListView.d, EditorLinearListView.e {
    public final EditorControlView A;
    public final boolean B;
    public final BaseVideoClipEffect C;
    public EditorLinearListView E;
    public AdjustmentMenuAdapter F;
    public GallerySeekbar G;
    public final ch6 z;
    public final Lazy D = LazyKt.lazy(new a(this, null));
    public final ib6 H = new ib6(this);

    /* compiled from: EditorAdjustSubUIController.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onResetButtonClicked]: processing auto enhance";
        }
    }

    /* compiled from: EditorAdjustSubUIController.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onResetButtonClicked]: reset";
        }
    }

    /* compiled from: EditorAdjustSubUIController.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustSubUIController$createView$2", f = "EditorAdjustSubUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EditorAdjustSubUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditorAdjustSubUIController editorAdjustSubUIController, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = editorAdjustSubUIController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Typeface font = ResourcesCompat.getFont(this.this$0.c, R$font.d_din_pro_700_bold);
                if (font != null) {
                    AdjustmentMenuAdapter adjustmentMenuAdapter = this.this$0.F;
                    Intrinsics.checkNotNull(adjustmentMenuAdapter, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustmentMenuAdapter");
                    adjustmentMenuAdapter.getClass();
                    Intrinsics.checkNotNullParameter(font, "<set-?>");
                    adjustmentMenuAdapter.G = font;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EditorAdjustSubUIController.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onApplyAll]: processing auto enhance";
        }
    }

    /* compiled from: EditorAdjustSubUIController.kt */
    /* loaded from: classes11.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15706a;

        public e(gb6 gb6) {
            Intrinsics.checkNotNullParameter(gb6, "function");
            this.f15706a = gb6;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15706a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15706a;
        }

        public final int hashCode() {
            return this.f15706a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15706a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorAdjustSubUIController(Context context, EditorControlView editorControlView, fb6 fb6, ch6 ch6, EditorControlView editorControlView2, boolean z, BaseVideoClipEffect baseVideoClipEffect) {
        super(context, editorControlView, fb6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "rootView");
        Intrinsics.checkNotNullParameter(fb6, "state");
        Intrinsics.checkNotNullParameter(ch6, "engine");
        Intrinsics.checkNotNullParameter(editorControlView2, "editorControlView");
        this.z = ch6;
        this.A = editorControlView2;
        this.B = z;
        this.C = baseVideoClipEffect;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return R$layout.videoeditor_adjust_menu_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        EditorLinearListView editorLinearListView;
        super.O();
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            editorLinearListView = (EditorLinearListView) viewGroup.findViewById(R$id.menu_item_list);
        } else {
            editorLinearListView = null;
        }
        this.E = editorLinearListView;
        ImageView imageView = this.n;
        if (imageView != null) {
            imageView.setOnClickListener(new tb6(this, 2));
        }
        Context context = this.c;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        this.F = new AdjustmentMenuAdapter(new ArrayList(), context);
        LifecycleRegistry lifecycleRegistry = this.b;
        Intrinsics.checkNotNullExpressionValue(lifecycleRegistry, "<get-lifecycle>(...)");
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycleRegistry), Dispatchers.getIO(), null, new c(this, null), 2, null);
        AdjustmentMenuAdapter adjustmentMenuAdapter = this.F;
        if (adjustmentMenuAdapter != null) {
            adjustmentMenuAdapter.m = true;
            adjustmentMenuAdapter.f = this.H;
            adjustmentMenuAdapter.l = false;
            adjustmentMenuAdapter.L(0);
        }
        EditorLinearListView editorLinearListView2 = this.E;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setDisplayInCenter(true);
            editorLinearListView2.setHorizontalFlingFriction(EditorLinearListView.E);
            editorLinearListView2.setKeepFocusItemPosition(0);
            editorLinearListView2.setOnAdsorptionChangeListener(this);
            editorLinearListView2.setOnCenterViewChangedListener(this);
            editorLinearListView2.setAdapter(this.F);
        }
        this.g.a(this.B);
        GallerySeekbar gallerySeekbar = (GallerySeekbar) this.j.findViewById(R$id.bubble_seek_bar);
        this.G = gallerySeekbar;
        if (gallerySeekbar != null) {
            Context context2 = this.c;
            Intrinsics.checkNotNullExpressionValue(context2, "mContext");
            AppUiResponder.b R = R();
            Intrinsics.checkNotNullExpressionValue(R, "getCurrentAppUIConfig(...)");
            um2.a(gallerySeekbar, context2, R, R$dimen.videoeditor_adjust_seekbar_width);
            gallerySeekbar.setOnExtendSeekBarChangeListener(new hb6(this));
        }
        n0().k.observe(this, new e(new gb6(this)));
        AdjustVM n0 = n0();
        n0.getClass();
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(n0), null, null, new pv(n0, null), 3, null);
        n0.g.s = 0;
        sl6 sl6 = n0.D().get(0);
        Intrinsics.checkNotNullExpressionValue(sl6, "get(...)");
        sl6.setDisableStyle(true);
        jv jvVar = new jv(null);
        jvVar.a(AdjustBeanId.INIT_DATA);
        ArrayList<sl6> D = n0.D();
        Intrinsics.checkNotNullParameter(D, "<set-?>");
        jvVar.g = D;
        jvVar.b = n0.g;
        n0.f.setValue(jvVar);
        n0.b.b(n0.f15704a.B(), true);
        AdjustVM n02 = n0();
        n02.getClass();
        BaseVideoClipEffect baseVideoClipEffect = this.C;
        if (baseVideoClipEffect instanceof MeicamClipMultiEffect) {
            n02.i = baseVideoClipEffect;
            fv fvVar = n02.g;
            MeicamClipMultiEffect meicamClipMultiEffect = (MeicamClipMultiEffect) baseVideoClipEffect;
            Map<Integer, Pair<Number, Boolean>> effectDataMap = meicamClipMultiEffect.getEffectDataMap();
            boolean autoSwitch = meicamClipMultiEffect.getAutoSwitch();
            fvVar.getClass();
            fv h = fv.h(effectDataMap, autoSwitch);
            n02.j = h;
            fv fvVar2 = new fv();
            LinkedHashMap linkedHashMap = fvVar2.f4288a;
            linkedHashMap.clear();
            for (Map.Entry entry : h.f4288a.entrySet()) {
                int intValue = ((Number) entry.getKey()).intValue();
                av avVar = (av) entry.getValue();
                int i = avVar.f2097a;
                ProgressType progressType = avVar.b;
                FxProgressType fxProgressType = avVar.c;
                float f = avVar.d;
                boolean z = avVar.e;
                Intrinsics.checkNotNullParameter(progressType, "progressType");
                Intrinsics.checkNotNullParameter(fxProgressType, "fxProgressType");
                linkedHashMap.put(Integer.valueOf(intValue), new av(i, progressType, fxProgressType, f, z));
            }
            n02.g = fvVar2;
            n02.F();
            return;
        }
        kg8.c("AdjustVM", 3, sv.INSTANCE);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        AdjustVM n0 = n0();
        n0.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(n0), tfj.e(Dispatchers.INSTANCE), null, new tv(n0, null), 2, null);
        super.P();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.overlap_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int T() {
        return R$string.videoeditor_adjust;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.d
    public final void a0(int i, View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        if (i == n0().g.s) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            view.performClick();
            Context context = this.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            VibratorUtils.e(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
            AdjustmentMenuAdapter adjustmentMenuAdapter = this.F;
            Intrinsics.checkNotNull(adjustmentMenuAdapter, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustmentMenuAdapter");
            adjustmentMenuAdapter.H = 1;
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        GallerySeekbar gallerySeekbar = this.G;
        if (gallerySeekbar != null) {
            Context context = this.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            AppUiResponder.b R = R();
            Intrinsics.checkNotNullExpressionValue(R, "getCurrentAppUIConfig(...)");
            um2.a(gallerySeekbar, context, R, R$dimen.videoeditor_adjust_seekbar_width);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void e0() {
        if (n0().h) {
            kg8.c("EditorAdjustSubUIController", 3, d.INSTANCE);
            return;
        }
        super.e0();
        ee6 ee6 = this.e;
        Intrinsics.checkNotNull(ee6, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustSubState");
        fb6 fb6 = (fb6) ee6;
        fb6.l = n0().i;
        fb6.z0(Boolean.valueOf(n0().g.g()));
    }

    public final AdjustVM n0() {
        return (AdjustVM) this.D.getValue();
    }

    public final void o0() {
        ImageView imageView = this.n;
        if (imageView != null) {
            imageView.setEnabled(!n0().g.g());
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.parent_layout), Integer.valueOf(R$id.menu_item_list), Integer.valueOf(R$id.bubble_seek_bar)});
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.e
    public final void w(int i, int i2, View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        EditorLinearListView editorLinearListView = this.E;
        if (editorLinearListView == null || editorLinearListView.p) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.c("EditorAdjustSubUIController", 3, jb6.INSTANCE);
        } else {
            view.post(new fvh(this, view, i2));
        }
    }
}
