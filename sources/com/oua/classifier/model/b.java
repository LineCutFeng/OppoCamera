package com.oua.classifier.model;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.oua.util.OUAFile;
import java.util.ArrayList;
import java.util.List;
import org.opencv.core.Mat;

/* loaded from: classes4.dex */
public abstract class b {
    public static final String TAG = "com.oua.classifier.model.b";
    public int height;
    public List<String> labels = new ArrayList();
    public String version;
    public int width;

    public b(@NonNull Context context, String str, String str2) {
        try {
            OUAFile.Version version = new OUAFile(str, context, str2).getHeader().packageVersion;
            this.version = version.version + "." + version.sub_version;
        } catch (Exception e) {
            Log.e(TAG, "Reading file fails", e);
            throw new RuntimeException(e);
        }
    }

    public abstract void a();

    public abstract float[] a(Mat mat);
}
