package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.explorepage.person.PersonAlbumSetFragment;
import com.oplus.gallery.foundation.ui.animation.BaseItemAnimator;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.ColorsAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class kxe implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6511a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kxe(int i, Object obj, Object obj2) {
        this.f6511a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6511a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PersonAlbumSetFragment.e.a((PersonAlbumSetFragment) obj2, (FloatingTipsView) obj);
                return;
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                BaseItemAnimator baseItemAnimator = (BaseItemAnimator) obj;
                Intrinsics.checkNotNullParameter(arrayList, "$additions");
                Intrinsics.checkNotNullParameter(baseItemAnimator, "this$0");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it.next();
                    Intrinsics.checkNotNull(viewHolder);
                    baseItemAnimator.getClass();
                    Intrinsics.checkNotNullParameter(viewHolder, "holder");
                    View view = viewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(view, "itemView");
                    ViewPropertyAnimator animate = view.animate();
                    baseItemAnimator.m.add(viewHolder);
                    animate.alpha(1.0f).setDuration(baseItemAnimator.getAddDuration()).setListener(new hq1(baseItemAnimator, viewHolder, view)).start();
                }
                arrayList.clear();
                baseItemAnimator.e.remove(arrayList);
                return;
            default:
                Ref.IntRef intRef = (Ref.IntRef) obj2;
                ColorsAdapter colorsAdapter = (ColorsAdapter) obj;
                Intrinsics.checkNotNullParameter(intRef, "$targetPosition");
                Intrinsics.checkNotNullParameter(colorsAdapter, "this$0");
                int i2 = intRef.element;
                if (i2 != colorsAdapter.f) {
                    colorsAdapter.B(i2);
                    return;
                }
                return;
        }
    }
}
