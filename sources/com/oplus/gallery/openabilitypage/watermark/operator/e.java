package com.oplus.gallery.openabilitypage.watermark.operator;

import android.net.Uri;
import com.oplus.gallery.openabilitypage.watermark.operator.VideoWatermarkOperator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: OliveWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class e extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref.BooleanRef $isExportVideoSuccess;
    final /* synthetic */ Uri $srcUri;
    final /* synthetic */ Uri $tmpVideoDstUri;
    final /* synthetic */ VideoWatermarkOperator.VideoInfo $videoInfo;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(Ref.BooleanRef booleanRef, a aVar, Uri uri, Uri uri2, VideoWatermarkOperator.VideoInfo videoInfo) {
        super(0);
        this.$isExportVideoSuccess = booleanRef;
        this.this$0 = aVar;
        this.$srcUri = uri;
        this.$tmpVideoDstUri = uri2;
        this.$videoInfo = videoInfo;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Ref.BooleanRef booleanRef = this.$isExportVideoSuccess;
        Uri uri = this.$srcUri;
        Uri uri2 = this.$tmpVideoDstUri;
        long filePartOffset = this.$videoInfo.getFilePartOffset();
        long filePartLength = this.$videoInfo.getFilePartLength();
        ((VideoWatermarkOperator) this.this$0.b.getValue()).getClass();
        booleanRef.element = VideoWatermarkOperator.d(uri, uri2, filePartOffset, filePartLength);
    }
}
