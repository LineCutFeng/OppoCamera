package com.accountservice;

import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.toe;
import com.oplus.aiunit.vision.xv2;
import com.platform.account.net.netrequest.annotation.NoDynamicHost;
import com.platform.account.net.netrequest.uc.CoreResponse;
import com.platform.usercenter.movehome.ams.api.bean.AcGetTicketBean;

/* compiled from: AcTicketApiService.java */
/* loaded from: classes.dex */
public interface l0 {
    @NoDynamicHost
    @toe("api/transfer/generate-authn-ticket")
    xv2<CoreResponse<AcGetTicketBean.Response>> a(@b92 AcGetTicketBean.Request request);
}
