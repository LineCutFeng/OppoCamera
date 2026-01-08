package com.oplus.gallery.photoeditor.editingvvm.ailighting.processing;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.bean.LightType;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.State;
import com.oplus.gallery.photoeditor.widget.layout.TransformCapsuleStateView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingCapsuleStateView.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\n\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001b\u0010\r\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/ailighting/processing/AiLightingCapsuleStateView;", "Lcom/oplus/gallery/photoeditor/widget/layout/TransformCapsuleStateView;", "", "y", "Lkotlin/Lazy;", "getAnalyzingNextText", "()Ljava/lang/String;", "analyzingNextText", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "getAnalyzingCurrentText", "analyzingCurrentText", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getMatchingText", "matchingText", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AiLightingCapsuleStateView extends TransformCapsuleStateView {
    public final Lazy y = LazyKt.lazy(new c(this));
    public final Lazy z = LazyKt.lazy(new b(this));
    public final Lazy A = LazyKt.lazy(new d(this));
    public LightType B = LightType.BASIC;

    /* compiled from: AiLightingCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14747a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.STATE_ANALYZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.STATE_MATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.STATE_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.STATE_SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14747a = iArr;
        }
    }

    /* compiled from: AiLightingCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ AiLightingCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AiLightingCapsuleStateView aiLightingCapsuleStateView) {
            super(0);
            this.this$0 = aiLightingCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_ai_lighting_analyzing_environment_light);
        }
    }

    /* compiled from: AiLightingCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ AiLightingCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AiLightingCapsuleStateView aiLightingCapsuleStateView) {
            super(0);
            this.this$0 = aiLightingCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_ai_lighting_analyzing_person_light);
        }
    }

    /* compiled from: AiLightingCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ AiLightingCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AiLightingCapsuleStateView aiLightingCapsuleStateView) {
            super(0);
            this.this$0 = aiLightingCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_ai_lighting_matching);
        }
    }

    /* compiled from: AiLightingCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ State $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(State state) {
            super(0);
            this.$state = state;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateCapsuleViewState] state: " + this.$state;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiLightingCapsuleStateView(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String getAnalyzingCurrentText() {
        return (String) this.z.getValue();
    }

    private final String getAnalyzingNextText() {
        return (String) this.y.getValue();
    }

    private final String getMatchingText() {
        return (String) this.A.getValue();
    }

    public final void m(State state, LightType lightType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(lightType, "lightType");
        kg8.c("AiLightingCapsuleStateView", 3, new e(state));
        int i = a.f14747a[state.ordinal()];
        if (i == 1) {
            if (!getLoadingView().isAnimating()) {
                getLoadingView().playAnimation();
            }
            String analyzingCurrentText = getAnalyzingCurrentText();
            Intrinsics.checkNotNullExpressionValue(analyzingCurrentText, "<get-analyzingCurrentText>(...)");
            String analyzingNextText = getAnalyzingNextText();
            Intrinsics.checkNotNullExpressionValue(analyzingNextText, "<get-analyzingNextText>(...)");
            l(analyzingCurrentText, analyzingNextText);
        } else if (i == 2) {
            this.B = lightType;
            g();
            String matchingText = getMatchingText();
            Intrinsics.checkNotNullExpressionValue(matchingText, "<get-matchingText>(...)");
            String string = getResources().getString(this.B.getLightMatchFlawRes());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Intrinsics.checkNotNullParameter(matchingText, "title");
            Intrinsics.checkNotNullParameter(string, "detechDesc");
            this.u = matchingText;
            this.v = string;
        } else if (i == 3) {
            i();
        } else if (i == 4) {
            h();
        }
    }
}
