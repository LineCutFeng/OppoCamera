package com.oplus.gallery.olive_editor;

import android.content.Context;
import android.util.Log;
import com.oplus.aiunit.vision.bad;
import com.oplus.aiunit.vision.bi6;
import com.oplus.aiunit.vision.ucb;
import com.oplus.aiunit.vision.yvh;
import java.io.InputStream;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public interface OLiveCreator {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* loaded from: classes9.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = "OLIVE.OLiveCreator";

        private Companion() {
        }

        @JvmStatic
        public final OLiveCreator create(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "filePath");
            if (bi6.a(str)) {
                return new ucb(context, str);
            }
            Log.w(TAG, "do not support this mime type");
            return null;
        }
    }

    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ int setVideoData$default(OLiveCreator oLiveCreator, InputStream inputStream, long j, String str, String str2, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    j = -1;
                }
                if ((i & 4) != 0) {
                    str = "video/mp4";
                }
                if ((i & 8) != 0) {
                    str2 = "oplus";
                }
                return oLiveCreator.setVideoData(inputStream, j, str, str2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setVideoData");
        }
    }

    @JvmStatic
    static OLiveCreator create(Context context, String str) {
        return Companion.create(context, str);
    }

    int setVideoData(InputStream inputStream, long j, String str, String str2);

    boolean writeMpfData(bad bad);

    boolean writeXmpData(yvh yvh);
}
