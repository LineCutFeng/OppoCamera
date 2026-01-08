package com.oplus.aiunit.vision;

import android.content.res.Resources;
import com.oplus.gallery.searchpage.ui.GallerySearchLayout;
import com.oplus.gallery.videoeditorpage.video.business.menu.EditorMenuUIController;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class wo7 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11798a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wo7(Object obj, int i) {
        this.f11798a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f11798a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return fp7.c((fp7) obj);
            case 1:
                int i2 = GallerySearchLayout.i;
                return "[loadAttr] e = " + ((Resources.NotFoundException) obj);
            default:
                ((EditorMenuUIController) obj).u.setVisibility(4);
                return null;
        }
    }
}
