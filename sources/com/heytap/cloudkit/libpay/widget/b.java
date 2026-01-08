package com.heytap.cloudkit.libpay.widget;

import android.view.View;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudPayRecommendedPanelFragment;
import com.heytap.cloudkit.libpay.widget.CloudPayButtonLayout;
import com.oplus.aiunit.vision.bq3;

/* compiled from: CloudPayButtonLayout.java */
/* loaded from: classes6.dex */
public final class b extends bq3 {
    public final /* synthetic */ CloudPayButtonLayout b;

    public b(CloudPayButtonLayout cloudPayButtonLayout) {
        this.b = cloudPayButtonLayout;
    }

    @Override // com.oplus.aiunit.vision.bq3
    public final void a(View view) {
        CloudPayButtonLayout.a aVar = this.b.e;
        if (aVar != null) {
            ((CloudPayRecommendedPanelFragment) aVar).T1();
        }
    }
}
