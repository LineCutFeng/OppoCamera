package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.explorepage.person.PersonAlbumSetFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonAlbumSetFragment.kt */
@SourceDebugExtension({"SMAP\nPersonAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/person/PersonAlbumSetFragment$showAllPrivacyDialog$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,616:1\n1855#2,2:617\n*S KotlinDebug\n*F\n+ 1 PersonAlbumSetFragment.kt\ncom/oplus/gallery/explorepage/person/PersonAlbumSetFragment$showAllPrivacyDialog$1\n*L\n589#1:617,2\n*E\n"})
/* loaded from: classes8.dex */
public final class lxe implements mwe.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PersonAlbumSetFragment f6955a;
    public final /* synthetic */ Context b;

    public lxe(PersonAlbumSetFragment personAlbumSetFragment, Context context) {
        this.f6955a = personAlbumSetFragment;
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
                PersonAlbumSetFragment personAlbumSetFragment = this.f6955a;
                if (areEqual) {
                    if (wnb.c) {
                        PersonAlbumSetFragment.H4(personAlbumSetFragment, "authorize_face_scan");
                    }
                } else if (Intrinsics.areEqual(str, "authorize_request_server_update_and_download") && wnb.c) {
                    PersonAlbumSetFragment.H4(personAlbumSetFragment, "authorize_request_server_update_and_download");
                    CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                    vid.e(this.b);
                    personAlbumSetFragment.M4();
                }
            }
        }
    }
}
