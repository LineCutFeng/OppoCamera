package com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing;

import android.content.Context;
import android.util.AttributeSet;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.vzl;
import com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.AIBestTakeState;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeCapsuleStateView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0014R\u001b\u0010\t\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\f\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/AIBestTakeCapsuleStateView;", "Lcom/oplus/gallery/foundation/ui/widget/ProgressCapsuleStateView;", "", "getCancelTextColor", "", "s", "Lkotlin/Lazy;", "getRecognizingText", "()Ljava/lang/String;", "recognizingText", "t", "getOptimizingText", "optimizingText", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AIBestTakeCapsuleStateView extends ProgressCapsuleStateView {
    public final Lazy s = LazyKt.lazy(new c(this));
    public final Lazy t = LazyKt.lazy(new b(this));

    /* compiled from: AIBestTakeCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14705a;

        static {
            int[] iArr = new int[AIBestTakeState.values().length];
            try {
                iArr[AIBestTakeState.RECOGNIZING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AIBestTakeState.RECOGNIZING_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AIBestTakeState.OPTIMIZING_FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14705a = iArr;
        }
    }

    /* compiled from: AIBestTakeCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ AIBestTakeCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AIBestTakeCapsuleStateView aIBestTakeCapsuleStateView) {
            super(0);
            this.this$0 = aIBestTakeCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.photoeditorpage_best_take_replacing_emoji);
        }
    }

    /* compiled from: AIBestTakeCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ AIBestTakeCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AIBestTakeCapsuleStateView aIBestTakeCapsuleStateView) {
            super(0);
            this.this$0 = aIBestTakeCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.photoeditorpage_best_take_identifying);
        }
    }

    /* compiled from: AIBestTakeCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ AIBestTakeState $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AIBestTakeState aIBestTakeState) {
            super(0);
            this.$state = aIBestTakeState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateCapsuleViewState] state: " + this.$state;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIBestTakeCapsuleStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        getTvActionNext().setVisibility(0);
    }

    private final String getOptimizingText() {
        return (String) this.t.getValue();
    }

    private final String getRecognizingText() {
        return (String) this.s.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0056  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int o(com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.b r3) {
        /*
            boolean r0 = com.oplus.aiunit.vision.kw6.t(r3)
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$ScreenMode> r1 = r3.g
            T r1 = r1.f14056a
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$ScreenMode r2 = com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.ScreenMode.LARGE
            if (r1 == r2) goto L_0x001c
            com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm$a r1 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.Companion
            r1.getClass()
            com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm r3 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.a.a(r3)
            com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm r1 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.STANDARD_PORTRAIT_MIDDLE
            if (r3 != r1) goto L_0x001a
            goto L_0x001c
        L_0x001a:
            r3 = 0
            goto L_0x001d
        L_0x001c:
            r3 = 1
        L_0x001d:
            r1 = 0
            java.lang.String r2 = "context"
            if (r0 != 0) goto L_0x0050
            if (r3 == 0) goto L_0x0025
            goto L_0x0050
        L_0x0025:
            android.content.Context r3 = com.oplus.aiunit.vision.zt4.f13129a
            if (r3 == 0) goto L_0x002a
            goto L_0x002e
        L_0x002a:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r3 = r1
        L_0x002e:
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = r3.widthPixels
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            if (r0 == 0) goto L_0x003e
            r1 = r0
            goto L_0x0041
        L_0x003e:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L_0x0041:
            android.content.res.Resources r0 = r1.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.heightPixels
            int r3 = java.lang.Math.min(r3, r0)
            return r3
        L_0x0050:
            android.content.Context r3 = com.oplus.aiunit.vision.zt4.f13129a
            if (r3 == 0) goto L_0x0056
            r1 = r3
            goto L_0x0059
        L_0x0056:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L_0x0059:
            android.content.res.Resources r3 = r1.getResources()
            int r0 = com.oplus.gallery.photoeditor.R$dimen.picture3d_progress_capsule_width
            int r3 = r3.getDimensionPixelSize(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeCapsuleStateView.o(com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b):int");
    }

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public int getCancelTextColor() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return vzl.b(context);
    }

    public final void p(AIBestTakeState aIBestTakeState) {
        Intrinsics.checkNotNullParameter(aIBestTakeState, "state");
        kg8.c("AIBestTakeCapsuleStateView", 3, new d(aIBestTakeState));
        int i = a.f14705a[aIBestTakeState.ordinal()];
        if (i == 1) {
            String recognizingText = getRecognizingText();
            Intrinsics.checkNotNullExpressionValue(recognizingText, "<get-recognizingText>(...)");
            setLoadingText(recognizingText);
        } else if (i == 2 || i == 3) {
            String optimizingText = getOptimizingText();
            Intrinsics.checkNotNullExpressionValue(optimizingText, "<get-optimizingText>(...)");
            setLoadingText(optimizingText);
        }
    }
}
