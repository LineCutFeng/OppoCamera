package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.explorepage.person.PersonAlbumSetFragment;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: PersonAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class mxe implements mwe.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PersonAlbumSetFragment f7368a;
    public final /* synthetic */ Context b;

    public mxe(PersonAlbumSetFragment personAlbumSetFragment, Context context) {
        this.f7368a = personAlbumSetFragment;
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.mwe.c
    public final void b() {
        PersonAlbumSetFragment personAlbumSetFragment = this.f7368a;
        PersonAlbumSetFragment.H4(personAlbumSetFragment, "authorize_request_server_update_and_download");
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        vid.e(this.b);
        personAlbumSetFragment.M4();
    }
}
