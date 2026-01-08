package com.oplus.aiuint.open.bestface;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoDetectorConstant;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFace;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoInputSlot;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoOutputSlot;
import com.oplus.aiunit.core.base.FrameDetector;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GroupPhotoBestFaceDetector.kt */
/* loaded from: classes6.dex */
public final class GroupPhotoBestFaceDetector extends FrameDetector<GroupPhotoInputSlot, GroupPhotoOutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "GroupPhotoBestFaceDetector";

    /* compiled from: GroupPhotoBestFaceDetector.kt */
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPhotoBestFaceDetector(Context context) {
        super(context, GroupPhotoDetectorConstant.DETECT_NAME);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ List cluster$default(GroupPhotoBestFaceDetector groupPhotoBestFaceDetector, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return groupPhotoBestFaceDetector.cluster(list, z);
    }

    public final List<GroupPhotoFeature> cluster(List<GroupPhotoFeature> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "faceFeatureList");
        GroupPhotoInputSlot createInputSlot = createInputSlot();
        GroupPhotoOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.cluster(list, z);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getClusterResult();
    }

    public final List<GroupPhotoFeature> faceDetector(Bitmap bitmap, String str, String str2, GroupPhotoOrientation groupPhotoOrientation) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "isBaseImage");
        Intrinsics.checkNotNullParameter(str2, "imageTag");
        Intrinsics.checkNotNullParameter(groupPhotoOrientation, "orientation");
        GroupPhotoInputSlot createInputSlot = createInputSlot();
        GroupPhotoOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.detect(bitmap, str, str2, groupPhotoOrientation);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getDetectResult();
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        return new int[]{1024};
    }

    public final int getVersionCode() {
        GroupPhotoInputSlot createInputSlot = createInputSlot();
        GroupPhotoOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.getVersionCode();
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getVersionCode();
    }

    public final List<GroupPhotoBestFace> takeBestFace(List<GroupPhotoFace> list) {
        Intrinsics.checkNotNullParameter(list, "groupPhotoFaceList");
        GroupPhotoInputSlot createInputSlot = createInputSlot();
        GroupPhotoOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.takeBestFace(list);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getBestFaceResult();
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public GroupPhotoInputSlot createInputSlot() {
        return new GroupPhotoInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public GroupPhotoOutputSlot createOutputSlot() {
        return new GroupPhotoOutputSlot(this);
    }
}
