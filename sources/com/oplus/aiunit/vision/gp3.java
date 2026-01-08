package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libpay.upgrade.http.CloudUpgradeRepository;
import com.heytap.cloudkit.libpay.upgrade.http.request.PayResultRequest;
import com.heytap.cloudkit.libpay.upgrade.http.response.PayResultResponse;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayResultViewModel;
import com.oplus.aiunit.vision.fp3;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailSeekBar;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class gp3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4690a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gp3(int i, Object obj, Object obj2) {
        this.f4690a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4690a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                CloudPayResultViewModel cloudPayResultViewModel = (CloudPayResultViewModel) obj2;
                String str = (String) obj;
                cloudPayResultViewModel.getClass();
                el3.d("CloudPayResultViewModel", "loadData orderId=" + str);
                CloudBaseResponse<PayResultResponse> queryPayResult = CloudUpgradeRepository.queryPayResult(new PayResultRequest(str));
                PayResultResponse payResultResponse = queryPayResult.data;
                MutableLiveData<fp3> mutableLiveData = cloudPayResultViewModel.f1523a;
                if (payResultResponse == null) {
                    mutableLiveData.postValue(new fp3.a());
                    return;
                } else if (payResultResponse.getStatus().intValue() == 1) {
                    mutableLiveData.postValue(new fp3.c(queryPayResult.data));
                    return;
                } else {
                    mutableLiveData.postValue(new fp3.d());
                    return;
                }
            case 1:
                OLiveThumbnailSeekBar.a((OLiveThumbnailSeekBar) obj2, (Function1) obj);
                return;
            default:
                c4o c4o = (c4o) obj2;
                r4o r4o = (r4o) obj;
                Intrinsics.checkNotNullParameter(c4o, "this$0");
                Intrinsics.checkNotNullParameter(r4o, "$slot");
                if (c4o.g.contains(r4o)) {
                    c4o.g.remove(r4o);
                    return;
                }
                return;
        }
    }
}
