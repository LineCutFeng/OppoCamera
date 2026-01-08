package com.oplus.nearx.track.internal.utils;

import android.content.BroadcastReceiver;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.i0c;
import com.oplus.aiunit.vision.jlm;
import com.oplus.aiunit.vision.tmm;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetworkUtil.kt */
/* loaded from: classes11.dex */
public final class NetworkUtil {

    /* renamed from: a  reason: collision with root package name */
    public static a f15946a;
    public static NetworkStateReceiver b;

    /* compiled from: NetworkUtil.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/NetworkUtil$NetworkStateReceiver;", "Landroid/content/BroadcastReceiver;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public static final class NetworkStateReceiver extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        public final b f15947a;

        public NetworkStateReceiver(jlm jlm) {
            this.f15947a = jlm;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0043, code lost:
            if (r6.isConnected() != false) goto L_0x0045;
         */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0061  */
        /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
        @Override // android.content.BroadcastReceiver
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onReceive(android.content.Context r6, android.content.Intent r7) {
            /*
                r5 = this;
                if (r6 != 0) goto L_0x0003
                return
            L_0x0003:
                r0 = 0
                if (r7 == 0) goto L_0x000b
                java.lang.String r7 = r7.getAction()
                goto L_0x000c
            L_0x000b:
                r7 = r0
            L_0x000c:
                java.lang.String r1 = "android.net.conn.CONNECTIVITY_CHANGE"
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
                if (r7 == 0) goto L_0x0064
                com.oplus.aiunit.vision.i0c r7 = com.oplus.aiunit.vision.tmm.f10424a
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "The network status changes, upload data. NetworkConnectedStatus = "
                r1.<init>(r2)
                java.lang.String r2 = "context"
                kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r2)
                r2 = 12
                java.lang.String r3 = "connectivity"
                java.lang.Object r6 = r6.getSystemService(r3)     // Catch: Exception -> 0x0047
                android.net.ConnectivityManager r6 = (android.net.ConnectivityManager) r6     // Catch: Exception -> 0x0047
                if (r6 == 0) goto L_0x0050
                android.net.NetworkInfo r6 = r6.getActiveNetworkInfo()     // Catch: Exception -> 0x0047
                if (r6 == 0) goto L_0x0050
                java.lang.String r3 = "it"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r3)     // Catch: Exception -> 0x0047
                boolean r3 = r6.isAvailable()     // Catch: Exception -> 0x0047
                if (r3 != 0) goto L_0x0045
                boolean r6 = r6.isConnected()     // Catch: Exception -> 0x0047
                if (r6 == 0) goto L_0x0050
            L_0x0045:
                r6 = 1
                goto L_0x0051
            L_0x0047:
                com.oplus.aiunit.vision.i0c r6 = com.oplus.aiunit.vision.tmm.f10424a
                java.lang.String r3 = "NetworkUtil"
                java.lang.String r4 = "isNetworkConnected exception"
                com.oplus.aiunit.vision.i0c.d(r6, r3, r4, r0, r2)
            L_0x0050:
                r6 = 0
            L_0x0051:
                r1.append(r6)
                java.lang.String r6 = r1.toString()
                java.lang.String r1 = "TrackUpload"
                com.oplus.aiunit.vision.i0c.b(r7, r1, r6, r0, r2)
                com.oplus.nearx.track.internal.utils.NetworkUtil$b r5 = r5.f15947a
                if (r5 == 0) goto L_0x0064
                r5.a()
            L_0x0064:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.nearx.track.internal.utils.NetworkUtil.NetworkStateReceiver.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    /* compiled from: NetworkUtil.kt */
    @RequiresApi(21)
    /* loaded from: classes11.dex */
    public static final class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        public final b f15948a;

        public a(jlm jlm) {
            this.f15948a = jlm;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            Intrinsics.checkParameterIsNotNull(network, "network");
            super.onAvailable(network);
            i0c.b(tmm.f10424a, "TrackUpload", "onAvailable is calling, The network status changes, upload data.", null, 12);
            b bVar = this.f15948a;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.checkParameterIsNotNull(network, "network");
            Intrinsics.checkParameterIsNotNull(networkCapabilities, "networkCapabilities");
            super.onCapabilitiesChanged(network, networkCapabilities);
            i0c.b(tmm.f10424a, "TrackUpload", "onCapabilitiesChanged is calling.", null, 12);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            Intrinsics.checkParameterIsNotNull(network, "network");
            super.onLost(network);
            i0c.b(tmm.f10424a, "TrackUpload", "onLost is calling.", null, 12);
        }
    }

    /* compiled from: NetworkUtil.kt */
    /* loaded from: classes11.dex */
    public interface b {
        void a();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0030, code lost:
        if (r7.isConnected() != false) goto L_0x0032;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0114 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(android.content.Context r11) {
        /*
        // Method dump skipped, instructions count: 316
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.nearx.track.internal.utils.NetworkUtil.a(android.content.Context):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(android.content.Context r5) {
        /*
            r0 = 0
            r1 = 0
            if (r5 != 0) goto L_0x0010
            com.oplus.aiunit.vision.i0c r5 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.String r2 = "isWifiNetwork, context is null, return it."
            r3 = 12
            java.lang.String r4 = "NetworkUtil"
            com.oplus.aiunit.vision.i0c.d(r5, r4, r2, r0, r3)
            goto L_0x003e
        L_0x0010:
            java.lang.String r2 = "connectivity"
            java.lang.Object r5 = r5.getSystemService(r2)
            android.net.ConnectivityManager r5 = (android.net.ConnectivityManager) r5
            if (r5 == 0) goto L_0x001e
            android.net.NetworkInfo r0 = r5.getActiveNetworkInfo()
        L_0x001e:
            r5 = 1
            r2 = 2
            if (r0 == 0) goto L_0x003a
            java.lang.String r0 = r0.getTypeName()
            java.lang.String r3 = "WIFI"
            boolean r3 = kotlin.text.StringsKt.k(r3, r0)
            if (r3 == 0) goto L_0x0030
            r0 = r2
            goto L_0x003b
        L_0x0030:
            java.lang.String r3 = "MOBILE"
            boolean r0 = kotlin.text.StringsKt.k(r3, r0)
            if (r0 == 0) goto L_0x003a
            r0 = r5
            goto L_0x003b
        L_0x003a:
            r0 = r1
        L_0x003b:
            if (r2 != r0) goto L_0x003e
            r1 = r5
        L_0x003e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.nearx.track.internal.utils.NetworkUtil.b(android.content.Context):boolean");
    }
}
