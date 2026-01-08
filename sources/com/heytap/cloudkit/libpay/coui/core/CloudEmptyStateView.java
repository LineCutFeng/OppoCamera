package com.heytap.cloudkit.libpay.coui.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$layout;
import com.oplus.aiunit.vision.cv3;
import com.oplus.anim.EffectiveAnimationView;

/* loaded from: classes6.dex */
public class CloudEmptyStateView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final View f1513a;
    public final EffectiveAnimationView b;
    public final EffectiveAnimationView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;

    public CloudEmptyStateView(@NonNull Context context) {
        this(context, null);
    }

    public final void a(String str, View.OnClickListener onClickListener) {
        int i;
        TextView textView = this.f;
        textView.setText(str);
        if (TextUtils.isEmpty(str)) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        textView.setOnClickListener(onClickListener);
    }

    public void setSubtitle(CharSequence charSequence) {
        int i;
        TextView textView = this.e;
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
    }

    public void setTitle(CharSequence charSequence) {
        int i;
        TextView textView = this.d;
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
    }

    public CloudEmptyStateView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudEmptyStateView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.cloudkit_empty_state_view, this);
        this.f1513a = findViewById(R$id.empty_loading_container);
        this.b = (EffectiveAnimationView) findViewById(R$id.empty_loading_view);
        this.c = (EffectiveAnimationView) findViewById(R$id.empty_error_view);
        this.d = (TextView) findViewById(R$id.empty_title_view);
        this.e = (TextView) findViewById(R$id.empty_subtitle_view);
        TextView textView = (TextView) findViewById(R$id.empty_action_view);
        this.f = textView;
        cv3.a(textView);
    }
}
