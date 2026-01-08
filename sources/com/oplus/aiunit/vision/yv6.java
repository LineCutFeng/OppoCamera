package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.videoeditorpage.resource.room.entity.TransitionEntity;
import com.oplus.gallery.videoeditorpage.video.business.transition.b;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleParse;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class yv6 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12728a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yv6(Object obj, int i) {
        this.f12728a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f12728a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                b.a1((b) obj2, (TransitionEntity) obj);
                return;
            default:
                ((BaseProtocolTokenHandleParse) obj2).lambda$handle$1((CoreResponse) obj);
                return;
        }
    }
}
