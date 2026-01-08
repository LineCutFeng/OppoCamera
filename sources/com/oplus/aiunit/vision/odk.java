package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumMainFragment.kt */
/* loaded from: classes10.dex */
public final class odk implements mwe.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f8001a;

    public odk(SharedAlbumMainFragment.c cVar) {
        this.f8001a = cVar;
    }

    @Override // com.oplus.aiunit.vision.mwe.c
    public final void b() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        bja bja = (bja) ((GalleryApplication) context).a(bja.class);
        if (bja != null) {
            bja.r8("authorize_share_album");
            yfa.b(bja);
        }
        vid.h(true);
        Function0<Unit> function0 = this.f8001a;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
