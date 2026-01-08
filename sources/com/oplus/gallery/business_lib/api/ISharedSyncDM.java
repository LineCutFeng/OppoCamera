package com.oplus.gallery.business_lib.api;

import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.oplus.aiunit.vision.utg;
import com.oplus.aiunit.vision.zs5;
import java.util.ArrayList;
import kotlin.Metadata;

/* compiled from: ISharedSyncDM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/api/ISharedSyncDM;", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface ISharedSyncDM {
    boolean a(long j);

    boolean b();

    void c(boolean z);

    Integer d();

    ArrayList e();

    Uri f();

    boolean g();

    String h(String str);

    void i(zs5 zs5, ArrayList arrayList, utg utg);

    void j(String str, int i, String str2, int i2, int i3);

    void k(ArrayList arrayList);

    boolean l(ResolveInfo resolveInfo, ArrayList arrayList);
}
