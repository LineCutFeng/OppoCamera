package com.oplus.aiunit.vision;

import android.util.Log;
import android.util.Size;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.jvm.JvmStatic;

/* compiled from: SpeederSpec.kt */
/* loaded from: classes11.dex */
public final class z3l {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f12834a = false;
    public static String b;

    public static void a(String str, String str2) {
        if (f12834a) {
            Log.d("SauAar", str + ": " + str2);
        }
    }

    public static void b(String str, String str2) {
        if (f12834a) {
            Log.i("SauAar", str + ": " + str2);
        }
    }

    public static void c(String str, String str2) {
        Log.w("SauAar", str + ": " + str2);
    }

    @JvmStatic
    public static final float d(float f) {
        boolean z;
        int i;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.l("SpeederSpec", 3, "[getVideoMaxFps] error, timelineMaxFps is zero", null);
            return 0.0f;
        }
        float a2 = z64.a(new qgn("video/hevc", false, false), new Size(VideoUtils.VIDEO_RESOLUTION_1920, VideoUtils.VIDEO_RESOLUTION_1080));
        if (bi8.n && (i = bi8.o) > 0) {
            a2 = (float) i;
            kg8.b("SpeederSpec", 3, "[getMaxSupportedDecoderFps] DEBUG_VIDEO_SPEEDER_FPS: " + a2);
        }
        float max = (float) Math.max((double) f, (double) a2);
        StringBuilder a3 = d0f.a("[getMaxSupportedDecoderFps] maxDecoderFps: ", a2, ", maxSupportedFps:", max, ", timelineFps:");
        a3.append(f);
        kg8.b("SpeederSpec", 3, a3.toString());
        return max;
    }
}
