package com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.oplus.aiunit.vision.vzl;
import com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CapsuleProgressView.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u001b\u0010\r\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0010\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/capsuleview/view/CapsuleProgressView;", "Lcom/oplus/gallery/foundation/ui/widget/ProgressCapsuleStateView;", "", "getCancelTextColor", "", "show", "", "setCancelBntShowOrHide", "", "s", "Lkotlin/Lazy;", "getEnhancingTxt", "()Ljava/lang/String;", "enhancingTxt", "t", "getBuildingTxt", "buildingTxt", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CapsuleProgressView extends ProgressCapsuleStateView {
    public final Lazy s;
    public final Lazy t;

    /* compiled from: CapsuleProgressView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ CapsuleProgressView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CapsuleProgressView capsuleProgressView) {
            super(0);
            this.this$0 = capsuleProgressView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_image_quality_enhance_building);
        }
    }

    /* compiled from: CapsuleProgressView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ CapsuleProgressView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CapsuleProgressView capsuleProgressView) {
            super(0);
            this.this$0 = capsuleProgressView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_image_quality_enhance_enhancing);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleProgressView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String getBuildingTxt() {
        return (String) this.t.getValue();
    }

    private final String getEnhancingTxt() {
        return (String) this.s.getValue();
    }

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public int getCancelTextColor() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return vzl.b(context);
    }

    public final void o() {
        String buildingTxt = getBuildingTxt();
        Intrinsics.checkNotNullExpressionValue(buildingTxt, "<get-buildingTxt>(...)");
        setLoadingText(buildingTxt);
    }

    public final void p() {
        String enhancingTxt = getEnhancingTxt();
        Intrinsics.checkNotNullExpressionValue(enhancingTxt, "<get-enhancingTxt>(...)");
        setLoadingText(enhancingTxt);
    }

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public void setCancelBntShowOrHide(boolean z) {
        int i;
        TextView tvActionNext = getTvActionNext();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        tvActionNext.setVisibility(i);
        n(z);
        super.setCancelBntShowOrHide(z);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        getTvActionNext().setVisibility(0);
        this.s = LazyKt.lazy(new b(this));
        this.t = LazyKt.lazy(new a(this));
    }
}
