package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.common.Event;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.httpdns.IpInfo;

/* compiled from: IPSwitcherImpl.kt */
/* loaded from: classes6.dex */
public final class kha implements iha, fea {

    /* renamed from: a  reason: collision with root package name */
    public volatile f7l f6316a;
    public volatile d0a b;

    @Override // com.oplus.aiunit.vision.fea
    public final void a(Event event, mc7 mc7, Object... objArr) {
        boolean z;
        String str;
        String hostName;
        float f;
        Float f2;
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(mc7, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (jha.f5897a[event.ordinal()] == 1) {
            if (objArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Object obj = objArr[0];
                if (obj instanceof InetSocketAddress) {
                    if (obj != null) {
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) obj;
                        InetAddress address = inetSocketAddress.getAddress();
                        String str2 = "";
                        if (address == null || (str = address.getHostAddress()) == null) {
                            str = str2;
                        }
                        d0a d0a = this.b;
                        if (d0a != null) {
                            Intrinsics.checkNotNullParameter(str, IpInfo.COLUMN_IP);
                            Pair<String, String> a2 = d0a.a(str);
                            LinkedHashMap linkedHashMap = d0a.d;
                            if (!linkedHashMap.containsKey(a2) || (f2 = (Float) linkedHashMap.get(a2)) == null) {
                                f = 0.0f;
                            } else {
                                f = f2.floatValue();
                            }
                            linkedHashMap.put(a2, Float.valueOf(f - 0.3f));
                        }
                        f7l f7l = this.f6316a;
                        if (f7l != null) {
                            Pair<String, String>[] pairArr = new Pair[2];
                            InetAddress address2 = inetSocketAddress.getAddress();
                            if (!(address2 == null || (hostName = address2.getHostName()) == null)) {
                                str2 = hostName;
                            }
                            pairArr[0] = TuplesKt.to("host", str2);
                            pairArr[1] = TuplesKt.to(GalleryOpenProvider.COLUMN_ADDRESS, str);
                            f7l.a("10002", pairArr);
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.iha
    public final void b(CloudConfigCtrl cloudConfigCtrl, qx9 qx9, String str) {
        d0a d0a;
        Intrinsics.checkNotNullParameter(cloudConfigCtrl, "cloudConfigCtrl");
        Intrinsics.checkNotNullParameter(qx9, "heytapCenter");
        Intrinsics.checkNotNullParameter(str, "productId");
        qx9.getClass();
        Intrinsics.checkNotNullParameter(this, "dispatcher");
        rl5 rl5 = qx9.b;
        rl5.getClass();
        Intrinsics.checkNotNullParameter(this, "dispatcher");
        ArrayList arrayList = rl5.f9525a;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        j0c j0c = rl5.b;
        if (j0c != null) {
            j0c.b(j0c, "Event Dispatcher", "on Module " + this + " registered ...", null, 12);
        }
        Lazy lazy = zz9.f13199a;
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(qx9, "heyCenter");
        Intrinsics.checkNotNullParameter(cloudConfigCtrl, "cloudConfigCtrl");
        if (!StringsKt.isBlank(str)) {
            Lazy lazy2 = zz9.f13199a;
            WeakReference weakReference = (WeakReference) ((ConcurrentHashMap) lazy2.getValue()).get(str);
            if (weakReference == null || (d0a = (d0a) weakReference.get()) == null) {
                d0a = new d0a(cloudConfigCtrl, qx9);
                ((ConcurrentHashMap) lazy2.getValue()).put(str, new WeakReference(d0a));
            }
            if (!d0a.g) {
                synchronized (d0a) {
                    if (!d0a.g) {
                        d0a.g = true;
                        Unit unit = Unit.INSTANCE;
                        j0c.b((j0c) d0a.e.getValue(), d0a.f3071a, "load ip strategy configs from db..", null, 12);
                        ((e0a) d0a.f.getValue()).a().observeOn(Scheduler.Companion.io()).subscribe(new c0a(d0a));
                    }
                }
            }
            Unit unit2 = Unit.INSTANCE;
            this.b = d0a;
            this.f6316a = new f7l(qx9.g, (a8l) qx9.b(a8l.class), qx9.h);
            return;
        }
        throw new IllegalArgumentException("productId can not be blank!".toString());
    }
}
