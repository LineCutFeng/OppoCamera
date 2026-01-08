package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.Address;
import android.os.Handler;
import com.oplus.aiunit.vision.kx2;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CameraDetailsHelper.java */
/* loaded from: classes8.dex */
public final class rx2 {

    /* renamed from: a  reason: collision with root package name */
    public static kx2 f9675a;

    public static void a() {
        kx2 kx2 = f9675a;
        if (kx2 != null) {
            kx2.d = null;
            Deferred<Address> deferred = kx2.e;
            if (deferred != null) {
                deferred.cancel((CancellationException) null);
            }
            kx2.c cVar = kx2.f;
            if (cVar != null) {
                cVar.b = true;
            }
            Handler handler = kx2.g;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            kx2 kx22 = f9675a;
            kx22.d = null;
            Handler handler2 = kx22.g;
            if (handler2 != null) {
                handler2.getLooper().quitSafely();
                kx22.g = null;
            }
            f9675a = null;
        }
    }

    public static void b(Context context, double[] dArr, boolean z, kx2.a aVar) {
        kx2 kx2 = f9675a;
        if (kx2 == null) {
            f9675a = new kx2(context, z);
        } else {
            kx2.d = null;
            Deferred<Address> deferred = kx2.e;
            if (deferred != null) {
                deferred.cancel((CancellationException) null);
            }
            kx2.c cVar = kx2.f;
            if (cVar != null) {
                cVar.b = true;
            }
            Handler handler = kx2.g;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            kx2 kx22 = f9675a;
            kx22.getClass();
            Locale locale = Locale.getDefault();
            if (!locale.equals(kx22.h)) {
                kx22.h = locale;
            }
        }
        kx2 kx23 = f9675a;
        kx23.d = aVar;
        if (!kx2.i) {
            kx23.e = ew4.a(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new kx2.b(dArr), new vd8() { // from class: com.oplus.aiunit.vision.jx2
                @Override // com.oplus.aiunit.vision.vd8
                public final void c(qd8 qd8) {
                    kx2 kx24 = kx2.this;
                    kx24.e = null;
                    if (!qd8.isCancelled()) {
                        kx24.a((Address) qd8.get());
                    }
                }
            });
            return;
        }
        Handler handler2 = kx23.g;
        if (handler2 != null) {
            kx2.c cVar2 = new kx2.c(dArr);
            kx23.f = cVar2;
            handler2.post(cVar2);
            return;
        }
        kg8.K("CameraAddressResolver", "mWorkHandler is null, so resolver job don`t start!", null);
    }
}
