package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.aiunit.vision.au3;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CloudReceiverHelper.java */
/* loaded from: classes9.dex */
public final class dq3 {

    /* compiled from: CloudReceiverHelper.java */
    /* loaded from: classes9.dex */
    public static final class a extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Uri data = intent.getData();
            if (data != null) {
                String schemeSpecificPart = data.getSchemeSpecificPart();
                String action = intent.getAction();
                kg8.f("CloudReceiverHelper", null, new cq3(schemeSpecificPart, action));
                if (!TextUtils.isEmpty(schemeSpecificPart) && schemeSpecificPart.equalsIgnoreCase(au3.d().c())) {
                    action.getClass();
                    action.hashCode();
                    char c = 65535;
                    switch (action.hashCode()) {
                        case 267468725:
                            if (action.equals("android.intent.action.PACKAGE_DATA_CLEARED")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 525384130:
                            if (action.equals("android.intent.action.PACKAGE_REMOVED")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 1544582882:
                            if (action.equals("android.intent.action.PACKAGE_ADDED")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            dq3.a();
                            return;
                        case 1:
                        case 2:
                            au3.a aVar = au3.d().h;
                            aVar.removeMessages(1);
                            aVar.sendEmptyMessageDelayed(1, 300);
                            return;
                        default:
                            kg8.o("CloudReceiverHelper", k03.b("AppDataClearReceiver.onReceive error, pkgName:", schemeSpecificPart, ", action:", action), null);
                            return;
                    }
                }
            } else {
                kg8.o("CloudReceiverHelper", "AppDataClearReceiver.onReceive, data is null.", null);
            }
        }
    }

    /* compiled from: CloudReceiverHelper.java */
    /* loaded from: classes9.dex */
    public static final class b extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int f3376a = 0;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent != null) {
                Uri data = intent.getData();
                if (data == null || !"android.intent.action.PACKAGE_CHANGED".equals(intent.getAction())) {
                    kg8.o("CloudReceiverHelper", "PackageChangedReceiver.onReceive, data is null.", null);
                    return;
                }
                String schemeSpecificPart = data.getSchemeSpecificPart();
                kg8.f("CloudReceiverHelper", null, new nt3(schemeSpecificPart, 1));
                String c = au3.d().c();
                if (!TextUtils.isEmpty(schemeSpecificPart) && schemeSpecificPart.equalsIgnoreCase(c)) {
                    qkl.f9039a.getClass();
                    if (!qkl.c()) {
                        BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new eq3(context, c, 0));
                    }
                }
            }
        }
    }

    public static void a() {
        au3.d().z();
        qkl.f9039a.getClass();
        if (!qkl.c()) {
            h.c cVar = h.z;
            cVar.getClass();
            h.c.a().j();
            hs3 b2 = hs3.b();
            b2.getClass();
            cVar.getClass();
            h a2 = h.c.a();
            gs3 gs3 = new gs3(b2, false);
            a2.getClass();
            Intrinsics.checkNotNullParameter(gs3, "runnable");
            a2.g.post(gs3);
        }
    }
}
