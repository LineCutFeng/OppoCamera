package com.oplus.aiunit.open.aiface;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.open.aiface.plugin.AIFaceBestFaceInfo;
import com.oplus.aiunit.open.aiface.plugin.AIFaceGroupInfo;
import com.oplus.aiunit.open.aiface.plugin.AIFaceInfo;
import com.oplus.aiunit.open.aiface.plugin.AIFaceInputSlot;
import com.oplus.aiunit.open.aiface.plugin.AIFaceOcsBean;
import com.oplus.aiunit.open.aiface.plugin.AIFaceOutputSlot;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AIFaceClient extends AIConnector<AIFaceInputSlot, AIFaceOutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AIFaceClient";

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIFaceClient(Context context) {
        super(context, new AIFaceDetector(context), TAG);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final List<AIFaceBestFaceInfo> bestTake(List<AIFaceGroupInfo> list) {
        Intrinsics.checkNotNullParameter(list, "groupInfoList");
        List<AIFaceBestFaceInfo> list2 = (List) runAction(new AIConnector.Action<List<? extends AIFaceBestFaceInfo>>(this, list) { // from class: com.oplus.aiunit.open.aiface.AIFaceClient$bestTake$1
            public final /* synthetic */ List<AIFaceGroupInfo> $groupInfoList;
            public final /* synthetic */ AIFaceClient this$0;

            {
                this.this$0 = r1;
                this.$groupInfoList = r2;
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.open.aiface.plugin.AIFaceBestFaceInfo>' to match base method */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<? extends AIFaceBestFaceInfo> failure(ErrorCode errorCode, String str) {
                return (List) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.open.aiface.plugin.AIFaceBestFaceInfo>' to match base method */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<? extends AIFaceBestFaceInfo> run() {
                FrameDetector access$getDetector = AIFaceClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.open.aiface.AIFaceDetector");
                return ((AIFaceDetector) access$getDetector).bestTake(this.$groupInfoList);
            }
        });
        if (list2 == null) {
            return new ArrayList();
        }
        return list2;
    }

    public final int[] cluster(List<AIFaceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "faceFeatureList");
        int[] iArr = (int[]) runAction(new AIConnector.Action<int[]>(this, list) { // from class: com.oplus.aiunit.open.aiface.AIFaceClient$cluster$1
            public final /* synthetic */ List<AIFaceInfo> $faceFeatureList;
            public final /* synthetic */ AIFaceClient this$0;

            {
                this.this$0 = r1;
                this.$faceFeatureList = r2;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public int[] failure(ErrorCode errorCode, String str) {
                return (int[]) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public int[] run() {
                FrameDetector access$getDetector = AIFaceClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.open.aiface.AIFaceDetector");
                return ((AIFaceDetector) access$getDetector).cluster(this.$faceFeatureList);
            }
        });
        if (iArr == null) {
            return new int[0];
        }
        return iArr;
    }

    public final List<AIFaceInfo> faceDetector(Bitmap bitmap, AIFaceOrientation aIFaceOrientation) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(aIFaceOrientation, "orientation");
        List<AIFaceInfo> list = (List) runAction(new AIConnector.Action<List<? extends AIFaceInfo>>(this, bitmap, aIFaceOrientation) { // from class: com.oplus.aiunit.open.aiface.AIFaceClient$faceDetector$1
            public final /* synthetic */ Bitmap $bitmap;
            public final /* synthetic */ AIFaceOrientation $orientation;
            public final /* synthetic */ AIFaceClient this$0;

            {
                this.this$0 = r1;
                this.$bitmap = r2;
                this.$orientation = r3;
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.open.aiface.plugin.AIFaceInfo>' to match base method */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<? extends AIFaceInfo> failure(ErrorCode errorCode, String str) {
                return (List) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.open.aiface.plugin.AIFaceInfo>' to match base method */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<? extends AIFaceInfo> run() {
                FrameDetector access$getDetector = AIFaceClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.open.aiface.AIFaceDetector");
                return ((AIFaceDetector) access$getDetector).faceDetector(this.$bitmap, this.$orientation);
            }
        });
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    @Deprecated(message = "请使用filtrateFaceV2")
    public final List<AIFaceInfo> filtrateFace(List<AIFaceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "faceInfoList");
        List<AIFaceInfo> list2 = (List) runAction(new AIConnector.Action<List<? extends AIFaceInfo>>(this, list) { // from class: com.oplus.aiunit.open.aiface.AIFaceClient$filtrateFace$1
            public final /* synthetic */ List<AIFaceInfo> $faceInfoList;
            public final /* synthetic */ AIFaceClient this$0;

            {
                this.this$0 = r1;
                this.$faceInfoList = r2;
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.open.aiface.plugin.AIFaceInfo>' to match base method */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<? extends AIFaceInfo> failure(ErrorCode errorCode, String str) {
                return (List) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.open.aiface.plugin.AIFaceInfo>' to match base method */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<? extends AIFaceInfo> run() {
                FrameDetector access$getDetector = AIFaceClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.open.aiface.AIFaceDetector");
                return ((AIFaceDetector) access$getDetector).filtrateFace(this.$faceInfoList);
            }
        });
        if (list2 == null) {
            return new ArrayList();
        }
        return list2;
    }

    public final List<AIFaceInfo> filtrateFaceV2(List<AIFaceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "faceInfoList");
        List<AIFaceInfo> list2 = (List) runAction(new AIConnector.Action<List<? extends AIFaceInfo>>(this, list) { // from class: com.oplus.aiunit.open.aiface.AIFaceClient$filtrateFaceV2$1
            public final /* synthetic */ List<AIFaceInfo> $faceInfoList;
            public final /* synthetic */ AIFaceClient this$0;

            {
                this.this$0 = r1;
                this.$faceInfoList = r2;
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.open.aiface.plugin.AIFaceInfo>' to match base method */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<? extends AIFaceInfo> failure(ErrorCode errorCode, String str) {
                return (List) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.open.aiface.plugin.AIFaceInfo>' to match base method */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<? extends AIFaceInfo> run() {
                FrameDetector access$getDetector = AIFaceClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.open.aiface.AIFaceDetector");
                return ((AIFaceDetector) access$getDetector).filtrateFaceV2(this.$faceInfoList);
            }
        });
        if (list2 == null) {
            return new ArrayList();
        }
        return list2;
    }

    public final String getVersionName() {
        String str = (String) runAction(new AIConnector.Action<String>(this) { // from class: com.oplus.aiunit.open.aiface.AIFaceClient$getVersionName$1
            public final /* synthetic */ AIFaceClient this$0;

            {
                this.this$0 = r1;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String failure(ErrorCode errorCode, String str2) {
                return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String run() {
                FrameDetector access$getDetector = AIFaceClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.open.aiface.AIFaceDetector");
                return ((AIFaceDetector) access$getDetector).getVersionName();
            }
        });
        if (str == null) {
            return "1000";
        }
        return str;
    }

    public final AIFaceOcsBean uploadFaceImage(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (AIFaceOcsBean) runAction(new AIConnector.Action<AIFaceOcsBean>(this, bitmap) { // from class: com.oplus.aiunit.open.aiface.AIFaceClient$uploadFaceImage$1
            public final /* synthetic */ Bitmap $bitmap;
            public final /* synthetic */ AIFaceClient this$0;

            {
                this.this$0 = r1;
                this.$bitmap = r2;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public AIFaceOcsBean failure(ErrorCode errorCode, String str) {
                return (AIFaceOcsBean) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public AIFaceOcsBean run() {
                FrameDetector access$getDetector = AIFaceClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.open.aiface.AIFaceDetector");
                return ((AIFaceDetector) access$getDetector).uploadFaceImage(this.$bitmap);
            }
        });
    }
}
