package com.oplus.aiunit.open.aiface.plugin;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AIFaceOcsBean {
    private final String bucket;
    private final String id;

    public AIFaceOcsBean(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "bucket");
        this.id = str;
        this.bucket = str2;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AIFaceOcsBean.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.aiunit.open.aiface.plugin.AIFaceOcsBean");
        AIFaceOcsBean aIFaceOcsBean = (AIFaceOcsBean) obj;
        if (Intrinsics.areEqual(this.id, aIFaceOcsBean.id) && Intrinsics.areEqual(this.bucket, aIFaceOcsBean.bucket)) {
            return true;
        }
        return false;
    }

    public final String getBucket() {
        return this.bucket;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        return this.bucket.hashCode() + (this.id.hashCode() * 31);
    }
}
