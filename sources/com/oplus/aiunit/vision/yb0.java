package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ld5;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.PhotoIntelliFuncComponent;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class yb0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12478a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Collection c;

    public /* synthetic */ yb0(Object obj, Collection collection, int i) {
        this.f12478a = i;
        this.b = obj;
        this.c = collection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12478a;
        Collection collection = this.c;
        Object obj = this.b;
        switch (i) {
            case 0:
                Set<Integer> set = (Set) collection;
                ((zb0) obj).getClass();
                if (!(set == null || set.isEmpty())) {
                    StringBuilder a2 = wdo.a("bucket_id not IN (");
                    for (Integer num : set) {
                        a2.append(num.intValue());
                        a2.append(",");
                    }
                    int length = a2.length() - 1;
                    if (Character.toString(a2.charAt(length)).equals(",")) {
                        a2.deleteCharAt(length);
                    }
                    a2.append(")");
                    ld5.a aVar = new ld5.a();
                    aVar.f6623a = 0;
                    aVar.b = 16;
                    aVar.f = a2.toString();
                    j35.b.b(new ld5(aVar));
                    return;
                }
                return;
            default:
                PhotoIntelliFuncComponent photoIntelliFuncComponent = (PhotoIntelliFuncComponent) obj;
                List list = (List) collection;
                Intrinsics.checkNotNullParameter(photoIntelliFuncComponent, "this$0");
                Intrinsics.checkNotNullParameter(list, "$funcList");
                PhotoIntelliFuncComponent.c(photoIntelliFuncComponent, new rwf(photoIntelliFuncComponent, list), 1);
                return;
        }
    }
}
