package com.accountbase;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.heytap.usercenter.accountsdk.helper.AccountPrefUtils;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.core.mvvm.ComputableLiveData;
import com.platform.usercenter.tools.log.UCLogUtil;

/* compiled from: LocalUserInfoDataSource.java */
/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a {

    /* compiled from: LocalUserInfoDataSource.java */
    /* renamed from: com.accountbase.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0003a extends ComputableLiveData<BasicUserInfo> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IpcAccountEntity f406a;

        public C0003a(IpcAccountEntity ipcAccountEntity) {
            this.f406a = ipcAccountEntity;
        }

        /* renamed from: a */
        public BasicUserInfo compute() {
            String str;
            IpcAccountEntity ipcAccountEntity = this.f406a;
            if (ipcAccountEntity == null) {
                return null;
            }
            if (!TextUtils.isEmpty(ipcAccountEntity.accountName)) {
                str = this.f406a.accountName;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(this.f406a.ssoid)) {
                str = this.f406a.ssoid;
            }
            if (!TextUtils.isEmpty(str)) {
                return AccountPrefUtils.getUserInfo(BaseApp.mContext, str);
            }
            UCLogUtil.i("LocalUserInfoDataSourcecacheKey is null");
            return null;
        }
    }

    public LiveData<BasicUserInfo> a(IpcAccountEntity ipcAccountEntity) {
        return new C0003a(ipcAccountEntity).getLiveData();
    }

    public void a(@NonNull IpcAccountEntity ipcAccountEntity, BasicUserInfo basicUserInfo) {
        if (basicUserInfo != null) {
            String str = !TextUtils.isEmpty(ipcAccountEntity.accountName) ? ipcAccountEntity.accountName : null;
            if (!TextUtils.isEmpty(ipcAccountEntity.ssoid)) {
                str = ipcAccountEntity.ssoid;
            }
            if (TextUtils.isEmpty(str)) {
                UCLogUtil.i("LocalUserInfoDataSourcecacheKey is null");
                return;
            }
            UCLogUtil.i("LocalUserInfoDataSourcesave data success");
            basicUserInfo.validTime = System.currentTimeMillis() + 600000;
            AccountPrefUtils.saveUserInfo(BaseApp.mContext, str, basicUserInfo);
        }
    }
}
