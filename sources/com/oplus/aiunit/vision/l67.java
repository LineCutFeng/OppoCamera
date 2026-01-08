package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EmptyAlbum.kt */
/* loaded from: classes8.dex */
public final class l67 extends shc {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l67(Context context, fue fue) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final int J() {
        return a.e(this.b.toString());
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "EmptyNewAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final long a0() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        return CollectionsKt.emptyList();
    }
}
