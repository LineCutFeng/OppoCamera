package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Message;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class zh0 implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AlbumSetAllViewModel f12995a;

    public /* synthetic */ zh0(AlbumSetAllViewModel albumSetAllViewModel) {
        this.f12995a = albumSetAllViewModel;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return AlbumSetAllViewModel.e.invoke$lambda$0(this.f12995a, message);
    }
}
