package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.aiunit.vision.aca;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class yjg extends Lambda implements Function0<Unit> {
    final /* synthetic */ Rect $region;
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yjg(PhotoPageManagementViewModel photoPageManagementViewModel, Rect rect) {
        super(0);
        this.this$0 = photoPageManagementViewModel;
        this.$region = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        aca.a J0;
        aca t = this.this$0.t();
        if (t == null || (J0 = t.J0()) == null) {
            return null;
        }
        J0.v2(this.this$0.c.getContext(), this.$region);
        return Unit.INSTANCE;
    }
}
