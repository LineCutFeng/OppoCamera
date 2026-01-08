package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.ajg;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.blm;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class o extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $isHidePhotoView;
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o(boolean z, PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(0);
        this.$isHidePhotoView = z;
        this.this$0 = photoPageManagementViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        boolean z = false;
        if (this.$isHidePhotoView) {
            MutableLiveData<Boolean> mutableLiveData = this.this$0.y;
            Boolean bool = Boolean.FALSE;
            bd2.f(mutableLiveData, bool);
            bd2.f(this.this$0.u, bool);
            e value = this.this$0.z.getValue();
            if (!(value instanceof e.b) || !Intrinsics.areEqual(((e.b) value).e, "OPERATION_TYPE_EXIT")) {
                MutableLiveData<e> mutableLiveData2 = this.this$0.z;
                e.b bVar = e.b.g;
                bd2.f(mutableLiveData2, new e.b(bVar.b, bVar.c, null, "OPERATION_TYPE_EXIT", 4));
            }
        }
        ajg ajg = (ajg) this.this$0.m.getValue();
        PhotoViewModel photoViewModel = ajg.f1956a;
        PhotoInputArgumentsViewModel.b value2 = photoViewModel.J().m.getValue();
        Boolean valueOf = value2 != null ? Boolean.valueOf(value2.f14605a) : null;
        InvokeFrom value3 = photoViewModel.J().e.getValue();
        String str = value3 != null ? value3.b : null;
        if (Intrinsics.areEqual(valueOf, Boolean.TRUE)) {
            if (str == null || str.length() == 0) {
                z = true;
            }
            if (!z && Intrinsics.areEqual(str, "from_camera")) {
                kg8.o("PhotoPageDebugger", ajg.b + "Test " + ajg.b + " traceEnd", null);
                try {
                    blm.b();
                } catch (Exception e) {
                    kg8.o("GTrace", "traceEnd, e:", e);
                }
            }
        }
        PhotoPageManagementViewModel.h(PhotoPageManagementViewModel.PageTransitionState.DESTROYED, this.this$0);
        this.this$0.J("TRANSITION_DESTROYED");
    }
}
