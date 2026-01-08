package com.oplus.aiunit.vision;

import android.content.ClipData;
import android.content.ClipDescription;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: PathClipDataConvert.kt */
@SourceDebugExtension({"SMAP\nPathClipDataConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathClipDataConvert.kt\ncom/oplus/gallery/business_lib/util/draganddrop/convert/PathClipDataConvert\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1855#2,2:67\n*S KotlinDebug\n*F\n+ 1 PathClipDataConvert.kt\ncom/oplus/gallery/business_lib/util/draganddrop/convert/PathClipDataConvert\n*L\n47#1:67,2\n*E\n"})
/* loaded from: classes8.dex */
public final class hue extends cn1 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hue(List<fue> list) {
        super(list, 2);
        Intrinsics.checkNotNullParameter(list, "pathList");
    }

    @Override // com.oplus.aiunit.vision.cn1
    public final ClipData c(Object obj) {
        String str;
        List list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "pathList");
        if (list.isEmpty()) {
            kg8.e("PathClipDataConvert", "convert, pathList is null or size is 0", null);
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        sb.append("size=" + size + ';');
        String[] strArr = new String[size];
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = RangesKt.until(0, size).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            MediaObject g = j45.g((fue) list.get(nextInt));
            if (g != null) {
                arrayList.add(new ClipData.Item(g.e()));
                if (g.i()) {
                    Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
                    str = ((qlc) g).H();
                } else {
                    str = "*/*";
                }
                strArr[nextInt] = str;
                sb.append(g.e() + "; ");
            }
        }
        ClipData clipData = new ClipData(new ClipDescription("galleryDrag", strArr), (ClipData.Item) arrayList.get(0));
        for (int i = 1; i < size; i++) {
            clipData.addItem((ClipData.Item) arrayList.get(i));
        }
        kg8.c("PathClipDataConvert", 3, new gue(sb));
        return clipData;
    }
}
