package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class bkg extends Lambda implements Function1<Bundle, Bundle> {
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bkg(PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(1);
        this.this$0 = photoPageManagementViewModel;
    }

    public final Bundle invoke(Bundle bundle) {
        if (!(bundle != null && bundle.getBoolean("couldInvalidateMenu"))) {
            return null;
        }
        PhotoMenuControlViewModel L = this.this$0.c.L();
        L.getClass();
        kg8.c("PhotoMenuControlViewModel", 3, g5g.INSTANCE);
        L.O = true;
        MutableStateFlow<uwc> mutableStateFlow = L.P;
        mutableStateFlow.tryEmit(mutableStateFlow.getValue().a());
        return null;
    }
}
