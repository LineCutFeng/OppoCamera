package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import com.oplus.gallery.videoeditorpage.resource.room.entity.TransitionEntity;
import com.oplus.gallery.videoeditorpage.video.business.transition.b;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class qoh implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9087a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qoh(Object obj, int i) {
        this.f9087a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f9087a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PresentationContentViewModel.p.invoke$lambda$0((PresentationContentViewModel) obj2, (rch) obj);
                return;
            default:
                b.a1((b) obj2, (TransitionEntity) obj);
                return;
        }
    }
}
