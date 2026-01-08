package com.heytap.cloudkit.libpay.upgrade.ui;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.cloudkit.libpay.R$string;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayMoreViewModel;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayRecommendedViewModel;
import com.oplus.aiunit.vision.an3;

/* loaded from: classes6.dex */
public class CloudMorePayPanelFragment extends CloudPayRecommendedPanelFragment {
    public static final /* synthetic */ int s = 0;
    public boolean r;

    @Override // com.heytap.cloudkit.libpay.coui.panel.CloudPayPanelFragment
    public final boolean M1() {
        if (this.r) {
            return false;
        }
        N1(new CloudPayRecommendedPanelFragment());
        return true;
    }

    @Override // com.heytap.cloudkit.libpay.upgrade.ui.CloudPayRecommendedPanelFragment
    public final CloudPayRecommendedViewModel P1() {
        return (CloudPayRecommendedViewModel) new ViewModelProvider(requireParentFragment()).get(CloudPayMoreViewModel.class);
    }

    @Override // com.heytap.cloudkit.libpay.upgrade.ui.CloudPayRecommendedPanelFragment, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.r = arguments.getBoolean("key_from_third_app", true);
        }
    }

    @Override // com.heytap.cloudkit.libpay.upgrade.ui.CloudPayRecommendedPanelFragment, com.heytap.cloudkit.libpay.coui.panel.CloudPayPanelFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.r) {
            this.d.setCancelMessage(getString(R$string.cloudkit_close));
        } else {
            this.d.setCancelMessage(getString(R$string.cloudkit_back_press));
        }
        this.d.setOnCancelClickListener(new an3(this, 0));
    }
}
