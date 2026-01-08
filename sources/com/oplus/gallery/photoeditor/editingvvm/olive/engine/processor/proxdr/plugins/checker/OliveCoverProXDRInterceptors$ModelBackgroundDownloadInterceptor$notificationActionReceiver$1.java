package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.proxdr.plugins.checker;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.jxd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.uwd;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.proxdr.plugins.checker.OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveCoverProXDRInterceptors.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor$notificationActionReceiver$1", "Landroid/content/BroadcastReceiver;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor$notificationActionReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor f14882a;

    public OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor$notificationActionReceiver$1(OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor) {
        this.f14882a = oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        kg8.b("ModelBackgroundDownloadInterceptor", 3, "[notificationActionReceiver] onReceive action:" + str);
        if (Intrinsics.areEqual("com.oplus.gallery.photoeditor.cancel_background_download_proxdr_plugin_action", str)) {
            OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor = this.f14882a;
            oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.f14877a = true;
            kg8.b("ModelBackgroundDownloadInterceptor", 3, "[downloadCancel]");
            jxd.e = null;
            uwd uwd = oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.c;
            if (uwd != null) {
                NetworkMonitor.f(uwd);
            }
            oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.c = null;
            oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.c();
            OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.d(new OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.a.C0947a(true));
            Integer num = jxd.f6083a;
            jxd.b();
            hca.a<Bundle, Unit> aVar = oliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor.e;
            if (aVar != null) {
                aVar.a(aVar.getParam());
            }
        }
    }
}
