package com.customer.feedback.sdk.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/customer/feedback/sdk/util/NetworkUtil;", "", "()V", "TAG", "", "hasNetworkConnect", "", "context", "Landroid/content/Context;", "isMobileDataConnected", "isWifiConnected", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NetworkUtil {
    public static final NetworkUtil INSTANCE = new NetworkUtil();
    public static final String TAG = "NoNetworkUtil";

    private NetworkUtil() {
    }

    @JvmStatic
    public static final boolean hasNetworkConnect(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isMobileDataConnected(context) || isWifiConnected(context)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isMobileDataConnected(Context context) {
        NetworkInfo.State state;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo networkInfo = ((ConnectivityManager) systemService).getNetworkInfo(0);
        if (networkInfo != null) {
            state = networkInfo.getState();
        } else {
            state = null;
        }
        if (state == NetworkInfo.State.CONNECTED) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isWifiConnected(Context context) {
        NetworkInfo.State state;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo networkInfo = ((ConnectivityManager) systemService).getNetworkInfo(1);
        if (networkInfo != null) {
            state = networkInfo.getState();
        } else {
            state = null;
        }
        if (state == NetworkInfo.State.CONNECTED) {
            return true;
        }
        return false;
    }
}
