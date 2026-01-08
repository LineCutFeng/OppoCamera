package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.View;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.foundation.uikit.broadcast.bus.ProxyReceiver;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class xlg implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12175a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xlg(int i, Object obj, Object obj2, Object obj3) {
        this.f12175a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String action;
        switch (this.f12175a) {
            case 0:
                PhotoPageTransitionManager photoPageTransitionManager = (PhotoPageTransitionManager) this.b;
                Runnable runnable = (Runnable) this.c;
                String str = (String) this.d;
                Intrinsics.checkNotNullParameter(photoPageTransitionManager, "this$0");
                Intrinsics.checkNotNullParameter(runnable, "$delayedNotifyEnterTransitionEndTask");
                Intrinsics.checkNotNullParameter(str, "$entrance");
                photoPageTransitionManager.g = null;
                photoPageTransitionManager.h = null;
                View view = photoPageTransitionManager.f13477a.getView();
                if (view != null) {
                    view.removeCallbacks(runnable);
                }
                photoPageTransitionManager.b(str, true);
                return;
            default:
                ProxyReceiver proxyReceiver = (ProxyReceiver) this.b;
                Intent intent = (Intent) this.c;
                Context context = (Context) this.d;
                int i = ProxyReceiver.f;
                Intrinsics.checkNotNullParameter(proxyReceiver, "this$0");
                synchronized (proxyReceiver) {
                    if (intent != null) {
                        action = intent.getAction();
                    } else {
                        action = null;
                    }
                    if (!proxyReceiver.c.invoke(proxyReceiver.f14051a).booleanValue()) {
                        kg8.K("ProxyReceiver", "[onReceive] " + proxyReceiver.f14051a + " not activated, ignore " + action + FilenameUtils.EXTENSION_SEPARATOR, null);
                        nf2 nf2 = nf2.f7573a;
                        ske ske = proxyReceiver.f14051a;
                        nf2.getClass();
                        nf2.j(ske);
                        return;
                    }
                    Handler handler = proxyReceiver.e;
                    if (handler != null) {
                        handler.post(new Runnable(action, proxyReceiver, context, intent) { // from class: com.oplus.aiunit.vision.a8i

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ String f1828a;
                            public final /* synthetic */ ProxyReceiver b;
                            public final /* synthetic */ Context c;
                            public final /* synthetic */ Intent d;

                            {
                                this.f1828a = r1;
                                this.b = r2;
                                this.c = r3;
                                this.d = r4;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2 = ProxyReceiver.f;
                                ProxyReceiver proxyReceiver2 = this.b;
                                Intrinsics.checkNotNullParameter(proxyReceiver2, "this$0");
                                kg8.e("ProxyReceiver", "[onReceive] act=" + this.f1828a + " receiver=" + proxyReceiver2.f14051a.c, null);
                                StringBuilder sb = new StringBuilder("onReceive receiver=");
                                sb.append(proxyReceiver2.f14051a.c);
                                qi8.b(sb.toString(), new ProxyReceiver.a(proxyReceiver2, this.c, this.d));
                            }
                        });
                    } else {
                        kg8.K("ProxyReceiver", "[onReceive] Scheduler is null for act=" + action + " receiver=" + proxyReceiver.f14051a.c, null);
                    }
                    Unit unit = Unit.INSTANCE;
                    return;
                }
        }
    }
}
