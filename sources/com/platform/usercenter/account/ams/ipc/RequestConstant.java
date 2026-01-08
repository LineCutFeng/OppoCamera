package com.platform.usercenter.account.ams.ipc;

import kotlin.Metadata;

/* compiled from: Constant.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/RequestConstant;", "", "()V", "BINDER_PROVIDER_AUTHORITY", "", RequestConstant.BINDER_REQUEST, RequestConstant.KEY_GET_BINDER, "SETTINGS_NONSUPPORT_LOGIN", "", "SETTINGS_VALUE_USER_LOGIN", "SETTINGS_VALUE_USER_NO_LOGIN", "SETTING_KEY_ID_TOKEN_HASH", "SETTING_KEY_LOGIN", "SETTING_KEY_USERINFO_HASH", "TYPE_AUTH_REQUEST", "TYPE_GET_GUID", "TYPE_NET_NUMBER_FORMAT_EXCEPTION", "TYPE_OAUTH_REQUEST", "TYPE_PROFILE_REQUEST", "TYPE_SAVE_TICKET_REQUEST", "TYPE_TICKET_LOGIN_REQUEST", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RequestConstant {
    public static final String BINDER_PROVIDER_AUTHORITY = "com.platform.usercenter.account.ams.provider";
    public static final String BINDER_REQUEST = "BINDER_REQUEST";
    public static final RequestConstant INSTANCE = new RequestConstant();
    public static final String KEY_GET_BINDER = "KEY_GET_BINDER";
    public static final int SETTINGS_NONSUPPORT_LOGIN = 0;
    public static final int SETTINGS_VALUE_USER_LOGIN = 1;
    public static final int SETTINGS_VALUE_USER_NO_LOGIN = 2;
    public static final String SETTING_KEY_ID_TOKEN_HASH = "USERCENTER_ACCOUNT_TOKEN_HASH";
    public static final String SETTING_KEY_LOGIN = "USERCENTER_ACCOUNT_LOGIN";
    public static final String SETTING_KEY_USERINFO_HASH = "USERCENTER_ACCOUNT_USERINFO_HASH";
    public static final int TYPE_AUTH_REQUEST = -1001;
    public static final int TYPE_GET_GUID = -1006;
    public static final int TYPE_NET_NUMBER_FORMAT_EXCEPTION = -1000;
    public static final int TYPE_OAUTH_REQUEST = -1003;
    public static final int TYPE_PROFILE_REQUEST = -1002;
    public static final int TYPE_SAVE_TICKET_REQUEST = -1004;
    public static final int TYPE_TICKET_LOGIN_REQUEST = -1005;

    private RequestConstant() {
    }
}
