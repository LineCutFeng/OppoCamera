package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import androidx.appcompat.app.AppCompatActivity;
import com.oplus.aiunit.eraser.client.LivePhotoEliminationClient;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.oe3;
import com.oplus.aiunit.vision.oll;
import com.oplus.cloudkitlib.metadata.CloudConfigResponseData;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class oob implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8139a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oob(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f8139a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: com.oplus.gallery.business_lib.api.ICloudSyncProxyDM */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Throwable, android.os.Bundle] */
    @Override // java.lang.Runnable
    public final void run() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        int i;
        boolean z;
        switch (this.f8139a) {
            case 0:
                LivePhotoEliminationClient.a((LivePhotoEliminationClient) this.b, this.c, this.d, (String) this.e);
                return;
            default:
                Context context = (Context) this.b;
                CloudConfigResponseData.ConfigData.a aVar = (CloudConfigResponseData.ConfigData.a) this.c;
                SyncStateInfoCreator.a aVar2 = (SyncStateInfoCreator.a) this.d;
                SyncStateInfoCreator.a.c cVar = (SyncStateInfoCreator.a.c) this.e;
                Intrinsics.checkNotNullParameter(context, "$context");
                Intrinsics.checkNotNullParameter(aVar, "$buttonInfo");
                Intrinsics.checkNotNullParameter(aVar2, "this$0");
                Intrinsics.checkNotNullParameter(cVar, "this$1");
                if (yt4.a((Activity) context)) {
                    kg8.H("SyncStateInfoCreator", 3, new SyncStateInfoCreator.a.c.C0810c(context));
                    return;
                }
                if (SyncStateInfoCreator.a.c.C0809a.f14221a[aVar.d().b().ordinal()] == 1) {
                    Context applicationContext = context.getApplicationContext();
                    th = 0;
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(yla.class);
                    } else {
                        autoCloseable = th;
                    }
                    yla yla = (yla) autoCloseable;
                    if (yla != null) {
                        try {
                            yla.E3();
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } finally {
                                AutoCloseableKt.closeFinally(yla, th);
                            }
                        }
                    }
                    CloudConfigResponseData.ButtonAction a2 = aVar.a();
                    AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                    String g = aVar2.g.g();
                    SyncStateInfoCreator.a.c.d dVar = SyncStateInfoCreator.a.c.d.INSTANCE;
                    CloudConfigResponseData.ConfigData configData = oe3.f8006a;
                    Intrinsics.checkNotNullParameter(appCompatActivity, "activity");
                    Intrinsics.checkNotNullParameter(dVar, "onSuccess");
                    int i2 = -1;
                    if (a2 == null) {
                        i = -1;
                    } else {
                        i = oe3.b.f8007a[a2.ordinal()];
                    }
                    if (i == 1 || i == 2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z || NetworkMonitor.d) {
                        if (a2 != null) {
                            i2 = oe3.b.f8007a[a2.ordinal()];
                        }
                        switch (i2) {
                            case 1:
                                new a7l.a((Object) appCompatActivity, (Bundle) null, new pkh("router://setting/settings_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 506).a();
                                dVar.invoke();
                                break;
                            case 2:
                                e01.c().o(appCompatActivity, th, false);
                                dVar.invoke();
                                break;
                            case 3:
                                do3.p(appCompatActivity, CloudUpgradeDialogFromType.FROM_PUSH, g, null, dVar, 8);
                                break;
                            case 4:
                                do3.f3355a.getClass();
                                do3.f(appCompatActivity);
                                dVar.invoke();
                                break;
                            case 5:
                                if (!au3.d().h()) {
                                    do3.k(appCompatActivity, true, CloudSyncOpenEntrance.MAIN_TIP, false, new ue3(dVar), 24);
                                    break;
                                } else {
                                    kim.g(R$string.cloudsync_switch_open_toast);
                                    dVar.invoke();
                                    break;
                                }
                            case 6:
                                if (!au3.d().h() || !au3.d().p()) {
                                    if (au3.d().h()) {
                                        qkl qkl = qkl.f9039a;
                                        we3 we3 = new we3(dVar);
                                        qkl.getClass();
                                        qkl.h(we3, true);
                                        break;
                                    } else {
                                        do3.k(appCompatActivity, true, CloudSyncOpenEntrance.MAIN_TIP, false, new ve3(dVar), 24);
                                        break;
                                    }
                                } else {
                                    kim.g(R$string.cloudsync_switch_open_toast);
                                    dVar.invoke();
                                    break;
                                }
                                break;
                            case 7:
                                if (!au3.d().p()) {
                                    qkl qkl2 = qkl.f9039a;
                                    ye3 ye3 = new ye3(dVar);
                                    qkl2.getClass();
                                    qkl.h(ye3, true);
                                    break;
                                } else {
                                    kim.g(R$string.cloudsync_open_optimize_storage_toast);
                                    dVar.invoke();
                                    break;
                                }
                            case 8:
                                if (!au3.d().a()) {
                                    qkl qkl3 = qkl.f9039a;
                                    xe3 xe3 = new xe3(dVar);
                                    qkl3.getClass();
                                    qkl.f(xe3, true);
                                    break;
                                } else {
                                    kim.g(R$string.cloudsync_mobile_data_is_allowed_toast_message);
                                    dVar.invoke();
                                    break;
                                }
                            case 9:
                                if (!qt3.l()) {
                                    oll.a aVar3 = oll.b(appCompatActivity).b;
                                    aVar3.removeMessages(102);
                                    Message obtainMessage = aVar3.obtainMessage(102);
                                    obtainMessage.obj = Boolean.TRUE;
                                    aVar3.sendMessage(obtainMessage);
                                }
                                kim.g(R$string.cloudsync_all_albums_is_enabled_toast_message);
                                dVar.invoke();
                                break;
                            default:
                                kg8.e("CloudConfigUtils", "executeButtonAction, the buttonAction:" + a2 + " not support.", th);
                                dVar.invoke();
                                break;
                        }
                    } else {
                        kim.g(com.oplus.gallery.basebiz.R$string.common_network_disconnected);
                    }
                } else {
                    kg8.c("SyncStateInfoCreator", 3, new SyncStateInfoCreator.a.c.e(aVar));
                }
                SyncStateInfoCreator.f(cVar.f13552a, aVar2.f13551a, aVar2.g.g(), true);
                return;
        }
    }
}
