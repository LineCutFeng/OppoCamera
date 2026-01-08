package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class odd implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MultiTypeListAdapter f7998a;
    public final /* synthetic */ int b;
    public final /* synthetic */ uln c;
    public final /* synthetic */ BaseViewHolder d;

    public /* synthetic */ odd(int i, BaseViewHolder baseViewHolder, MultiTypeListAdapter multiTypeListAdapter, uln uln) {
        this.f7998a = multiTypeListAdapter;
        this.b = i;
        this.c = uln;
        this.d = baseViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z = MultiTypeListAdapter.r;
        MultiTypeListAdapter multiTypeListAdapter = this.f7998a;
        Intrinsics.checkNotNullParameter(multiTypeListAdapter, "this$0");
        BaseViewHolder baseViewHolder = this.d;
        Intrinsics.checkNotNullParameter(baseViewHolder, "$itemViewHolder");
        boolean z2 = MultiTypeListAdapter.r;
        int i = this.b;
        uln uln = this.c;
        if (z2) {
            kg8.c(multiTypeListAdapter.K(), 3, new rdd(i, uln));
        }
        cbb<TViewData> cbb = multiTypeListAdapter.n;
        if (cbb != 0) {
            cbb.o(i, 0, baseViewHolder.D().b, uln);
        }
    }
}
