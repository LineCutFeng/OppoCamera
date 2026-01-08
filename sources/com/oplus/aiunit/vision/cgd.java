package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumsViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class cgd implements d9e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xfd f2788a;

    /* compiled from: MyAlbumsViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initRecyclerView onAnimationsFinished";
        }
    }

    public cgd(xfd xfd) {
        this.f2788a = xfd;
    }

    @Override // com.oplus.aiunit.vision.d9e
    public final void a() {
        kg8.c("MyAlbumsViewDataBinding", 3, a.INSTANCE);
        BaseListAdapter<AlbumViewData> baseListAdapter = this.f2788a.j;
        if (baseListAdapter != null) {
            MultiTypeListAdapter.S(baseListAdapter, null, true, 1);
        }
    }

    @Override // com.oplus.aiunit.vision.d9e
    public final void onAnimationStart() {
    }
}
