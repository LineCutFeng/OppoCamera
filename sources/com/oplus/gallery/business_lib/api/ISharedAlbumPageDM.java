package com.oplus.gallery.business_lib.api;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ISharedAlbumPageDM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/api/ISharedAlbumPageDM;", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface ISharedAlbumPageDM {
    void a(Activity activity);

    void b();

    void c(Activity activity);

    void d(List<String> list);

    SharedAlbumResponse e(String str);

    void f(Activity activity, Bundle bundle);

    List g(ArrayList arrayList);

    void h(ArrayList arrayList);
}
