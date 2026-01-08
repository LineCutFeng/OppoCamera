package com.oplus.aiunit.vision;

import android.content.Intent;
import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.cshot_page.ui.section.CShotMenuSection;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotMenuActionGifSynthesisEditorRule.kt */
@SourceDebugExtension({"SMAP\nCShotMenuActionGifSynthesisEditorRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotMenuActionGifSynthesisEditorRule.kt\ncom/oplus/gallery/cshot_page/viewmodel/menucontrol/menuactionrules/CShotMenuActionGifSynthesisEditorRule\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n1549#2:89\n1620#2,3:90\n*S KotlinDebug\n*F\n+ 1 CShotMenuActionGifSynthesisEditorRule.kt\ncom/oplus/gallery/cshot_page/viewmodel/menucontrol/menuactionrules/CShotMenuActionGifSynthesisEditorRule\n*L\n76#1:89\n76#1:90,3\n*E\n"})
/* loaded from: classes8.dex */
public final class hp2 extends ip2 {
    public final BaseFragment e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hp2(@IdRes int i, CShotViewModel cShotViewModel, CShotMenuSection.a aVar, BaseFragment baseFragment) {
        super("CShotMenuActionGifSynthesisEditorRule", i, cShotViewModel, aVar);
        Intrinsics.checkNotNullParameter(cShotViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(aVar, "menuScope");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.e = baseFragment;
    }

    @Override // com.oplus.aiunit.vision.ip2
    public final void c(vbb vbb, qlc qlc) {
        Iterable<fue> iterable;
        Intrinsics.checkNotNullParameter(vbb, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        BaseFragment baseFragment = this.e;
        if (baseFragment.getContext() == null) {
            kg8.o("CShotMenuActionGifSynthesisEditorRule", "[execute] context is null.", null);
            return;
        }
        CShotViewModel cShotViewModel = this.c;
        Integer value = cShotViewModel.Y().f.d.getValue();
        if (value == null) {
            value = 0;
        }
        int intValue = value.intValue();
        if (intValue < 2) {
            kim.f(baseFragment.getResources().getQuantityString(R$plurals.gif_synthesis_delete_action_waring_tip, 2, 2));
        } else if (intValue > 50) {
            kim.f(baseFragment.getResources().getQuantityString(R$plurals.gif_synthesis_add_action_waring_tip, 50, 50));
        } else {
            Intent intent = new Intent();
            qla<fue> qla = cShotViewModel.Y().f.g;
            if (qla == null || (iterable = qla.getSelectedItems()) == null) {
                iterable = SetsKt.emptySet();
            }
            ArrayList<String> arrayList = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            for (fue fue : iterable) {
                arrayList.add(fue.toString());
            }
            intent.putStringArrayListExtra("media-set-path", arrayList);
            b(-1, intent);
            a();
        }
    }
}
