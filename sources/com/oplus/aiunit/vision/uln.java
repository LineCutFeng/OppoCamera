package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewData.kt */
/* loaded from: classes10.dex */
public class uln {
    private String id;
    private String modelType;
    private int position;

    public uln(String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "modelType");
        this.id = str;
        this.position = i;
        this.modelType = str2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getModelType() {
        return this.modelType;
    }

    public final int getPosition() {
        return this.position;
    }

    public boolean isContentEquals(uln uln) {
        if (uln != null && Intrinsics.areEqual(this.id, uln.id) && Intrinsics.areEqual(this.modelType, uln.modelType)) {
            return true;
        }
        return false;
    }

    public boolean isThumbnailSame(uln uln) {
        return false;
    }

    public boolean needUpdateUI(uln uln) {
        return false;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setModelType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modelType = str;
    }

    public final void setPosition(int i) {
        this.position = i;
    }
}
