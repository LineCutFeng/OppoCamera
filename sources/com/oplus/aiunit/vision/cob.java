package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Message;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class cob implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ListViewModel f2924a;

    public /* synthetic */ cob(ListViewModel listViewModel) {
        this.f2924a = listViewModel;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return ListViewModel.d.invoke$lambda$0(this.f2924a, message);
    }
}
