package com.oplus.aiunit.vision;

import android.view.View;
import android.view.animation.PathInterpolator;
import com.heytap.cloudkit.libcommon.netrequest.CloudCommonService;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.FunctionScopeRsp;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.photoeditor.editingvvm.component.ScanBackgroundInterceptor;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class bk3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2402a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bk3(Object obj, int i) {
        this.f2402a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        int i = this.f2402a;
        Object obj = this.b;
        switch (i) {
            case 0:
                r6a r6a = (r6a) obj;
                FunctionScopeRsp b = jd3.b();
                if (b != null) {
                    el3.d("CloudInitUtil", "getFunctionScope from local cache");
                    r6a.onSuccess(b);
                    return;
                }
                el3.d("CloudInitUtil", "getFunctionScope from net");
                CloudBaseResponse execute = CloudHttpProxy.execute(((CloudCommonService) xf3.c()).getFunctionScope());
                int i2 = execute.code;
                if (i2 == 200) {
                    FunctionScopeRsp functionScopeRsp = (FunctionScopeRsp) execute.data;
                    if (functionScopeRsp == null) {
                        el3.b("CloudInitUtil", "getFunctionScope is null");
                        if (r6a != null) {
                            r6a.onError(CloudKitError.GET_FUNCTION_SCOPE_ERROR);
                            return;
                        }
                        return;
                    }
                    el3.h("CloudInitUtil", "getFunctionScope result " + functionScopeRsp);
                    jd3.h(functionScopeRsp);
                    if (r6a != null) {
                        r6a.onSuccess(functionScopeRsp);
                        return;
                    }
                    return;
                }
                CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.GET_FUNCTION_SCOPE_ERROR, String.valueOf(i2), execute.errmsg);
                CloudKitError.setServerRspInfo(createByFormat, execute);
                el3.b("CloudInitUtil", "getFunctionScope error" + createByFormat);
                if (r6a != null) {
                    r6a.onError(createByFormat);
                    return;
                }
                return;
            case 1:
                ((FrameDetector) obj).lambda$startDetectAsync$3();
                return;
            case 2:
                RecycleAlbumFragment recycleAlbumFragment = (RecycleAlbumFragment) obj;
                PathInterpolator pathInterpolator = RecycleAlbumFragment.h2;
                Intrinsics.checkNotNullParameter(recycleAlbumFragment, "this$0");
                recycleAlbumFragment.Z4(recycleAlbumFragment.O3().L());
                return;
            case 3:
                PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = (PersonPetAlbumSetHeaderView) obj;
                int i3 = PersonPetAlbumSetHeaderView.s;
                Intrinsics.checkNotNullParameter(personPetAlbumSetHeaderView, "this$0");
                personPetAlbumSetHeaderView.p = new Pair<>(Integer.valueOf(personPetAlbumSetHeaderView.getRecyclerView().getWidth()), Integer.valueOf(personPetAlbumSetHeaderView.getRecyclerView().getHeight()));
                return;
            case 4:
                BottomMenuHelper bottomMenuHelper = (BottomMenuHelper) obj;
                Lazy<Integer> lazy = BottomMenuHelper.o;
                Intrinsics.checkNotNullParameter(bottomMenuHelper, "this$0");
                WeakReference<View> weakReference = bottomMenuHelper.d;
                if (!(weakReference == null || (view = weakReference.get()) == null)) {
                    view.findViewById(bottomMenuHelper.c);
                }
                vnb vnb = bottomMenuHelper.g;
                if (vnb != null) {
                    an1.n(vnb);
                    return;
                }
                return;
            case 5:
                fyc fyc = (fyc) obj;
                Intrinsics.checkNotNullParameter(fyc, "this$0");
                gxc.m(fyc, "result_failed_unknown", null, new gxc.c("failed_unknown", null), false, 10);
                return;
            case 6:
                Function0 function0 = (Function0) obj;
                Intrinsics.checkNotNullParameter(function0, "$action");
                function0.invoke();
                return;
            case 7:
                ScanBackgroundInterceptor scanBackgroundInterceptor = (ScanBackgroundInterceptor) obj;
                Intrinsics.checkNotNullParameter(scanBackgroundInterceptor, "this$0");
                kg8.b("ScanBackgroundInterceptor", 3, "[postCancelNotification] NotificationHelper.cancelNotification");
                cmd.a(scanBackgroundInterceptor.f14787a, 1001, "scan_notification_tag");
                return;
            case 8:
                ((zg6) obj).J0();
                return;
            case 9:
                hzn hzn = (hzn) obj;
                Intrinsics.checkNotNullParameter(hzn, "this$0");
                kg8.e("WatermarkSheet", "[onDestroyed] recycle currentBitmap", null);
                if (!Intrinsics.areEqual(hzn.r, hzn.v)) {
                    w52.r(hzn.r);
                    return;
                }
                return;
            default:
                SuperTextView superTextView = (SuperTextView) obj;
                int i4 = SuperTextView.V;
                Intrinsics.checkNotNullParameter(superTextView, "this$0");
                superTextView.f(false);
                superTextView.t.getContentView().setVisibility(0);
                superTextView.u.getContentView().setVisibility(0);
                return;
        }
    }
}
