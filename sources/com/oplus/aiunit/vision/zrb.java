package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LnSViewSaveResultActionBuilder.kt */
@SourceDebugExtension({"SMAP\nLnSViewSaveResultActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnSViewSaveResultActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/LnSViewSaveResultActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
/* loaded from: classes8.dex */
public final class zrb extends os {
    public WeakReference<BaseFragment> d;
    public int e;
    public String f = "";
    public Uri g;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("action_lns_fragment_ref", this.d);
        hashMap.put("action_lns_request_code", Integer.valueOf(this.e));
        hashMap.put("action_lns_package_name", this.f);
        hashMap.put("action_lns_save_result_uri", this.g);
        return hashMap;
    }
}
