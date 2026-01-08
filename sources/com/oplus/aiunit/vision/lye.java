package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: PersonPetAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class lye implements mwe.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PersonPetAlbumSetFragment f6970a;
    public final /* synthetic */ Context b;

    public lye(PersonPetAlbumSetFragment personPetAlbumSetFragment, Context context) {
        this.f6970a = personPetAlbumSetFragment;
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.mwe.c
    public final void b() {
        PersonPetAlbumSetFragment personPetAlbumSetFragment = this.f6970a;
        PersonPetAlbumSetFragment.J4(personPetAlbumSetFragment, "authorize_request_server_update_and_download");
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        vid.e(this.b);
        personPetAlbumSetFragment.T4();
    }
}
