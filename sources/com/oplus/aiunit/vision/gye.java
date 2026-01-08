package com.oplus.aiunit.vision;

import android.view.MenuItem;
import android.view.View;
import com.oplus.aiunit.vision.b85;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class gye implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4848a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gye(int i, Object obj, Object obj2) {
        this.f4848a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f4848a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PersonPetAlbumSetFragment personPetAlbumSetFragment = (PersonPetAlbumSetFragment) obj2;
                MenuItem menuItem = (MenuItem) obj;
                int i2 = PersonPetAlbumSetFragment.Q0;
                Intrinsics.checkNotNullParameter(personPetAlbumSetFragment, "this$0");
                Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
                if (bc3.a()) {
                    personPetAlbumSetFragment.onOptionsItemSelected(menuItem);
                    return;
                }
                return;
            default:
                b85 b85 = (b85) obj2;
                b85.a aVar = (b85.a) obj;
                int i3 = b85.f;
                Intrinsics.checkNotNullParameter(b85, "this$0");
                Intrinsics.checkNotNullParameter(aVar, "$builder");
                b85.dismiss();
                Function0<Unit> function0 = aVar.d;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
        }
    }
}
