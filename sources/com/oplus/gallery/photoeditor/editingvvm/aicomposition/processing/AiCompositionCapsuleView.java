package com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing;

import android.content.Context;
import android.util.AttributeSet;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.vzl;
import com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionProgressStage;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCompositionCapsuleView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0014R\u001b\u0010\t\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\f\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001b\u0010\u000f\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/AiCompositionCapsuleView;", "Lcom/oplus/gallery/foundation/ui/widget/ProgressCapsuleStateView;", "", "getCancelTextColor", "", "s", "Lkotlin/Lazy;", "getStageTextAdjust", "()Ljava/lang/String;", "stageTextAdjust", "t", "getStageTextFilter", "stageTextFilter", "u", "getStageTextComposition", "stageTextComposition", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAiCompositionCapsuleView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionCapsuleView.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/AiCompositionCapsuleView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n1855#2,2:154\n*S KotlinDebug\n*F\n+ 1 AiCompositionCapsuleView.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/AiCompositionCapsuleView\n*L\n142#1:154,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AiCompositionCapsuleView extends ProgressCapsuleStateView {
    public static final /* synthetic */ int y = 0;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public long v;
    public AiCompositionProgressStage w;
    public final LinkedList<Runnable> x;

    /* compiled from: AiCompositionCapsuleView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14718a;

        static {
            int[] iArr = new int[AiCompositionProgressStage.values().length];
            try {
                iArr[AiCompositionProgressStage.STAGE_ADJUST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiCompositionProgressStage.STAGE_FILTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AiCompositionProgressStage.STAGE_COMPOSITION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14718a = iArr;
        }
    }

    /* compiled from: AiCompositionCapsuleView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ AiCompositionCapsuleView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AiCompositionCapsuleView aiCompositionCapsuleView) {
            super(0);
            this.this$0 = aiCompositionCapsuleView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_ai_composition_stage_auto_adjusting);
        }
    }

    /* compiled from: AiCompositionCapsuleView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ AiCompositionCapsuleView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AiCompositionCapsuleView aiCompositionCapsuleView) {
            super(0);
            this.this$0 = aiCompositionCapsuleView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_ai_composition_stage_find_best_composition);
        }
    }

    /* compiled from: AiCompositionCapsuleView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ AiCompositionCapsuleView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AiCompositionCapsuleView aiCompositionCapsuleView) {
            super(0);
            this.this$0 = aiCompositionCapsuleView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_ai_composition_stag_match_filter);
        }
    }

    /* compiled from: AiCompositionCapsuleView.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ AiCompositionProgressStage $stage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(AiCompositionProgressStage aiCompositionProgressStage) {
            super(0);
            this.$stage = aiCompositionProgressStage;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateStage -> " + this.$stage;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiCompositionCapsuleView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String getStageTextAdjust() {
        return (String) this.s.getValue();
    }

    private final String getStageTextComposition() {
        return (String) this.u.getValue();
    }

    private final String getStageTextFilter() {
        return (String) this.t.getValue();
    }

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public int getCancelTextColor() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return vzl.b(context);
    }

    public final void o(AiCompositionProgressStage aiCompositionProgressStage) {
        kg8.c("AiCompositionStageView", 3, new e(aiCompositionProgressStage));
        setVisibility(0);
        int i = a.f14718a[aiCompositionProgressStage.ordinal()];
        if (i == 1) {
            String stageTextAdjust = getStageTextAdjust();
            Intrinsics.checkNotNullExpressionValue(stageTextAdjust, "<get-stageTextAdjust>(...)");
            setLoadingText(stageTextAdjust);
        } else if (i == 2) {
            String stageTextFilter = getStageTextFilter();
            Intrinsics.checkNotNullExpressionValue(stageTextFilter, "<get-stageTextFilter>(...)");
            setLoadingText(stageTextFilter);
        } else if (i != 3) {
            removeCallbacks(null);
            for (Runnable runnable : this.x) {
                removeCallbacks(runnable);
            }
            setVisibility(8);
            this.v = 0;
        } else {
            String stageTextComposition = getStageTextComposition();
            Intrinsics.checkNotNullExpressionValue(stageTextComposition, "<get-stageTextComposition>(...)");
            setLoadingText(stageTextComposition);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiCompositionCapsuleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        getTvActionNext().setVisibility(0);
        this.s = LazyKt.lazy(new b(this));
        this.t = LazyKt.lazy(new d(this));
        this.u = LazyKt.lazy(new c(this));
        this.w = AiCompositionProgressStage.IDLE;
        this.x = new LinkedList<>();
    }
}
