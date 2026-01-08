package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.e;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: CShotPagerSection.kt */
/* loaded from: classes8.dex */
public final class nq2 implements hoe {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CShotPagerSection f7714a;
    public final /* synthetic */ View b;

    public nq2(CShotPagerSection cShotPagerSection, View view) {
        this.f7714a = cShotPagerSection;
        this.b = view;
    }

    @Override // com.oplus.aiunit.vision.hoe
    public final void a(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, Constants.METHOD_CALLBACK);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.f7714a.D(), null, null, new lq2(this.b, eVar, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.hoe
    public final void b(hq2 hq2) {
        Intrinsics.checkNotNullParameter(hq2, "slotOverlay");
    }
}
