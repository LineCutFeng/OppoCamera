package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.gallery.framework.editingability.asset.FrameProvider;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FrameProviderManager.kt */
@SourceDebugExtension({"SMAP\nFrameProviderManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameProviderManager.kt\ncom/oplus/gallery/framework/editingability/asset/FrameProviderManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,118:1\n1#2:119\n1855#3,2:120\n766#3:123\n857#3,2:124\n215#4:122\n216#4:126\n*S KotlinDebug\n*F\n+ 1 FrameProviderManager.kt\ncom/oplus/gallery/framework/editingability/asset/FrameProviderManager\n*L\n73#1:120,2\n102#1:123\n102#1:124,2\n100#1:122\n100#1:126\n*E\n"})
/* loaded from: classes9.dex */
public final class ab8 {

    /* renamed from: a  reason: collision with root package name */
    public final Application f1849a;
    public final xg1 b;
    public final int c = 10;
    public final LinkedHashMap d = new LinkedHashMap();
    public int e;

    public ab8(Application application, xg1 xg1) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(xg1, "codecManager");
        this.f1849a = application;
        this.b = xg1;
    }

    public final synchronized void a(sg1 sg1) {
        Intrinsics.checkNotNullParameter(sg1, "asset");
        List<FrameProvider> list = (List) this.d.get(sg1);
        if (list != null) {
            for (FrameProvider frameProvider : list) {
                frameProvider.a();
            }
            list.clear();
            this.e = 0;
        }
    }

    public final void b() {
        for (Map.Entry entry : this.d.entrySet()) {
            if (this.e > this.c) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : (Iterable) entry.getValue()) {
                    if (((FrameProvider) obj).f) {
                        arrayList.add(obj);
                    }
                }
                this.e -= arrayList.size();
                ((List) entry.getValue()).removeAll(arrayList);
            } else {
                return;
            }
        }
    }
}
