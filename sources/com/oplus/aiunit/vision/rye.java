package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import com.oplus.gallery.sharepage.SendMediaFragment;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class rye implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9692a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rye(Object obj, int i) {
        this.f9692a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.f9692a;
        Object obj = this.b;
        switch (i9) {
            case 0:
                PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = (PersonPetAlbumSetHeaderView) obj;
                int i10 = PersonPetAlbumSetHeaderView.s;
                Intrinsics.checkNotNullParameter(personPetAlbumSetHeaderView, "this$0");
                view.post(new sye(personPetAlbumSetHeaderView, 0));
                return;
            case 1:
                SendMediaFragment.d.invoke$lambda$0((SendMediaFragment) obj, view, i, i2, i3, i4, i5, i6, i7, i8);
                return;
            default:
                Function2 function2 = (Function2) obj;
                Intrinsics.checkNotNullParameter(function2, "$listener");
                int i11 = i3 - i;
                int i12 = i4 - i2;
                int i13 = i8 - i6;
                if (i11 != i7 - i5 || i12 != i13) {
                    function2.invoke(Integer.valueOf(i11), Integer.valueOf(i12));
                    return;
                }
                return;
        }
    }
}
