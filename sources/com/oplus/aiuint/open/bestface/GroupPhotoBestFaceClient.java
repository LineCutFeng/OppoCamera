package com.oplus.aiuint.open.bestface;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFace;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoInputSlot;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoOutputSlot;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GroupPhotoBestFaceClient.kt */
/* loaded from: classes6.dex */
public final class GroupPhotoBestFaceClient extends AIConnector<GroupPhotoInputSlot, GroupPhotoOutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final boolean IS_NEED_RESIZE_TO_960;
    private static final int MIN_FACE_PIXEL_SIZE;
    private static final String TAG;

    /* compiled from: GroupPhotoBestFaceClient.kt */
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPhotoBestFaceClient(Context context) {
        super(context, new GroupPhotoBestFaceDetector(context), TAG);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ List cluster$default(GroupPhotoBestFaceClient groupPhotoBestFaceClient, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return groupPhotoBestFaceClient.cluster(list, z);
    }

    public final List<GroupPhotoFeature> cluster(List<GroupPhotoFeature> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "faceFeatureList");
        List<GroupPhotoFeature> list2 = (List) runAction(new AIConnector.Action<List<GroupPhotoFeature>>(this, list, z) { // from class: com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient$cluster$1
            public final /* synthetic */ List<GroupPhotoFeature> $faceFeatureList;
            public final /* synthetic */ boolean $isDebug;
            public final /* synthetic */ GroupPhotoBestFaceClient this$0;

            {
                this.this$0 = r1;
                this.$faceFeatureList = r2;
                this.$isDebug = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<GroupPhotoFeature> failure(ErrorCode errorCode, String str) {
                return (List) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<GroupPhotoFeature> run() {
                FrameDetector access$getDetector = GroupPhotoBestFaceClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiuint.open.bestface.GroupPhotoBestFaceDetector");
                return ((GroupPhotoBestFaceDetector) access$getDetector).cluster(this.$faceFeatureList, this.$isDebug);
            }
        });
        if (list2 == null) {
            return new ArrayList();
        }
        return list2;
    }

    public final List<GroupPhotoFeature> faceDetector(Bitmap bitmap, String str, String str2, GroupPhotoOrientation groupPhotoOrientation) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "isBaseImage");
        Intrinsics.checkNotNullParameter(str2, "imageTag");
        Intrinsics.checkNotNullParameter(groupPhotoOrientation, "orientation");
        List<GroupPhotoFeature> list = (List) runAction(new GroupPhotoBestFaceClient$faceDetector$1(bitmap, this, str, str2, groupPhotoOrientation));
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final int getVersionCode() {
        Integer num = (Integer) runAction(new AIConnector.Action<Integer>(this) { // from class: com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient$getVersionCode$1
            public final /* synthetic */ GroupPhotoBestFaceClient this$0;

            {
                this.this$0 = r1;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Integer failure(ErrorCode errorCode, String str) {
                return (Integer) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Integer run() {
                FrameDetector frameDetector = this.this$0.getDetector();
                Intrinsics.checkNotNull(frameDetector, "null cannot be cast to non-null type com.oplus.aiuint.open.bestface.GroupPhotoBestFaceDetector");
                return Integer.valueOf(((GroupPhotoBestFaceDetector) frameDetector).getVersionCode());
            }
        });
        if (num != null) {
            return num.intValue();
        }
        return 1000;
    }

    public final List<GroupPhotoBestFace> takeBestFace(List<GroupPhotoFace> list) {
        Intrinsics.checkNotNullParameter(list, "groupPhotoFaceList");
        List<GroupPhotoBestFace> list2 = (List) runAction(new AIConnector.Action<List<GroupPhotoBestFace>>(this, list) { // from class: com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient$takeBestFace$1
            public final /* synthetic */ List<GroupPhotoFace> $groupPhotoFaceList;
            public final /* synthetic */ GroupPhotoBestFaceClient this$0;

            {
                this.this$0 = r1;
                this.$groupPhotoFaceList = r2;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<GroupPhotoBestFace> failure(ErrorCode errorCode, String str) {
                return (List) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<GroupPhotoBestFace> run() {
                FrameDetector frameDetector = this.this$0.getDetector();
                Intrinsics.checkNotNull(frameDetector, "null cannot be cast to non-null type com.oplus.aiuint.open.bestface.GroupPhotoBestFaceDetector");
                return ((GroupPhotoBestFaceDetector) frameDetector).takeBestFace(this.$groupPhotoFaceList);
            }
        });
        if (list2 == null) {
            return new ArrayList();
        }
        return list2;
    }
}
