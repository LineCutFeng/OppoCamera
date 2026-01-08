package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumViewModel.kt */
/* loaded from: classes8.dex */
public final class dn0 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onComplete;
    final /* synthetic */ AlbumViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dn0(AlbumViewModel albumViewModel, Function0<Unit> function0) {
        super(0);
        this.this$0 = albumViewModel;
        this.$onComplete = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        vbb[] vbbArr = this.this$0.getReloadInfo().b;
        for (vbb vbb : vbbArr) {
            if (vbb != null) {
                sla<fue> selectionModel = this.this$0.getSelectionModel();
                fue b = fue.b(vbb.getId());
                Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                vbb.e.putBoolean("isSelected", selectionModel.i(b));
            }
        }
        this.$onComplete.invoke();
    }
}
