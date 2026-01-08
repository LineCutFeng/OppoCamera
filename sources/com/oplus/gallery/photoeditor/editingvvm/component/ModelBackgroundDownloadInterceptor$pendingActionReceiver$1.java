package com.oplus.gallery.photoeditor.editingvvm.component;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.on4;
import com.oplus.aiunit.vision.t3c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ModelInterceptors.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/component/ModelBackgroundDownloadInterceptor$pendingActionReceiver$1", "Landroid/content/BroadcastReceiver;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nModelInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModelInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/ModelBackgroundDownloadInterceptor$pendingActionReceiver$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1080:1\n1#2:1081\n*E\n"})
/* loaded from: classes10.dex */
public final class ModelBackgroundDownloadInterceptor$pendingActionReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ModelBackgroundDownloadInterceptor f14786a;

    public ModelBackgroundDownloadInterceptor$pendingActionReceiver$1(ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor) {
        this.f14786a = modelBackgroundDownloadInterceptor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        kg8.b("ModelBackgroundDownloadInterceptor", 3, "[pendingActionReceiver] onReceive action:" + str);
        if (Intrinsics.areEqual("com.oplus.gallery.photoeditor.background_download_pending_action", str)) {
            ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor = this.f14786a;
            modelBackgroundDownloadInterceptor.b();
            kg8.b("ModelBackgroundDownloadInterceptor", 3, "[postCancelNotification]");
            t3c.a().postDelayed(new on4(modelBackgroundDownloadInterceptor, 4), 500);
        }
    }
}
