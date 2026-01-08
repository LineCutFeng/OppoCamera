package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.a;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class j5g extends Lambda implements Function0<Unit> {
    final /* synthetic */ Map<Integer, a> $resultSet;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j5g(PhotoMenuControlViewModel photoMenuControlViewModel, Map<Integer, a> map) {
        super(0);
        this.this$0 = photoMenuControlViewModel;
        this.$resultSet = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Boolean value = this.this$0.c.P().h().e.getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        if (value.booleanValue()) {
            a i = PhotoMenuControlViewModel.i(this.this$0, R$id.action_screencast);
            this.$resultSet.put(Integer.valueOf(i.f14621a), i);
        }
    }
}
