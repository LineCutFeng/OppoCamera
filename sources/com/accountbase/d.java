package com.accountbase;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.heytap.usercenter.accountsdk.http.UCProviderRepository;
import com.heytap.usercenter.accountsdk.http.UCServiceApi;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.oplus.aiunit.vision.nx9;
import com.platform.usercenter.basic.core.mvvm.BaseNetworkBound;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.ProtocolHelper;
import com.platform.usercenter.basic.core.mvvm.Resource;

/* compiled from: UserInfoRepository.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static d f418a;
    private final a b;
    private final b c;
    private final ProtocolHelper d = new ProtocolHelper();

    /* compiled from: UserInfoRepository.java */
    /* loaded from: classes.dex */
    public class a extends c<BasicUserInfo, BasicUserInfo> {
        final /* synthetic */ IpcAccountEntity d;
        final /* synthetic */ boolean e;

        public a(IpcAccountEntity ipcAccountEntity, boolean z) {
            this.d = ipcAccountEntity;
            this.e = z;
        }

        @Override // com.accountbase.c
        @NonNull
        public LiveData<BasicUserInfo> c() {
            return d.this.b.a(this.d);
        }

        public void a(BasicUserInfo basicUserInfo) {
            d.this.b.a(this.d, basicUserInfo);
        }

        @Override // com.accountbase.c
        public String b() {
            return this.d.authToken;
        }

        @Override // com.accountbase.c
        @NonNull
        public LiveData<CoreResponse<BasicUserInfo>> a(String str) {
            return d.this.c.a(str);
        }

        public boolean b(BasicUserInfo basicUserInfo) {
            Log.i("userCenterIpc", "UserInfoRepositoryshouldFetch start foreground = " + this.e);
            boolean z = true;
            if (basicUserInfo == null) {
                Log.i("userCenterIpc", "UserInfoRepositoryshouldFetch end basicUserinfo == null ");
                return true;
            } else if (!this.e && !TextUtils.isEmpty(basicUserInfo.ssoid) && !TextUtils.isEmpty(this.d.ssoid) && !TextUtils.equals(basicUserInfo.ssoid, this.d.ssoid)) {
                return true;
            } else {
                boolean equals = TextUtils.equals(basicUserInfo.userName, this.d.accountName);
                boolean equals2 = TextUtils.equals(basicUserInfo.accountName, this.d.showUserName);
                boolean equals3 = TextUtils.equals(basicUserInfo.avatarUrl, this.d.avatar);
                if (!(equals && equals2 && equals3)) {
                    StringBuilder b = nx9.b("UserInfoRepositoryshouldFetch end fieldEqual not equal userNameEquals = ", equals, ", accountNameEquals = ", equals2, ", avatarUrlEquals = ");
                    b.append(equals3);
                    Log.i("userCenterIpc", b.toString());
                    return true;
                }
                if (!this.e || basicUserInfo.validTime >= System.currentTimeMillis()) {
                    z = false;
                }
                Log.i("userCenterIpc", "UserInfoRepositoryshouldFetch end fetch = " + z);
                return z;
            }
        }
    }

    private d(@NonNull a aVar, @NonNull b bVar) {
        this.b = aVar;
        this.c = bVar;
    }

    public static d a() {
        if (f418a == null) {
            f418a = new d(new a(), new b((UCServiceApi) UCProviderRepository.provideAccountService(UCServiceApi.class)));
        }
        return f418a;
    }

    public LiveData<Resource<BasicUserInfo>> a(boolean z, @NonNull IpcAccountEntity ipcAccountEntity) {
        return this.d.runIfNotRunning("queryUserInfo", new BaseNetworkBound(new a(ipcAccountEntity, z)).asLiveData());
    }
}
