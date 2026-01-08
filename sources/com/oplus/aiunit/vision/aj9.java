package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zi9;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxHardwareFrameBufferPool.kt */
@SourceDebugExtension({"SMAP\nGxHardwareFrameBufferPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxHardwareFrameBufferPool.kt\ncom/oplus/gallery/cobox/gfx/graphics/impl/GxHardwareFrameBufferPool$destroyRecord$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
/* loaded from: classes8.dex */
public final class aj9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ zi9.a $record;
    final /* synthetic */ zi9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aj9(zi9.a aVar, zi9 zi9) {
        super(0);
        this.$record = aVar;
        this.this$0 = zi9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.f13012a.s(this.$record.f13013a);
        this.$record.b.close();
    }
}
