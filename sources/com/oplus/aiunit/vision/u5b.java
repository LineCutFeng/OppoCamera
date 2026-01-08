package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntelliFuncTrackHelper.kt */
@SourceDebugExtension({"SMAP\nIntelliFuncTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntelliFuncTrackHelper.kt\ncom/oplus/gallery/business_lib/helper/IntelliFuncTrackHelper$trackIntelliFuncDialogRecommendClick$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,71:1\n50#2:72\n29#2:73\n81#3:74\n*S KotlinDebug\n*F\n+ 1 IntelliFuncTrackHelper.kt\ncom/oplus/gallery/business_lib/helper/IntelliFuncTrackHelper$trackIntelliFuncDialogRecommendClick$1\n*L\n44#1:72\n44#1:73\n44#1:74\n*E\n"})
/* loaded from: classes8.dex */
public final class u5b extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ boolean $isOpen;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u5b(boolean z) {
        super(1);
        this.$isOpen = z;
    }

    /* JADX INFO: finally extract failed */
    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        AutoCloseable a2 = galleryApplication != null ? galleryApplication.a(yla.class) : null;
        try {
            yla yla = (yla) a2;
            if (yla != null) {
                yla.Z7();
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(a2, null);
            singleTrack.putProperty("intelli_edit_rec", this.$isOpen ? "1" : "0");
            singleTrack.save();
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }
}
