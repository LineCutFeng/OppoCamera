package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.r4d;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ntg implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7765a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ntg(int i, Object obj, Object obj2) {
        this.f7765a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f7765a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PhotoRecyclerItemAnimator photoRecyclerItemAnimator = (PhotoRecyclerItemAnimator) obj2;
                ArrayList arrayList = (ArrayList) obj;
                Intrinsics.checkNotNullParameter(photoRecyclerItemAnimator, "this$0");
                Intrinsics.checkNotNullParameter(arrayList, "$additions");
                if (photoRecyclerItemAnimator.e.remove(arrayList)) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it.next();
                        Intrinsics.checkNotNull(viewHolder);
                        photoRecyclerItemAnimator.animateAddImpl(viewHolder);
                    }
                    arrayList.clear();
                    return;
                }
                return;
            default:
                r4d.a.invoke$lambda$0((Function1) obj2, (mp6) obj);
                return;
        }
    }
}
