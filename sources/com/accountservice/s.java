package com.accountservice;

import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.util.AcLogUtil;
import kotlin.Metadata;

/* compiled from: AcResponseHelper.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u0010\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/platform/usercenter/account/ams/helper/AcResponseHelper;", "", "()V", "STATUS_CODE_ACCOUNT_LOGIN_FAIL", "", "STATUS_CODE_IPC", "STATUS_CODE_NO_ACCOUNT_LOGIN", "STATUS_CODE_NO_NETWORK_CONNECT", "TAG", "", "transferToNewCode", "code", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public static final s f444a = new s();
    public static final int b = Integer.parseInt("1001");
    public static final int c = Integer.parseInt(StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL);
    public static final int d = Integer.parseInt(StatusCodeUtil.ERROR_CODE_IPC);
    public static final int e = Integer.parseInt(StatusCodeUtil.ERROR_CODE_NO_NETWORT_CONNECT);

    public final int a(int i) {
        int i2;
        boolean z = false;
        if (i == 30001002 || i == c) {
            i2 = ResponseEnum.AUTH_LOGIN_ERROR.getCode();
        } else if (i == 30001004) {
            i2 = ResponseEnum.CANCEL.getCode();
        } else if (i == 30001007) {
            i2 = ResponseEnum.REMOTE_CALLED_APP_ILLEGAL.getCode();
        } else {
            if (i == 30003042 || i == b) {
                z = true;
            }
            if (z) {
                i2 = ResponseEnum.ERROR_NOT_AUTH.getCode();
            } else if (i == 30003043) {
                i2 = ResponseEnum.ERROR_REMOTE_SERVICE_NOT_EXIST.getCode();
            } else if (i == 30003046) {
                i2 = ResponseEnum.AUTH_NOT_SHOW_PAGE.getCode();
            } else if (i == d) {
                i2 = ResponseEnum.REMOTE_DATA_NULL.getCode();
            } else {
                i2 = i == e ? ResponseEnum.NETWORK_UNKNOWN_ERROR.getCode() : i;
            }
        }
        if (i2 != i) {
            AcLogUtil.i("AcResponseHelper", "oldCode " + i + " transferToNewCode " + i2);
        }
        return i2;
    }

    public final int a(String str) {
        if (str == null || str.length() == 0) {
            AcLogUtil.e("AcResponseHelper", "old code is null");
            return ResponseEnum.ERROR_UNKNOWN_INNER_ERROR.getCode();
        }
        try {
            return a(Integer.parseInt(str));
        } catch (Exception unused) {
            AcLogUtil.e("AcResponseHelper", "old code is not int: " + str);
            return ResponseEnum.ERROR_UNKNOWN_INNER_ERROR.getCode();
        }
    }
}
