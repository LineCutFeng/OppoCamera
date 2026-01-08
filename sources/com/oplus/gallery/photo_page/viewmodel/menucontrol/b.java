package com.oplus.gallery.photo_page.viewmodel.menucontrol;

import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.h;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<Unit> {
    final /* synthetic */ Map<Integer, a> $resultSet;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(PhotoMenuControlViewModel photoMenuControlViewModel, Map<Integer, a> map) {
        super(0);
        this.this$0 = photoMenuControlViewModel;
        this.$resultSet = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (Intrinsics.areEqual(this.this$0.k, h.j.f) || Intrinsics.areEqual(this.this$0.k, h.m.f)) {
            a i = PhotoMenuControlViewModel.i(this.this$0, R$id.action_gallery);
            this.$resultSet.put(Integer.valueOf(i.f14621a), i);
        }
    }
}
