package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;

/* compiled from: NetInfo.java */
/* loaded from: classes11.dex */
public final class ehd extends dei {

    /* renamed from: a  reason: collision with root package name */
    public String f3690a = "";
    public String b = "";
    public boolean c = false;
    public String d = "";

    public static String e(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.checkPermission("android.permission.INTERNET", context.getPackageName()) != 0 || packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
            return "NOP";
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses.nextElement();
                    if (!nextElement.isLoopbackAddress() && !nextElement.isLinkLocalAddress()) {
                        String hostAddress = nextElement.getHostAddress();
                        if (hostAddress != null) {
                            return hostAddress;
                        }
                        return "";
                    }
                }
            }
            return "";
        } catch (Exception e) {
            pu8.c(e.toString());
            return "ERR";
        }
    }

    @Override // com.oplus.aiunit.vision.dei
    public final void c(Context context) {
        String str;
        NetworkInfo activeNetworkInfo;
        if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
            this.f3690a = "NOP";
        } else {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                try {
                    activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                } catch (Exception e) {
                    pu8.c(e.toString());
                    str = "ERR";
                }
                if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                    str = activeNetworkInfo.getSubtypeName();
                    this.f3690a = str;
                }
            }
            str = "";
            this.f3690a = str;
        }
        try {
            ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = connectivityManager2.getNetworkCapabilities(connectivityManager2.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                this.c = true;
            }
        } catch (Exception e2) {
            pu8.c(e2.toString());
        }
        if (!TextUtils.isEmpty(this.f3690a)) {
            this.b = e(context);
        } else if (this.c) {
            this.d = e(context);
        }
    }

    @Override // com.oplus.aiunit.vision.dei
    public final void d(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("networkType", this.f3690a);
        jsonObject2.addProperty("cellIP", this.b);
        jsonObject2.addProperty("isVpn", Boolean.valueOf(this.c));
        jsonObject2.addProperty("vpnIP", this.d);
        jsonObject.add("NetInfo", jsonObject2);
    }
}
