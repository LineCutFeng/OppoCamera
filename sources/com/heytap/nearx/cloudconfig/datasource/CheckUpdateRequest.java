package com.heytap.nearx.cloudconfig.datasource;

import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem;
import com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigRequest;
import com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse;
import com.heytap.nearx.cloudconfig.bean.SystemCondition;
import com.heytap.nearx.cloudconfig.device.MatchConditions;
import com.oplus.aiunit.vision.eka;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.fu;
import com.oplus.aiunit.vision.j0c;
import com.oplus.aiunit.vision.p6a;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.tblplayer.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.Typography;

/* compiled from: CheckUpdateRequest.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001*B'\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b(\u0010)J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0014\u0010\t\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0016\u0010\u000f\u001a\u00020\f*\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u0002H\u0002J\u0016\u0010\u0010\u001a\u00020\f*\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u0002H\u0002J$\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u0014R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0014\u0010&\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/CheckUpdateRequest;", "", "", "checkUpdateUrl", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest;", "checkUpdateRequest", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse;", "sendCheckUpdateRequest", "params", "toUrl", "Lcom/oplus/aiunit/vision/eka;", "response", "", "updateSpTimeParams", TriggerEvent.NOTIFICATION_TAG, "print", "error", "", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigItem;", "items", "", "dimen", "requestUpdateConfig", "Lcom/oplus/aiunit/vision/j0c;", "logger", "Lcom/oplus/aiunit/vision/j0c;", "getLogger", "()Lcom/oplus/aiunit/vision/j0c;", "INTERVAL_PARAMS", "Ljava/lang/String;", "Lcom/oplus/aiunit/vision/p6a;", "client", "Lcom/oplus/aiunit/vision/p6a;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "productId", "Lcom/heytap/nearx/cloudconfig/device/MatchConditions;", "matchConditions", "Lcom/heytap/nearx/cloudconfig/device/MatchConditions;", "<init>", "(Lcom/oplus/aiunit/vision/p6a;Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;Lcom/heytap/nearx/cloudconfig/device/MatchConditions;)V", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class CheckUpdateRequest {
    public static final Companion Companion = new Companion(null);
    private static final String HEADER_KEY = "cloud_conf_product_id";
    private final String INTERVAL_PARAMS;
    private final p6a client;
    private final CloudConfigCtrl cloudConfigCtrl;
    private final j0c logger;
    private final MatchConditions matchConditions;
    private final String productId;

    /* compiled from: CheckUpdateRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/CheckUpdateRequest$Companion;", "", "()V", "HEADER_KEY", "", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CheckUpdateRequest(p6a p6a, CloudConfigCtrl cloudConfigCtrl, String str, MatchConditions matchConditions) {
        Intrinsics.checkParameterIsNotNull(p6a, "client");
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
        Intrinsics.checkParameterIsNotNull(str, "productId");
        Intrinsics.checkParameterIsNotNull(matchConditions, "matchConditions");
        this.client = p6a;
        this.cloudConfigCtrl = cloudConfigCtrl;
        this.productId = str;
        this.matchConditions = matchConditions;
        this.logger = cloudConfigCtrl.getLogger();
        this.INTERVAL_PARAMS = eq.a(str, "-intervalParameter");
    }

    private final void error(Object obj, String str) {
        j0c.d(this.logger, str, String.valueOf(obj), null, 12);
    }

    public static /* synthetic */ void error$default(CheckUpdateRequest checkUpdateRequest, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "Request";
        }
        checkUpdateRequest.error(obj, str);
    }

    private final void print(Object obj, String str) {
        j0c.b(this.logger, str, String.valueOf(obj), null, 12);
    }

    public static /* synthetic */ void print$default(CheckUpdateRequest checkUpdateRequest, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "Request";
        }
        checkUpdateRequest.print(obj, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x014d  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0154  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse sendCheckUpdateRequest(java.lang.String r14, com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigRequest r15) {
        /*
        // Method dump skipped, instructions count: 357
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.datasource.CheckUpdateRequest.sendCheckUpdateRequest(java.lang.String, com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigRequest):com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse");
    }

    private final String toUrl(String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        if (StringsKt__StringsKt.contains$default(str, Constants.STRING_VALUE_UNSET, false, 2, (Object) null)) {
            str3 = str + Typography.amp;
        } else {
            str3 = str + '?';
        }
        return fu.a(sb, str3, "body=", str2, "&cloudConfigVersion=2.4.2.5");
    }

    private final void updateSpTimeParams(eka eka) {
        String valueOf = String.valueOf(eka.c.get("parting-product-minutes"));
        j0c.b(this.logger, "partingProductMinutes", "partingProductMinutes is ".concat(valueOf), null, 12);
        this.cloudConfigCtrl.getDiscreteTimeManager$com_heytap_nearx_cloudconfig().updateIntervalTimeParamsWithSP(this.INTERVAL_PARAMS, valueOf);
    }

    public final j0c getLogger() {
        return this.logger;
    }

    public final CheckUpdateConfigResponse requestUpdateConfig(String str, List<CheckUpdateConfigItem> list, int i) {
        Intrinsics.checkParameterIsNotNull(str, "checkUpdateUrl");
        Intrinsics.checkParameterIsNotNull(list, "items");
        MatchConditions requestConditions = this.matchConditions.requestConditions(i);
        String str2 = this.productId;
        String regionCode = requestConditions.getRegionCode();
        return sendCheckUpdateRequest(str, new CheckUpdateConfigRequest(list, str2, new SystemCondition(requestConditions.getPackage_name(), Integer.valueOf(requestConditions.getVersion_code()), requestConditions.getBuild_number(), requestConditions.getChannel_id(), requestConditions.getPlatform_brand(), requestConditions.getPlatform_os_version(), Integer.valueOf(requestConditions.getPlatform_android_version()), requestConditions.getModel(), regionCode, Integer.valueOf(requestConditions.getAdg()), Integer.valueOf(requestConditions.getPreview()), null, 2048, null), requestConditions.getMap(), null, 16, null));
    }
}
