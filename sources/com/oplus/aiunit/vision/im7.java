package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.util.Consumer;
import androidx.window.layout.adapter.extensions.ExtensionWindowBackendApi0;
import com.coloros.gallery3d.app.manager.AppModule;
import com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseAlbumFragment;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class im7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5552a;
    public final /* synthetic */ Object b;

    public /* synthetic */ im7(Object obj, int i) {
        this.f5552a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.e eVar;
        boolean z;
        int i = this.f5552a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ExtensionWindowBackendApi0.registerLayoutChangeCallback$lambda$0((Consumer) obj);
                return;
            case 1:
                AppModule appModule = (AppModule) obj;
                Intrinsics.checkNotNullParameter(appModule, "this$0");
                Context applicationContext = appModule.f15340a.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                Intrinsics.checkNotNullParameter(applicationContext, "context");
                npm.a(applicationContext, npm.c(applicationContext));
                return;
            case 2:
                wl9 wl9 = (wl9) obj;
                wl9.b.stop(1);
                wl9.b.removeTimeline(wl9.c);
                wl9.b.setCompileCallback(null);
                wl9.b.setCompileCallback2(null);
                wl9.b = null;
                rpc.f9565a.b("HDRVideoTransformEngine");
                return;
            case 3:
                CardCaseAlbumFragment.d.invoke$lambda$0((CardCaseAlbumFragment) obj);
                return;
            case 4:
                a aVar = (a) obj;
                a.C0684a aVar2 = a.z;
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                if (aVar.x) {
                    Iterator<Integer> it = aVar.v.b.iterator();
                    while (it.hasNext()) {
                        vam u = aVar.u(((IntIterator) it).nextInt());
                        if (!(u == null || (eVar = u.e) == null)) {
                            if (eVar.f9270a == 3) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                synchronized (eVar) {
                                    if (eVar.f9270a == 3) {
                                        eVar.f9270a = 0;
                                    }
                                }
                                aVar.s.a(eVar.d, eVar);
                            } else {
                                continue;
                            }
                        }
                        aVar.x = false;
                    }
                    return;
                }
                return;
            case 5:
                BaseAlbumFragment baseAlbumFragment = (BaseAlbumFragment) obj;
                int i2 = BaseAlbumFragment.R1;
                Intrinsics.checkNotNullParameter(baseAlbumFragment, "this$0");
                baseAlbumFragment.w4(false);
                return;
            default:
                Iterator it2 = upc.this.f2793a.iterator();
                while (it2.hasNext()) {
                    ((rpa) it2.next()).p();
                }
                return;
        }
    }
}
