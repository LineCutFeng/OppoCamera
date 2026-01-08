package com.heytap.cloudkit.libpay.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.heytap.cloudkit.libpay.R$drawable;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.R$string;

/* loaded from: classes6.dex */
public class CloudPayTitleLayout extends LinearLayoutCompat {

    /* renamed from: a  reason: collision with root package name */
    public ImageView f1531a;
    public TextView b;
    public TextView c;

    public CloudPayTitleLayout(@NonNull Context context) {
        this(context, null);
    }

    public void setIcon(int i) {
        this.f1531a.setImageResource(i);
    }

    public void setSummary(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.c.setVisibility(8);
            return;
        }
        this.c.setText(charSequence);
        this.c.setVisibility(0);
    }

    public void setTitle(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public CloudPayTitleLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudPayTitleLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        View.inflate(context, R$layout.cloudkit_layout_pay_title, this);
        ImageView imageView = (ImageView) findViewById(16908294);
        this.f1531a = imageView;
        imageView.setImageResource(R$drawable.cloudkit_heytap_cloud);
        TextView textView = (TextView) findViewById(16908310);
        this.b = textView;
        textView.setText(R$string.cloudkit_upgrade_cloud_space);
        this.c = (TextView) findViewById(16908304);
    }
}
