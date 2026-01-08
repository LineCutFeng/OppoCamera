package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.ea4;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageFloatActionBarViewBinder.kt */
/* loaded from: classes8.dex */
public final class y94 extends Lambda implements Function1<oa4, Unit> {
    final /* synthetic */ View $view;
    final /* synthetic */ ea4 $viewModel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y94(ea4 ea4, View view) {
        super(1);
        this.$viewModel = ea4;
        this.$view = view;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(oa4 oa4) {
        invoke(oa4);
        return Unit.INSTANCE;
    }

    public final void invoke(oa4 oa4) {
        FragmentManager supportFragmentManager;
        long j;
        Intrinsics.checkNotNullParameter(oa4, "it");
        ea4 ea4 = this.$viewModel;
        Context context = this.$view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ea4.getClass();
        Intrinsics.checkNotNullParameter(oa4, MapController.ITEM_LAYER_TAG);
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.c("CollageFloatActionBarViewModel", 3, new ha4(oa4));
        int i = ea4.d.f3599a[oa4.c.ordinal()];
        Integer num = null;
        CollageViewModel collageViewModel = ea4.f3596a;
        boolean z = true;
        if (i == 1) {
            int i2 = ea4.i.c;
            qa4 qa4 = oa4.d;
            if (!qa4.b) {
                String str = qa4.d;
                if (str != null) {
                    qc4 J = collageViewModel.J();
                    NotificationAction.ToastAction toastAction = new NotificationAction.ToastAction(null, null, str, 3);
                    J.getClass();
                    Intrinsics.checkNotNullParameter(toastAction, TrackHelper.KEY_ACTION_NAME);
                    J.d.mo1583trySendJP2dKIU(toastAction);
                    return;
                }
                return;
            }
            boolean z2 = false;
            if (qa4.c) {
                kg8.c("CollageFloatActionBarViewModel", 3, new fa4(i2));
                Integer valueOf = Integer.valueOf(i2);
                if (valueOf.intValue() > -1) {
                    z2 = true;
                }
                if (z2) {
                    num = valueOf;
                }
                if (num != null) {
                    collageViewModel.K().i(num.intValue(), true);
                    return;
                }
                return;
            }
            kg8.c("CollageFloatActionBarViewModel", 3, new ga4(i2));
            Integer valueOf2 = Integer.valueOf(i2);
            if (valueOf2.intValue() <= -1) {
                z = false;
            }
            if (!z) {
                valueOf2 = null;
            }
            if (valueOf2 != null) {
                ae4 K = collageViewModel.K();
                int intValue = valueOf2.intValue();
                u74 invoke = K.f.invoke(Integer.valueOf(intValue));
                if (invoke == null) {
                    kg8.s("CollagePopoutViewModel", 3, null, new bf4(intValue), 4);
                } else {
                    new wd4(invoke, new be4(K)).a(K.k, new af4(K, intValue, invoke), new ce4(K));
                }
            }
        } else if (i == 2) {
            FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
            if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
                kg8.s("CollageFloatActionBarViewModel", 3, null, new ka4(context), 4);
                return;
            }
            ea4.c cVar = ea4.i;
            if (!cVar.d) {
                ea4.i = ea4.c.a(cVar, null, null, 0, true, null, 23);
                int i3 = ea4.d.b[collageViewModel.I().b.getValue().ordinal()];
                if (i3 == 1) {
                    j = ea4.k.getValue().longValue();
                } else if (i3 == 2) {
                    j = Long.MAX_VALUE;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                Bundle createBundle = new SelectInputData(0, false, false, 0, 0, 1, 0, 0, 0, R$color.base_placeholder_night_color, 0, 0, 0, ((FragmentActivity) context).getResources().getString(R$string.base_title_select_image), 0, null, null, null, "/Local/AllPicture", BundleKt.bundleOf(TuplesKt.to("isSupportPreviewPhoto.key", Boolean.TRUE), TuplesKt.to("is_need_dismiss_anim", Boolean.FALSE)), "from_collage_replace_pic", null, false, 0, j, true, true, 14933463, null).createBundle();
                createBundle.putString("request_key", "key_card_case_album_select");
                PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
                if (panelDialog != null) {
                    panelDialog.R1("key_card_case_album_select", new tv4(ea4, 1));
                    panelDialog.f = new uv4(ea4, 1);
                    return;
                }
                ea4.i = ea4.c.a(ea4.i, null, null, 0, false, null, 23);
            }
        }
    }
}
