package com.coloros.gallery3d.app.globalbroadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.oplus.aiunit.vision.voe;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppPackageDataReceiver.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/coloros/gallery3d/app/globalbroadcast/AppPackageDataReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes5.dex */
public final class AppPackageDataReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f1282a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data;
        String schemeSpecificPart;
        String action;
        if (intent != null && (data = intent.getData()) != null && (schemeSpecificPart = data.getSchemeSpecificPart()) != null && (action = intent.getAction()) != null) {
            switch (action.hashCode()) {
                case -810471698:
                    if (!action.equals("android.intent.action.PACKAGE_REPLACED")) {
                        return;
                    }
                    break;
                case 172491798:
                    if (action.equals("android.intent.action.PACKAGE_CHANGED")) {
                        Lazy lazy = voe.f11360a;
                        Intrinsics.checkNotNullParameter(schemeSpecificPart, "packageName");
                        voe.d.remove(schemeSpecificPart);
                        return;
                    }
                    return;
                case 525384130:
                    if (!action.equals("android.intent.action.PACKAGE_REMOVED")) {
                        return;
                    }
                    break;
                case 1544582882:
                    if (!action.equals("android.intent.action.PACKAGE_ADDED")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            Lazy lazy2 = voe.f11360a;
            Intrinsics.checkNotNullParameter(schemeSpecificPart, "packageName");
            voe.b.remove(schemeSpecificPart);
            Intrinsics.checkNotNullParameter(schemeSpecificPart, "packageName");
            voe.c.remove(schemeSpecificPart);
        }
    }
}
