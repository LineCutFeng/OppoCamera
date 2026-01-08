package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.basebiz.transition.b;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class gkg extends Lambda implements Function1<tum, Unit> {
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gkg(PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(1);
        this.this$0 = photoPageManagementViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(tum tum) {
        invoke(tum);
        return Unit.INSTANCE;
    }

    public final void invoke(tum tum) {
        this.this$0.q.setValue(tum.h);
        MutableLiveData<b> mutableLiveData = this.this$0.p;
        b bVar = tum.g;
        mutableLiveData.setValue(bVar);
        this.this$0.r.setValue(bVar.a());
        this.this$0.s.setValue(bVar.b());
        PhotoPageManagementViewModel.i(this.this$0, "transition");
    }
}
