package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class pi4 extends Lambda implements Function0<String> {
    final /* synthetic */ List<vhh> $new;
    final /* synthetic */ List<vhh> $old;
    final /* synthetic */ CollageViewModel this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.vhh> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.vhh> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pi4(List<? extends vhh> list, List<? extends vhh> list2, CollageViewModel collageViewModel) {
        super(0);
        this.$old = list;
        this.$new = list2;
        this.this$0 = collageViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updatePopoutArtifacts] old=" + this.$old + ", new=" + this.$new + ", isLivePhotoCollage=" + this.this$0.A;
    }
}
