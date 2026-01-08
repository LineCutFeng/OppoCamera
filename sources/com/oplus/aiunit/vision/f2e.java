package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.widget.BlockingSnackBar;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveSection.kt */
/* loaded from: classes10.dex */
public final class f2e implements BlockingSnackBar.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OliveSection f3940a;

    public f2e(OliveSection oliveSection) {
        this.f3940a = oliveSection;
    }

    @Override // com.oplus.gallery.foundation.ui.widget.BlockingSnackBar.a
    public final void a(BlockingSnackBar blockingSnackBar) {
        Intrinsics.checkNotNullParameter(blockingSnackBar, "blockingSnackBar");
        this.f3940a.Q = null;
    }

    @Override // com.oplus.gallery.foundation.ui.widget.BlockingSnackBar.a
    public final void b(BlockingSnackBar blockingSnackBar) {
        Intrinsics.checkNotNullParameter(blockingSnackBar, "blockingSnackBar");
    }
}
