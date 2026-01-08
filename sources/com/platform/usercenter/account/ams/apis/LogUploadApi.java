package com.platform.usercenter.account.ams.apis;

import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.koj;
import com.oplus.aiunit.vision.ku9;
import com.oplus.aiunit.vision.toe;
import com.oplus.aiunit.vision.xv2;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.platform.account.net.netrequest.annotation.NoDynamicHost;
import com.platform.account.net.netrequest.annotation.NoIntercept;
import com.platform.account.net.netrequest.uc.CoreResponse;
import java.util.List;
import kotlin.Metadata;

/* compiled from: AcAccountBaseApi.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001JL\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH'JL\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH'¨\u0006\u000f"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/LogUploadApi;", "", "", AddressInfo.COLUMN_TIMESTAMP, "", "ran", "", "pkg", BuildHeader.SIGN, "", "list", "Lcom/oplus/aiunit/vision/xv2;", "Lcom/platform/account/net/netrequest/uc/CoreResponse;", "uploadByNoDynamicHost", "uploadByDynamicHost", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public interface LogUploadApi {
    @NoIntercept({koj.class})
    @toe("log/upload")
    xv2<CoreResponse<Object>> uploadByDynamicHost(@ku9("Timestamp") long j, @ku9("Random-Number") int i, @ku9("Package") String str, @ku9("Sign") String str2, @b92 List<String> list);

    @NoIntercept({koj.class})
    @NoDynamicHost
    @toe("log/upload")
    xv2<CoreResponse<Object>> uploadByNoDynamicHost(@ku9("Timestamp") long j, @ku9("Random-Number") int i, @ku9("Package") String str, @ku9("Sign") String str2, @b92 List<String> list);
}
