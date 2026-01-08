package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionUIController;
import com.oplus.gallery.videoeditorpage.video.business.transition.b;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleBound;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class xv6 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12284a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xv6(Object obj, int i) {
        this.f12284a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f12284a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                EditorTransitionUIController editorTransitionUIController = (EditorTransitionUIController) ((b) obj2).f3646a;
                editorTransitionUIController.getClass();
                editorTransitionUIController.m.runOnUiThread(new cl2(7, editorTransitionUIController, (List) obj));
                return;
            default:
                ((BaseProtocolTokenHandleBound) obj2).lambda$fetchFromNetwork$3(obj);
                return;
        }
    }
}
