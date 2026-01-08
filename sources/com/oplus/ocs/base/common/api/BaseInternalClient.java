package com.oplus.ocs.base.common.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.de3;
import com.oplus.cardwidget.BuildConfig;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.utils.CapabilityBaseLog;

@Keep
/* loaded from: classes11.dex */
public abstract class BaseInternalClient implements Handler.Callback {
    private static final int HANDLE_UNBIND = 1001;
    private static final String TAG = "BaseApiClient";
    private IAuthenticateCustomer mAuthenticateCustomer;
    private String mClient;
    private Context mContext;
    private Handler mHandler;
    private boolean mIsActiveWritePermits;
    private String mIsFrom;
    private boolean mIsWaitService;
    private IAuthenticationListener mListener;
    private String mPackageName;
    private int mThirdPid;

    public BaseInternalClient(Context context, String str, String str2, int i, boolean z, IAuthenticationListener iAuthenticationListener) {
        this(context, str, str2, i, z, false, GalleryOpenProvider.FROM_OCS, iAuthenticationListener);
    }

    public abstract IAuthenticateCustomer buildAuthenticateCustomer(Context context, BaseInternalClient baseInternalClient, IAuthenticationListener iAuthenticationListener);

    public boolean connect() {
        IAuthenticateCustomer iAuthenticateCustomer = this.mAuthenticateCustomer;
        if (iAuthenticateCustomer != null) {
            return iAuthenticateCustomer.connect();
        }
        return false;
    }

    public boolean connect4Stat() {
        IAuthenticateCustomer iAuthenticateCustomer = this.mAuthenticateCustomer;
        if (iAuthenticateCustomer != null) {
            return iAuthenticateCustomer.connect4Stat();
        }
        return false;
    }

    public Intent getServiceIntent(String str, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.setComponent(new ComponentName(str2, str3));
        intent.putExtra("bind_type", 1);
        intent.putExtra("internal_third_packagename", this.mPackageName);
        intent.putExtra("internal_capability_client", this.mClient);
        intent.putExtra("internal_third_pid", this.mThirdPid);
        intent.putExtra("internal_active_write_permits", this.mIsActiveWritePermits);
        intent.putExtra("internal_base_version", "1.0.11");
        intent.putExtra("internal_wait_service", this.mIsWaitService);
        intent.setType("internal_service_" + this.mClient);
        intent.putExtra("isFrom", this.mIsFrom);
        return intent;
    }

    public Intent getServiceIntent4Stat(String str, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.setComponent(new ComponentName(str2, str3));
        intent.putExtra("bind_type", 2);
        intent.putExtra("internal_third_packagename", this.mPackageName);
        intent.putExtra("internal_capability_client", this.mClient);
        intent.setType("internal_service_" + this.mClient);
        return intent;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        IAuthenticateCustomer iAuthenticateCustomer;
        CapabilityBaseLog.d(TAG, String.format("current thread - %s and what - %d", Thread.currentThread().getName(), Integer.valueOf(message.what)));
        if (message.what != 1001 || (iAuthenticateCustomer = this.mAuthenticateCustomer) == null) {
            return false;
        }
        iAuthenticateCustomer.disconnect();
        return false;
    }

    public void serviceUnbind() {
        this.mHandler.sendEmptyMessage(1001);
    }

    public BaseInternalClient(Context context, String str, String str2, int i, boolean z, boolean z2, String str3, IAuthenticationListener iAuthenticationListener) {
        this.mIsActiveWritePermits = false;
        this.mContext = context.getApplicationContext();
        this.mListener = iAuthenticationListener;
        this.mPackageName = str;
        this.mClient = str2;
        this.mThirdPid = i;
        this.mIsActiveWritePermits = z;
        this.mIsWaitService = z2;
        this.mIsFrom = str3;
        HandlerThread a2 = de3.a(BuildConfig.FLAVOR);
        if (a2.getLooper() != null) {
            this.mHandler = new Handler(a2.getLooper(), this);
        } else {
            this.mHandler = new Handler(this);
        }
        this.mAuthenticateCustomer = buildAuthenticateCustomer(this.mContext, this, this.mListener);
    }
}
