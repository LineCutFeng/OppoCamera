package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: FramePipelineAssemblerUtil.kt */
/* loaded from: classes9.dex */
public final class s78 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ Ref.ObjectRef<Bitmap> $cacheGainBitmap;
    final /* synthetic */ fh1 $effectUsage;
    final /* synthetic */ int $requestCode;
    final /* synthetic */ String $sessionName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s78(String str, fh1 fh1, int i, Bitmap bitmap, Ref.ObjectRef<Bitmap> objectRef) {
        super(0);
        this.$sessionName = str;
        this.$effectUsage = fh1;
        this.$requestCode = i;
        this.$bitmap = bitmap;
        this.$cacheGainBitmap = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getEffectCache], hitting CpuCache success, sessionName = " + this.$sessionName + ", hitEffectUsage = " + this.$effectUsage.f4131a.b() + ", requestCode = " + this.$requestCode + ", effectCacheKey = " + this.$effectUsage.l + ", cacheBitmap = " + this.$bitmap + ", cacheGainBitmap = " + this.$cacheGainBitmap.element;
    }
}
