package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCoverBinding.kt */
/* loaded from: classes8.dex */
public final class ae0 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ de0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ae0(de0 de0) {
        super(1);
        this.this$0 = de0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            kim.h(de0.a(this.this$0).getString(R$string.base_album_already_restore_default_cover));
        } else {
            kim.h(de0.a(this.this$0).getString(R$string.base_album_restore_default_cover_failed));
        }
    }
}
