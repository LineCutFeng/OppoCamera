package com.oplus.aiunit.vision;

import android.media.MediaFormat;
import com.oplus.tblplayer.misc.IMediaFormat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaDetailsExtractor.kt */
/* loaded from: classes10.dex */
public final class yjc {
    public static void a(MediaFormat mediaFormat, wjc wjc, String str) {
        int integer = mediaFormat.getInteger("bitrate", 0);
        int integer2 = mediaFormat.getInteger(IMediaFormat.KEY_CHANNEL_COUNT, 0);
        StringBuilder a2 = bl2.a("<determineVideoInfo><Audio> channel: ", integer2, ", bitrate: ", integer, " bps, codec: ");
        a2.append(str);
        kg8.A("MediaExtractorHelper", a2.toString());
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        wjc.r = str;
        wjc.p = integer2;
        wjc.o = integer;
    }

    public static void b(MediaFormat mediaFormat, wjc wjc, String str) {
        int integer = mediaFormat.getInteger("width", 0);
        int integer2 = mediaFormat.getInteger("height", 0);
        int integer3 = mediaFormat.getInteger(IMediaFormat.KEY_ROTATION, 0);
        int integer4 = mediaFormat.getInteger(IMediaFormat.KEY_FRAME_RATE, 0);
        int integer5 = mediaFormat.getInteger("bitrate", 0);
        StringBuilder a2 = bl2.a("<determineVideoInfo><Video> resolution: (", integer, ", ", integer2, "), orientation: ");
        u61.b(a2, integer3, "°, fps: ", integer4, " fps, bitrate: ");
        a2.append(integer5);
        a2.append(" bps, codec: ");
        a2.append(str);
        kg8.A("MediaExtractorHelper", a2.toString());
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        wjc.q = str;
        wjc.g = integer2;
        wjc.f = integer;
        wjc.n = integer5;
        wjc.h = integer3;
        wjc.l = mediaFormat.getLong(IMediaFormat.KEY_DURATION, 0) / 1000;
    }
}
