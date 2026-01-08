package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.IntentFilter;
import com.coloros.gallery3d.app.globalbroadcast.AppPackageDataReceiver;
import com.oplus.aiunit.vision.jxd;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class z31 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12825a;

    public /* synthetic */ z31(int i) {
        this.f12825a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12825a) {
            case 0:
                int i = AppPackageDataReceiver.f1282a;
                kg8.b("AppPackageDataReceiver", 3, "register ");
                AppPackageDataReceiver appPackageDataReceiver = new AppPackageDataReceiver();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                intentFilter.addDataScheme("package");
                nf2 nf2 = nf2.f7573a;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                nf2.getClass();
                nf2.h(context, appPackageDataReceiver, intentFilter);
                return;
            default:
                jxd.c.b();
                return;
        }
    }
}
