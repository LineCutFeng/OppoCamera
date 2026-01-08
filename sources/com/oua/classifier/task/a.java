package com.oua.classifier.task;

import android.net.Uri;
import com.oua.classifier.core.Classifier;

/* loaded from: classes4.dex */
public class a {
    public final Classifier classifier;
    public String id;
    public boolean isCanceled = false;
    public final Uri uri;

    public a(Uri uri, Classifier classifier) {
        this.uri = uri;
        this.classifier = classifier;
    }
}
