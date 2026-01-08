package com.oua.classifier.core;

import androidx.annotation.NonNull;
import com.oua.classifier.postprocess.a;

/* loaded from: classes4.dex */
public class b {
    public final com.oua.classifier.model.b model;
    public final a postProcessor;

    public b(@NonNull com.oua.classifier.model.b bVar, @NonNull a aVar) {
        this.model = bVar;
        this.postProcessor = aVar;
    }

    public String a() {
        return this.model.version;
    }
}
