package com.heytap.cloudkit.libpay.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.heytap.cloudkit.libpay.R$drawable;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.R$string;
import com.heytap.cloudkit.libpay.upgrade.http.response.SpaceProductBaseInfo;

/* loaded from: classes6.dex */
public class CloudPayChannelGroupLayout extends ConstraintLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public CloudPayChannelView f1526a;
    public CloudPayChannelView b;
    public String c;

    public CloudPayChannelGroupLayout(@NonNull Context context) {
        this(context, null);
    }

    public CloudPayChannelView getAlipayView() {
        return this.b;
    }

    public CloudPayChannelView getWxpayView() {
        return this.f1526a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        CloudPayChannelView cloudPayChannelView = this.f1526a;
        boolean z2 = true;
        if (view == cloudPayChannelView) {
            z = true;
        } else {
            z = false;
        }
        cloudPayChannelView.setChecked(z);
        CloudPayChannelView cloudPayChannelView2 = this.b;
        if (view != cloudPayChannelView2) {
            z2 = false;
        }
        cloudPayChannelView2.setChecked(z2);
        callOnClick();
    }

    public void setPayInfo(SpaceProductBaseInfo.PayInfo payInfo) {
        if (payInfo != null) {
            this.c = payInfo.getPayChannel();
        } else {
            this.c = null;
        }
    }

    public CloudPayChannelGroupLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudPayChannelGroupLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public CloudPayChannelGroupLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, 0);
        View.inflate(context, R$layout.cloudkit_layout_pay_channel_group, this);
        this.f1526a = (CloudPayChannelView) findViewById(R$id.wxpay);
        this.b = (CloudPayChannelView) findViewById(R$id.alipay);
        this.f1526a.setIcon(R$drawable.cloudkit_ic_wxpay);
        this.f1526a.setTitle(getContext().getString(R$string.cloudkit_wxpay));
        this.f1526a.setOnClickListener(this);
        this.b.setIcon(R$drawable.cloudkit_ic_alipay);
        this.b.setTitle(getContext().getString(R$string.cloudkit_alipay));
        this.b.setOnClickListener(this);
    }
}
