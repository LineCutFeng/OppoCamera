package com.oplus.aiunit.vision;

import android.view.MenuItem;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.aiunit.vision.jh5;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.settingpage.dev.DevActivity;
import kotlin.Pair;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class f1f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3926a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f1f(int i, Object obj, Object obj2) {
        this.f3926a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Pair pair;
        int i = this.f3926a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PersonPetGroupAlbumSetFragment personPetGroupAlbumSetFragment = (PersonPetGroupAlbumSetFragment) obj2;
                MenuItem menuItem = (MenuItem) obj;
                int i2 = PersonPetGroupAlbumSetFragment.K0;
                Intrinsics.checkNotNullParameter(personPetGroupAlbumSetFragment, "this$0");
                Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
                if (!e8k.g()) {
                    personPetGroupAlbumSetFragment.onOptionsItemSelected(menuItem);
                    return;
                }
                return;
            case 1:
                ConstraintLayout constraintLayout = (ConstraintLayout) obj2;
                Function4 function4 = (Function4) obj;
                int i3 = y56.i;
                Intrinsics.checkNotNullParameter(constraintLayout, "$view");
                Intrinsics.checkNotNullParameter(function4, "$listener");
                if (!e8k.g()) {
                    Object tag = constraintLayout.getTag();
                    if (tag instanceof Pair) {
                        pair = (Pair) tag;
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        AlbumViewData albumViewData = (AlbumViewData) pair.component1();
                        int intValue = ((Number) pair.component2()).intValue();
                        function4.invoke(Integer.valueOf(intValue), albumViewData, x76.f(EditGroupType.Shortcut, albumViewData), view);
                        return;
                    }
                    return;
                }
                return;
            default:
                jh5.b.a((DevActivity) obj2, (String) obj, view);
                return;
        }
    }
}
