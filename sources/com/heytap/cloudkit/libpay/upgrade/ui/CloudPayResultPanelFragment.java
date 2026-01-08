package com.heytap.cloudkit.libpay.upgrade.ui;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.cloudkit.libpay.R$dimen;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.R$string;
import com.heytap.cloudkit.libpay.coui.core.CloudToolbar;
import com.heytap.cloudkit.libpay.coui.panel.CloudPayPanelFragment;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayResultViewModel;
import com.oplus.aiunit.vision.cp3;
import com.oplus.aiunit.vision.dp3;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.ep3;
import com.oplus.aiunit.vision.gp3;
import com.oplus.anim.EffectiveAnimationView;

/* loaded from: classes6.dex */
public class CloudPayResultPanelFragment extends CloudPayPanelFragment {
    public static final /* synthetic */ int q = 0;
    public EffectiveAnimationView g;
    public TextView h;
    public TextView i;
    public View j;
    public View k;
    public TextView l;
    public TextView m;
    public Button n;
    public CloudPayResultViewModel o;
    public String p;

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
        layoutParams.width = getResources().getDimensionPixelOffset(R$dimen.cloudkit_larger_btn_width);
        this.n.setLayoutParams(layoutParams);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.p = arguments.getString("key_order_id", "");
        }
        el3.d("CloudPayResultPanelFragment", "mOrderId " + this.p);
        CloudPayResultViewModel cloudPayResultViewModel = (CloudPayResultViewModel) new ViewModelProvider(this).get(CloudPayResultViewModel.class);
        this.o = cloudPayResultViewModel;
        String str = this.p;
        cloudPayResultViewModel.getClass();
        dv3.e(new gp3(0, cloudPayResultViewModel, str));
    }

    @Override // com.heytap.cloudkit.libpay.coui.panel.CloudPayPanelFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        CloudToolbar cloudToolbar = this.d;
        int i = R$string.cloudkit_close;
        cloudToolbar.setCancelMessage(getString(i));
        this.d.setConfirmMessage(getString(i));
        this.d.getConfirmView().setVisibility(4);
        this.d.setTitleMessage(getString(R$string.cloudkit_pay_result));
        this.d.setOnCancelClickListener(new cp3(this, 0));
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.cloudkit_fragment_pay_result_panel, this.e);
        this.g = (EffectiveAnimationView) inflate.findViewById(16908294);
        this.h = (TextView) inflate.findViewById(16908310);
        this.i = (TextView) inflate.findViewById(16908304);
        this.j = inflate.findViewById(R$id.category_title);
        this.k = inflate.findViewById(R$id.category_item);
        this.l = (TextView) inflate.findViewById(R$id.tv_package_title);
        this.m = (TextView) inflate.findViewById(R$id.tv_package_summary);
        Button button = (Button) inflate.findViewById(16908313);
        this.n = button;
        button.setOnClickListener(new dp3(this, 0));
        this.o.f1523a.observe(getViewLifecycleOwner(), new ep3(this, 0));
    }
}
