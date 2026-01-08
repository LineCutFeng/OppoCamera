package com.heytap.usercenter.accountsdk;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.usercenter.accountsdk.http.IAsyncTaskExecutor;
import com.heytap.usercenter.accountsdk.model.AccountEntity;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;

@Keep
@Deprecated
/* loaded from: classes6.dex */
public abstract class AccountAsyncTask {
    private final Context mContext;

    /* loaded from: classes6.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f1574a;
        final /* synthetic */ IAsyncTaskExecutor b;

        /* renamed from: com.heytap.usercenter.accountsdk.AccountAsyncTask$a$a  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class RunnableC0074a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AccountEntity f1575a;

            public RunnableC0074a(AccountEntity accountEntity) {
                this.f1575a = accountEntity;
            }

            @Override // java.lang.Runnable
            public void run() {
                AccountAsyncTask.this.onPostExecute(this.f1575a);
            }
        }

        public a(String str, IAsyncTaskExecutor iAsyncTaskExecutor) {
            this.f1574a = str;
            this.b = iAsyncTaskExecutor;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            AccountEntity doInBackground = AccountAsyncTask.this.doInBackground(this.f1574a);
            StringBuilder sb = new StringBuilder("AccountAsyncTask ");
            if (doInBackground == null) {
                str = "entity is null";
            } else {
                str = "token is null ? = " + TextUtils.isEmpty(doInBackground.authToken);
            }
            sb.append(str);
            UCLogUtil.e(sb.toString());
            this.b.runOnMainThread(new RunnableC0074a(doInBackground));
        }
    }

    public AccountAsyncTask(Context context, String str) {
        this.mContext = context.getApplicationContext();
        onPreExecute();
        IAsyncTaskExecutor asyncTaskExecutor = UCDispatcherManager.getInstance().getAsyncTaskExecutor();
        asyncTaskExecutor.runOnAsyncExecutor(new a(str, asyncTaskExecutor));
    }

    public AccountEntity doInBackground(String str) {
        return AccountAgent.getAccountEntity(this.mContext, str);
    }

    public abstract void onPostExecute(AccountEntity accountEntity);

    public void onPreExecute() {
    }
}
