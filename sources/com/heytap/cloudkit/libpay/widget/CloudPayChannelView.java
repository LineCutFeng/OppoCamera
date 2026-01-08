package com.heytap.cloudkit.libpay.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.coui.core.CloudCardListSelectedItemLinearLayout;

/* loaded from: classes6.dex */
public class CloudPayChannelView extends CloudCardListSelectedItemLinearLayout implements Checkable {
    public final ImageView c;
    public final TextView d;
    public final CheckBox e;

    public CloudPayChannelView(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.e.isChecked();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.e.setChecked(z);
    }

    public void setIcon(int i) {
        this.c.setImageResource(i);
    }

    public void setTitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        this.e.toggle();
    }

    public CloudPayChannelView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudPayChannelView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.cloudkit_view_pay_channel, this);
        this.c = (ImageView) findViewById(16908294);
        this.d = (TextView) findViewById(16908310);
        this.e = (CheckBox) findViewById(16908289);
    }
}
