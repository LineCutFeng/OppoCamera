package com.oplus.aiunit.vision;

import android.content.Context;
import com.oua.albumclassifier.AlbumClassifier;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OAVideoClassifyEngine.kt */
/* loaded from: classes9.dex */
public final class lnd extends gp {
    public final Context c;
    public AlbumClassifier d;
    public final Lazy e = LazyKt.lazy(a.INSTANCE);

    /* compiled from: OAVideoClassifyEngine.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_video_classify_run_on_cpu", false, 6));
        }
    }

    public lnd(Context context) {
        this.c = context;
    }

    public final boolean a(String str) {
        AlbumClassifier albumClassifier;
        String a2 = vdo.a(wdo.a(str), File.separator, "M_Video_Classifier_Classify_OA.model");
        boolean booleanValue = ((Boolean) this.e.getValue()).booleanValue();
        Context context = this.c;
        if (booleanValue) {
            albumClassifier = AlbumClassifier.createVideoClassifier(context, a2, 0);
        } else {
            albumClassifier = AlbumClassifier.createVideoClassifier(context, a2);
        }
        this.d = albumClassifier;
        if (albumClassifier != null) {
            return true;
        }
        return false;
    }

    public final boolean b(String str) {
        try {
            System.load(str + File.separator + "liboa_video_opencv.so");
            return true;
        } catch (Throwable th) {
            kg8.o("OAVideoClassifyEngine", "load source failed", th);
            return false;
        }
    }
}
