package com.baidu.mapapi;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.baidu.mapsdkplatform.comapi.util.f;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;

/* compiled from: NetworkCallbackImpl.java */
@SuppressLint({"NewApi"})
/* loaded from: classes.dex */
public class b extends ConnectivityManager.NetworkCallback {

    /* renamed from: a  reason: collision with root package name */
    private Context f590a;

    public b(Context context) {
        this.f590a = context;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        if (network != null) {
            super.onAvailable(network);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        String str;
        if (network != null && networkCapabilities != null) {
            super.onCapabilitiesChanged(network, networkCapabilities);
            if (networkCapabilities.hasCapability(16)) {
                boolean hasTransport = networkCapabilities.hasTransport(1);
                boolean hasTransport2 = networkCapabilities.hasTransport(0);
                boolean hasTransport3 = networkCapabilities.hasTransport(3);
                boolean hasTransport4 = networkCapabilities.hasTransport(6);
                boolean hasTransport5 = networkCapabilities.hasTransport(4);
                boolean hasTransport6 = networkCapabilities.hasTransport(5);
                if (hasTransport) {
                    str = EventRuleEntity.ACCEPT_NET_WIFI;
                } else if (hasTransport2) {
                    str = "CELLULAR";
                } else if (hasTransport3) {
                    str = "ETHERNET";
                } else if (hasTransport4) {
                    str = "LoWPAN";
                } else if (hasTransport5) {
                    str = "VPN";
                } else if (hasTransport6) {
                    str = "WifiAware";
                } else {
                    str = "mobile";
                }
                if (!str.equals(f.f())) {
                    f.a(str);
                    Context context = this.f590a;
                    if (context != null) {
                        NetworkUtil.updateNetworkProxy(context);
                    }
                    NetworkUtil.updateNetworkInfo2Map();
                }
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        if (network != null) {
            super.onLost(network);
            SysOSUtil.getInstance().updateNetType("mobile");
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        super.onUnavailable();
        SysOSUtil.getInstance().updateNetType("mobile");
    }
}
