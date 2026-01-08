package com.oplus.aiunit.vision;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelStoreOwner;
import com.oplus.gallery.albumsetpage.allalbum.ui.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShortcutAlbumSetViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class n3c extends rjk {
    public final Function0<ViewModelStoreOwner> f;
    public final Function0<LiveData<pwc>> g;
    public final Function0<Unit> h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n3c(f.j jVar, f.j jVar2, f.c cVar, f.d dVar, f.e eVar, f.C0623f fVar, f.g gVar) {
        super(jVar2, cVar, fVar, gVar, 0);
        Intrinsics.checkNotNullParameter(jVar, "onStoreOwnerGet");
        Intrinsics.checkNotNullParameter(jVar2, "onLifecycleOwnerGet");
        Intrinsics.checkNotNullParameter(cVar, "onParentWidthGet");
        Intrinsics.checkNotNullParameter(dVar, "onMenuActionCallbackLiveDataGet");
        Intrinsics.checkNotNullParameter(eVar, "onClickAdjustCallbackGet");
        Intrinsics.checkNotNullParameter(gVar, "onAlbumSetScreenAdapterGet");
        this.f = jVar;
        this.g = dVar;
        this.h = eVar;
    }
}
