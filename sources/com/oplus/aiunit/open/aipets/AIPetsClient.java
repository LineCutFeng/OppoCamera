package com.oplus.aiunit.open.aipets;

import android.content.Context;
import android.graphics.Bitmap;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.open.aipets.plugin.AIPetsClusterResult;
import com.oplus.aiunit.open.aipets.plugin.AIPetsImageDetectResult;
import com.oplus.aiunit.open.aipets.plugin.AIPetsInfo;
import com.oplus.aiunit.open.aipets.plugin.AIPetsInputSlot;
import com.oplus.aiunit.open.aipets.plugin.AIPetsOutputSlot;
import com.oplus.aiunit.open.aipets.util.CoreAffinityUtil;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AIPetsClient extends AIConnector<AIPetsInputSlot, AIPetsOutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AIPetsClient";

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIPetsClient(Context context) {
        super(context, new AIPetsDetector(context), TAG);
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = null;
        try {
            Result.Companion companion = Result.Companion;
            Object invoke = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getDeclaredMethod("get", String.class, String.class).invoke(null, "debug.com.oplus.aiunit.ai_pets.model.debug", GalleryOpenProvider.STRING_FALSE);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.String");
            obj = Result.m99constructorimpl((String) invoke);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        AILog.init(context, Intrinsics.areEqual(!Result.m105isFailureimpl(obj) ? obj : str, GalleryOpenProvider.STRING_TRUE));
    }

    public static /* synthetic */ AIPetsImageDetectResult petsImageDetector$default(AIPetsClient aIPetsClient, Bitmap bitmap, AIPetsOrientation aIPetsOrientation, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            aIPetsOrientation = AIPetsOrientation.UP;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return aIPetsClient.petsImageDetector(bitmap, aIPetsOrientation, z);
    }

    public static /* synthetic */ AIPetsImageDetectResult petsVideoDetector$default(AIPetsClient aIPetsClient, String str, AIPetsOrientation aIPetsOrientation, int i, Object obj) {
        if ((i & 2) != 0) {
            aIPetsOrientation = AIPetsOrientation.UP;
        }
        return aIPetsClient.petsVideoDetector(str, aIPetsOrientation);
    }

    public final void bindPluginToCores(boolean z, boolean z2) {
        runAction(new AIConnector.Action<Integer>(this, z, z2) { // from class: com.oplus.aiunit.open.aipets.AIPetsClient$bindPluginToCores$1
            public final /* synthetic */ boolean $e;
            public final /* synthetic */ boolean $p;
            public final /* synthetic */ AIPetsClient this$0;

            {
                this.this$0 = r1;
                this.$e = r2;
                this.$p = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Integer failure(ErrorCode errorCode, String str) {
                return (Integer) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Integer run() {
                FrameDetector access$getDetector = AIPetsClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.open.aipets.AIPetsDetector");
                return Integer.valueOf(((AIPetsDetector) access$getDetector).bindPluginToCores(this.$e, this.$p));
            }
        });
    }

    public final int bindSdkToCores(boolean z, boolean z2) {
        Object obj;
        String tag = getTAG();
        AILog.d(tag, "bindSdkToCores e = " + z + ", p = " + z2);
        try {
            Result.Companion companion = Result.Companion;
            CoreAffinityUtil.INSTANCE.bindCores(z, z2);
            String tag2 = getTAG();
            AILog.i(tag2, "bindSdkToCores e = " + z + ", p = " + z2 + " done");
            obj = Result.m99constructorimpl(Integer.valueOf(AIPetsErrorCode.OK.getValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            String tag3 = getTAG();
            AILog.w(tag3, "bindSdkToCores " + r6);
            obj = Integer.valueOf(AIPetsErrorCode.SDK_RUNTIME_ERROR.getValue());
        }
        return ((Number) obj).intValue();
    }

    public final AIPetsClusterResult cluster(List<AIPetsInfo> list) {
        Intrinsics.checkNotNullParameter(list, "petsFeatureList");
        AIPetsClusterResult aIPetsClusterResult = (AIPetsClusterResult) runAction(new AIConnector.Action<AIPetsClusterResult>(this, list) { // from class: com.oplus.aiunit.open.aipets.AIPetsClient$cluster$1
            public final /* synthetic */ List<AIPetsInfo> $petsFeatureList;
            public final /* synthetic */ AIPetsClient this$0;

            {
                this.this$0 = r1;
                this.$petsFeatureList = r2;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public AIPetsClusterResult failure(ErrorCode errorCode, String str) {
                return (AIPetsClusterResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public AIPetsClusterResult run() {
                FrameDetector access$getDetector = AIPetsClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.open.aipets.AIPetsDetector");
                return ((AIPetsDetector) access$getDetector).cluster(this.$petsFeatureList);
            }
        });
        if (aIPetsClusterResult == null) {
            return new AIPetsClusterResult(AIPetsErrorCode.PLUGIN_NO_RESPONSE.getValue(), null);
        }
        return aIPetsClusterResult;
    }

    public final String getModelVersionName() {
        String str = (String) runAction(new AIConnector.Action<String>(this) { // from class: com.oplus.aiunit.open.aipets.AIPetsClient$getModelVersionName$1
            public final /* synthetic */ AIPetsClient this$0;

            {
                this.this$0 = r1;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String failure(ErrorCode errorCode, String str2) {
                return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String run() {
                FrameDetector access$getDetector = AIPetsClient.access$getDetector(this.this$0);
                String str2 = null;
                AIPetsDetector aIPetsDetector = access$getDetector instanceof AIPetsDetector ? (AIPetsDetector) access$getDetector : null;
                if (aIPetsDetector != null) {
                    str2 = aIPetsDetector.getAlgorithmVersion();
                }
                return str2 == null ? "" : str2;
            }
        });
        if (str == null) {
            return "error";
        }
        return str;
    }

    public final String getPluginVersionName() {
        String str = (String) runAction(new AIConnector.Action<String>(this) { // from class: com.oplus.aiunit.open.aipets.AIPetsClient$getPluginVersionName$1
            public final /* synthetic */ AIPetsClient this$0;

            {
                this.this$0 = r1;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String failure(ErrorCode errorCode, String str2) {
                return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String run() {
                FrameDetector access$getDetector = AIPetsClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.open.aipets.AIPetsDetector");
                return ((AIPetsDetector) access$getDetector).getVersionName();
            }
        });
        if (str == null) {
            return "error";
        }
        return str;
    }

    public final String getSdkVersionName() {
        return BuildConfig.UNIT_VERSION;
    }

    @Deprecated(message = "getPluginVersionName", replaceWith = @ReplaceWith(expression = "getPluginVersionName()", imports = {}))
    public final String getVersionName() {
        return getPluginVersionName();
    }

    @JvmOverloads
    public final AIPetsImageDetectResult petsImageDetector(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return petsImageDetector$default(this, bitmap, null, false, 6, null);
    }

    @JvmOverloads
    public final AIPetsImageDetectResult petsVideoDetector(String str) {
        Intrinsics.checkNotNullParameter(str, "videoUriStr");
        return petsVideoDetector$default(this, str, null, 2, null);
    }

    @JvmOverloads
    public final AIPetsImageDetectResult petsImageDetector(Bitmap bitmap, AIPetsOrientation aIPetsOrientation) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(aIPetsOrientation, "orientation");
        return petsImageDetector$default(this, bitmap, aIPetsOrientation, false, 4, null);
    }

    @JvmOverloads
    public final AIPetsImageDetectResult petsVideoDetector(String str, AIPetsOrientation aIPetsOrientation) {
        Intrinsics.checkNotNullParameter(str, "videoUriStr");
        Intrinsics.checkNotNullParameter(aIPetsOrientation, "orientation");
        AIPetsImageDetectResult aIPetsImageDetectResult = (AIPetsImageDetectResult) runAction(new AIConnector.Action<AIPetsImageDetectResult>(this, str, aIPetsOrientation) { // from class: com.oplus.aiunit.open.aipets.AIPetsClient$petsVideoDetector$1
            public final /* synthetic */ AIPetsOrientation $orientation;
            public final /* synthetic */ String $videoUriStr;
            public final /* synthetic */ AIPetsClient this$0;

            {
                this.this$0 = r1;
                this.$videoUriStr = r2;
                this.$orientation = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public AIPetsImageDetectResult failure(ErrorCode errorCode, String str2) {
                return (AIPetsImageDetectResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public AIPetsImageDetectResult run() {
                FrameDetector access$getDetector = AIPetsClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.open.aipets.AIPetsDetector");
                return ((AIPetsDetector) access$getDetector).petsVideoDetector(this.$videoUriStr, this.$orientation);
            }
        });
        return aIPetsImageDetectResult == null ? new AIPetsImageDetectResult(AIPetsErrorCode.PLUGIN_NO_RESPONSE.getValue(), null) : aIPetsImageDetectResult;
    }

    @JvmOverloads
    public final AIPetsImageDetectResult petsImageDetector(Bitmap bitmap, AIPetsOrientation aIPetsOrientation, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(aIPetsOrientation, "orientation");
        AIPetsImageDetectResult aIPetsImageDetectResult = (AIPetsImageDetectResult) runAction(new AIConnector.Action<AIPetsImageDetectResult>(this, bitmap, aIPetsOrientation, z) { // from class: com.oplus.aiunit.open.aipets.AIPetsClient$petsImageDetector$1
            public final /* synthetic */ Bitmap $bitmap;
            public final /* synthetic */ AIPetsOrientation $orientation;
            public final /* synthetic */ boolean $rotateToUp;
            public final /* synthetic */ AIPetsClient this$0;

            {
                this.this$0 = r1;
                this.$bitmap = r2;
                this.$orientation = r3;
                this.$rotateToUp = r4;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public AIPetsImageDetectResult failure(ErrorCode errorCode, String str) {
                return (AIPetsImageDetectResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public AIPetsImageDetectResult run() {
                FrameDetector access$getDetector = AIPetsClient.access$getDetector(this.this$0);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.open.aipets.AIPetsDetector");
                return ((AIPetsDetector) access$getDetector).petsImageDetector(this.$bitmap, this.$orientation, this.$rotateToUp);
            }
        });
        return aIPetsImageDetectResult == null ? new AIPetsImageDetectResult(AIPetsErrorCode.PLUGIN_NO_RESPONSE.getValue(), null) : aIPetsImageDetectResult;
    }
}
