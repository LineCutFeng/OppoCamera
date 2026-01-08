package com.platform.usercenter.basic.provider;

/* loaded from: classes4.dex */
public class MspOpenIdProvider implements IOpenIdProvider<OpenIdBean> {
    private final OpenIdBean mBean;

    private MspOpenIdProvider(OpenIdBean openIdBean) {
        this.mBean = openIdBean;
    }

    public static MspOpenIdProvider inject(OpenIdBean openIdBean) {
        return new MspOpenIdProvider(openIdBean);
    }

    @Override // com.platform.usercenter.basic.provider.IOpenIdProvider
    public OpenIdBean create() {
        return this.mBean;
    }
}
