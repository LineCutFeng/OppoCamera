package com.heytap.usercenter.helper;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;
import java.net.InetAddress;
import java.net.URL;
import java.net.UnknownHostException;

@Keep
/* loaded from: classes6.dex */
public class UCNetInfoHelper {
    private static final String TAG = "UCNetInfoHelper";

    public static String getHostAddress(String str) {
        InetAddress inetAddress;
        try {
            try {
                inetAddress = InetAddress.getByName(new URL(str).getHost());
            } catch (UnknownHostException e) {
                UCLogUtil.e(TAG, e.toString());
                inetAddress = null;
            }
            if (inetAddress != null) {
                return inetAddress.getHostAddress();
            }
            return "";
        } catch (Exception e2) {
            UCLogUtil.e(TAG, e2.toString());
            return null;
        }
    }

    public static String getNetType(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return "0";
            }
            String upperCase = activeNetworkInfo.getTypeName().toUpperCase();
            if (!"MOBILE".equalsIgnoreCase(upperCase)) {
                return upperCase;
            }
            String extraInfo = activeNetworkInfo.getExtraInfo();
            if (!TextUtils.isEmpty(extraInfo)) {
                return extraInfo.toUpperCase();
            }
            return upperCase;
        } catch (Exception e) {
            UCLogUtil.e(e);
            return "0";
        }
    }

    public static int getNetTypeId(Context context) {
        try {
            String netType = getNetType(context);
            if ("3GNET".equalsIgnoreCase(netType)) {
                return 3;
            }
            if ("3GWAP".equalsIgnoreCase(netType)) {
                return 4;
            }
            if ("UNINET".equalsIgnoreCase(netType)) {
                return 5;
            }
            if ("UNIWAP".equalsIgnoreCase(netType)) {
                return 6;
            }
            if ("CMNET".equalsIgnoreCase(netType)) {
                return 7;
            }
            if ("CMWAP".equalsIgnoreCase(netType)) {
                return 8;
            }
            if ("CTNET".equalsIgnoreCase(netType)) {
                return 9;
            }
            if ("CTWAP".equalsIgnoreCase(netType)) {
                return 10;
            }
            if (EventRuleEntity.ACCEPT_NET_WIFI.equalsIgnoreCase(netType)) {
                return 2;
            }
            return 0;
        } catch (Exception e) {
            UCLogUtil.e(e);
            return 0;
        }
    }

    public static boolean is3GUploading(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            String lowerCase = activeNetworkInfo.getTypeName().toLowerCase();
            if ("mobile".equalsIgnoreCase(lowerCase)) {
                lowerCase = activeNetworkInfo.getExtraInfo().toLowerCase();
            }
            if (!"3gnet".equals(lowerCase)) {
                if (!"3gwap".equals(lowerCase)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            UCLogUtil.e(e);
            return false;
        }
    }

    public static boolean isConnectNet(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager.getActiveNetworkInfo() != null) {
                return connectivityManager.getActiveNetworkInfo().isAvailable();
            }
            return false;
        } catch (Exception e) {
            UCLogUtil.e(e);
            return false;
        }
    }

    public static boolean isMobileActive(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.getType() == 0) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            UCLogUtil.e(NotificationCompat.CATEGORY_ERROR, "catch exception = " + e.getMessage());
            return false;
        }
    }

    public static boolean isWifiUploading(Context context) {
        try {
            if ("wifi".equalsIgnoreCase(((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo().getTypeName().toLowerCase())) {
                return true;
            }
            return false;
        } catch (Exception e) {
            UCLogUtil.e(e);
            return false;
        }
    }

    public static String netType(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            String lowerCase = activeNetworkInfo.getTypeName().toLowerCase();
            if ("mobile".equalsIgnoreCase(lowerCase)) {
                lowerCase = activeNetworkInfo.getExtraInfo().toUpperCase();
            }
            return lowerCase.toUpperCase();
        } catch (Exception e) {
            UCLogUtil.e(e);
            return "0";
        }
    }
}
