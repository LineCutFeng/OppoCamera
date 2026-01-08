package com.baidu.mapapi;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.telephony.TelephonyManager;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;

/* loaded from: classes.dex */
public class NetworkUtil {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f565a = false;
    private static ConnectivityManager b;
    private static TelephonyManager c;
    private static b d;
    private static NetworkUpdate2MapListener e;

    private static void a(Context context) {
        if (b == null) {
            b = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        }
        if (c == null) {
            c = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
        }
    }

    public static NetworkInfo getActiveNetworkInfo(Context context) {
        if (context == null) {
            return null;
        }
        a(context);
        try {
            NetworkRequest build = new NetworkRequest.Builder().build();
            ConnectivityManager connectivityManager = b;
            if (connectivityManager == null) {
                return null;
            }
            if (f565a) {
                return connectivityManager.getActiveNetworkInfo();
            }
            b bVar = new b(context);
            d = bVar;
            b.registerNetworkCallback(build, bVar);
            f565a = true;
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getCurrentNetMode(Context context) {
        if (context == null) {
            return null;
        }
        a(context);
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo(context);
        if (activeNetworkInfo == null) {
            return Integer.toString(0);
        }
        if (activeNetworkInfo.getType() == 1) {
            return EventRuleEntity.ACCEPT_NET_WIFI;
        }
        ConnectivityManager connectivityManager = b;
        if (connectivityManager == null) {
            return "mobile";
        }
        NetworkCapabilities networkCapabilities = b.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null) {
            boolean hasTransport = networkCapabilities.hasTransport(1);
            boolean hasTransport2 = networkCapabilities.hasTransport(0);
            boolean hasTransport3 = networkCapabilities.hasTransport(3);
            boolean hasTransport4 = networkCapabilities.hasTransport(6);
            boolean hasTransport5 = networkCapabilities.hasTransport(4);
            boolean hasTransport6 = networkCapabilities.hasTransport(5);
            if (hasTransport) {
                return EventRuleEntity.ACCEPT_NET_WIFI;
            }
            if (hasTransport2) {
                return "CELLULAR";
            }
            if (hasTransport3) {
                return "ETHERNET";
            }
            if (hasTransport4) {
                return "LoWPAN";
            }
            if (hasTransport5) {
                return "VPN";
            }
            if (hasTransport6) {
                return "WifiAware";
            }
        }
        return "mobile";
    }

    public static boolean initConnectState() {
        return true;
    }

    public static boolean isNetworkAvailable(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return false;
        }
        a(context);
        try {
            if (isWifiConnected(context)) {
                return true;
            }
            ConnectivityManager connectivityManager = b;
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return false;
            }
            if (activeNetworkInfo.isConnectedOrConnecting()) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isWifiConnected(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return false;
        }
        try {
            if (1 == networkInfo.getType()) {
                return networkInfo.isConnected();
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static void setNetworkUpdate2MapListener(NetworkUpdate2MapListener networkUpdate2MapListener) {
        e = networkUpdate2MapListener;
    }

    public static void unregisterNetworkCallback() {
        b bVar;
        ConnectivityManager connectivityManager = b;
        if (connectivityManager != null && (bVar = d) != null && f565a) {
            connectivityManager.unregisterNetworkCallback(bVar);
            d = null;
            f565a = false;
        }
    }

    public static void updateNetworkInfo2Map() {
        NetworkUpdate2MapListener networkUpdate2MapListener = e;
        if (networkUpdate2MapListener != null) {
            networkUpdate2MapListener.networkUpdate();
        }
    }

    public static void updateNetworkProxy(Context context) {
        SysUpdateObservable.getInstance().updateNetworkProxy(context);
    }

    public static boolean isWifiConnected(Context context) {
        if (context == null) {
            return false;
        }
        a(context);
        ConnectivityManager connectivityManager = b;
        if (connectivityManager == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || 1 != activeNetworkInfo.getType()) {
                return false;
            }
            if (activeNetworkInfo.isConnected()) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
