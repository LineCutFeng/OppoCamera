package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.coloros.gallery3d.app.tab.TabFragment;
import com.oplus.aiunit.core.service.ServiceManager;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class vpl implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11371a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vpl(int i, int i2, Object obj) {
        this.f11371a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11371a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                TabFragment tabFragment = (TabFragment) obj;
                int i3 = TabFragment.f1;
                Intrinsics.checkNotNullParameter(tabFragment, "this$0");
                BlurButtonWrapperView blurButtonWrapperView = tabFragment.o0;
                if (blurButtonWrapperView != null) {
                    int i4 = BlurButtonWrapperView.c;
                    int height = blurButtonWrapperView.getHeight();
                    ViewGroup.LayoutParams layoutParams = blurButtonWrapperView.getLayoutParams();
                    layoutParams.width = i2;
                    layoutParams.height = height;
                    ViewGroup.LayoutParams layoutParams2 = blurButtonWrapperView.getButtonView().getLayoutParams();
                    layoutParams2.width = i2;
                    layoutParams2.height = height;
                    ViewGroup.LayoutParams layoutParams3 = blurButtonWrapperView.getBlurLayerView().getLayoutParams();
                    layoutParams3.width = i2;
                    layoutParams3.height = height;
                    return;
                }
                return;
            default:
                ServiceManager.notifyConnectFailed$lambda$11((List) obj, i2);
                return;
        }
    }
}
