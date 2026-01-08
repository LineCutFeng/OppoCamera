package com.oplus.aiuint.open.bestface;

import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoBestFaceClient.kt */
/* loaded from: classes6.dex */
public final class GroupPhotoBestFaceClient$faceDetector$1$run$2$1 extends Lambda implements Function1<GroupPhotoFeature, Boolean> {
    public static final GroupPhotoBestFaceClient$faceDetector$1$run$2$1 INSTANCE = new GroupPhotoBestFaceClient$faceDetector$1$run$2$1();

    public GroupPhotoBestFaceClient$faceDetector$1$run$2$1() {
        super(1);
    }

    public final Boolean invoke(GroupPhotoFeature groupPhotoFeature) {
        Intrinsics.checkNotNullParameter(groupPhotoFeature, "it");
        return Boolean.valueOf(groupPhotoFeature.getFaceRect() == null);
    }
}
