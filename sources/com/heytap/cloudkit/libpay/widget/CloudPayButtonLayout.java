package com.heytap.cloudkit.libpay.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.R$string;
import com.heytap.cloudkit.libpay.widget.CloudPayButtonLayout;
import com.oplus.aiunit.vision.gl3;
import com.oplus.aiunit.vision.hl3;

/* loaded from: classes6.dex */
public class CloudPayButtonLayout extends LinearLayoutCompat {

    /* renamed from: a  reason: collision with root package name */
    public Button f1525a;
    public boolean b;
    public TextView c;
    public CheckBox d;
    public a e;

    /* loaded from: classes6.dex */
    public interface a {
    }

    public CloudPayButtonLayout(@NonNull Context context) {
        this(context, null);
    }

    public Button getPayButton() {
        return this.f1525a;
    }

    public void setChecked(boolean z) {
        this.b = z;
        this.d.setChecked(z);
    }

    public void setLinkClickListener(a aVar) {
        this.e = aVar;
    }

    public void setOnPayClickListener(View.OnClickListener onClickListener) {
        this.f1525a.setOnClickListener(onClickListener);
    }

    public void setPayAmount(String str) {
        this.f1525a.setText(getContext().getString(R$string.cloudkit_pay_amount, str));
    }

    public void setSummary(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    public CloudPayButtonLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudPayButtonLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        View.inflate(context, R$layout.cloudkit_layout_pay_button, this);
        CheckBox checkBox = (CheckBox) findViewById(R$id.checkbox);
        this.d = checkBox;
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.qo3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                CloudPayButtonLayout.this.b = z;
            }
        });
        TextView textView = (TextView) findViewById(16908304);
        this.c = textView;
        textView.setHighlightColor(0);
        this.c.setMovementMethod(new hl3());
        this.f1525a = (Button) findViewById(R$id.btn_pay);
        String string = getContext().getString(R$string.cloudkit_cloud_service_upgrade_package_service_agreement);
        String string2 = getContext().getString(R$string.cloudkit_automatic_renewal_agreement);
        String string3 = getContext().getString(R$string.cloudkit_pay_service_agreement_description_v2, string, string2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string3);
        int indexOf = string3.indexOf(string);
        spannableStringBuilder.setSpan(new gl3(getContext(), new a(this)), indexOf, string.length() + indexOf, 33);
        int indexOf2 = string3.indexOf(string2);
        spannableStringBuilder.setSpan(new gl3(getContext(), new b(this)), indexOf2, string2.length() + indexOf2, 33);
        setSummary(spannableStringBuilder);
    }
}
