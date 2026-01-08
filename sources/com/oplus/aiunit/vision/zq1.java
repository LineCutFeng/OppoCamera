package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import kotlin.reflect.KProperty;

/* compiled from: BaseListFragment.kt */
/* loaded from: classes8.dex */
public final class zq1 implements d9e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseListFragment<MediaObject, uln> f13098a;
    public final /* synthetic */ RecyclerView b;

    public zq1(RecyclerView recyclerView, BaseListFragment baseListFragment) {
        this.f13098a = baseListFragment;
        this.b = recyclerView;
    }

    @Override // com.oplus.aiunit.vision.d9e
    public final void a() {
        int i;
        KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
        BaseListFragment<MediaObject, uln> baseListFragment = this.f13098a;
        baseListFragment.getClass();
        kg8.c(baseListFragment.d0, 3, new fr1(baseListFragment));
        MultiTypeListAdapter.S(baseListFragment.O3(), null, baseListFragment.O3().y, 1);
        baseListFragment.O3().y = false;
        if (baseListFragment.x0) {
            ListViewModel<MediaObject, uln> listViewModel = baseListFragment.k0;
            if (listViewModel != null) {
                i = listViewModel.getTotalSize();
            } else {
                i = 0;
            }
            baseListFragment.x0 = false;
            if (baseListFragment.isAdded() && this.b.getContext() != null) {
                baseListFragment.o4(i);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.d9e
    public final void onAnimationStart() {
    }
}
