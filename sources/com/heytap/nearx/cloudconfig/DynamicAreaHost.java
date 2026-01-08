package com.heytap.nearx.cloudconfig;

import com.heytap.nearx.cloudconfig.api.AreaHost;
import com.heytap.nearx.cloudconfig.impl.AreaHostAdapter;
import com.heytap.nearx.cloudconfig.impl.CountryCodeHandler;
import com.oplus.aiunit.vision.vdo;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: DynamicAreaHost.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/DynamicAreaHost;", "Lcom/heytap/nearx/cloudconfig/api/AreaHost;", "()V", "innerHost", "Lcom/heytap/nearx/cloudconfig/CloudConfigInnerHost;", "getConfigUpdateUrl", "", "onAttach", "", "cloudConfig", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "Companion", "cloudconfig-area_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class DynamicAreaHost implements AreaHost {
    public static final Companion Companion = new Companion(null);
    public static final int STATE_MATCHED = 1;
    public static final int STATE_SPLICE = 2;
    public static final int STATE_UNMATCHED = 0;
    public static final String TAG = "DynamicAreaHost";
    public static final String TRACK_OP_REGION = "ro.vendor.oplus.regionmark";
    private static final String TRACK_REGION;
    public static final String USER_OPLUS_REGION = "persist.sys.oplus.region";
    public static final String USER_PI_REGION = "ro.oplus.pipeline.region";
    private static final String USER_REGION;
    private static final byte[] WHO_IS_YOUR_LOWER;
    private final CloudConfigInnerHost innerHost = new CloudConfigInnerHost();

    /* compiled from: DynamicAreaHost.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0012\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\bX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\bX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u000e\u0010\u0011\u001a\u00020\u0012X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/heytap/nearx/cloudconfig/DynamicAreaHost$Companion;", "", "()V", "STATE_MATCHED", "", "STATE_SPLICE", "STATE_UNMATCHED", "TAG", "", "TRACK_OP_REGION", "TRACK_REGION", "getTRACK_REGION$cloudconfig_area_release", "()Ljava/lang/String;", "USER_OPLUS_REGION", "USER_PI_REGION", "USER_REGION", "getUSER_REGION$cloudconfig_area_release", "WHO_IS_YOUR_LOWER", "", "cloudconfig-area_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public final String getTRACK_REGION$cloudconfig_area_release() {
            return DynamicAreaHost.TRACK_REGION;
        }

        public final String getUSER_REGION$cloudconfig_area_release() {
            return DynamicAreaHost.USER_REGION;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        byte[] bArr = {111, 112, 112, 111};
        WHO_IS_YOUR_LOWER = bArr;
        StringBuilder sb = new StringBuilder("persist.sys.");
        Charset charset = Charsets.UTF_8;
        USER_REGION = vdo.a(sb, new String(bArr, charset), ".region");
        TRACK_REGION = "ro." + new String(bArr, charset) + ".regionmark";
    }

    @Override // com.heytap.nearx.cloudconfig.api.AreaHost
    public String getConfigUpdateUrl() {
        return this.innerHost.getConfigUpdateUrl();
    }

    @Override // com.heytap.nearx.cloudconfig.api.AreaHost
    public void onAttach(CloudConfigCtrl cloudConfigCtrl) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfig");
        cloudConfigCtrl.registerAnnotationParser(CountryCodeHandler.Companion.getDEFAULT_PARSER());
        cloudConfigCtrl.appendEntityAdapter(0, AreaHostAdapter.Companion.getFACTORY());
        this.innerHost.onAttach(cloudConfigCtrl);
    }
}
