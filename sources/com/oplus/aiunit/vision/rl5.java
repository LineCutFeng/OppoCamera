package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.common.Event;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;

/* compiled from: Dispatcher.kt */
/* loaded from: classes6.dex */
public final class rl5 implements fea, e7a {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f9525a = new ArrayList();
    public final j0c b;

    public rl5(j0c j0c) {
        this.b = j0c;
    }

    @Override // com.oplus.aiunit.vision.fea
    public final void a(Event event, mc7 mc7, Object... objArr) {
        String hostAddress;
        String str;
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(mc7, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        int i = ol5.f8100a[event.ordinal()];
        boolean z = true;
        if (i != 1) {
            String str2 = "";
            j0c j0c = this.b;
            if (i == 2) {
                if (objArr.length != 0) {
                    z = false;
                }
                if (!z) {
                    Object obj = objArr[0];
                    if (obj != null) {
                        nui nui = (nui) mc7.a();
                        InetAddress address = ((InetSocketAddress) obj).getAddress();
                        if (!(address == null || (hostAddress = address.getHostAddress()) == null)) {
                            str2 = hostAddress;
                        }
                        if (nui != null) {
                            Intrinsics.checkNotNullParameter(str2, IpInfo.COLUMN_IP);
                            nui.j = str2;
                        }
                        if (j0c != null) {
                            j0c.b(j0c, "Event Dispatcher", "connect start: ".concat(str2), null, 12);
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
                    }
                } else {
                    return;
                }
            } else if (i != 3) {
                if (i == 4) {
                    if (objArr.length != 0) {
                        z = false;
                    }
                    if (!z) {
                        Object obj2 = objArr[0];
                        if (obj2 instanceof InetSocketAddress) {
                            if (obj2 != null) {
                                nui nui2 = (nui) mc7.a();
                                InetAddress address2 = ((InetSocketAddress) obj2).getAddress();
                                if (address2 != null) {
                                    str = address2.getHostAddress();
                                } else {
                                    str = null;
                                }
                                if (str != null) {
                                    str2 = str;
                                }
                                if (nui2 != null) {
                                    Intrinsics.checkNotNullParameter(str2, IpInfo.COLUMN_IP);
                                    nui2.j = str2;
                                }
                                if (j0c != null) {
                                    j0c.b(j0c, "Event Dispatcher", "connect acquired ".concat(str2), null, 12);
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (i == 5 && j0c != null) {
                    j0c.b(j0c, "Event Dispatcher", "connection failed", null, 12);
                }
            } else if (j0c != null) {
                j0c.b(j0c, "Event Dispatcher", "dns start", null, 12);
            }
        } else {
            if (objArr.length != 0) {
                z = false;
            }
            if (z || objArr.length < 2) {
                return;
            }
        }
        Iterator it = this.f9525a.iterator();
        while (it.hasNext()) {
            ((fea) it.next()).a(event, mc7, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // com.oplus.aiunit.vision.e7a
    public final op5 b(vfi vfi) {
        Intrinsics.checkNotNullParameter(vfi, "chain");
        return vfi.a(vfi.c);
    }
}
