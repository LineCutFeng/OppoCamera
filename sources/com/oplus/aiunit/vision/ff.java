package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Handler;
import android.os.Process;
import android.view.View;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.core.protocol.AIProtocolObserver;
import com.oplus.aiunit.vision.rtb;
import com.oplus.aiunit.vision.ssl;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class ff implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4105a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ff(Object obj, int i) {
        this.f4105a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        float f;
        switch (this.f4105a) {
            case 0:
                AIProtocolObserver.unregister$lambda$1((AIProtocolObserver) this.b);
                return;
            case 1:
                ssl ssl = (ssl) this.b;
                Handler handler = ssl.m;
                Intrinsics.checkNotNullParameter(ssl, "this$0");
                if (!s6o.j()) {
                    Process.setThreadPriority(ssl.f10063a.getValue());
                }
                long currentTimeMillis = System.currentTimeMillis();
                ssl.g = 1;
                if (ArraysKt.contains(ssl.c, i5i.a())) {
                    qi8.b("Task name：" + ssl.l, new ssl.a(ssl));
                } else {
                    kg8.i("GStartup", new ssl.b(ssl), 2);
                }
                ssl.g = 2;
                ssl.f(System.currentTimeMillis() - currentTimeMillis);
                if (!ssl.h.isEmpty()) {
                    l22.i(ssl.h);
                    Iterator it = ssl.h.iterator();
                    while (it.hasNext()) {
                        ssl ssl2 = (ssl) it.next();
                        synchronized (ssl2) {
                            Intrinsics.checkNotNullParameter(ssl, "beforeTask");
                            if (!ssl2.i.isEmpty()) {
                                ssl2.i.remove(ssl);
                                if (ssl2.i.isEmpty()) {
                                    ssl2.i();
                                }
                            }
                        }
                    }
                }
                if (!ssl.f.isEmpty()) {
                    Iterator it2 = ssl.f.iterator();
                    while (it2.hasNext()) {
                        ((ssl.c) it2.next()).a(ssl.l);
                    }
                    ssl.f.clear();
                }
                ssl.g();
                return;
            case 2:
                rtb rtb = (rtb) this.b;
                rtb.getClass();
                try {
                    mtb mtb = rtb.g;
                    if (mtb == null) {
                        mtb f2 = rtb.f(rtb.e);
                        rtb.g = f2;
                        f2.j(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.qtb
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                rtb.c cVar = rtb.this.f9614a;
                                if (cVar != null) {
                                    cVar.i();
                                }
                            }
                        });
                        rtb.d(rtb.g);
                    } else if (!mtb.f()) {
                        rtb.g.k();
                    }
                    rtb.h = System.currentTimeMillis();
                    return;
                } catch (Exception e) {
                    kg8.M("LoadingHelper", e);
                    return;
                }
            case 3:
                au3 au3 = (au3) this.b;
                if (!au3.j) {
                    h.z.getClass();
                    h.c.a().j();
                } else if (!au3.f()) {
                    h.z.getClass();
                    h.c.a().l(0);
                }
                au3.v();
                return;
            case 4:
                PhotoGoogleLensSection photoGoogleLensSection = (PhotoGoogleLensSection) this.b;
                Intrinsics.checkNotNullParameter(photoGoogleLensSection, "this$0");
                View view = photoGoogleLensSection.d;
                if (view != null) {
                    photoGoogleLensSection.a0(view);
                    return;
                }
                return;
            case 5:
                z6h z6h = (z6h) this.b;
                w6h w6h = z6h.c0;
                Intrinsics.checkNotNullParameter(z6h, "this$0");
                k7h V = z6h.V();
                Float f3 = null;
                if (V.K == -1) {
                    kg8.e("PickedYearSlotDrawer", "hideSubtitle. subtitle already hidden. skip.", null);
                    return;
                }
                d3c.a(new StringBuilder("hideSubtitle. currentIndex="), V.K, "PickedYearSlotDrawer", null);
                ValueAnimator valueAnimator = V.L;
                if (valueAnimator != null) {
                    obj = valueAnimator.getAnimatedValue();
                } else {
                    obj = null;
                }
                if (obj instanceof Float) {
                    f3 = (Float) obj;
                }
                if (f3 != null) {
                    f = f3.floatValue();
                } else {
                    f = 1.0f;
                }
                V.M = 0.0f;
                ValueAnimator valueAnimator2 = V.L;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, V.M);
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(new COUIEaseInterpolator());
                ofFloat.addUpdateListener(new xyn(V, 1));
                Intrinsics.checkNotNull(ofFloat);
                ofFloat.addListener(new f7h(V));
                ofFloat.start();
                V.L = ofFloat;
                return;
            default:
                zl4 zl4 = (zl4) this.b;
                cqe cqe = yhe.f12559a;
                Context context = zl4.f5556a;
                Uri uri = ua1.f10714a;
                if (context == null) {
                    zzb.d("AtomAgent", new g67(3, zl4, context));
                    return;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("appId", (Integer) 0);
                contentValues.put("appPackage", m01.c(context));
                contentValues.put("logTag", zl4.e);
                contentValues.put("eventID", zl4.f);
                contentValues.put("logMap", zl4.d);
                try {
                    context.getContentResolver().insert(ua1.f10714a, contentValues);
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
        }
    }
}
