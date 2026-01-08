package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ql8;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryPaging.kt */
/* loaded from: classes9.dex */
public final class pl8 extends Lambda implements Function0<String> {
    final /* synthetic */ ql8<Object, Object> $galleryPaging;
    final /* synthetic */ ql8.a<Object, Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pl8(ql8<Object, Object> ql8, ql8.a<Object, Object> aVar) {
        super(0);
        this.$galleryPaging = ql8;
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[build] build " + this.$galleryPaging + " with config : " + this.this$0.f9046a + " , source : " + this.this$0.b + " , work executor : " + this.this$0.c + " , notification executor : " + this.this$0.d + " , differ : " + this.this$0.e + " , result listeners : " + this.this$0.f;
    }
}
