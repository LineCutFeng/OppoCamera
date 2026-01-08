package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class zsg implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13124a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zsg(Object obj, int i) {
        this.f13124a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f13124a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                atg atg = (atg) obj2;
                PhotoInputArgumentsViewModel.DataSource dataSource = (PhotoInputArgumentsViewModel.DataSource) obj;
                Intrinsics.checkNotNullParameter(atg, "this$0");
                Intrinsics.checkNotNullParameter(dataSource, "it");
                atg.j(dataSource.h);
                return;
            default:
                ((BaseProtocolTokenHandle) obj2).lambda$handle$2((String) obj);
                return;
        }
    }
}
