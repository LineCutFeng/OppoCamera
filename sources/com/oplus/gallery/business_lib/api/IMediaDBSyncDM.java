package com.oplus.gallery.business_lib.api;

import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.ecm;
import com.oplus.aiunit.vision.qu3;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.sae;
import com.oplus.aiunit.vision.y31;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* compiled from: IMediaDBSyncDM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/api/IMediaDBSyncDM;", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface IMediaDBSyncDM {
    void a(String str);

    void b(y31 y31);

    void c(Uri[] uriArr);

    void d();

    void e(long j, long j2, long j3, String str);

    void f(qwb qwb, ecm ecm);

    void g();

    void h(qu3 qu3);

    void i();

    void j(sae sae);

    @Deprecated(message = "目前看业务还有使用此接口，先保留保障业务旧替换后编译通过", replaceWith = @ReplaceWith(expression = "可以提供解析 Exif Data|Extended Data 的接口", imports = {}))
    boolean k();

    void l();

    void m(long[] jArr);

    void n(sae sae);

    void o();

    @WorkerThread
    List<String> p(String[] strArr);

    void q();

    ArrayList r();

    void s(String str);

    void t();

    void u();

    void v();
}
