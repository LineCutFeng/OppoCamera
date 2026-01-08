package com.oplus.gallery.collagepage.ui.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.TextView;
import com.coui.appcompat.cardview.COUICardView;
import com.oplus.aiunit.vision.d0m;
import com.oplus.gallery.collagepage.R$color;
import com.oplus.gallery.collagepage.R$raw;
import com.oplus.gallery.collagepage.R$string;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PopoutCapsuleProgressView.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/widget/PopoutCapsuleProgressView;", "Lcom/oplus/gallery/foundation/ui/widget/ProgressCapsuleStateView;", "", "getCancelTextColor", "", "show", "", "setCancelBntShowOrHide", "", "title", "setText", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPopoutCapsuleProgressView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopoutCapsuleProgressView.kt\ncom/oplus/gallery/collagepage/ui/widget/PopoutCapsuleProgressView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,132:1\n262#2,2:133\n262#2,2:135\n*S KotlinDebug\n*F\n+ 1 PopoutCapsuleProgressView.kt\ncom/oplus/gallery/collagepage/ui/widget/PopoutCapsuleProgressView\n*L\n46#1:133,2\n63#1:135,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PopoutCapsuleProgressView extends ProgressCapsuleStateView {
    public boolean s;
    public String t;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PopoutCapsuleProgressView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public final String f() {
        return this.t;
    }

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public int getCancelTextColor() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return d0m.a(context);
    }

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public final void k(boolean z) {
        if (z) {
            getProgressCapsuleCard().setCardRoundCornerRadius((float) getMultiLineCapsuleRadius());
        } else {
            getProgressCapsuleCard().setCardRoundCornerRadius((float) getSingleLineCapsuleRadius());
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        String string = getResources().getString(R$string.collage_breaking_asset_bounds);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.t = string;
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

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "title");
        float measureText = getTvTitle().getPaint().measureText(str);
        int paddingEnd = getTvTitle().getPaddingEnd() + getTvTitle().getPaddingStart();
        boolean z = true;
        int ceil = (int) ((float) Math.ceil((double) (measureText + ((float) paddingEnd) + ((float) 1))));
        getTvTitle().setText(str);
        int c = c();
        if (c >= ceil || c - paddingEnd <= 0) {
            z = false;
        }
        k(z);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PopoutCapsuleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        String string = getResources().getString(R$string.collage_breaking_asset_bounds);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.t = string;
        getTvActionNext().setVisibility(0);
        getLoadingView().setAnimation(R$raw.collage_popout_progress_anim);
        ((COUICardView) findViewById(R$id.progress_capsule_card)).setCardBackgroundColor(getResources().getColor(R$color.collage_popout_progress_background_color, null));
    }
}
