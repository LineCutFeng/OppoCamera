package com.oplus.aiunit.vision;

import android.view.View;
import android.view.animation.PathInterpolator;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudPayResultPanelFragment;
import com.oplus.aiunit.vision.v53;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class cp3 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2934a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cp3(Object obj, int i) {
        this.f2934a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        v53.a aVar;
        int i = this.f2934a;
        Object obj = this.b;
        switch (i) {
            case 0:
                int i2 = CloudPayResultPanelFragment.q;
                ((CloudPayResultPanelFragment) obj).dismiss();
                return;
            case 1:
                v53 v53 = (v53) obj;
                PathInterpolator pathInterpolator = v53.D;
                Intrinsics.checkNotNullParameter(v53, "this$0");
                if (!rmn.b(v53.h()) && (aVar = v53.u) != null) {
                    aVar.a(v53.B);
                    return;
                }
                return;
            case 2:
                wim.invoke$lambda$2((BaseActivity) obj, view);
                return;
            case 3:
                xf4 xf4 = (xf4) obj;
                Intrinsics.checkNotNullParameter(xf4, "$presentationViewMode");
                MutableStateFlow<Configs.PresentationView> mutableStateFlow = xf4.b;
                Configs.PresentationView value = mutableStateFlow.getValue();
                Configs.PresentationView presentationView = Configs.PresentationView.OverallView;
                if (value == presentationView) {
                    presentationView = Configs.PresentationView.DetailView;
                }
                CollageViewModel collageViewModel = xf4.f12085a;
                collageViewModel.getClass();
                Intrinsics.checkNotNullParameter(presentationView, "view");
                collageViewModel.D.d(new di4(presentationView));
                collageViewModel.U();
                mutableStateFlow.setValue(presentationView);
                return;
            default:
                SendByNearbyShare sendByNearbyShare = (SendByNearbyShare) obj;
                int i3 = SendByNearbyShare.o;
                Intrinsics.checkNotNullParameter(sendByNearbyShare, "this$0");
                sendByNearbyShare.b();
                return;
        }
    }
}
