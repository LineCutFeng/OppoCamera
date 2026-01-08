package com.oua.classifier.core;

import android.os.Environment;
import com.oplus.aiunit.vision.vdo;
import com.oua.util.DebugConfig;
import java.io.File;

/* loaded from: classes4.dex */
public abstract class a implements Classifier {
    public String ROOT = Environment.getExternalStorageDirectory() + "/oua_classifier/";
    public String debugDir = vdo.a(new StringBuilder(), this.ROOT, "/debug/");
    public int timeLimitMs = Integer.MAX_VALUE;

    public a() {
        File file = new File(this.ROOT);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(this.debugDir);
        if (!file2.exists()) {
            file2.mkdir();
        }
        DebugConfig.setDebugLevel(3, this.debugDir);
    }

    @Override // com.oua.classifier.core.Classifier
    public void setTimeLimit(int i) {
        this.timeLimitMs = i;
    }
}
