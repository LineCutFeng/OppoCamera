package com.oplus.gallery.albumsetpage.cardcase.ui;

import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.m63;
import com.oplus.aiunit.vision.o53;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.albumsetpage.cardcase.ui.b;
import com.oplus.gallery.albumsetpage.cardcase.viewmodel.CardCaseAlbumViewModel;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CardCaseAlbumFragment.kt */
/* loaded from: classes8.dex */
public final class a implements b.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CardCaseAlbumFragment f13352a;

    public a(CardCaseAlbumFragment cardCaseAlbumFragment) {
        this.f13352a = cardCaseAlbumFragment;
    }

    @Override // com.oplus.gallery.albumsetpage.cardcase.ui.b.a
    public final void a() {
        CardCaseAlbumFragment cardCaseAlbumFragment = this.f13352a;
        cardCaseAlbumFragment.S1 = false;
        CardCaseAlbumViewModel cardCaseAlbumViewModel = cardCaseAlbumFragment.b2;
        if (cardCaseAlbumViewModel != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(cardCaseAlbumViewModel, Dispatchers.getIO(), null, new o53(false, null), 2, null);
        }
        cardCaseAlbumFragment.T1 = false;
        cardCaseAlbumFragment.l5();
        ynm.c(kom.b, "200600219", "2006002", null, false, new m63("1"), 12);
    }

    @Override // com.oplus.gallery.albumsetpage.cardcase.ui.b.a
    public final void b() {
        CardCaseAlbumFragment cardCaseAlbumFragment = this.f13352a;
        cardCaseAlbumFragment.S1 = false;
        cardCaseAlbumFragment.T1 = false;
        cardCaseAlbumFragment.l5();
        cardCaseAlbumFragment.n5();
        ynm.c(kom.b, "200600219", "2006002", null, false, new m63("2"), 12);
    }
}
