package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class hqf implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5179a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hqf(Object obj, int i) {
        this.f5179a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f5179a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PhotoDetailsPanelSection photoDetailsPanelSection = (PhotoDetailsPanelSection) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(photoDetailsPanelSection, "this$0");
                kg8.c("PhotoDetailsPanelSection", 3, new iqf(booleanValue));
                re5 e0 = photoDetailsPanelSection.e0();
                e0.d(e0.b(), new ue5(e0, !photoDetailsPanelSection.D().I().s));
                return;
            default:
                PhotoMenuControlViewModel.d.invoke$lambda$0((PhotoMenuControlViewModel) obj2, (d4l) obj);
                return;
        }
    }
}
