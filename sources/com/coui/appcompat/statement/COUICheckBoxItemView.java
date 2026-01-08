package com.coui.appcompat.statement;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.aiunit.vision.uj2;
import com.support.statement.R$id;
import com.support.statement.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUICheckBoxItemView.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/coui/appcompat/statement/COUICheckBoxItemView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "privacyItem", "Lcom/coui/appcompat/statement/PrivacyItem;", "(Landroid/content/Context;Lcom/coui/appcompat/statement/PrivacyItem;)V", "checkBox", "Lcom/coui/appcompat/checkbox/COUICheckBox;", "getPrivacyItem", "()Lcom/coui/appcompat/statement/PrivacyItem;", "isChecked", "", "setOnStateChangeListener", "", "listener", "Lcom/coui/appcompat/checkbox/COUICheckBox$OnStateChangeListener;", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class COUICheckBoxItemView extends LinearLayout {
    private COUICheckBox checkBox;
    private final PrivacyItem privacyItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUICheckBoxItemView(Context context, PrivacyItem privacyItem) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(privacyItem, "privacyItem");
        this.privacyItem = privacyItem;
        View inflate = LayoutInflater.from(context).inflate(R$layout.coui_component_layout_privacy_checkbox, this);
        ((TextView) inflate.findViewById(R$id.checkbox_title)).setText(privacyItem.getTitleText());
        ((TextView) inflate.findViewById(R$id.checkbox_summary)).setText(privacyItem.getSummaryText());
        View findViewById = inflate.findViewById(R$id.checkbox);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.checkbox)");
        this.checkBox = (COUICheckBox) findViewById;
        ((ConstraintLayout) inflate.findViewById(R$id.checkbox_layout)).setOnClickListener(new uj2(this, 0));
    }

    /* access modifiers changed from: private */
    public static final void lambda$1$lambda$0(COUICheckBoxItemView cOUICheckBoxItemView, View view) {
        Intrinsics.checkNotNullParameter(cOUICheckBoxItemView, "this$0");
        int state = cOUICheckBoxItemView.checkBox.getState();
        if (state == 0) {
            cOUICheckBoxItemView.checkBox.setState(2);
        } else if (state == 2) {
            cOUICheckBoxItemView.checkBox.setState(0);
        }
    }

    public final PrivacyItem getPrivacyItem() {
        return this.privacyItem;
    }

    public final boolean isChecked() {
        if (this.checkBox.getState() == 2) {
            return true;
        }
        return false;
    }

    public final void setOnStateChangeListener(COUICheckBox.OnStateChangeListener onStateChangeListener) {
        Intrinsics.checkNotNullParameter(onStateChangeListener, "listener");
        this.checkBox.setOnStateChangeListener(onStateChangeListener);
    }
}
