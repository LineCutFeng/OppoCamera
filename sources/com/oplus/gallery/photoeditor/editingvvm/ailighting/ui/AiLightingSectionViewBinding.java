package com.oplus.gallery.photoeditor.editingvvm.ailighting.ui;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.viewbinding.ViewBinding;
import com.oplus.aiunit.vision.ioa;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.s70;
import com.oplus.aiunit.vision.u70;
import com.oplus.aiunit.vision.vpa;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.VerticalWrapperLayout;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingSection;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.bean.LightType;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.processing.AiLightingCapsuleStateView;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.State;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.ui.AiLightingSectionViewBinding;
import com.oplus.gallery.photoeditor.widget.layout.AIWatermarkView;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: AiLightingSectionViewBinding.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/ailighting/ui/AiLightingSectionViewBinding;", "Landroidx/viewbinding/ViewBinding;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AiLightingSectionViewBinding implements ViewBinding {

    /* renamed from: a  reason: collision with root package name */
    public final View f14748a;
    public final View b;
    public final Lazy c = LazyKt.lazy(new b(this));
    public final Lazy d = LazyKt.lazy(new f(this));
    public final Lazy e = LazyKt.lazy(new g(this));
    public final Lazy f = LazyKt.lazy(new e(this));
    public final Lazy g = LazyKt.lazy(new i(this));
    public final Lazy h = LazyKt.lazy(new h(this));
    public final Lazy i = LazyKt.lazy(new k(this));
    public final Lazy j = LazyKt.lazy(new d(this));
    public final Lazy k = LazyKt.lazy(new c(this));
    public AiLightingCapsuleStateView l;
    public SuitableSizeTextView m;
    public final MutableLiveData<Boolean> n;
    public final MutableLiveData o;

    /* compiled from: AiLightingSectionViewBinding.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14749a;

        static {
            int[] iArr = new int[LightType.values().length];
            try {
                iArr[LightType.NATURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14749a = iArr;
        }
    }

    /* compiled from: AiLightingSectionViewBinding.kt */
    @SourceDebugExtension({"SMAP\nAiLightingSectionViewBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiLightingSectionViewBinding.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/ui/AiLightingSectionViewBinding$aiWatermarkTag$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,518:1\n315#2:519\n329#2,4:520\n316#2:524\n*S KotlinDebug\n*F\n+ 1 AiLightingSectionViewBinding.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/ui/AiLightingSectionViewBinding$aiWatermarkTag$2\n*L\n70#1:519\n70#1:520,4\n70#1:524\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<AIWatermarkView> {
        final /* synthetic */ AiLightingSectionViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AiLightingSectionViewBinding aiLightingSectionViewBinding) {
            super(0);
            this.this$0 = aiLightingSectionViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AIWatermarkView invoke() {
            AIWatermarkView aIWatermarkView = (AIWatermarkView) this.this$0.f14748a.findViewById(R$id.editor_ai_watermark_root_view);
            if (aIWatermarkView == null) {
                return null;
            }
            View childAt = aIWatermarkView.getChildAt(0);
            if (childAt == null) {
                return aIWatermarkView;
            }
            Intrinsics.checkNotNull(childAt);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = -2;
                childAt.setLayoutParams(layoutParams);
                return aIWatermarkView;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    /* compiled from: AiLightingSectionViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<ImageView> {
        final /* synthetic */ AiLightingSectionViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AiLightingSectionViewBinding aiLightingSectionViewBinding) {
            super(0);
            this.this$0 = aiLightingSectionViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.f14748a.findViewById(R$id.image_brightness_high);
        }
    }

    /* compiled from: AiLightingSectionViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<ImageView> {
        final /* synthetic */ AiLightingSectionViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AiLightingSectionViewBinding aiLightingSectionViewBinding) {
            super(0);
            this.this$0 = aiLightingSectionViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.f14748a.findViewById(R$id.image_brightness_low);
        }
    }

    /* compiled from: AiLightingSectionViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<SuitableSizeTextView> {
        final /* synthetic */ AiLightingSectionViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(AiLightingSectionViewBinding aiLightingSectionViewBinding) {
            super(0);
            this.this$0 = aiLightingSectionViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SuitableSizeTextView invoke() {
            return (SuitableSizeTextView) this.this$0.f14748a.findViewById(R$id.editor_light_desc);
        }
    }

    /* compiled from: AiLightingSectionViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Group> {
        final /* synthetic */ AiLightingSectionViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(AiLightingSectionViewBinding aiLightingSectionViewBinding) {
            super(0);
            this.this$0 = aiLightingSectionViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Group invoke() {
            return (Group) this.this$0.f14748a.findViewById(R$id.editor_light_name_group);
        }
    }

    /* compiled from: AiLightingSectionViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<SuitableSizeTextView> {
        final /* synthetic */ AiLightingSectionViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(AiLightingSectionViewBinding aiLightingSectionViewBinding) {
            super(0);
            this.this$0 = aiLightingSectionViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SuitableSizeTextView invoke() {
            return (SuitableSizeTextView) this.this$0.f14748a.findViewById(R$id.editor_light_name);
        }
    }

    /* compiled from: AiLightingSectionViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<GradientSeekBar> {
        final /* synthetic */ AiLightingSectionViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(AiLightingSectionViewBinding aiLightingSectionViewBinding) {
            super(0);
            this.this$0 = aiLightingSectionViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GradientSeekBar invoke() {
            GradientSeekBar gradientSeekBar = (GradientSeekBar) this.this$0.f14748a.findViewById(R$id.seek_bar_light_strength);
            gradientSeekBar.c(R$color.photo_editor_ai_lighting_seek_bar_outline_progress_start, R$color.photo_editor_ai_lighting_seek_bar_outline_progress_end);
            return gradientSeekBar;
        }
    }

    /* compiled from: AiLightingSectionViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Group> {
        final /* synthetic */ AiLightingSectionViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(AiLightingSectionViewBinding aiLightingSectionViewBinding) {
            super(0);
            this.this$0 = aiLightingSectionViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Group invoke() {
            return (Group) this.this$0.f14748a.findViewById(R$id.editor_light_strength_group);
        }
    }

    /* compiled from: AiLightingSectionViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class j implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14750a;

        public j(s70 s70) {
            Intrinsics.checkNotNullParameter(s70, "function");
            this.f14750a = s70;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14750a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14750a;
        }

        public final int hashCode() {
            return this.f14750a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14750a.invoke(obj);
        }
    }

    /* compiled from: AiLightingSectionViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<VerticalWrapperLayout> {
        final /* synthetic */ AiLightingSectionViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(AiLightingSectionViewBinding aiLightingSectionViewBinding) {
            super(0);
            this.this$0 = aiLightingSectionViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final VerticalWrapperLayout invoke() {
            return (VerticalWrapperLayout) this.this$0.f14748a.findViewById(R$id.seekBar_layout);
        }
    }

    public AiLightingSectionViewBinding(View view, View view2) {
        Intrinsics.checkNotNullParameter(view, "content");
        Intrinsics.checkNotNullParameter(view2, "sectionRoot");
        this.f14748a = view;
        this.b = view2;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(Boolean.FALSE);
        this.n = mutableLiveData;
        this.o = mutableLiveData;
        View findViewById = view2.findViewById(R$id.toolbar_container);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        a().setProgress(MathKt.roundToInt(((float) a().getMax()) * 0.6f));
    }

    public static void f(AiLightingSectionViewBinding aiLightingSectionViewBinding, LightType lightType, AiLightingSection.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "onProgressChanged");
        if (lightType != null) {
            SuitableSizeTextView suitableSizeTextView = (SuitableSizeTextView) aiLightingSectionViewBinding.e.getValue();
            if (suitableSizeTextView != null) {
                suitableSizeTextView.setText(lightType.getLightNameRes());
            }
            SuitableSizeTextView suitableSizeTextView2 = (SuitableSizeTextView) aiLightingSectionViewBinding.f.getValue();
            if (suitableSizeTextView2 != null) {
                suitableSizeTextView2.setText(lightType.getLightDescRes());
            }
            GradientSeekBar a2 = aiLightingSectionViewBinding.a();
            if (a2 != null) {
                a2.setProgress(MathKt.roundToInt(0.6f * ((float) aiLightingSectionViewBinding.a().getMax())));
            }
            GradientSeekBar a3 = aiLightingSectionViewBinding.a();
            if (a3 != null) {
                a3.setOnSeekBarChangeListener(new u70(aiLightingSectionViewBinding, fVar));
            }
            aiLightingSectionViewBinding.e(State.STATE_SUCCESS, lightType);
        }
        State state = State.STATE_SUCCESS;
        LightType lightType2 = LightType.BASIC;
        AiLightingCapsuleStateView aiLightingCapsuleStateView = aiLightingSectionViewBinding.l;
        if (aiLightingCapsuleStateView != null) {
            aiLightingCapsuleStateView.m(state, lightType2);
        }
        aiLightingSectionViewBinding.d();
    }

    public final GradientSeekBar a() {
        return (GradientSeekBar) this.h.getValue();
    }

    public final VerticalWrapperLayout b() {
        return (VerticalWrapperLayout) this.i.getValue();
    }

    public final void c(boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = R$dimen.picture3d_editor_ai_lighting_section_light_name_text_size;
        } else {
            i2 = R$dimen.picture3d_editor_ai_lighting_section_light_name_text_size_small;
        }
        if (z) {
            i3 = R$dimen.picture3d_editor_ai_lighting_section_light_desc_text_size;
        } else {
            i3 = R$dimen.picture3d_editor_ai_lighting_section_light_desc_text_size_small;
        }
        View view = this.f14748a;
        ((SuitableSizeTextView) this.e.getValue()).setTextSize((float) view.getResources().getDimensionPixelSize(i2));
        ((SuitableSizeTextView) this.f.getValue()).setTextSize((float) view.getResources().getDimensionPixelSize(i3));
    }

    public final void d() {
        ViewParent viewParent;
        SuitableSizeTextView suitableSizeTextView = this.m;
        if (suitableSizeTextView != null) {
            suitableSizeTextView.setVisibility(8);
        }
        SuitableSizeTextView suitableSizeTextView2 = this.m;
        ViewGroup viewGroup = null;
        if (suitableSizeTextView2 != null) {
            viewParent = suitableSizeTextView2.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewParent;
        }
        if (viewGroup != null) {
            viewGroup.removeView(this.m);
        }
    }

    public final void e(State state, LightType lightType) {
        boolean z;
        AiLightingCapsuleStateView aiLightingCapsuleStateView;
        int i2 = 0;
        if (state != State.STATE_SUCCESS || lightType == null) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            i2 = 4;
        }
        Group group = (Group) this.g.getValue();
        if (group != null) {
            group.setVisibility(i2);
        }
        Group group2 = (Group) this.d.getValue();
        if (group2 != null) {
            group2.setVisibility(i2);
        }
        AIWatermarkView aIWatermarkView = (AIWatermarkView) this.c.getValue();
        if (aIWatermarkView != null) {
            aIWatermarkView.setVisibility(i2);
        }
        if ((z || state == State.STATE_ERROR || state == State.STATE_IDLE) && (aiLightingCapsuleStateView = this.l) != null) {
            aiLightingCapsuleStateView.h();
        }
    }

    public final void g(BaseActivity baseActivity, vpa vpa, boolean z, ioa ioa) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(vpa, "viewBus");
        Intrinsics.checkNotNullParameter(ioa, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        boolean k2 = ogj.k(baseActivity);
        AiLightingCapsuleStateView aiLightingCapsuleStateView = this.l;
        if (aiLightingCapsuleStateView != null) {
            aiLightingCapsuleStateView.post(new Runnable(k2, baseActivity, z, ioa, vpa) { // from class: com.oplus.aiunit.vision.q70
                public final /* synthetic */ boolean b;
                public final /* synthetic */ Activity c;
                public final /* synthetic */ boolean d;
                public final /* synthetic */ ioa e;
                public final /* synthetic */ vpa f;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    RectF rectF;
                    Number number;
                    Number number2;
                    int i2;
                    AiLightingSectionViewBinding aiLightingSectionViewBinding = AiLightingSectionViewBinding.this;
                    Intrinsics.checkNotNullParameter(aiLightingSectionViewBinding, "this$0");
                    Activity activity = this.c;
                    Intrinsics.checkNotNullParameter(activity, "$activity");
                    ioa ioa2 = this.e;
                    Intrinsics.checkNotNullParameter(ioa2, "$texture");
                    vpa vpa2 = this.f;
                    Intrinsics.checkNotNullParameter(vpa2, "$viewBus");
                    AiLightingCapsuleStateView aiLightingCapsuleStateView2 = aiLightingSectionViewBinding.l;
                    if (aiLightingCapsuleStateView2 != null) {
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                        layoutParams.addRule(14);
                        int i3 = 0;
                        if (this.b) {
                            layoutParams.addRule(2, R$id.title_bar_container);
                            Resources resources = activity.getResources();
                            if (resources != null) {
                                i3 = resources.getDimensionPixelSize(R$dimen.picture3d_progress_transform_capsule_landscape_margin_bottom);
                            }
                            layoutParams.bottomMargin = i3;
                        } else if (this.d) {
                            layoutParams.addRule(2, R$id.title_bar_container);
                            Resources resources2 = activity.getResources();
                            if (resources2 != null) {
                                i3 = resources2.getDimensionPixelSize(R$dimen.picture3d_progress_transform_capsule_landscape_margin_bottom);
                            }
                            layoutParams.bottomMargin = i3;
                        } else {
                            layoutParams.addRule(8, R$id.default_preview_area);
                            hm5 hm5 = (hm5) han.b(vpa2, "PreviewVM/DisplayRectWrapper");
                            if (hm5 != null) {
                                rectF = hm5.f5135a;
                            } else {
                                rectF = null;
                            }
                            if (rectF != null) {
                                number = Float.valueOf(rectF.bottom - rectF.top);
                            } else {
                                number = 0;
                            }
                            if (rectF != null) {
                                number2 = Float.valueOf(rectF.right - rectF.left);
                            } else {
                                number2 = 0;
                            }
                            Resources resources3 = activity.getResources();
                            if (resources3 != null) {
                                i3 = resources3.getDimensionPixelSize(R$dimen.photo_editor_ai_lighting_capsule_bottom_margin);
                            }
                            float height = (float) ((ioa2.getHeight() * number2.intValue()) / ioa2.getWidth());
                            float floatValue = (number.floatValue() - height) / ((float) 2);
                            if (height > number.floatValue()) {
                                i2 = -i3;
                            } else {
                                float f2 = (float) i3;
                                if (f2 > floatValue) {
                                    i2 = -((int) (f2 - floatValue));
                                } else {
                                    i2 = (int) (floatValue - f2);
                                }
                            }
                            layoutParams.bottomMargin = i2;
                        }
                        aiLightingCapsuleStateView2.setLayoutParams(layoutParams);
                    }
                    aiLightingSectionViewBinding.n.postValue(Boolean.TRUE);
                }
            });
        }
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f14748a;
    }

    public final void h(boolean z) {
        SuitableSizeTextView suitableSizeTextView = this.m;
        if (suitableSizeTextView != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(14);
            layoutParams.addRule(2, R$id.title_bar_container);
            if (!z) {
                layoutParams.bottomMargin = this.b.getContext().getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_lighting_ai_watermark_layout_margin_bottom_port);
            }
            suitableSizeTextView.setLayoutParams(layoutParams);
        }
    }
}
