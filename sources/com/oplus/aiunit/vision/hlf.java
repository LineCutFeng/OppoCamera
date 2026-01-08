package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.dataloading.u1;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class hlf implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f5130a;

    public /* synthetic */ hlf(j jVar) {
        this.f5130a = jVar;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        PhotoInputArgumentsViewModel.DataSource dataSource = (PhotoInputArgumentsViewModel.DataSource) obj;
        j jVar = this.f5130a;
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        jVar.getClass();
        StringBuilder sb = new StringBuilder("initPhotoData.");
        sb.append("DataSource(type:" + dataSource.f14604a + ",set=" + dataSource.b + ",item=" + dataSource.c + ",focus=" + dataSource.d + ')');
        j.y(sb.toString(), new u1(jVar, dataSource));
    }
}
