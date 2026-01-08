package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.widgetlib.provider.GalleryCardWidgetProvider;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class whg implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11698a;
    public final /* synthetic */ Object b;

    public /* synthetic */ whg(Object obj, int i) {
        this.f11698a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        Integer num;
        boolean z;
        int i = this.f11698a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                zhg zhg = (zhg) obj2;
                PhotoInputArgumentsViewModel.DataSource dataSource = (PhotoInputArgumentsViewModel.DataSource) obj;
                Intrinsics.checkNotNullParameter(zhg, "this$0");
                Intrinsics.checkNotNullParameter(dataSource, "it");
                kg8.b("PhotoOneTouchShareViewModel", 3, "[inputArguments.dataSource] dataSource = " + dataSource);
                zhg.getClass();
                boolean z2 = false;
                if (!bq4.e("feature_is_support_one_touch_share", false, 6)) {
                    kg8.G(3, "PhotoOneTouchShareViewModel", "[checkIfOneTouchShareSupported] OneTouchShare is not supported by system!");
                } else {
                    PhotoViewModel photoViewModel = zhg.c;
                    PhotoInputArgumentsViewModel.DataSource value = photoViewModel.J().f.getValue();
                    if (value != null) {
                        str = value.f14604a;
                    } else {
                        str = null;
                    }
                    PhotoInputArgumentsViewModel.c value2 = photoViewModel.J().n.getValue();
                    if (value2 != null) {
                        num = Integer.valueOf(value2.D);
                    } else {
                        num = null;
                    }
                    kg8.i("PhotoOneTouchShareViewModel", new xhg(str, num), 2);
                    if (str != null && !Intrinsics.areEqual(str, "/Local/RecycleAlbum")) {
                        if (num != null && num.intValue() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            z2 = true;
                        }
                    }
                    kg8.P("PhotoOneTouchShareViewModel", null, yhg.INSTANCE, 2);
                }
                zhg.f = z2;
                bd2.f(zhg.d, Boolean.valueOf(z2));
                return;
            default:
                GalleryCardWidgetProvider.observer$lambda$1((GalleryCardWidgetProvider) obj2, (List) obj);
                return;
        }
    }
}
