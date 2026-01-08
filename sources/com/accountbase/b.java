package com.accountbase;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.heytap.usercenter.accountsdk.http.AccountBasicParam;
import com.heytap.usercenter.accountsdk.http.UCServiceApi;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.platform.usercenter.basic.core.mvvm.ApiResponse;
import com.platform.usercenter.basic.core.mvvm.BaseApiResponse;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;

/* compiled from: RemoteUserInfoDataSource.java */
/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final UCServiceApi f407a;

    /* compiled from: RemoteUserInfoDataSource.java */
    /* loaded from: classes.dex */
    public class a extends BaseApiResponse<BasicUserInfo> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f408a;

        public a(String str) {
            this.f408a = str;
        }

        @Override // com.platform.usercenter.basic.core.mvvm.BaseApiResponse
        @NonNull
        public LiveData<ApiResponse<CoreResponse<BasicUserInfo>>> createCall() {
            return b.this.f407a.queryUserBasicInfo(new AccountBasicParam(this.f408a));
        }
    }

    public b(@NonNull UCServiceApi uCServiceApi) {
        this.f407a = uCServiceApi;
    }

    public LiveData<CoreResponse<BasicUserInfo>> a(String str) {
        return new a(str).asLiveData();
    }
}
