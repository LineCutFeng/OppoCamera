package com.oplus.gallery.business_lib.timeline.viewmodel;

import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SlidingWindowManager.kt */
@SourceDebugExtension({"SMAP\nSlidingWindowManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindowManager.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/SlidingWindowManager$initSlidingWindow$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,293:1\n215#2,2:294\n215#2,2:296\n*S KotlinDebug\n*F\n+ 1 SlidingWindowManager.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/SlidingWindowManager$initSlidingWindow$1\n*L\n137#1:294,2\n147#1:296,2\n*E\n"})
/* loaded from: classes8.dex */
public final class d implements a.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f13685a;
    public final /* synthetic */ a b;

    public d(e eVar, a aVar) {
        this.f13685a = eVar;
        this.b = aVar;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a.b
    public final a.d a(List<String> list, int i, CropRatio cropRatio) {
        a.d b;
        Intrinsics.checkNotNullParameter(list, "types");
        Intrinsics.checkNotNullParameter(cropRatio, "cropRatio");
        Iterator<Map.Entry<String, a>> it = this.f13685a.g.entrySet().iterator();
        while (true) {
            a.c cVar = null;
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<String, a> next = it.next();
            String key = next.getKey();
            a value = next.getValue();
            if (!Intrinsics.areEqual(key, this.b.f13679a.f12011a) && list.contains(key)) {
                if (value instanceof a.c) {
                    cVar = (a.c) value;
                }
                if (!(cVar == null || (b = cVar.b(i, cropRatio)) == null)) {
                    return b;
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a.b
    public final a.d b(List<String> list, String str, CropRatio cropRatio) {
        a.d a2;
        Intrinsics.checkNotNullParameter(list, "types");
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(cropRatio, "cropRatio");
        Iterator<Map.Entry<String, a>> it = this.f13685a.g.entrySet().iterator();
        while (true) {
            a.c cVar = null;
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<String, a> next = it.next();
            String key = next.getKey();
            a value = next.getValue();
            if (!Intrinsics.areEqual(key, this.b.f13679a.f12011a) && list.contains(key)) {
                if (value instanceof a.c) {
                    cVar = (a.c) value;
                }
                if (!(cVar == null || (a2 = cVar.a(str, cropRatio)) == null)) {
                    return a2;
                }
            }
        }
    }
}
