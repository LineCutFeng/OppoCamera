package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetAlbumSetFragment.kt */
@SourceDebugExtension({"SMAP\nPersonPetAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetAlbumSetFragment$showAllPrivacyDialog$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1110:1\n1855#2,2:1111\n*S KotlinDebug\n*F\n+ 1 PersonPetAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetAlbumSetFragment$showAllPrivacyDialog$1\n*L\n1064#1:1111,2\n*E\n"})
/* loaded from: classes8.dex */
public final class kye implements mwe.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PersonPetAlbumSetFragment f6535a;
    public final /* synthetic */ Context b;

    public kye(PersonPetAlbumSetFragment personPetAlbumSetFragment, Context context) {
        this.f6535a = personPetAlbumSetFragment;
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.mwe.b
    public final void a(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                wnb wnb = (wnb) it.next();
                String str = wnb.d;
                boolean areEqual = Intrinsics.areEqual(str, "authorize_face_scan");
                PersonPetAlbumSetFragment personPetAlbumSetFragment = this.f6535a;
                if (areEqual) {
                    if (wnb.c) {
                        PersonPetAlbumSetFragment.J4(personPetAlbumSetFragment, "authorize_face_scan");
                    }
                } else if (Intrinsics.areEqual(str, "authorize_request_server_update_and_download") && wnb.c) {
                    PersonPetAlbumSetFragment.J4(personPetAlbumSetFragment, "authorize_request_server_update_and_download");
                    CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                    vid.e(this.b);
                    personPetAlbumSetFragment.T4();
                }
            }
        }
    }
}
