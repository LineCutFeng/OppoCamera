package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiIDPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class n50 extends Lambda implements Function0<Unit> {
    final /* synthetic */ m50 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n50(m50 m50) {
        super(0);
        this.this$0 = m50;
    }

    public static final void invoke$lambda$0(m50 m50) {
        Intrinsics.checkNotNullParameter(m50, "this$0");
        zd6 zd6 = m50.e;
        Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoState");
        ((rc6) zd6).W();
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.b("AiIdPhotoSheet", 3, "getBeautyModelSupportCheckStrategy,  enter beauty.");
        t3c.a().post(new kkk(this.this$0, 5));
    }
}
