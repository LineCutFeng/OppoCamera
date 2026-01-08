package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.customer.feedback.sdk.model.RequestData;
import com.heytap.common.Event;
import com.heytap.common.bean.DnsType;
import com.heytap.common.bean.NetworkType;
import com.heytap.nearx.cloudconfig.stat.Const;
import com.heytap.okhttp.extension.hubble.HubbleEntity;
import com.heytap.okhttp.extension.track.bean.CallStage;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringBuilderJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.OkHttp;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.TlsVersion;
import okhttp3.httpdns.IpInfo;
import okhttp3.internal.connection.RealCall;

/* compiled from: EventFactoryStub.kt */
/* loaded from: classes6.dex */
public final class nc7 extends EventListener {

    /* renamed from: a  reason: collision with root package name */
    public long f7532a;
    public long b;
    public long c;
    public long d;
    public long e;
    public final km7 f = new km7(0);
    public final vw2 g;
    public final EventListener h;
    public final fea i;
    public final l1a j;

    public nc7(EventListener eventListener, rl5 rl5, l1a l1a) {
        vw2 vw2;
        this.h = eventListener;
        this.i = rl5;
        this.j = l1a;
        if (l1a != null) {
            vw2 = new vw2(l1a);
        } else {
            vw2 = null;
        }
        this.g = vw2;
    }

    public final void a(uw2 uw2) {
        j1a j1a = uw2.d;
        j1a.g.add(Long.valueOf(this.f7532a));
        j1a.h.add(Long.valueOf(this.b));
        j1a.i.add(Long.valueOf(this.c));
        j1a.j.add(Long.valueOf(this.d));
        j1a.k.add(Long.valueOf(this.e));
    }

    public final void b(Call call, Handshake handshake, Integer num) {
        qam d;
        TlsVersion tlsVersion;
        Object obj;
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.secureConnectEnd(call, handshake);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.secureConnectEnd(call, handshake);
        }
        fea fea = this.i;
        if (fea != null) {
            Event event = Event.SECURE_CONNECT_END;
            mc7 mc7 = new mc7(call);
            Object[] objArr = new Object[2];
            if (handshake != null) {
                obj = handshake;
            } else {
                obj = new Object();
            }
            objArr[0] = obj;
            objArr[1] = call.request().url().toString();
            fea.a(event, mc7, objArr);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            String str = null;
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("secureConnectEnd ")), null, 12);
            long uptimeMillis = SystemClock.uptimeMillis() - vw2.r;
            vw2.x = uptimeMillis;
            vw2.F.add(Long.valueOf(uptimeMillis));
            if (!(handshake == null || (tlsVersion = handshake.tlsVersion()) == null)) {
                str = tlsVersion.javaName();
            }
            vw2.y = str;
            vw2.z = num;
        }
        qam d2 = vw4.d(call);
        if (d2 != null) {
            d2.f = SystemClock.uptimeMillis();
        }
        if (vw4.c(call) != null && (d = vw4.d(call)) != null) {
            long j = d.f - d.e;
            if (this.c > 0) {
                this.f.c = j;
            }
            this.c = j;
        }
    }

    @Override // okhttp3.EventListener
    public final void callEnd(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.callEnd(call);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.callEnd(call);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.CALL_END, new mc7(call), new Object[0]);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            String str = null;
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("callEnd ")), null, 12);
            ArrayList arrayList = vw2.M;
            y4j y4j = (y4j) CollectionsKt.lastOrNull((List<? extends Object>) arrayList);
            elm elm = vw2.b;
            if (y4j != null) {
                y4j.g = SystemClock.uptimeMillis() - vw2.m;
                if (vw2.K > 0) {
                    String obj = arrayList.toString();
                    if (obj != null) {
                        str = vxb.k(obj);
                    }
                    elm.a("retry_extra", str);
                }
            }
            elm.a("call_success", GalleryOpenProvider.STRING_TRUE);
            elm.a("call_time", String.valueOf(SystemClock.uptimeMillis() - vw2.l));
            int i = vw2.S ^ 1;
            vw2.S = i;
            if (i == 0) {
                vw2.a();
            }
        }
        if (vw4.d(call) != null) {
            SystemClock.uptimeMillis();
        }
        uw2 c = vw4.c(call);
        if (c != null) {
            qm4 qm4 = c.c;
            boolean z = StringsKt__StringsJVMKt.equals(qm4.i, "QUIC", true);
            l1a l1a = this.j;
            if (z) {
                qam d = vw4.d(call);
                if (d != null) {
                    c.e.i = d.k - d.j;
                    if (l1a != null) {
                        l1a.c(c, true);
                        return;
                    }
                    return;
                }
                return;
            }
            qam d2 = vw4.d(call);
            if (d2 != null) {
                j1a j1a = c.d;
                j1a.o = d2.k - d2.j;
                if (l1a != null) {
                    j1a.c = true;
                    qm4.h = l1a.j.c();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    c.a(linkedHashMap);
                    c.b(linkedHashMap);
                    linkedHashMap.put("body_time", String.valueOf(j1a.o));
                    l1a.e(Const.CATEGORY_STAT, linkedHashMap);
                }
            }
        }
    }

    @Override // okhttp3.EventListener
    public final void callFailed(Call call, IOException iOException) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(iOException, "ioe");
        super.callFailed(call, iOException);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.callFailed(call, iOException);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.CALL_FAILED, new mc7(call), iOException);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            Intrinsics.checkNotNullParameter(iOException, "ioe");
            String str = null;
            j0c.b(vw2.f11444a, vw2.f, "callFailed " + call.request().url() + " ex " + vxb.b(iOException), null, 12);
            ArrayList arrayList = vw2.M;
            y4j y4j = (y4j) CollectionsKt.lastOrNull((List<? extends Object>) arrayList);
            elm elm = vw2.b;
            if (y4j != null) {
                y4j.g = SystemClock.uptimeMillis() - vw2.m;
                String obj = arrayList.toString();
                if (obj != null) {
                    str = vxb.k(obj);
                }
                elm.a("retry_extra", str);
            }
            long uptimeMillis = SystemClock.uptimeMillis() - vw2.l;
            elm.a("call_exception", iOException.toString());
            Intrinsics.checkNotNullParameter(iOException, "$this$type");
            StringBuilder sb = new StringBuilder();
            for (Throwable th = iOException; th != null; th = th.getCause()) {
                sb.append(EventType.EventAssociationExtra.JOINT);
                sb.append(th.getClass().getSimpleName());
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "type.toString()");
            elm.a("response_code", sb2);
            elm.a("call_success", GalleryOpenProvider.STRING_FALSE);
            elm.a("call_time", String.valueOf(uptimeMillis));
            int i = vw2.S ^ 1;
            vw2.S = i;
            if (i == 0) {
                vw2.a();
            }
        }
        if (vw4.d(call) != null) {
            SystemClock.uptimeMillis();
        }
        uw2 c = vw4.c(call);
        if (c != null) {
            l1a l1a = this.j;
            if (l1a != null) {
                l1a.b(c, iOException);
            }
            qam d = vw4.d(call);
            if (d != null) {
                this.d = d.h - d.g;
                this.e = 0;
                a(c);
            }
            if (l1a != null) {
                l1a.a(c, false);
            }
            qm4 qm4 = c.c;
            if (StringsKt__StringsJVMKt.equals(qm4.i, "QUIC", true)) {
                if (l1a != null) {
                    l1a.c(c, false);
                }
            } else if (l1a != null) {
                j1a j1a = c.d;
                j1a.c = false;
                qm4.h = l1a.j.c();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                c.a(linkedHashMap);
                c.b(linkedHashMap);
                linkedHashMap.put("body_time", String.valueOf(j1a.o));
                l1a.e(Const.CATEGORY_STAT, linkedHashMap);
            }
        }
    }

    @Override // okhttp3.EventListener
    public final void callStart(Call call) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Boolean bool;
        HttpUrl url;
        Object systemService;
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.callStart(call);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.callStart(call);
        }
        boolean z = false;
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.CALL_START, new mc7(call), new Object[0]);
        }
        uw2 uw2 = null;
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("callStart:")), null, 12);
            vw2.l = SystemClock.uptimeMillis();
            sh5 sh5 = vw2.d;
            if (sh5 != null) {
                Context context = sh5.c;
                try {
                    systemService = context.getSystemService("connectivity");
                } catch (Throwable th) {
                    j0c.d(sh5.d, sh5.h, "getCarrierName--Exception", th, 8);
                }
                if (systemService != null) {
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        if (activeNetworkInfo.getType() == 1) {
                            str2 = "wifi";
                        } else {
                            Object systemService2 = context.getSystemService("phone");
                            if (systemService2 != null) {
                                String simOperatorName = ((TelephonyManager) systemService2).getSimOperatorName();
                                if (simOperatorName == null || simOperatorName.length() == 0) {
                                    z = true;
                                }
                                if (z) {
                                    str2 = "mobile";
                                } else {
                                    str2 = simOperatorName;
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.telephony.TelephonyManager");
                            }
                        }
                    }
                    str2 = "unknown";
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
                }
            } else {
                str2 = null;
            }
            vw2.P = str2.toString();
            Request request = call.request();
            if (request != null) {
                str3 = request.method();
            } else {
                str3 = null;
            }
            elm elm = vw2.b;
            elm.a("method", str3);
            elm.a("sdk_version", OkHttp.VERSION);
            Request request2 = call.request();
            if (request2 == null || (url = request2.url()) == null || (str4 = url.encodedPath()) == null) {
                str4 = null;
            }
            elm.a("path", str4);
            l3a l3a = (l3a) vw2.e.getValue();
            if (l3a != null) {
                str5 = l3a.c();
            } else {
                str5 = null;
            }
            elm.a("package_name", str5);
            elm.a("os_version", Build.VERSION.RELEASE);
            elm.a(RequestData.TYPE_MODEL, Build.MODEL);
            if (sh5 != null) {
                str6 = sh5.g();
            } else {
                str6 = null;
            }
            elm.a(HubbleEntity.COLUMN_NETWORK_TYPE, str6);
            if (sh5 != null) {
                bool = Boolean.valueOf(sh5.c());
            } else {
                bool = null;
            }
            elm.a("network_connected", String.valueOf(bool.booleanValue()));
            elm.a("carrier", vw2.P);
            elm.a("domain", call.request().url().host());
        }
        if (vw4.d(call) != null) {
            SystemClock.uptimeMillis();
        }
        HttpUrl url2 = call.request().url();
        l1a l1a = this.j;
        if (l1a != null) {
            String host = url2.host();
            String encodedPath = url2.encodedPath();
            NetworkType networkType = call.request().networkType();
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(networkType, BusinessConstants.REQUEST_TYPE);
            if (l1a.g.a()) {
                String c = ((k01) l1a.h.getValue()).c();
                String g = l1a.j.g();
                eam.b.getClass();
                qm4 qm4 = new qm4(c, g, eam.a(), new bjd(networkType.name()));
                if (encodedPath != null) {
                    str = encodedPath;
                } else {
                    str = "";
                }
                j1a j1a = new j1a(host, str);
                if (encodedPath == null) {
                    encodedPath = "";
                }
                uw2 = new uw2(qm4, j1a, new mci(host, encodedPath, 2044));
                long uptimeMillis = SystemClock.uptimeMillis();
                uw2.d.m = uptimeMillis;
                uw2.e.d = uptimeMillis;
            }
            if (uw2 != null) {
                Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
                Intrinsics.checkNotNullParameter(uw2, "callStat");
                if (call instanceof RealCall) {
                    ((RealCall) call).setCallStat(uw2);
                }
            }
        }
    }

    @Override // okhttp3.EventListener
    public final void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        qam d;
        Object obj;
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        super.connectEnd(call, inetSocketAddress, proxy, protocol);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.connectEnd(call, inetSocketAddress, proxy, protocol);
        }
        fea fea = this.i;
        if (fea != null) {
            Event event = Event.CONNECTION_END;
            mc7 mc7 = new mc7(call);
            Object[] objArr = new Object[4];
            objArr[0] = inetSocketAddress;
            objArr[1] = proxy;
            if (protocol != null) {
                obj = protocol;
            } else {
                obj = new Object();
            }
            objArr[2] = obj;
            objArr[3] = call.request().url().toString();
            fea.a(event, mc7, objArr);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("connectEnd ")), null, 12);
            vw2.U = String.valueOf(protocol);
            long uptimeMillis = SystemClock.uptimeMillis() - vw2.i;
            vw2.j = uptimeMillis;
            vw2.G.add(Long.valueOf(uptimeMillis));
            vw2.J++;
            gr4 gr4 = vw2.N;
            if (gr4 != null) {
                gr4.g = vw2.j;
                gr4.l = true;
                gr4.f = vw2.H;
            }
            y4j y4j = vw2.Q;
            if (y4j != null) {
                y4j.h = vw2.H + 1;
            }
            hr4 hr4 = vw2.O;
            if (hr4 != null) {
                hr4.f5184a = SystemClock.uptimeMillis() - vw2.k;
            }
        }
        qam d2 = vw4.d(call);
        if (d2 != null) {
            d2.d = SystemClock.uptimeMillis();
        }
        uw2 c = vw4.c(call);
        if (c != null && (d = vw4.d(call)) != null) {
            long j = d.d - d.c;
            if (this.b > 0) {
                this.f.b = j;
            }
            this.b = j;
            c.e.g = j;
        }
    }

    @Override // okhttp3.EventListener
    public final void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        String str;
        String str2;
        String str3;
        DnsType dnsType;
        Long l;
        long j;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(iOException, "ioe");
        super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.CONNECTION_FAILED, new mc7(call), inetSocketAddress, proxy, iOException);
        }
        Integer num = null;
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
            Intrinsics.checkNotNullParameter(iOException, "ioe");
            j0c.b(vw2.f11444a, vw2.f, "connectFailed " + call.request().url() + " ex " + vxb.b(iOException), null, 12);
            if (protocol != null) {
                vw2.U = protocol.toString();
            }
            vw2.H++;
            vw2.I++;
            vw2.J++;
            hr4 hr4 = vw2.O;
            if (hr4 != null) {
                hr4.f5184a = SystemClock.uptimeMillis() - vw2.k;
                hr4.b = false;
                hr4.c = iOException.getClass().getName();
                hr4.d = iOException.getMessage();
                Throwable cause = iOException.getCause();
                if (cause != null) {
                    str4 = cause.getClass().getName();
                } else {
                    str4 = null;
                }
                hr4.e = str4;
                Throwable cause2 = iOException.getCause();
                if (cause2 != null) {
                    str5 = cause2.getMessage();
                } else {
                    str5 = null;
                }
                hr4.f = str5;
                hr4.g = vw2.R;
            }
            y4j y4j = vw2.Q;
            if (y4j != null) {
                y4j.h = vw2.H;
            }
            gr4 gr4 = vw2.N;
            if (gr4 != null) {
                gr4.l = false;
                gr4.f = vw2.H;
            }
        }
        qam d = vw4.d(call);
        if (d != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (d.d == 0) {
                d.d = uptimeMillis;
            }
            if (d.e > 0 && d.f == 0) {
                d.f = uptimeMillis;
            }
        }
        uw2 c = vw4.c(call);
        if (c != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            zv2 b = vw4.b(call);
            if (b != null) {
                Object obj = b.f13149a.get("TARGET_IP");
                if (!(obj instanceof String)) {
                    obj = null;
                }
                str = (String) obj;
            } else {
                str = null;
            }
            String str6 = "";
            if (str == null) {
                str = str6;
            }
            qm4 qm4 = c.c;
            qm4.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            qm4.g = str;
            if (StringsKt__StringsJVMKt.equals(qm4.i, "QUIC", true)) {
                Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
                zv2 b2 = vw4.b(call);
                if (b2 != null) {
                    Object obj2 = b2.f13149a.get("QUIC_RTT");
                    if (!(obj2 instanceof Long)) {
                        obj2 = null;
                    }
                    l = (Long) obj2;
                } else {
                    l = null;
                }
                if (l != null) {
                    j = l.longValue();
                } else {
                    j = 0;
                }
                c.e.k = j;
            }
            if (protocol == null || (str2 = protocol.name()) == null) {
                str2 = "HTTP";
            }
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            qm4.i = str2;
            j1a j1a = c.d;
            List<String> list = j1a.l;
            km7 km7 = this.f;
            list.add(km7.toString());
            km7.f6380a = 0;
            km7.b = 0;
            km7.c = 0;
            if (this.j != null) {
                InetAddress address = inetSocketAddress.getAddress();
                if (address != null) {
                    str3 = address.getHostAddress();
                } else {
                    str3 = null;
                }
                if (str3 != null) {
                    str6 = str3;
                }
                DnsType.a aVar = DnsType.Companion;
                if (call instanceof RealCall) {
                    num = Integer.valueOf(((RealCall) call).getRouteType());
                }
                int c2 = s6o.c(num);
                aVar.getClass();
                if (c2 == 1) {
                    dnsType = DnsType.TYPE_HTTP;
                } else if (c2 == 2) {
                    dnsType = DnsType.TYPE_HTTP_ALLNET;
                } else if (c2 != 3) {
                    dnsType = DnsType.TYPE_LOCAL;
                } else {
                    dnsType = DnsType.TYPE_DIRECT_IP;
                }
                Intrinsics.checkNotNullParameter(str6, IpInfo.COLUMN_IP);
                Intrinsics.checkNotNullParameter(dnsType, "dnsType");
                Intrinsics.checkNotNullParameter(iOException, "ioException");
                j1a.e.add(str6 + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + dnsType.text());
                j1a.d = j1a.d + 1;
            }
        }
    }

    @Override // okhttp3.EventListener
    public final void connectSocketEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        super.connectSocketEnd(call, inetSocketAddress, proxy);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.connectSocketEnd(call, inetSocketAddress, proxy);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("connectSocketEnd ")), null, 12);
        }
    }

    @Override // okhttp3.EventListener
    public final void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        super.connectStart(call, inetSocketAddress, proxy);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.connectStart(call, inetSocketAddress, proxy);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.CONNECTION_START, new mc7(call), inetSocketAddress, proxy);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("connectStart ")), null, 12);
            InetAddress address = inetSocketAddress.getAddress();
            Intrinsics.checkNotNullExpressionValue(address, "inetSocketAddress?.address");
            String hostAddress = address.getHostAddress();
            Intrinsics.checkNotNullExpressionValue(hostAddress, "inetSocketAddress?.address.hostAddress");
            vw2.T = hostAddress;
            long uptimeMillis = SystemClock.uptimeMillis();
            vw2.k = uptimeMillis;
            if (vw2.i == 0) {
                vw2.i = uptimeMillis;
            }
            gr4 gr4 = vw2.N;
            if (gr4 != null) {
                gr4.f4712a = vw2.T;
                gr4.j = false;
                hr4 hr4 = new hr4(0);
                gr4.k.add(hr4);
                Unit unit = Unit.INSTANCE;
                vw2.O = hr4;
            }
            y4j y4j = vw2.Q;
            if (y4j != null) {
                y4j.f12403a = vw2.T;
            }
            vw2.R = CallStage.SOKCET_CONNECT.value();
        }
        qam d = vw4.d(call);
        if (d != null) {
            d.c = SystemClock.uptimeMillis();
        }
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        zv2 b = vw4.b(call);
        if (b != null) {
            b.f13149a.put("QUIC_RTT", 0L);
        }
    }

    @Override // okhttp3.EventListener
    public final void connectionAcquired(Call call, Connection connection) {
        String str;
        String str2;
        String hostName;
        DnsType dnsType;
        String str3;
        InetSocketAddress socketAddress;
        InetAddress address;
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(connection, "connection");
        super.connectionAcquired(call, connection);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.connectionAcquired(call, connection);
        }
        vw4.e(call, connection.route().address().getNetwork());
        String str4 = "";
        fea fea = this.i;
        if (fea != null) {
            Event event = Event.CONNECTION_ACQUIRED;
            mc7 mc7 = new mc7(call);
            Object[] objArr = new Object[1];
            InetSocketAddress socketAddress2 = connection.route().socketAddress();
            if (socketAddress2 == null) {
                socketAddress2 = str4;
            }
            objArr[0] = socketAddress2;
            fea.a(event, mc7, objArr);
        }
        String str5 = null;
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            Intrinsics.checkNotNullParameter(connection, "connection");
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("connectionAcquired ")), null, 12);
            Route route = connection.route();
            if (route == null || (socketAddress = route.socketAddress()) == null || (address = socketAddress.getAddress()) == null) {
                str3 = null;
            } else {
                str3 = address.getHostAddress();
            }
            vw2.T = String.valueOf(str3);
            vw2.U = connection.protocol().toString();
            gr4 gr4 = vw2.N;
            if (gr4 != null) {
                gr4.f4712a = vw2.T;
                gr4.l = true;
            }
            y4j y4j = vw2.Q;
            if (y4j != null) {
                y4j.f12403a = vw2.T;
            }
        }
        InetAddress address2 = connection.route().socketAddress().getAddress();
        if (address2 != null) {
            str = address2.getHostAddress();
        } else {
            str = null;
        }
        if (str == null) {
            str = str4;
        }
        uw2 c = vw4.c(call);
        if (c != null) {
            qm4 qm4 = c.c;
            qm4.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            qm4.g = str;
            Protocol protocol = connection.protocol();
            if (protocol != null) {
                str2 = protocol.name();
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = str4;
            }
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            qm4.i = str2;
            j1a j1a = c.d;
            List<String> list = j1a.l;
            km7 km7 = this.f;
            list.add(km7.toString());
            km7.f6380a = 0;
            km7.b = 0;
            km7.c = 0;
            if (this.j != null) {
                InetAddress address3 = connection.route().socketAddress().getAddress();
                if (address3 != null) {
                    str5 = address3.getHostAddress();
                }
                if (str5 != null) {
                    str4 = str5;
                }
                DnsType.a aVar = DnsType.Companion;
                int c2 = s6o.c(Integer.valueOf(connection.route().getDnsType()));
                aVar.getClass();
                if (c2 == 1) {
                    dnsType = DnsType.TYPE_HTTP;
                } else if (c2 == 2) {
                    dnsType = DnsType.TYPE_HTTP_ALLNET;
                } else if (c2 != 3) {
                    dnsType = DnsType.TYPE_LOCAL;
                } else {
                    dnsType = DnsType.TYPE_DIRECT_IP;
                }
                NetworkType network = connection.route().address().getNetwork();
                Intrinsics.checkNotNullParameter(str4, IpInfo.COLUMN_IP);
                Intrinsics.checkNotNullParameter(dnsType, "dnsType");
                Intrinsics.checkNotNullParameter(network, "networkType");
                StringBuilder a2 = d61.a(str4, COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
                a2.append(dnsType.text());
                j1a.e.add(a2.toString());
                j1a.d++;
                qm4.e.b.add(network.name());
            }
            InetAddress address4 = connection.route().socketAddress().getAddress();
            if (!(address4 == null || (hostName = address4.getHostName()) == null)) {
                mci mci = c.e;
                mci.getClass();
                Intrinsics.checkNotNullParameter(hostName, "<set-?>");
                mci.f7123a = hostName;
            }
        }
        Request request = call.request();
        Intrinsics.checkNotNullParameter(request, SearchProtocol.ARG_REQUEST);
        nui a3 = fke.a(request);
        if (a3 != null) {
            Intrinsics.checkNotNullParameter(str, IpInfo.COLUMN_IP);
            a3.j = str;
        }
    }

    @Override // okhttp3.EventListener
    public final void connectionReleased(Call call, Connection connection) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(connection, "connection");
        super.connectionReleased(call, connection);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.connectionReleased(call, connection);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.CONNECTION_RELEASED, new mc7(call), connection);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            Intrinsics.checkNotNullParameter(connection, "connection");
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("connectionReleased ")), null, 12);
        }
    }

    @Override // okhttp3.EventListener
    public final void dnsEnd(Call call, String str, List<? extends InetAddress> list) {
        qam d;
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(str, "domainName");
        Intrinsics.checkNotNullParameter(list, "inetAddressList");
        super.dnsEnd(call, str, list);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.dnsEnd(call, str, list);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.DNS_END, new mc7(call), str, list);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            Intrinsics.checkNotNullParameter(str, "domainName");
            Intrinsics.checkNotNullParameter(list, "inetAddressList");
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("dnsEnd ")), null, 12);
            vw2.h = SystemClock.uptimeMillis() - vw2.g;
        }
        qam d2 = vw4.d(call);
        if (d2 != null) {
            d2.b = SystemClock.uptimeMillis();
        }
        uw2 c = vw4.c(call);
        if (c != null && (d = vw4.d(call)) != null) {
            long j = d.b - d.f8893a;
            if (this.f7532a > 0) {
                this.f.f6380a = j;
            }
            this.f7532a = j;
            c.e.f = j;
        }
    }

    @Override // okhttp3.EventListener
    public final void dnsStart(Call call, String str) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(str, "domainName");
        super.dnsStart(call, str);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.dnsStart(call, str);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.DNS_START, new mc7(call), str);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            Intrinsics.checkNotNullParameter(str, "domainName");
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("dnsStart ")), null, 12);
            vw2.g = SystemClock.uptimeMillis();
            vw2.R = CallStage.NDS.value();
        }
        qam d = vw4.d(call);
        if (d != null) {
            d.f8893a = SystemClock.uptimeMillis();
        }
        uw2 c = vw4.c(call);
        if (c != null) {
            mci mci = c.e;
            mci.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            mci.f7123a = str;
        }
    }

    @Override // okhttp3.EventListener
    public final void newSteam(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.newSteam(call);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.newSteam(call);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("newSteam:")), null, 12);
            vw2.K++;
            vw2.m = SystemClock.uptimeMillis();
            vw2.H = 0;
            y4j y4j = new y4j(0);
            vw2.M.add(y4j);
            Unit unit = Unit.INSTANCE;
            vw2.Q = y4j;
            gr4 gr4 = new gr4(null);
            gr4.h = vw2.P;
            gr4.i = false;
            gr4.j = true;
            vw2.L.add(gr4);
            vw2.N = gr4;
        }
        uw2 c = vw4.c(call);
        if (c != null) {
            qm4 qm4 = c.c;
            if (qm4.j.size() > 1) {
                a(c);
                this.f7532a = 0;
                this.b = 0;
                this.c = 0;
                this.d = 0;
                this.e = 0;
                km7 km7 = this.f;
                km7.f6380a = 0;
                km7.b = 0;
                km7.c = 0;
                Intrinsics.checkNotNullParameter("", "<set-?>");
                qm4.i = "";
                long uptimeMillis = SystemClock.uptimeMillis();
                mci mci = c.e;
                mci.d = uptimeMillis;
                mci.f = 0;
                mci.g = 0;
                mci.h = 0;
                StringsKt__StringBuilderJVMKt.clear(mci.j);
            }
        }
    }

    @Override // okhttp3.EventListener
    public final void requestBodyEnd(Call call, long j) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.requestBodyEnd(call, j);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.requestBodyEnd(call, j);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.REQUEST_BODY_END, new mc7(call), Long.valueOf(j));
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("requestBodyEnd ")), null, 12);
            long uptimeMillis = SystemClock.uptimeMillis() - vw2.o;
            vw2.t = uptimeMillis;
            vw2.B.add(Long.valueOf(uptimeMillis));
            vw2.b.a("request_body_size", String.valueOf(j));
        }
        if (vw4.d(call) != null) {
            SystemClock.uptimeMillis();
        }
    }

    @Override // okhttp3.EventListener
    public final void requestBodyStart(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.requestBodyStart(call);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.requestBodyStart(call);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.REQUEST_BODY_START, new mc7(call), new Object[0]);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("requestBodyStart ")), null, 12);
            vw2.o = SystemClock.uptimeMillis();
            vw2.R = CallStage.WRITE_BODY.value();
        }
        if (vw4.d(call) != null) {
            SystemClock.uptimeMillis();
        }
    }

    @Override // okhttp3.EventListener
    public final void requestHeadersEnd(Call call, Request request) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(request, SearchProtocol.ARG_REQUEST);
        super.requestHeadersEnd(call, request);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.requestHeadersEnd(call, request);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.REQUEST_HEADER_END, new mc7(call), request);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            Intrinsics.checkNotNullParameter(request, SearchProtocol.ARG_REQUEST);
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("requestHeadersEnd ")), null, 12);
            long uptimeMillis = SystemClock.uptimeMillis() - vw2.n;
            vw2.s = uptimeMillis;
            vw2.A.add(Long.valueOf(uptimeMillis));
        }
        if (vw4.d(call) != null) {
            SystemClock.uptimeMillis();
        }
    }

    @Override // okhttp3.EventListener
    public final void requestHeadersStart(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.requestHeadersStart(call);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.requestHeadersStart(call);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.REQUEST_HEADER_START, new mc7(call), new Object[0]);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("requestHeadersStart ")), null, 12);
            y4j y4j = vw2.Q;
            if (y4j != null) {
                y4j.f12403a = vw2.T;
            }
            vw2.n = SystemClock.uptimeMillis();
            vw2.R = CallStage.WRITE_HEADER.value();
        }
        qam d = vw4.d(call);
        if (d != null) {
            d.g = SystemClock.uptimeMillis();
        }
    }

    @Override // okhttp3.EventListener
    public final void responseBodyEnd(Call call, long j) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.responseBodyEnd(call, j);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.responseBodyEnd(call, j);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.RESPONSE_BODY_END, new mc7(call), Long.valueOf(j));
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("responseBodyEnd ")), null, 12);
            long uptimeMillis = SystemClock.uptimeMillis() - vw2.q;
            vw2.v = uptimeMillis;
            vw2.D.add(Long.valueOf(uptimeMillis));
            vw2.b.a("response_body_size", String.valueOf(j));
        }
        qam d = vw4.d(call);
        if (d != null) {
            d.k = SystemClock.uptimeMillis();
        }
    }

    @Override // okhttp3.EventListener
    public final void responseBodyStart(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.responseBodyStart(call);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.responseBodyStart(call);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.RESPONSE_BODY_START, new mc7(call), new Object[0]);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("responseBodyStart ")), null, 12);
            vw2.q = SystemClock.uptimeMillis();
            vw2.R = CallStage.READ_BODY.value();
        }
        qam d = vw4.d(call);
        if (d != null) {
            d.j = SystemClock.uptimeMillis();
        }
    }

    @Override // okhttp3.EventListener
    public final void responseHeadersEnd(Call call, Response response) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(response, "response");
        super.responseHeadersEnd(call, response);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.responseHeadersEnd(call, response);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.RESPONSE_HEADER_END, new mc7(call), response);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            Intrinsics.checkNotNullParameter(response, "response");
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("responseHeadersEnd ")), null, 12);
            long uptimeMillis = SystemClock.uptimeMillis() - vw2.p;
            vw2.u = uptimeMillis;
            vw2.C.add(Long.valueOf(uptimeMillis));
            String header = response.header("X-IP-Source", "");
            String valueOf = String.valueOf(response.code());
            elm elm = vw2.b;
            elm.a("response_code", valueOf);
            elm.a("X-IP-Source", header);
        }
        qam d = vw4.d(call);
        if (d != null) {
            d.i = SystemClock.uptimeMillis();
        }
        Request request = call.request();
        int c = s6o.c(Integer.valueOf(response.code()));
        Intrinsics.checkNotNullParameter(request, SearchProtocol.ARG_REQUEST);
        nui a2 = fke.a(request);
        if (a2 != null) {
            a2.d = c;
        }
        uw2 c2 = vw4.c(call);
        if (c2 != null) {
            int c3 = s6o.c(Integer.valueOf(response.code()));
            l1a l1a = this.j;
            mci mci = c2.e;
            if (l1a != null) {
                StringBuilder sb = c2.d.f;
                sb.append("Code-" + c3);
                StringBuilder sb2 = mci.j;
                sb2.append("Code-" + c3);
            }
            qam d2 = vw4.d(call);
            if (d2 != null) {
                qm4 qm4 = c2.c;
                if (StringsKt__StringsJVMKt.equals(qm4.i, "QUIC", true)) {
                    mci.h = d2.i - d2.g;
                    if (l1a != null) {
                        mci.e = SystemClock.uptimeMillis();
                        mci.c = true;
                        qm4.h = l1a.j.c();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        c2.a(linkedHashMap);
                        c2.c(linkedHashMap);
                        linkedHashMap.put("dns_time", String.valueOf(mci.f));
                        linkedHashMap.put("connect_time", String.valueOf(mci.g));
                        linkedHashMap.put("header_time", String.valueOf(mci.h));
                        linkedHashMap.put(TrackHelper.KEY_TOTAL_COST_TIME, String.valueOf(mci.e - mci.d));
                        l1a.e("10008", linkedHashMap);
                    }
                }
                this.e = d2.i - d2.g;
            }
            if (c3 < 300 || c3 > 399) {
                a(c2);
                if (l1a != null) {
                    l1a.a(c2, true);
                }
                c2.b = true;
            }
        }
    }

    @Override // okhttp3.EventListener
    public final void responseHeadersStart(Call call) {
        qam d;
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.responseHeadersStart(call);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.responseHeadersStart(call);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.RESPONSE_HEADER_START, new mc7(call), new Object[0]);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("responseHeadersStart ")), null, 12);
            long uptimeMillis = SystemClock.uptimeMillis();
            vw2.p = uptimeMillis;
            long j = uptimeMillis - vw2.n;
            vw2.w = j;
            vw2.E.add(Long.valueOf(j));
            vw2.R = CallStage.READ_HEADER.value();
        }
        qam d2 = vw4.d(call);
        if (d2 != null) {
            d2.h = SystemClock.uptimeMillis();
        }
        if (vw4.c(call) != null && (d = vw4.d(call)) != null) {
            this.d = d.h - d.g;
        }
    }

    @Override // okhttp3.EventListener
    public final void secureConnectStart(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.secureConnectStart(call);
        EventListener eventListener = this.h;
        if (eventListener != null) {
            eventListener.secureConnectStart(call);
        }
        fea fea = this.i;
        if (fea != null) {
            fea.a(Event.SECURE_CONNECT_START, new mc7(call), new Object[0]);
        }
        vw2 vw2 = this.g;
        if (vw2 != null) {
            Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            j0c.b(vw2.f11444a, vw2.f, lc7.a(call, new StringBuilder("secureConnectStart ")), null, 12);
            vw2.r = SystemClock.uptimeMillis();
            vw2.R = CallStage.TLS_CONNECT.value();
        }
        qam d = vw4.d(call);
        if (d != null) {
            d.e = SystemClock.uptimeMillis();
        }
    }
}
