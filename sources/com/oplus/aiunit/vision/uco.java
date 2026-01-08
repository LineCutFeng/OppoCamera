package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.oplus.log.Logger;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;

/* compiled from: BaseInfoUtil.java */
/* loaded from: classes.dex */
public final class uco {
    public static String a() {
        String str;
        NetworkInfo activeNetworkInfo;
        StringBuilder sb = new StringBuilder();
        Context context = kco.e;
        StringBuilder sb2 = new StringBuilder();
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable th) {
            if (Logger.isDebug()) {
                th.printStackTrace();
            }
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 1) {
                sb2.append("wifi");
                str = sb2.toString();
                sb.append(str);
                return sb.toString();
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            sb2.append(telephonyManager.getNetworkOperatorName());
            sb2.append("_");
            int networkType = telephonyManager.getNetworkType();
            switch (networkType) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    sb2.append("2G");
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    sb2.append("3G");
                    break;
                case 13:
                    sb2.append(EventRuleEntity.ACCEPT_NET_4G);
                    break;
                default:
                    sb2.append("unknown:");
                    sb2.append(networkType);
                    break;
            }
            str = sb2.toString();
            sb.append(str);
            return sb.toString();
        }
        sb2.append("disconnected");
        str = sb2.toString();
        sb.append(str);
        return sb.toString();
    }

    public static boolean b() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) kco.e.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            if (NetworkInfo.State.CONNECTED == connectivityManager.getNetworkInfo(1).getState()) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            if (!Logger.isDebug()) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }
}
