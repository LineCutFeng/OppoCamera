package com.oplus.gallery.basebiz.viewgallery;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.kg8;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewGalleryActivity.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/basebiz/viewgallery/ViewGalleryActivity$screenOffReceiver$1", "Landroid/content/BroadcastReceiver;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class ViewGalleryActivity$screenOffReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGalleryActivity f13499a;

    public ViewGalleryActivity$screenOffReceiver$1(ViewGalleryActivity viewGalleryActivity) {
        this.f13499a = viewGalleryActivity;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        String action = intent.getAction();
        kg8.e("ViewGalleryActivity", "onReceive, action = " + action, null);
        if (Intrinsics.areEqual("android.intent.action.SCREEN_OFF", action)) {
            int i = ViewGalleryActivity.Q;
            this.f13499a.t0();
        }
    }
}
