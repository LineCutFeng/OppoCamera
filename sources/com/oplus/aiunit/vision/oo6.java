package com.oplus.aiunit.vision;

import android.net.Uri;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.xsg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class oo6 implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ so6 f8136a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ String c;

    public /* synthetic */ oo6(so6 so6, Uri uri, String str) {
        this.f8136a = so6;
        this.b = uri;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        so6 so6 = this.f8136a;
        so6.getClass();
        xsg.c.getClass();
        qlc a2 = xsg.a.a(this.b);
        HashMap hashMap = new HashMap();
        if (a2 != null) {
            hashMap.put("photo_time", Long.toString(a2.q()));
        }
        String str2 = this.c;
        if (str2 != null) {
            hashMap.put("item_sub_type", str2);
        }
        kge<Integer> kge = c9h.f2690a;
        xln xln = so6.s;
        xln.getClass();
        Intrinsics.checkNotNullParameter(hashMap, "extendMap");
        HashMap hashMap2 = new HashMap();
        String str3 = xln.f12179a;
        boolean areEqual = Intrinsics.areEqual("icon", str3);
        ArrayList<yln> arrayList = xln.b;
        if (areEqual || arrayList.size() <= 0) {
            str = ydb.h(arrayList);
            Intrinsics.checkNotNull(str);
        } else {
            List<yln> subList = arrayList.subList(1, arrayList.size());
            Intrinsics.checkNotNullExpressionValue(subList, "subList(...)");
            str = ydb.h(subList);
            Intrinsics.checkNotNull(str);
        }
        kg8.e("ViewExposureCount", "getExposureData " + str, null);
        hashMap2.put(MapController.ITEM_LAYER_TAG, str);
        hashMap2.put("item_type", str3);
        hashMap2.putAll(hashMap);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).b(0);
        }
        c9h.a("2006007024", hashMap2);
        return null;
    }
}
