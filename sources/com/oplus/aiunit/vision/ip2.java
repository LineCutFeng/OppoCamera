package com.oplus.aiunit.vision;

import android.content.Intent;
import androidx.annotation.IdRes;
import com.oplus.gallery.cshot_page.ui.section.CShotMenuSection;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CShotMenuActionRule.kt */
/* loaded from: classes8.dex */
public abstract class ip2 implements pxc {

    /* renamed from: a  reason: collision with root package name */
    public final String f5582a;
    public final int b;
    public final CShotViewModel c;
    public final /* synthetic */ pxc d;

    public ip2(String str, @IdRes int i, CShotViewModel cShotViewModel, CShotMenuSection.a aVar) {
        Intrinsics.checkNotNullParameter(str, "ruleName");
        Intrinsics.checkNotNullParameter(cShotViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(aVar, "menuScope");
        this.f5582a = str;
        this.b = i;
        this.c = cShotViewModel;
        this.d = aVar;
    }

    @Override // com.oplus.aiunit.vision.pxc
    public final void a() {
        this.d.a();
    }

    @Override // com.oplus.aiunit.vision.pxc
    public final void b(int i, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "resultData");
        this.d.b(i, intent);
    }

    public abstract void c(vbb vbb, qlc qlc);
}
