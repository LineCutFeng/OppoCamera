package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetDetailAlbumFragment;
import com.oplus.gallery.foundation.uikit.responsiveui.c;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class b0f implements FragmentResultListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2169a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ c c;

    public /* synthetic */ b0f(Object obj, c cVar, int i) {
        this.f2169a = i;
        this.b = obj;
        this.c = cVar;
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public final void onFragmentResult(String str, Bundle bundle) {
        int i = this.f2169a;
        c cVar = this.c;
        Object obj = this.b;
        switch (i) {
            case 0:
                PersonPetDetailAlbumFragment personPetDetailAlbumFragment = (PersonPetDetailAlbumFragment) obj;
                PanelDialog panelDialog = (PanelDialog) cVar;
                int i2 = PersonPetDetailAlbumFragment.d2;
                Intrinsics.checkNotNullParameter(personPetDetailAlbumFragment, "this$0");
                Intrinsics.checkNotNullParameter(panelDialog, "$this_apply");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) == -1) {
                    String string = bundle.getString("result_data");
                    if (string == null) {
                        string = "";
                    }
                    int i3 = bundle.getInt("result_relation_type");
                    kg8.c(personPetDetailAlbumFragment.d0, 3, new g0f(string, i3));
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(panelDialog), Dispatchers.getIO(), null, new h0f(personPetDetailAlbumFragment, string, i3, null), 2, null);
                    return;
                }
                return;
            default:
                EditorActivity editorActivity = (EditorActivity) obj;
                ee6 ee6 = (ee6) cVar;
                ocb ocb = ocb.f7983a;
                Intrinsics.checkNotNullParameter(editorActivity, "$editorActivity");
                Intrinsics.checkNotNullParameter(ee6, "$state");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                ocb.f7983a.getClass();
                if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) != -1) {
                    kg8.b("JointHelper", 3, "[gotoGallerySelection] result code error: code = " + bundle.getInt(FontsContractCompat.Columns.RESULT_CODE));
                    return;
                }
                String[] stringArray = bundle.getStringArray("result_data_list");
                if (stringArray == null) {
                    kg8.b("JointHelper", 3, "[gotoGallerySelection] result data error: data = " + bundle.getStringArray("result_data_list"));
                    return;
                }
                ocb.a();
                e0b e0b = new e0b(editorActivity);
                e0b.b = new scb(editorActivity, ee6);
                e0b.f(false, null);
                ocb.c = e0b;
                ocb.f = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(editorActivity), Dispatchers.getIO(), null, new rcb(editorActivity, stringArray, null), 2, null);
                return;
        }
    }
}
