package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.codec.CodecType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvCodecManager.kt */
/* loaded from: classes9.dex */
public final class yg1 extends Lambda implements Function0<String> {
    final /* synthetic */ r64 $codecInfo;
    final /* synthetic */ CodecType $expectedCodecType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yg1(CodecType codecType, r64 r64) {
        super(0);
        this.$expectedCodecType = codecType;
        this.$codecInfo = r64;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "ImageDecoderPool expectedCodecType:" + this.$expectedCodecType + " codecInfo:" + this.$codecInfo;
    }
}
