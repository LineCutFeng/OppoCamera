package com.oplus.aiunit.antispam.image;

import com.oplus.aisubsystem.core.client.AiRequest;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AntiSpamImageRequest.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/antispam/image/AntiSpamImageRequest;", "Lcom/oplus/aisubsystem/core/client/AiRequest;", "()V", "Builder", "Companion", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AntiSpamImageRequest extends AiRequest {
    public static final Companion Companion = new Companion(null);
    public static final String PARAM_ANTISPAM_IMAGE_METHOD = "custom::antispam_image_method";
    public static final String PARAM_ANTISPAM_IMAGE_SCENE_ID = "custom::antispam_image_scene_id";
    public static final String PARAM_ANTISPAM_IMAGE_SDK_TYPE = "custom::antispam_image_sdk_type";
    public static final String PARAM_ANTISPAM_IMAGE_SDK_VERSION_NO = "custom::antispam_image_sdk_version_no";
    public static final String PARAM_ANTISPAM_IMAGE_SESSION_ID = "custom::antispam_image_session_id";

    /* compiled from: AntiSpamImageRequest.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0007¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/antispam/image/AntiSpamImageRequest$Builder;", "Lcom/oplus/aisubsystem/core/client/AiRequest$RequestBuilder;", "()V", "build", "Lcom/oplus/aiunit/antispam/image/AntiSpamImageRequest;", "setMethod", "method", "", "setSDKType", "type", "setSDKVersionNo", "version", "setSceneId", "sceneId", "setSessionId", RequestParamConstant.RSP_KEY_SESSIONDID, "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Builder extends AiRequest.RequestBuilder {
        public final AntiSpamImageRequest build() {
            return (AntiSpamImageRequest) buildRequest(AntiSpamImageRequest.class);
        }

        public final Builder setMethod(String str) {
            Intrinsics.checkNotNullParameter(str, "method");
            getParamPackage().setParam(AntiSpamImageRequest.PARAM_ANTISPAM_IMAGE_METHOD, str);
            return this;
        }

        public final Builder setSDKType(String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            getParamPackage().setParam(AntiSpamImageRequest.PARAM_ANTISPAM_IMAGE_SDK_TYPE, str);
            return this;
        }

        public final Builder setSDKVersionNo(String str) {
            Intrinsics.checkNotNullParameter(str, "version");
            getParamPackage().setParam(AntiSpamImageRequest.PARAM_ANTISPAM_IMAGE_SDK_VERSION_NO, str);
            return this;
        }

        public final Builder setSceneId(String str) {
            Intrinsics.checkNotNullParameter(str, "sceneId");
            getParamPackage().setParam(AntiSpamImageRequest.PARAM_ANTISPAM_IMAGE_SCENE_ID, str);
            return this;
        }

        public final Builder setSessionId(String str) {
            Intrinsics.checkNotNullParameter(str, RequestParamConstant.RSP_KEY_SESSIONDID);
            getParamPackage().setParam(AntiSpamImageRequest.PARAM_ANTISPAM_IMAGE_SESSION_ID, str);
            return this;
        }
    }

    /* compiled from: AntiSpamImageRequest.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\t\u001a\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\bø\u0001\u0000R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/antispam/image/AntiSpamImageRequest$Companion;", "", "()V", "PARAM_ANTISPAM_IMAGE_METHOD", "", "PARAM_ANTISPAM_IMAGE_SCENE_ID", "PARAM_ANTISPAM_IMAGE_SDK_TYPE", "PARAM_ANTISPAM_IMAGE_SDK_VERSION_NO", "PARAM_ANTISPAM_IMAGE_SESSION_ID", "build", "Lcom/oplus/aiunit/antispam/image/AntiSpamImageRequest;", "block", "Lkotlin/Function1;", "Lcom/oplus/aiunit/antispam/image/AntiSpamImageRequest$Builder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AntiSpamImageRequest build(Function1<? super Builder, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "block");
            Builder builder = new Builder();
            function1.invoke(builder);
            return builder.build();
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final AntiSpamImageRequest build(Function1<? super Builder, Unit> function1) {
        return Companion.build(function1);
    }
}
