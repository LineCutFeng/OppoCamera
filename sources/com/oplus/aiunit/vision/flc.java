package com.oplus.aiunit.vision;

import android.media.MediaFormat;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MediaFormatExt.kt */
@SourceDebugExtension({"SMAP\nMediaFormatExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaFormatExt.kt\ncom/oplus/gallery/cobox/codec/metadata/impl/MediaFormatExtKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,165:1\n13309#2,2:166\n*S KotlinDebug\n*F\n+ 1 MediaFormatExt.kt\ncom/oplus/gallery/cobox/codec/metadata/impl/MediaFormatExtKt\n*L\n157#1:166,2\n*E\n"})
/* loaded from: classes8.dex */
public final class flc {
    public static final void a(MediaFormat mediaFormat) {
        boolean z;
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        String[] strArr = {"csd-0", "csd-1", "csd-2"};
        for (int i = 0; i < 3; i++) {
            String str = strArr[i];
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer(str);
            if (byteBuffer == null || byteBuffer.limit() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                mediaFormat.removeKey(str);
            }
        }
    }

    public static final String b(MediaFormat mediaFormat) {
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        String string = mediaFormat.getString(IMediaFormat.KEY_MIME, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
