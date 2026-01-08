package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.h;
import com.oplus.tbl.exoplayer2.drm.DrmSessionEventListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.input.ReadAheadInputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ltg implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6915a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ltg(int i, Object obj, Object obj2) {
        this.f6915a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6915a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PhotoRecyclerItemAnimator photoRecyclerItemAnimator = (PhotoRecyclerItemAnimator) obj2;
                ArrayList arrayList = (ArrayList) obj;
                Intrinsics.checkNotNullParameter(photoRecyclerItemAnimator, "this$0");
                Intrinsics.checkNotNullParameter(arrayList, "$moves");
                if (photoRecyclerItemAnimator.f.remove(arrayList)) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        PhotoRecyclerItemAnimator.c cVar = (PhotoRecyclerItemAnimator.c) it.next();
                        RecyclerView.ViewHolder viewHolder = cVar.f14488a;
                        View view = viewHolder.itemView;
                        Intrinsics.checkNotNullExpressionValue(view, "itemView");
                        int i2 = cVar.d - cVar.b;
                        int i3 = cVar.e - cVar.c;
                        if (i2 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i3 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        photoRecyclerItemAnimator.i.add(viewHolder);
                        ViewPropertyAnimator animate = view.animate();
                        animate.setDuration(photoRecyclerItemAnimator.getMoveDuration()).setListener(new h(photoRecyclerItemAnimator, viewHolder, i2, view, i3, animate)).start();
                    }
                    arrayList.clear();
                    return;
                }
                return;
            case 1:
                ((DrmSessionEventListener.EventDispatcher) obj2).lambda$drmSessionAcquired$0((DrmSessionEventListener) obj);
                return;
            default:
                ReadAheadInputStream.c((ReadAheadInputStream) obj2, (byte[]) obj);
                return;
        }
    }
}
