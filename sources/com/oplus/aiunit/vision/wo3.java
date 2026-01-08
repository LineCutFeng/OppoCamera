package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.lifecycle.Observer;
import com.heytap.cloudkit.libpay.R$string;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudPayRecommendedPanelFragment;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudPayResultPanelFragment;
import com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class wo3 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11794a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wo3(Object obj, int i) {
        this.f11794a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f11794a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                CloudPayRecommendedPanelFragment cloudPayRecommendedPanelFragment = (CloudPayRecommendedPanelFragment) obj2;
                int i2 = CloudPayRecommendedPanelFragment.q;
                cloudPayRecommendedPanelFragment.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    Toast.makeText(cloudPayRecommendedPanelFragment.getContext(), R$string.cloudkit_pay_fail, 1).show();
                    return;
                } else if (TextUtils.isEmpty(cloudPayRecommendedPanelFragment.o)) {
                    Toast.makeText(cloudPayRecommendedPanelFragment.getContext(), R$string.cloudkit_pay_success, 1).show();
                    cloudPayRecommendedPanelFragment.dismiss();
                    return;
                } else {
                    Bundle a2 = yn.a("key_order_id", cloudPayRecommendedPanelFragment.o);
                    CloudPayResultPanelFragment cloudPayResultPanelFragment = new CloudPayResultPanelFragment();
                    cloudPayResultPanelFragment.setArguments(a2);
                    cloudPayRecommendedPanelFragment.N1(cloudPayResultPanelFragment);
                    return;
                }
            default:
                AiFilterMenuAdapter aiFilterMenuAdapter = (AiFilterMenuAdapter) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(aiFilterMenuAdapter, "this$0");
                AiFilterMenuAdapter.c cVar = aiFilterMenuAdapter.t;
                if (cVar != null) {
                    cVar.a(booleanValue);
                    return;
                }
                return;
        }
    }
}
