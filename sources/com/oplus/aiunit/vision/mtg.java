package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.f;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.g;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import com.oplus.tbl.exoplayer2.drm.DrmSessionEventListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class mtg implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7327a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mtg(int i, Object obj, Object obj2) {
        this.f7327a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        int i = this.f7327a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PhotoRecyclerItemAnimator photoRecyclerItemAnimator = (PhotoRecyclerItemAnimator) obj2;
                ArrayList arrayList = (ArrayList) obj;
                Intrinsics.checkNotNullParameter(photoRecyclerItemAnimator, "this$0");
                Intrinsics.checkNotNullParameter(arrayList, "$changes");
                if (photoRecyclerItemAnimator.g.remove(arrayList)) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        PhotoRecyclerItemAnimator.b bVar = (PhotoRecyclerItemAnimator.b) it.next();
                        Intrinsics.checkNotNull(bVar);
                        RecyclerView.ViewHolder viewHolder = bVar.f14487a;
                        View view2 = null;
                        if (viewHolder != null) {
                            view = viewHolder.itemView;
                        } else {
                            view = null;
                        }
                        RecyclerView.ViewHolder viewHolder2 = bVar.b;
                        if (viewHolder2 != null) {
                            view2 = viewHolder2.itemView;
                        }
                        ArrayList<RecyclerView.ViewHolder> arrayList2 = photoRecyclerItemAnimator.k;
                        if (view != null) {
                            if (viewHolder != null) {
                                arrayList2.add(viewHolder);
                            }
                            ViewPropertyAnimator duration = view.animate().setDuration(photoRecyclerItemAnimator.getChangeDuration());
                            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                            duration.translationX(((float) bVar.e) - ((float) bVar.c));
                            duration.translationY(((float) bVar.f) - ((float) bVar.d));
                            duration.alpha(0.0f).setListener(new f(photoRecyclerItemAnimator, bVar, duration, view)).start();
                        }
                        if (view2 != null) {
                            RecyclerView.ViewHolder viewHolder3 = bVar.b;
                            if (viewHolder3 != null) {
                                arrayList2.add(viewHolder3);
                            }
                            ViewPropertyAnimator animate = view2.animate();
                            animate.translationX(0.0f).translationY(0.0f).setDuration(photoRecyclerItemAnimator.getChangeDuration()).alpha(1.0f).setListener(new g(photoRecyclerItemAnimator, bVar, animate, view2)).start();
                        }
                    }
                    arrayList.clear();
                    return;
                }
                return;
            case 1:
                x6g x6g = (x6g) obj2;
                PhotoViewModel photoViewModel = (PhotoViewModel) obj;
                VideoEditSpecHelper videoEditSpecHelper = x6g.z;
                Intrinsics.checkNotNullParameter(x6g, "this$0");
                Intrinsics.checkNotNullParameter(photoViewModel, "$viewModel");
                kg8.c("PhotoMenuEditActionRule", 3, q8g.INSTANCE);
                dy2 dy2 = x6g.w;
                if (dy2 != null) {
                    dy2.cancel();
                }
                x6g.v = a.h.b;
                photoViewModel.L().B(false);
                return;
            default:
                ((DrmSessionEventListener.EventDispatcher) obj2).lambda$drmSessionReleased$5((DrmSessionEventListener) obj);
                return;
        }
    }
}
