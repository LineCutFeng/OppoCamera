package com.oplus.gallery.albumsetpage.allalbum.viewdata;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.xfd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyAlbumsViewDataBinding.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/albumsetpage/allalbum/viewdata/MyAlbumsViewDataBinding$onScrollerListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MyAlbumsViewDataBinding$onScrollerListener$1 extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xfd f13335a;

    public MyAlbumsViewDataBinding$onScrollerListener$1(xfd xfd) {
        this.f13335a = xfd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (recyclerView.getScrollState() == 0) {
            xfd xfd = this.f13335a;
            int i3 = xfd.p;
            xfd.p = -1;
            if (i3 != -1) {
                recyclerView.post(new Runnable(i3) { // from class: com.oplus.aiunit.vision.wfd
                    public final /* synthetic */ int b;

                    {
                        this.b = r2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView recyclerView2 = RecyclerView.this;
                        int i4 = this.b;
                        kg8.i("MyAlbumsViewDataBinding", new hgd(recyclerView2, i4), 2);
                        recyclerView2.scrollToPosition(i4);
                    }
                });
            }
        }
    }
}
