package com.oplus.gallery.openabilitypage.watermark.operator;

import android.net.Uri;
import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import com.oplus.gallery.openabilitypage.watermark.operator.VideoWatermarkOperator;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveWatermarkOperator.kt */
@SourceDebugExtension({"SMAP\nOliveWatermarkOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveWatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/operator/OliveWatermarkOperator$removeWatermarkTargetNormal$6\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,729:1\n36#2:730\n*S KotlinDebug\n*F\n+ 1 OliveWatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/operator/OliveWatermarkOperator$removeWatermarkTargetNormal$6\n*L\n247#1:730\n*E\n"})
/* loaded from: classes9.dex */
public final class d extends Lambda implements Function0<Unit> {
    final /* synthetic */ Uri $srcUri;
    final /* synthetic */ VideoWatermarkOperator.VideoInfo $subVideoInfo;
    final /* synthetic */ File $tmpSubVideoDstFile;
    final /* synthetic */ Uri $tmpVideoDstUri;
    final /* synthetic */ Ref.ObjectRef<Bundle> $videoBundle;
    final /* synthetic */ VideoWatermarkOperator.VideoInfo $videoInfo;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(VideoWatermarkOperator.VideoInfo videoInfo, File file, Ref.ObjectRef<Bundle> objectRef, a aVar, Uri uri, Uri uri2, VideoWatermarkOperator.VideoInfo videoInfo2) {
        super(0);
        this.$subVideoInfo = videoInfo;
        this.$tmpSubVideoDstFile = file;
        this.$videoBundle = objectRef;
        this.this$0 = aVar;
        this.$srcUri = uri;
        this.$tmpVideoDstUri = uri2;
        this.$videoInfo = videoInfo2;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [android.os.Bundle, T] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.Bundle, T] */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        File file;
        Bundle bundle;
        if (!(this.$subVideoInfo == null || (file = this.$tmpSubVideoDstFile) == null)) {
            this.$videoBundle.element = this.this$0.f(this.$srcUri, Uri.fromFile(file), this.$subVideoInfo);
            Bundle bundle2 = this.$videoBundle.element;
            if (bundle2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoBundle");
                bundle = null;
            } else {
                bundle = bundle2;
            }
            if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE, 0) != 0) {
                return;
            }
        }
        this.$videoBundle.element = this.this$0.f(this.$srcUri, this.$tmpVideoDstUri, this.$videoInfo);
    }
}
