package com.oplus.gallery.albumsetpage.allalbum.viewdata;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.xfd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyAlbumsViewDataBinding.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/albumsetpage/allalbum/viewdata/MyAlbumsViewDataBinding$onItemTouchListener$1", "Landroidx/recyclerview/widget/RecyclerView$SimpleOnItemTouchListener;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MyAlbumsViewDataBinding$onItemTouchListener$1 extends RecyclerView.SimpleOnItemTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xfd f13334a;

    public MyAlbumsViewDataBinding$onItemTouchListener$1(xfd xfd) {
        this.f13334a = xfd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SimpleOnItemTouchListener, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(recyclerView, "rv");
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        return !this.f13334a.r;
    }
}
