package com.oplus.tbluniformeditor.common.network;

/* loaded from: classes12.dex */
public final class NetworkMonitor {

    /* renamed from: a  reason: collision with root package name */
    public static volatile ConnectType f16203a = ConnectType.WIFI;
    public static volatile boolean b = true;

    /* loaded from: classes12.dex */
    public enum ConnectType {
        NONE,
        MOBILE,
        WIFI,
        OTHER
    }

    public static boolean a() {
        boolean z;
        boolean z2;
        if (f16203a != ConnectType.MOBILE || !b) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        if (f16203a != ConnectType.WIFI || !b) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return true;
        }
        return false;
    }
}
