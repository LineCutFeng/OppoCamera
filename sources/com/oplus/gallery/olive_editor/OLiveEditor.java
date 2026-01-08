package com.oplus.gallery.olive_editor;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.oplus.aiunit.vision.bad;
import com.oplus.aiunit.vision.bi6;
import com.oplus.aiunit.vision.vcb;
import com.oplus.aiunit.vision.yvh;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public interface OLiveEditor {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* loaded from: classes9.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = "OLIVE.OLiveEditor";

        private Companion() {
        }

        @JvmStatic
        public final OLiveEditor create(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "filePath");
            if (bi6.a(str)) {
                return new vcb(context, str);
            }
            Log.w(TAG, "do not support this mime type");
            return null;
        }
    }

    @JvmStatic
    static OLiveEditor create(Context context, String str) {
        return Companion.create(context, str);
    }

    yvh getXmpData();

    int restoreOriginalCover();

    int setCover(Bitmap bitmap, long j);

    int setCover(String str, long j);

    boolean setOLiveEditorFlag(int i);

    boolean setOLiveEnable(boolean z);

    boolean setOLiveSoundEnable(boolean z);

    boolean setOliveFeatureFlag(long j);

    boolean setVideoTrimRange(long j, long j2);

    boolean writeMpfData(bad bad);

    boolean writeXmpData(yvh yvh);
}
