package com.heytap.cloudkit.libpay.coui.core;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.R$styleable;
import com.oplus.aiunit.vision.cv3;

/* loaded from: classes6.dex */
public class CloudToolbar extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f1514a;
    public final TextView b;
    public final TextView c;

    public CloudToolbar(@NonNull Context context) {
        this(context, null);
    }

    public TextView getCancelView() {
        return this.f1514a;
    }

    public TextView getConfirmView() {
        return this.c;
    }

    public TextView getTitleView() {
        return this.b;
    }

    public void setCancelMessage(CharSequence charSequence) {
        int i;
        TextView textView = this.f1514a;
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
    }

    public void setConfirmMessage(CharSequence charSequence) {
        int i;
        TextView textView = this.c;
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
    }

    public void setOnCancelClickListener(View.OnClickListener onClickListener) {
        this.f1514a.setOnClickListener(onClickListener);
    }

    public void setTitleMessage(CharSequence charSequence) {
        int i;
        TextView textView = this.b;
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
    }

    public CloudToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.cloudkit_toolbar, this);
        TextView textView = (TextView) findViewById(R$id.panel_dialog_cancel);
        this.f1514a = textView;
        cv3.a(textView);
        this.b = (TextView) findViewById(R$id.panel_dialog_title);
        TextView textView2 = (TextView) findViewById(R$id.panel_dialog_confirm);
        this.c = textView2;
        cv3.a(textView2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CloudToolbar);
        setCancelMessage(obtainStyledAttributes.getString(R$styleable.CloudToolbar_cancelMessage));
        setTitleMessage(obtainStyledAttributes.getString(R$styleable.CloudToolbar_titleMessage));
        setConfirmMessage(obtainStyledAttributes.getString(R$styleable.CloudToolbar_confirmMessage));
        obtainStyledAttributes.recycle();
    }
}
