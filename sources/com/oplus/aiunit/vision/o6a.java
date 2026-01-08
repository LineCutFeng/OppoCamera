package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* compiled from: ICloudSyncDM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/o6a;", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface o6a {
    boolean A0(int i);

    void C(boolean z);

    @Deprecated(message = "冗余接口", replaceWith = @ReplaceWith(expression = "在downloadFiles接口中传入回调", imports = {}))
    void D(nu7 nu7);

    @WorkerThread
    int F0(rs5 rs5);

    boolean K(DownloadSpec downloadSpec);

    @Deprecated(message = "冗余接口", replaceWith = @ReplaceWith(expression = "在downloadFiles接口中传入回调", imports = {}))
    void O(nu7 nu7);

    void c1(int i);

    void g0();

    @Deprecated(message = "重复接口，兼容性比较差", replaceWith = @ReplaceWith(expression = "cancelFileTask(taskId: Int)", imports = {}))
    void h0(List<Integer> list);

    @Deprecated(message = "冗余接口", replaceWith = @ReplaceWith(expression = "业务可以自己查", imports = {}))
    HashMap<Integer, wt5> i(List<Integer> list);

    @Deprecated(message = "重复接口，兼容性比较差", replaceWith = @ReplaceWith(expression = "downloadFile(downloadData: DownloadData)", imports = {}))
    @WorkerThread
    void j(List<Integer> list);

    @WorkerThread
    boolean o0();

    @Deprecated(message = "垃圾接口，应该在下载完状态回调中将结果带过去，不要再次查询数据库", replaceWith = @ReplaceWith(expression = "在下载完状态回调中将结果带过去", imports = {}))
    wt5 u0(int i);

    int v(boolean z);
}
