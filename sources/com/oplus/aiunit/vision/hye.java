package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class hye implements FragmentResultListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PanelDialog f5277a;
    public final /* synthetic */ PersonPetAlbumSetFragment b;

    public /* synthetic */ hye(PanelDialog panelDialog, PersonPetAlbumSetFragment personPetAlbumSetFragment) {
        this.f5277a = panelDialog;
        this.b = personPetAlbumSetFragment;
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public final void onFragmentResult(String str, Bundle bundle) {
        String[] stringArray;
        int i = PersonPetAlbumSetFragment.Q0;
        PanelDialog panelDialog = this.f5277a;
        Intrinsics.checkNotNullParameter(panelDialog, "$this_apply");
        PersonPetAlbumSetFragment personPetAlbumSetFragment = this.b;
        Intrinsics.checkNotNullParameter(personPetAlbumSetFragment, "this$0");
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) == -1 && (stringArray = bundle.getStringArray("result_data_list")) != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(panelDialog), Dispatchers.getIO(), null, new nye(stringArray, personPetAlbumSetFragment, null), 2, null);
        }
    }
}
