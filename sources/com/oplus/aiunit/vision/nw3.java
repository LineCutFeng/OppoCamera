package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.photo_page.ui.section.PhotoOneTouchShareSection;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class nw3 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7801a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nw3(Object obj, int i) {
        this.f7801a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f7801a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ow3 ow3 = (ow3) obj2;
                Boolean bool = (Boolean) obj;
                ow3.getClass();
                el3.d("CloudUpgradeDialogBuilder", "getPayResultLiveData result=" + bool);
                hok hok = ow3.f8252a;
                if (hok != null) {
                    oo3.invokeSuspend$lambda$0((Function0) hok.b, bool.booleanValue());
                    return;
                }
                return;
            default:
                PhotoOneTouchShareSection photoOneTouchShareSection = (PhotoOneTouchShareSection) obj2;
                Set<fue> set = (Set) obj;
                Intrinsics.checkNotNullParameter(photoOneTouchShareSection, "this$0");
                Intrinsics.checkNotNullParameter(set, "it");
                kg8.b("PhotoOneTouchShareSection", 3, "[pathToShareObserver] pathSetToShare = " + set);
                OneTouchShareController oneTouchShareController = photoOneTouchShareSection.d;
                if (oneTouchShareController != null) {
                    oneTouchShareController.j(set);
                    return;
                }
                return;
        }
    }
}
