package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mcf;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class jcf implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ mcf f5838a;

    public /* synthetic */ jcf(mcf mcf) {
        this.f5838a = mcf;
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        qlc B;
        DownloadSpec downloadSpec;
        boolean z2;
        boolean z3;
        mcf mcf = this.f5838a;
        Intrinsics.checkNotNullParameter(mcf, "this$0");
        Intrinsics.checkNotNullParameter(connectType, "<anonymous parameter 0>");
        if (z) {
            int g = e7j.g(mcf.c.H());
            mcf.a aVar = (mcf.a) mcf.j.getValue();
            qlc invoke = aVar.c.invoke(Integer.valueOf(g));
            if (!(invoke == null || (B = vlc.B(invoke)) == null)) {
                kg8.e("PhotoCloudSyncViewModel.AutoDownloadHelper", "[triggerDownloadNextStatus]: index=" + g + " current=" + B, null);
                int G = B.G();
                if (G != 1) {
                    if (G == 3 && B.D() < 2) {
                        DownloadSpec[] values = DownloadSpec.values();
                        for (DownloadSpec downloadSpec2 : values) {
                            if (downloadSpec2.getLocalFileStatus() > B.D()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                downloadSpec = downloadSpec2;
                                break;
                            }
                        }
                    }
                    downloadSpec = null;
                } else {
                    if (B.D() < 4 || (B.D() == 4 && NetworkMonitor.d())) {
                        DownloadSpec[] values2 = DownloadSpec.values();
                        for (DownloadSpec downloadSpec2 : values2) {
                            if (downloadSpec2.getLocalFileStatus() > B.D()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                downloadSpec = downloadSpec2;
                                break;
                            }
                        }
                    }
                    downloadSpec = null;
                }
                if (downloadSpec != null) {
                    kg8.e("PhotoCloudSyncViewModel.AutoDownloadHelper", "[triggerDownloadNextStatus]: download " + B.b + ' ' + downloadSpec, null);
                    if (!downloadSpec.isOrigin() || vlc.u(B)) {
                        int z4 = B.z();
                        String str = B.G;
                        Intrinsics.checkNotNullExpressionValue(str, "getCloudGlobalId(...)");
                        String str2 = B.H;
                        Intrinsics.checkNotNullExpressionValue(str2, "getCloudFileId(...)");
                        String w = B.w();
                        Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                        String str3 = B.O;
                        Intrinsics.checkNotNullExpressionValue(str3, "getFileMD5(...)");
                        int i = B.Q;
                        int i2 = B.R;
                        int G2 = B.G();
                        long j = B.P;
                        String H = B.H();
                        Intrinsics.checkNotNullExpressionValue(H, "getMimeType(...)");
                        int F0 = aVar.b.F0(new rs5(z4, str, str2, w, str3, i, i2, G2, j, H, B.S, downloadSpec, TransferPriority.HIGH));
                        ConcurrentHashMap<fue, Integer> concurrentHashMap = aVar.d;
                        fue fue = B.b;
                        Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
                        concurrentHashMap.put(fue, Integer.valueOf(F0));
                    }
                }
            }
        }
    }
}
