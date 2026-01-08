package com.oplus.gallery.photoeditor.editingvvm.ailighting;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.StringRes;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.lifecycle.LiveData;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.fj2;
import com.oplus.aiunit.vision.g60;
import com.oplus.aiunit.vision.gt0;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.i70;
import com.oplus.aiunit.vision.i7l;
import com.oplus.aiunit.vision.ioa;
import com.oplus.aiunit.vision.j70;
import com.oplus.aiunit.vision.k70;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.l70;
import com.oplus.aiunit.vision.m70;
import com.oplus.aiunit.vision.n70;
import com.oplus.aiunit.vision.o70;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.p2g;
import com.oplus.aiunit.vision.p70;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.qde;
import com.oplus.aiunit.vision.t70;
import com.oplus.aiunit.vision.tt3;
import com.oplus.aiunit.vision.vb;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.w9;
import com.oplus.aiunit.vision.xf6;
import com.oplus.aiunit.vision.y60;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.bean.LightType;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.processing.AiLightingCapsuleStateView;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.Reason;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.State;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.ui.AiLightingSectionViewBinding;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.ui.GradientSeekBar;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;
import com.oplus.gallery.photoeditor.widget.layout.TransformCapsuleStateView;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import com.oplus.vfxsdk.common.perf.Stat;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import com.oplus.vfxsdk.naive.parse.COEView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* compiled from: AiLightingSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/ailighting/AiLightingSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AiLightingSection extends BaseEditingSection {
    public static final doj B = new doj(AiLightingSection.class);
    public AiLightingSectionViewBinding q;
    public g60 r;
    public ioa s;
    public boolean z;
    public final Lazy t = LazyKt.lazy(new g(this));
    public State u = State.STATE_IDLE;
    public final Lazy v = LazyKt.lazy(e.INSTANCE);
    public final h w = new h(this);
    public final c x = new c(this);
    public final f y = new f(this);
    public final d A = new d(this);

    /* compiled from: AiLightingSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14745a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.STATE_IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.STATE_ANALYZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.STATE_MATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.STATE_SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[State.STATE_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f14745a = iArr;
            int[] iArr2 = new int[Reason.values().length];
            try {
                iArr2[Reason.CANCELLED_BY_USER.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Reason.PHOTOS_POSE_RISKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Reason.SERVER_MORE_USAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[Reason.EXCESSIVE_USAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[Reason.NETWORK_DISCONNECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[Reason.WEAK_NETWORK.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[Reason.NETWORK_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[Reason.NO_PERSON.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            b = iArr2;
        }
    }

    /* compiled from: AiLightingSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<ioa, Unit> {
        final /* synthetic */ AiLightingSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AiLightingSection aiLightingSection) {
            super(1);
            this.this$0 = aiLightingSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ioa ioa) {
            invoke(ioa);
            return Unit.INSTANCE;
        }

        public final void invoke(ioa ioa) {
            Intrinsics.checkNotNullParameter(ioa, "it");
            AiLightingSection aiLightingSection = this.this$0;
            aiLightingSection.s = ioa;
            AiLightingSectionViewBinding aiLightingSectionViewBinding = aiLightingSection.q;
            if (aiLightingSectionViewBinding != null) {
                aiLightingSectionViewBinding.g(aiLightingSection.f, aiLightingSection.j, aiLightingSection.z, ioa);
            }
        }
    }

    /* compiled from: AiLightingSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Float, Unit> {
        final /* synthetic */ AiLightingSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AiLightingSection aiLightingSection) {
            super(1);
            this.this$0 = aiLightingSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            g60 g60 = this.this$0.r;
        }
    }

    /* compiled from: AiLightingSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: AiLightingSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function2<Float, Boolean, Unit> {
        final /* synthetic */ AiLightingSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(AiLightingSection aiLightingSection) {
            super(2);
            this.this$0 = aiLightingSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Boolean bool) {
            invoke(f.floatValue(), bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f, boolean z) {
            if (z) {
                AiLightingSection aiLightingSection = this.this$0;
                doj doj = AiLightingSection.B;
                han.e(aiLightingSection.j, "AiLightingVM/AdjustStrength", Float.valueOf(f));
            }
        }
    }

    /* compiled from: AiLightingSection.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<ResponsiveUIModel> {
        final /* synthetic */ AiLightingSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(AiLightingSection aiLightingSection) {
            super(0);
            this.this$0 = aiLightingSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ResponsiveUIModel invoke() {
            AiLightingSection aiLightingSection = this.this$0;
            doj doj = AiLightingSection.B;
            BaseActivity baseActivity = aiLightingSection.f;
            return new ResponsiveUIModel((Context) baseActivity, baseActivity.getResources().getDisplayMetrics().widthPixels, 0).chooseMargin(MarginType.MARGIN_LARGE);
        }
    }

    /* compiled from: AiLightingSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<y60, Unit> {
        final /* synthetic */ AiLightingSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(AiLightingSection aiLightingSection) {
            super(1);
            this.this$0 = aiLightingSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(y60 y60) {
            invoke(y60);
            return Unit.INSTANCE;
        }

        public final void invoke(y60 y60) {
            AiLightingSectionViewBinding aiLightingSectionViewBinding;
            Context context;
            int i;
            Intrinsics.checkNotNullParameter(y60, "result");
            AiLightingSection aiLightingSection = this.this$0;
            State state = y60.f12421a;
            aiLightingSection.u = state;
            int i2 = a.f14745a[state.ordinal()];
            LightType lightType = null;
            Unit unit = null;
            if (i2 != 1) {
                Map<String, Object> map = y60.c;
                if (i2 == 2) {
                    if (map != null) {
                        Object obj = map.get("ResultCoeBitmap");
                        Bitmap bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
                        if (bitmap != null) {
                            if (!(bi8.f2380a ? ((Boolean) ci8.P2.getValue()).booleanValue() : false) && aiLightingSection.r == null && (context = aiLightingSection.h) != null) {
                                g60 g60 = new g60(new fj2(context, bitmap.getColorSpace()), new i70(aiLightingSection));
                                aiLightingSection.f0(g60.c, aiLightingSection.c.e().findViewById(R$id.compare_button));
                                aiLightingSection.r = g60;
                                Unit unit2 = Unit.INSTANCE;
                            }
                            AiLightingSectionViewBinding aiLightingSectionViewBinding2 = aiLightingSection.q;
                            if (aiLightingSectionViewBinding2 != null) {
                                Intrinsics.checkNotNullParameter(aiLightingSection, "lifecycleOwner");
                                aiLightingSectionViewBinding2.e(State.STATE_ANALYZE, null);
                                AiLightingCapsuleStateView aiLightingCapsuleStateView = aiLightingSectionViewBinding2.l;
                                if (aiLightingCapsuleStateView != null) {
                                    aiLightingCapsuleStateView.post(new w9(1, aiLightingSectionViewBinding2, aiLightingSection));
                                }
                            }
                            if (Intrinsics.areEqual(map.get("ResultIsRelight"), Boolean.TRUE) && (aiLightingSectionViewBinding = aiLightingSection.q) != null) {
                                boolean z = aiLightingSection.z;
                                if (aiLightingSectionViewBinding.m == null) {
                                    Context context2 = aiLightingSectionViewBinding.f14748a.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                    SuitableSizeTextView suitableSizeTextView = new SuitableSizeTextView(context2, null, 6, 0);
                                    suitableSizeTextView.setText(suitableSizeTextView.getResources().getString(R$string.picture3d_editor_text_ai_lighting_relight_toast));
                                    suitableSizeTextView.setEllipsize(TextUtils.TruncateAt.END);
                                    suitableSizeTextView.setMaxLines(1);
                                    suitableSizeTextView.setTextColor(suitableSizeTextView.getResources().getColor(R$color.photo_editor_ai_lighting_relight_hint_color, null));
                                    suitableSizeTextView.a(suitableSizeTextView.getResources().getDimension(R$dimen.picture3d_group_photo_ai_watermark_text_size));
                                    aiLightingSectionViewBinding.m = suitableSizeTextView;
                                    Unit unit3 = Unit.INSTANCE;
                                }
                                aiLightingSectionViewBinding.h(z);
                                ViewParent parent = aiLightingSectionViewBinding.b.findViewById(R$id.title_bar_container).getParent();
                                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                ViewGroup viewGroup = (ViewGroup) parent;
                                viewGroup.removeView(aiLightingSectionViewBinding.m);
                                viewGroup.addView(aiLightingSectionViewBinding.m);
                                SuitableSizeTextView suitableSizeTextView2 = aiLightingSectionViewBinding.m;
                                if (suitableSizeTextView2 != null) {
                                    suitableSizeTextView2.bringToFront();
                                }
                            }
                            g60 g602 = aiLightingSection.r;
                            if (g602 != null) {
                                g602.c(new gt0(bitmap));
                            }
                            g60 g603 = aiLightingSection.r;
                            if (g603 != null) {
                                g603.c.setVisibility(0);
                                g603.f4433a.f4161a.start();
                            }
                        }
                    }
                    aiLightingSection.A0(aiLightingSection.z);
                } else if (i2 != 3) {
                    int i3 = -1;
                    if (i2 != 4) {
                        if (i2 == 5) {
                            AiLightingSectionViewBinding aiLightingSectionViewBinding3 = aiLightingSection.q;
                            if (aiLightingSectionViewBinding3 != null) {
                                State state2 = State.STATE_ERROR;
                                aiLightingSectionViewBinding3.e(state2, null);
                                LightType lightType2 = LightType.BASIC;
                                AiLightingCapsuleStateView aiLightingCapsuleStateView2 = aiLightingSectionViewBinding3.l;
                                if (aiLightingCapsuleStateView2 != null) {
                                    aiLightingCapsuleStateView2.m(state2, lightType2);
                                }
                                aiLightingSectionViewBinding3.d();
                            }
                            Reason reason = y60.b;
                            if (reason != null) {
                                i3 = a.b[reason.ordinal()];
                            }
                            switch (i3) {
                                case 1:
                                    aiLightingSection.B0(true, false, true);
                                    break;
                                case 2:
                                    if (((Boolean) aiLightingSection.v.getValue()).booleanValue()) {
                                        i = R$string.picture3d_editor_text_ai_portrait_glow_photo_refuse;
                                    } else {
                                        i = R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea;
                                    }
                                    aiLightingSection.z0(new xf6(null, aiLightingSection.f.getString(i), null, null, null, false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, null, null, new n70(aiLightingSection), 8059));
                                    break;
                                case 3:
                                    aiLightingSection.x0(R$string.picture3d_editor_text_function_is_too_many_people_using);
                                    break;
                                case 4:
                                    aiLightingSection.x0(R$string.picture3d_editor_text_function_use_frequently_tips);
                                    break;
                                case 5:
                                    aiLightingSection.z0(vb.a(new m70(aiLightingSection)));
                                    break;
                                case 6:
                                    aiLightingSection.z0(vb.a(new o70(aiLightingSection)));
                                    break;
                                case 7:
                                    aiLightingSection.x0(vb.b(R$string.picture3d_editor_text_network_error));
                                    break;
                                case 8:
                                    aiLightingSection.B0(true, false, true);
                                    aiLightingSection.z0(new NotificationAction.ToastAction(Integer.valueOf(R$string.picture3d_editor_text_ai_lighting_photo_not_person_try_again), null, null, 6));
                                    aiLightingSection.y0();
                                    break;
                                default:
                                    aiLightingSection.x0(R$string.picture3d_editor_text_ai_lighting_analysis_fail);
                                    break;
                            }
                            g60 g604 = aiLightingSection.r;
                            if (g604 != null) {
                                g604.c.setVisibility(4);
                                g604.f4433a.f4161a.stop();
                            }
                            aiLightingSection.A0(aiLightingSection.z);
                        }
                    } else if (map != null) {
                        Object obj2 = map.get("ResultBitmap");
                        Bitmap bitmap2 = obj2 instanceof Bitmap ? (Bitmap) obj2 : null;
                        Object obj3 = map.get("ResultProcessingLightType");
                        LightType lightType3 = obj3 instanceof LightType ? (LightType) obj3 : null;
                        AiLightingSectionViewBinding aiLightingSectionViewBinding4 = aiLightingSection.q;
                        if (aiLightingSectionViewBinding4 != null) {
                            if (lightType3 != null) {
                                i3 = AiLightingSectionViewBinding.a.f14749a[lightType3.ordinal()];
                            }
                            if (i3 == 1) {
                                GradientSeekBar a2 = aiLightingSectionViewBinding4.a();
                                if (a2 != null) {
                                    a2.c(R$color.photo_editor_ai_lighting_seek_bar_nature_progress_start, R$color.photo_editor_ai_lighting_seek_bar_nature_progress_end);
                                }
                            } else {
                                GradientSeekBar a3 = aiLightingSectionViewBinding4.a();
                                if (a3 != null) {
                                    a3.c(R$color.photo_editor_ai_lighting_seek_bar_outline_progress_start, R$color.photo_editor_ai_lighting_seek_bar_outline_progress_end);
                                }
                            }
                        }
                        if (bitmap2 != null) {
                            g60 g605 = aiLightingSection.r;
                            if (g605 != null) {
                                g605.c(new p2g(bitmap2, new p70(aiLightingSection, lightType3, bitmap2)));
                                unit = Unit.INSTANCE;
                            }
                            if (unit == null) {
                                AiLightingSectionViewBinding aiLightingSectionViewBinding5 = aiLightingSection.q;
                                if (aiLightingSectionViewBinding5 != null) {
                                    AiLightingSectionViewBinding.f(aiLightingSectionViewBinding5, lightType3, aiLightingSection.y);
                                }
                                bitmap2.recycle();
                            }
                        }
                    }
                } else {
                    AiLightingSectionViewBinding aiLightingSectionViewBinding6 = aiLightingSection.q;
                    if (aiLightingSectionViewBinding6 != null) {
                        Intrinsics.checkNotNullParameter(y60, "result");
                        State state3 = State.STATE_MATCH;
                        aiLightingSectionViewBinding6.e(state3, null);
                        Object obj4 = map != null ? map.get("ResultProcessingLightType") : null;
                        if (obj4 instanceof LightType) {
                            lightType = (LightType) obj4;
                        }
                        if (lightType == null) {
                            lightType = LightType.BASIC;
                        }
                        AiLightingCapsuleStateView aiLightingCapsuleStateView3 = aiLightingSectionViewBinding6.l;
                        if (aiLightingCapsuleStateView3 != null) {
                            aiLightingCapsuleStateView3.m(state3, lightType);
                        }
                    }
                }
            } else {
                AiLightingSectionViewBinding aiLightingSectionViewBinding7 = aiLightingSection.q;
                if (aiLightingSectionViewBinding7 != null) {
                    aiLightingSectionViewBinding7.e(State.STATE_IDLE, null);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiLightingSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public final void A0(boolean z) {
        MotionLayout motionLayout;
        ala<EditingFragment, EditingVM> ala = this.c;
        View findViewById = ala.e().findViewById(R$id.compare_button);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        EditorCompareButton editorCompareButton = (EditorCompareButton) findViewById;
        Context requireContext = ala.Y().requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        boolean k = ogj.k(requireContext);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        Resources resources = ala.e().getResources();
        if (k) {
            int i = R$id.default_preview_area;
            layoutParams.addRule(8, i);
            if (z) {
                layoutParams.addRule(19, i);
            } else {
                layoutParams.addRule(21);
                layoutParams.setMarginEnd(resources.getDimensionPixelSize(R$dimen.photo_editor_ai_lighting_compare_button_end_margin));
            }
        } else if (z) {
            int i2 = R$id.default_preview_area;
            layoutParams.addRule(19, i2);
            layoutParams.addRule(8, i2);
        } else {
            int i3 = R$id.default_preview_area;
            layoutParams.addRule(19, i3);
            layoutParams.addRule(8, i3);
            layoutParams.bottomMargin = -resources.getDimensionPixelSize(R$dimen.photo_editor_ai_lighting_compare_button_end_margin_bottom);
        }
        editorCompareButton.setLayoutParams(layoutParams);
        AiLightingSectionViewBinding aiLightingSectionViewBinding = this.q;
        if (aiLightingSectionViewBinding != null) {
            State state = this.u;
            AppUiResponder.b k2 = ala.Y().k();
            ResponsiveUIModel responsiveUIModel = (ResponsiveUIModel) this.t.getValue();
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(k2, "config");
            Intrinsics.checkNotNullParameter(responsiveUIModel, "uiModel");
            if (state == State.STATE_SUCCESS) {
                View view = aiLightingSectionViewBinding.f14748a;
                if (view instanceof MotionLayout) {
                    motionLayout = (MotionLayout) view;
                } else {
                    motionLayout = null;
                }
                if (motionLayout != null) {
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    boolean k3 = ogj.k(context);
                    boolean z2 = false;
                    if (k3) {
                        aiLightingSectionViewBinding.b().setOrientation(0);
                        aiLightingSectionViewBinding.b().setRotation(0.0f);
                        motionLayout.jumpToState(R$id.ai_lighting_big_screen);
                        aiLightingSectionViewBinding.c(true);
                    } else if (kw6.t(k2)) {
                        aiLightingSectionViewBinding.b().setOrientation(1);
                        aiLightingSectionViewBinding.b().setRotation(180.0f);
                        motionLayout.jumpToState(R$id.ai_lighting_landscape);
                        aiLightingSectionViewBinding.c(k3);
                    } else {
                        aiLightingSectionViewBinding.b().setOrientation(0);
                        aiLightingSectionViewBinding.b().setRotation(0.0f);
                        motionLayout.jumpToState(R$id.ai_lighting_portrait);
                        aiLightingSectionViewBinding.c(true);
                    }
                    int roundToInt = MathKt.roundToInt(((float) (view.getWidth() - responsiveUIModel.calculateGridWidth(view.getResources().getInteger(R$integer.picture_ai_lighting_seekbar_column)))) / 2.0f);
                    if (aiLightingSectionViewBinding.b().getRotation() == 0.0f) {
                        z2 = true;
                    }
                    Lazy lazy = aiLightingSectionViewBinding.k;
                    Lazy lazy2 = aiLightingSectionViewBinding.j;
                    if (z2) {
                        ImageView imageView = (ImageView) lazy2.getValue();
                        Intrinsics.checkNotNullExpressionValue(imageView, "<get-imageBrightnessLow>(...)");
                        zln.p(imageView, roundToInt, 0, 0, 0, 14);
                        ImageView imageView2 = (ImageView) lazy.getValue();
                        Intrinsics.checkNotNullExpressionValue(imageView2, "<get-imageBrightnessHigh>(...)");
                        zln.p(imageView2, 0, 0, roundToInt, 0, 11);
                        return;
                    }
                    ImageView imageView3 = (ImageView) lazy2.getValue();
                    Intrinsics.checkNotNullExpressionValue(imageView3, "<get-imageBrightnessLow>(...)");
                    zln.p(imageView3, 0, roundToInt, 0, 0, 13);
                    ImageView imageView4 = (ImageView) lazy.getValue();
                    Intrinsics.checkNotNullExpressionValue(imageView4, "<get-imageBrightnessHigh>(...)");
                    zln.p(imageView4, 0, 0, 0, roundToInt, 7);
                }
            }
        }
    }

    public final void B0(boolean z, boolean z2, boolean z3) {
        Boolean bool = Boolean.TRUE;
        han.e(this.j, "AiLightingVM/UpdateOperatingViewState", bool, Boolean.valueOf(z2), bool);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return R$layout.photoeditorpage_ai_lighting;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        g60 g60 = this.r;
        if (g60 != null) {
            g60.c.post(new tt3(g60, 2));
        }
        boolean t = kw6.t(pd6.f8441a);
        this.z = t;
        ioa ioa = this.s;
        if (ioa != null) {
            AiLightingSectionViewBinding aiLightingSectionViewBinding = this.q;
            if (aiLightingSectionViewBinding != null) {
                aiLightingSectionViewBinding.g(this.f, this.j, t, ioa);
            }
            AiLightingSectionViewBinding aiLightingSectionViewBinding2 = this.q;
            if (aiLightingSectionViewBinding2 != null) {
                aiLightingSectionViewBinding2.h(this.z);
            }
        }
        A0(this.z);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.photo_editor_ui_framework;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        AiLightingSectionViewBinding aiLightingSectionViewBinding;
        LiveData<TransformCapsuleStateView.CapsuleTransformState> capsuleStateLiveData;
        super.onCreate();
        ala<EditingFragment, EditingVM> ala = this.c;
        this.z = kw6.t(ala.Y().k());
        View view = this.d;
        if (view != null) {
            this.q = new AiLightingSectionViewBinding(view, ala.e());
        }
        Context context = this.h;
        if (!(context == null || (aiLightingSectionViewBinding = this.q) == null)) {
            j70 j70 = new j70(this);
            k70 k70 = new k70(this);
            l70 l70 = new l70(this);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(j70, "addBaseCallback");
            Intrinsics.checkNotNullParameter(k70, "exitCallback");
            Intrinsics.checkNotNullParameter(l70, "capsuleHideCallback");
            AiLightingCapsuleStateView aiLightingCapsuleStateView = new AiLightingCapsuleStateView(context);
            aiLightingSectionViewBinding.l = aiLightingCapsuleStateView;
            aiLightingCapsuleStateView.setVisibility(4);
            j70.invoke((j70) aiLightingCapsuleStateView);
            aiLightingCapsuleStateView.setActionNextClickListener(new View.OnClickListener(k70) { // from class: com.oplus.aiunit.vision.r70
                public final /* synthetic */ Function0 b;

                {
                    this.b = r2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AiLightingCapsuleStateView aiLightingCapsuleStateView2 = AiLightingCapsuleStateView.this;
                    Intrinsics.checkNotNullParameter(aiLightingCapsuleStateView2, "$this_apply");
                    Function0 function0 = this.b;
                    Intrinsics.checkNotNullParameter(function0, "$exitCallback");
                    aiLightingCapsuleStateView2.h();
                    function0.invoke();
                }
            });
            aiLightingCapsuleStateView.bringToFront();
            AiLightingCapsuleStateView aiLightingCapsuleStateView2 = aiLightingSectionViewBinding.l;
            if (!(aiLightingCapsuleStateView2 == null || (capsuleStateLiveData = aiLightingCapsuleStateView2.getCapsuleStateLiveData()) == null)) {
                bd2.e(capsuleStateLiveData, this, new t70(l70));
            }
        }
        A0(this.z);
        vpa vpa = this.j;
        han.l(vpa, "AiLightingVM/PageStateProcessingResult", this.w);
        han.l(vpa, "PreviewVM/HdrSdrRatio", this.A);
        han.l(vpa, "PreviewVM/CurrentTexture", this.x);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        ViewParent viewParent;
        ViewGroup viewGroup;
        super.onDestroy();
        ViewGroup viewGroup2 = this.e;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        AiLightingSectionViewBinding aiLightingSectionViewBinding = this.q;
        ViewGroup viewGroup3 = null;
        if (aiLightingSectionViewBinding != null) {
            AiLightingCapsuleStateView aiLightingCapsuleStateView = aiLightingSectionViewBinding.l;
            if (aiLightingCapsuleStateView != null) {
                viewParent = aiLightingCapsuleStateView.getParent();
            } else {
                viewParent = null;
            }
            if (viewParent instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewParent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(aiLightingSectionViewBinding.l);
            }
            aiLightingSectionViewBinding.d();
            View findViewById = aiLightingSectionViewBinding.b.findViewById(R$id.toolbar_container);
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
            GradientSeekBar a2 = aiLightingSectionViewBinding.a();
            if (a2 != null) {
                a2.setOnSeekBarChangeListener(null);
            }
        }
        vpa vpa = this.j;
        vpa.h("AiLightingVM/PageStateProcessingResult", this.w);
        vpa.h("PreviewVM/HdrSdrRatio", this.A);
        vpa.h("PreviewVM/CurrentTexture", this.x);
        g60 g60 = this.r;
        if (g60 != null) {
            COEView cOEView = g60.f4433a.f4161a;
            COERenderer renderer = cOEView.getRenderer();
            if (renderer != null) {
                renderer.setAnimListener(null);
            }
            cOEView.releaseEngine();
            cOEView.onDestroy();
            Stat stat = i7l.f5379a;
            stat.f16219a.clear();
            stat.b.clear();
            FrameLayout frameLayout = g60.c;
            ViewParent parent = frameLayout.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup3 = (ViewGroup) parent;
            }
            if (viewGroup3 != null) {
                viewGroup3.removeView(frameLayout);
            }
            g60.f.f7192a.clear();
        }
    }

    public final void x0(@StringRes int i) {
        z0(new xf6(null, this.f.getString(i), null, null, null, false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_retry), Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_runtime_permission_runtime_cancel), null, null, new b(this), 7803));
    }

    public final void y0() {
        han.e(this.j, "OperatingVM/Action", new qde(R$id.editor_id_text_action_cancel));
    }

    public final void z0(NotificationAction notificationAction) {
        han.e(this.j, "NotificationVM/NotificationAction", notificationAction);
    }

    /* compiled from: AiLightingSection.kt */
    /* loaded from: classes10.dex */
    public static final class b implements NotificationAction.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AiLightingSection f14746a;

        public b(AiLightingSection aiLightingSection) {
            this.f14746a = aiLightingSection;
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void a() {
            doj doj = AiLightingSection.B;
            AiLightingSection aiLightingSection = this.f14746a;
            aiLightingSection.B0(true, false, true);
            aiLightingSection.y0();
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void d(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            doj doj = AiLightingSection.B;
            han.e(this.f14746a.j, "AiLightingVM/AlgoRetry", new Object[0]);
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void b() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void c() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void onDismiss() {
        }
    }
}
