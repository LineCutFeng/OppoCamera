package com.oplus.gallery.foundation.ui.tiny;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.statement.PrivacyItem;
import com.oplus.aiunit.vision.enj;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.foundation.ui.R$layout;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TinyCheckBoxItemView.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/foundation/ui/tiny/TinyCheckBoxItemView;", "Landroid/widget/LinearLayout;", "Lcom/coui/appcompat/statement/PrivacyItem;", "privacyItem", "", "setPrivacyItem", "getPrivacyItem", "Lcom/coui/appcompat/checkbox/COUICheckBox$OnStateChangeListener;", "listener", "setOnStateChangeListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TinyCheckBoxItemView extends LinearLayout {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public PrivacyItem f14024a;
    public final COUICheckBox b;
    public final SuitableSizeTextView c;
    public final SuitableSizeTextView d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TinyCheckBoxItemView(Context context, AttributeSet attributeSet, int i) {
        super(context);
        SuitableSizeTextView suitableSizeTextView;
        Intrinsics.checkNotNullParameter(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R$layout.common_layout_privacy_checkbox_tiny, this);
        View findViewById = inflate.findViewById(R$id.checkbox_title);
        SuitableSizeTextView suitableSizeTextView2 = null;
        if (findViewById instanceof SuitableSizeTextView) {
            suitableSizeTextView = (SuitableSizeTextView) findViewById;
        } else {
            suitableSizeTextView = null;
        }
        this.c = suitableSizeTextView;
        View findViewById2 = inflate.findViewById(R$id.checkbox_summary);
        this.d = findViewById2 instanceof SuitableSizeTextView ? (SuitableSizeTextView) findViewById2 : suitableSizeTextView2;
        this.b = (COUICheckBox) inflate.findViewById(R$id.checkbox);
        ((ConstraintLayout) inflate.findViewById(R$id.checkbox_layout)).setOnClickListener(new enj(this, 1));
    }

    public final PrivacyItem getPrivacyItem() {
        return this.f14024a;
    }

    public final void setOnStateChangeListener(COUICheckBox.OnStateChangeListener onStateChangeListener) {
        Intrinsics.checkNotNullParameter(onStateChangeListener, "listener");
        COUICheckBox cOUICheckBox = this.b;
        if (cOUICheckBox != null) {
            cOUICheckBox.setOnStateChangeListener(onStateChangeListener);
        }
    }

    public final void setPrivacyItem(PrivacyItem privacyItem) {
        Intrinsics.checkNotNullParameter(privacyItem, "privacyItem");
        this.f14024a = privacyItem;
        SuitableSizeTextView suitableSizeTextView = this.c;
        if (suitableSizeTextView != null) {
            suitableSizeTextView.setText(privacyItem.getTitleText());
        }
        SuitableSizeTextView suitableSizeTextView2 = this.d;
        if (suitableSizeTextView2 != null) {
            suitableSizeTextView2.setText(privacyItem.getSummaryText());
        }
    }
}
