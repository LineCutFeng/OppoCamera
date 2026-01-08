package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.cshot_page.ui.section.CShotMenuSection;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.photo_page.R$id;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotMenuExecutor.kt */
@SourceDebugExtension({"SMAP\nCShotMenuExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotMenuExecutor.kt\ncom/oplus/gallery/cshot_page/viewmodel/menucontrol/CShotMenuExecutor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1855#2,2:85\n*S KotlinDebug\n*F\n+ 1 CShotMenuExecutor.kt\ncom/oplus/gallery/cshot_page/viewmodel/menucontrol/CShotMenuExecutor\n*L\n74#1:85,2\n*E\n"})
/* loaded from: classes8.dex */
public final class np2 {

    /* renamed from: a  reason: collision with root package name */
    public final List<ip2> f7692a;

    public np2(BaseFragment baseFragment, CShotViewModel cShotViewModel, CShotMenuSection.a aVar) {
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(cShotViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(aVar, "menuScope");
        this.f7692a = CollectionsKt.listOf((Object[]) new ip2[]{new xo2(R$id.action_confirm, cShotViewModel, aVar, baseFragment), new xo2(R$id.action_cancel, cShotViewModel, aVar, baseFragment), new hp2(R$id.action_gifsynthesis_confirm, cShotViewModel, aVar, baseFragment)});
    }
}
