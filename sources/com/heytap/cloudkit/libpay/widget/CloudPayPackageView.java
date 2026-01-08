package com.heytap.cloudkit.libpay.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.heytap.cloudkit.libpay.R$color;
import com.heytap.cloudkit.libpay.R$drawable;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.R$style;

/* loaded from: classes6.dex */
public class CloudPayPackageView extends ConstraintLayout implements Checkable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1530a;
    public final ViewGroup b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;

    public CloudPayPackageView(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f1530a;
    }

    public void setAssignment(CharSequence charSequence) {
        int i;
        TextView textView = this.g;
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.f1530a = z;
        ViewGroup viewGroup = this.b;
        viewGroup.setSelected(z);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setSelected(z);
            TextView textView = this.g;
            TextView textView2 = this.f;
            if (childAt == textView2 || childAt == textView) {
                if (z) {
                    int i2 = R$style.CloudTextAppearanceTag;
                    TextViewCompat.setTextAppearance(textView2, i2);
                    TextViewCompat.setTextAppearance(textView, i2);
                } else {
                    int i3 = R$style.CloudTextAppearanceCaption;
                    TextViewCompat.setTextAppearance(textView2, i3);
                    TextViewCompat.setTextAppearance(textView, i3);
                }
            }
        }
    }

    public void setLabel(CharSequence charSequence) {
        int i;
        TextView textView = this.h;
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
    }

    public void setPrice(String str) {
        this.d.setText(str);
    }

    public void setQuota(long j) {
        int i = (j > 214748364800L ? 1 : (j == 214748364800L ? 0 : -1));
        TextView textView = this.g;
        TextView textView2 = this.f;
        TextView textView3 = this.e;
        TextView textView4 = this.d;
        TextView textView5 = this.c;
        ViewGroup viewGroup = this.b;
        if (i == 0) {
            viewGroup.setBackgroundResource(R$drawable.cloudkit_pay_package_bg_selector_200);
            Context context = getContext();
            int i2 = R$color.cloudkit_pay_package_title_text_color_selector_200;
            textView5.setTextColor(ContextCompat.getColorStateList(context, i2));
            textView4.setTextColor(ContextCompat.getColorStateList(getContext(), i2));
            textView3.setTextColor(ContextCompat.getColorStateList(getContext(), i2));
            Context context2 = getContext();
            int i3 = R$color.cloudkit_pay_package_summary_text_color_selector_200;
            textView2.setTextColor(ContextCompat.getColorStateList(context2, i3));
            textView.setTextColor(ContextCompat.getColorStateList(getContext(), i3));
        } else if (j == 536870912000L) {
            viewGroup.setBackgroundResource(R$drawable.cloudkit_pay_package_bg_selector_500);
            Context context3 = getContext();
            int i4 = R$color.cloudkit_pay_package_title_text_color_selector_500;
            textView5.setTextColor(ContextCompat.getColorStateList(context3, i4));
            textView4.setTextColor(ContextCompat.getColorStateList(getContext(), i4));
            textView3.setTextColor(ContextCompat.getColorStateList(getContext(), i4));
            Context context4 = getContext();
            int i5 = R$color.cloudkit_pay_package_summary_text_color_selector_500;
            textView2.setTextColor(ContextCompat.getColorStateList(context4, i5));
            textView.setTextColor(ContextCompat.getColorStateList(getContext(), i5));
        } else if (j == 2199023255552L) {
            viewGroup.setBackgroundResource(R$drawable.cloudkit_pay_package_bg_selector_2048);
            Context context5 = getContext();
            int i6 = R$color.cloudkit_pay_package_title_text_color_selector_2048;
            textView5.setTextColor(ContextCompat.getColorStateList(context5, i6));
            textView4.setTextColor(ContextCompat.getColorStateList(getContext(), i6));
            textView3.setTextColor(ContextCompat.getColorStateList(getContext(), i6));
            Context context6 = getContext();
            int i7 = R$color.cloudkit_pay_package_summary_text_color_selector_2048;
            textView2.setTextColor(ContextCompat.getColorStateList(context6, i7));
            textView.setTextColor(ContextCompat.getColorStateList(getContext(), i7));
        } else {
            viewGroup.setBackgroundResource(R$drawable.cloudkit_pay_package_bg_selector_50);
            Context context7 = getContext();
            int i8 = R$color.cloudkit_pay_package_title_text_color_selector_50;
            textView5.setTextColor(ContextCompat.getColorStateList(context7, i8));
            textView4.setTextColor(ContextCompat.getColorStateList(getContext(), i8));
            textView3.setTextColor(ContextCompat.getColorStateList(getContext(), i8));
            Context context8 = getContext();
            int i9 = R$color.cloudkit_pay_package_summary_text_color_selector_50;
            textView2.setTextColor(ContextCompat.getColorStateList(context8, i9));
            textView.setTextColor(ContextCompat.getColorStateList(getContext(), i9));
        }
    }

    public void setSummary(CharSequence charSequence) {
        this.f.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    public CloudPayPackageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudPayPackageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public CloudPayPackageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, 0);
        View.inflate(context, R$layout.cloudkit_view_pay_package, this);
        this.b = (ViewGroup) findViewById(16908334);
        this.c = (TextView) findViewById(16908310);
        this.e = (TextView) findViewById(R$id.symbol);
        this.d = (TextView) findViewById(R$id.price);
        this.f = (TextView) findViewById(16908304);
        this.g = (TextView) findViewById(R$id.assignment);
        this.h = (TextView) findViewById(R$id.label);
    }
}
