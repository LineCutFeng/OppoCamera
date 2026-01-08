package com.oplus.gallery.openabilitypage.watermark.operator;

import android.net.Uri;
import android.os.Bundle;
import com.oplus.gallery.openabilitypage.watermark.operator.VideoWatermarkOperator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: OliveWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class f extends Lambda implements Function0<Unit> {
    final /* synthetic */ Uri $srcUri;
    final /* synthetic */ Uri $tmpVideoDstUri;
    final /* synthetic */ Ref.ObjectRef<Bundle> $videoBundle;
    final /* synthetic */ VideoWatermarkOperator.VideoInfo $videoInfo;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(Ref.ObjectRef<Bundle> objectRef, a aVar, Uri uri, Uri uri2, VideoWatermarkOperator.VideoInfo videoInfo) {
        super(0);
        this.$videoBundle = objectRef;
        this.this$0 = aVar;
        this.$srcUri = uri;
        this.$tmpVideoDstUri = uri2;
        this.$videoInfo = videoInfo;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [android.os.Bundle, T] */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$videoBundle.element = this.this$0.f(this.$srcUri, this.$tmpVideoDstUri, this.$videoInfo);
    }
}
