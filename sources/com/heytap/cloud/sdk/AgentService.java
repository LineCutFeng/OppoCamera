package com.heytap.cloud.sdk;

import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.heytap.cloud.sdk.account.Account;
import com.oplus.aiunit.vision.bw4;
import com.oplus.aiunit.vision.gq1;
import com.oplus.aiunit.vision.mnl;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.rdb;
import com.oplus.aiunit.vision.z7l;
import com.oplus.dmp.sdk.index.IndexProtocol;

/* loaded from: classes6.dex */
public abstract class AgentService extends Service {
    public static final /* synthetic */ int g = 0;

    /* renamed from: a  reason: collision with root package name */
    public a f1498a;
    public HandlerThread b;
    public HandlerThread c;
    public HandlerThread d;
    public IBinder e;
    public Messenger f;

    /* loaded from: classes6.dex */
    public static class a extends z7l<AgentService> {
        public final Handler b;
        public final Handler c;
        public final Handler d;

        public a(AgentService agentService, Looper looper, b bVar, b bVar2, b bVar3) {
            super(agentService, looper);
            this.b = bVar;
            this.c = bVar2;
            this.d = bVar3;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.os.Message, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.z7l
        public final void a(Message message, AgentService agentService) {
            AgentService agentService2 = agentService;
            bw4.f(2, "AgentService", "MessengerHandler handleMessage " + message.what + ", msg.arg1:" + message.arg1);
            int i = message.sendingUid;
            if (i == -1 || mnl.a(i, agentService2)) {
                bw4.f(5, "AgentService", "cloudServiceCall: true");
                int i2 = message.arg1;
                if (i2 == 0) {
                    this.b.sendMessage(Message.obtain(message));
                } else if (i2 == 1) {
                    this.c.sendMessage(Message.obtain(message));
                } else if (i2 == 2) {
                    this.d.sendMessage(Message.obtain(message));
                }
            } else {
                bw4.f(5, "AgentService", "cloudServiceCall: false");
            }
        }
    }

    /* loaded from: classes6.dex */
    public static class b extends z7l<AgentService> {
        public b(AgentService agentService, Looper looper) {
            super(agentService, looper);
        }

        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x01c4  */
        /* renamed from: b */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(android.os.Message r17, com.heytap.cloud.sdk.AgentService r18) {
            /*
            // Method dump skipped, instructions count: 590
            */
            throw new UnsupportedOperationException("Method not decompiled: com.heytap.cloud.sdk.AgentService.b.a(android.os.Message, com.heytap.cloud.sdk.AgentService):void");
        }
    }

    public static boolean a(AgentService agentService, Bundle bundle) {
        bw4.f(3, "AgentService", "getAppAuthorizationStatus#");
        boolean z = bundle.getBoolean("key_boolean", false);
        bw4.f(3, "AgentService", "getAppAuthorizationStatus# needShowGrantDialog = " + z);
        return agentService.d();
    }

    public void A(String str, Uri uri, Account account) {
        if (uri != null) {
            rdb rdb = new rdb(this);
            if (rdb.c(uri)) {
                JsonArray jsonArray = new JsonArray();
                while (true) {
                    if (rdb.b()) {
                        JsonObject d = rdb.d();
                        if (d == null) {
                            bw4.f(5, "AgentService", "processBackupResultFromServer error");
                            break;
                        }
                        jsonArray.add(d);
                        if (jsonArray.size() > 500) {
                            B(str, jsonArray);
                            jsonArray = new JsonArray();
                        }
                    } else {
                        break;
                    }
                }
                if (jsonArray.size() > 0) {
                    B(str, jsonArray);
                }
            }
            rdb.a();
        }
    }

    public abstract void B(String str, JsonArray jsonArray);

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0187  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.net.Uri C(java.lang.String r11, android.net.Uri r12, com.heytap.cloud.sdk.account.Account r13) {
        /*
        // Method dump skipped, instructions count: 430
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.cloud.sdk.AgentService.C(java.lang.String, android.net.Uri, com.heytap.cloud.sdk.account.Account):android.net.Uri");
    }

    public Bundle D(Bundle bundle, Account account) {
        Uri C;
        Uri C2;
        Uri C3;
        Uri C4;
        bw4.f(2, "AgentService", "processRecoveryDataFromServer(Bundle bundle, Account account) bundle = " + bundle.toString());
        if (gq1.d(this, bundle)) {
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("add_metadata_uri");
            if (!TextUtils.isEmpty(string) && (C4 = C("add", Uri.parse(string), account)) != null) {
                String c = nj5.c(this, C4);
                if (!TextUtils.isEmpty(c)) {
                    bundle2.putString("add_metadata_uri", C4.toString());
                    bundle2.putString("add_metadata_md5", c);
                }
            }
            String string2 = bundle.getString("update_metadata_uri");
            if (!TextUtils.isEmpty(string2) && (C3 = C(IndexProtocol.METHOD_UPDATE, Uri.parse(string2), account)) != null) {
                String c2 = nj5.c(this, C3);
                if (!TextUtils.isEmpty(c2)) {
                    bundle2.putString("update_metadata_uri", C3.toString());
                    bundle2.putString("update_metadata_md5", c2);
                }
            }
            String string3 = bundle.getString("delete_metadata_uri");
            if (!TextUtils.isEmpty(string3) && (C2 = C(IndexProtocol.METHOD_DELETE, Uri.parse(string3), account)) != null) {
                String c3 = nj5.c(this, C2);
                if (!TextUtils.isEmpty(c3)) {
                    bundle2.putString("delete_metadata_uri", C2.toString());
                    bundle2.putString("delete_metadata_md5", c3);
                }
            }
            String string4 = bundle.getString("syncdelete_metadata_uri");
            if (!TextUtils.isEmpty(string4) && (C = C("syncdelete", Uri.parse(string4), account)) != null) {
                String c4 = nj5.c(this, C);
                if (!TextUtils.isEmpty(c4)) {
                    bundle2.putString("syncdelete_metadata_uri", C.toString());
                    bundle2.putString("syncdelete_metadata_md5", c4);
                }
            }
            if (bundle2.isEmpty()) {
                return null;
            }
            return bundle2;
        }
        bw4.f(4, "AgentService", "processRecoveryDataFromServer checkDataMD5 failed");
        return null;
    }

    public abstract JsonArray E(String str, JsonArray jsonArray, Account account);

    public final void F(Bundle bundle) {
        bw4.f(2, "AgentService", "processSmallBinaryFilesDownloadResult bundle = " + bundle.toString());
        if (!bundle.isEmpty()) {
            if (!gq1.d(this, bundle)) {
                bw4.f(5, "AgentService", "processSmallBinaryFilesDownloadResult checkDataMD5 failed");
                return;
            }
            String string = bundle.getString("download_small_binary_file_uri");
            if (TextUtils.isEmpty(string)) {
                bw4.f(5, "AgentService", "processSmallBinaryFilesDownloadResult uriStr is empty");
                return;
            }
            Uri parse = Uri.parse(string);
            if (parse != null) {
                rdb rdb = new rdb(this);
                if (rdb.c(parse)) {
                    JsonArray jsonArray = new JsonArray();
                    while (rdb.b()) {
                        JsonObject d = rdb.d();
                        if (d != null) {
                            jsonArray.add(d);
                        }
                        if (jsonArray.size() > 500) {
                            jsonArray = new JsonArray();
                        }
                    }
                    jsonArray.size();
                }
                rdb.a();
            }
        }
    }

    public final void G(Bundle bundle) {
        bw4.f(2, "AgentService", "processSmallBinaryFilesUploadResult bundle = " + bundle.toString());
        if (!bundle.isEmpty()) {
            if (!gq1.d(this, bundle)) {
                bw4.f(5, "AgentService", "processSmallBinaryFilesUploadResult checkDataMD5 failed");
                return;
            }
            String string = bundle.getString("upload_small_binary_file_uri");
            if (TextUtils.isEmpty(string)) {
                bw4.f(5, "AgentService", "processSmallBinaryFilesUploadResult uriStr is empty");
                return;
            }
            Uri parse = Uri.parse(string);
            if (parse != null) {
                rdb rdb = new rdb(this);
                if (rdb.c(parse)) {
                    JsonArray jsonArray = new JsonArray();
                    while (rdb.b()) {
                        JsonObject d = rdb.d();
                        if (d != null) {
                            jsonArray.add(d);
                        }
                        if (jsonArray.size() > 500) {
                            jsonArray = new JsonArray();
                        }
                    }
                    jsonArray.size();
                }
                rdb.a();
            }
        }
    }

    public final void H(Messenger messenger, int i, Bundle bundle, int i2) {
        if (messenger == null) {
            bw4.f(5, "AgentService", "returnMsg messenger is null, cloud app send message must has some problem!");
            return;
        }
        Message obtain = Message.obtain(null, i, i2, 0);
        bundle.setClassLoader(getClassLoader());
        bundle.putInt("aaaaa", 1);
        obtain.setData(bundle);
        try {
            messenger.send(obtain);
        } catch (RemoteException e) {
            bw4.f(5, "AgentService", "returnMsg messenger.send get exception: " + e.getMessage());
        }
    }

    public abstract void b();

    public abstract Bundle c();

    public abstract boolean d();

    public abstract Bundle e();

    public abstract void f(String str);

    public abstract void g();

    public abstract void h();

    public abstract String i();

    public abstract void j();

    public abstract void k();

    public abstract Bundle l(Bundle bundle);

    public abstract void m();

    public void n() {
        this.f1498a = new a(this, getMainLooper(), new b(this, this.d.getLooper()), new b(this, this.b.getLooper()), new b(this, this.c.getLooper()));
    }

    public abstract int o();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!mnl.b(this)) {
            return null;
        }
        if (this.e == null) {
            bw4.e("AgentService", "onBind");
            this.e = this.f.getBinder();
        }
        return this.e;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (mnl.b(this)) {
            bw4.f(2, "AgentService", "onCreate");
            HandlerThread handlerThread = new HandlerThread("cloud_sync_file_thread");
            this.b = handlerThread;
            handlerThread.start();
            HandlerThread handlerThread2 = new HandlerThread("cloud_async_thread");
            this.d = handlerThread2;
            handlerThread2.start();
            HandlerThread handlerThread3 = new HandlerThread("cloud_sync_not_file_thread");
            this.c = handlerThread3;
            handlerThread3.start();
            n();
            if (this.f1498a != null) {
                this.f = new Messenger(this.f1498a);
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        if (mnl.b(this)) {
            bw4.e("AgentService", "onDestroy");
            HandlerThread handlerThread = this.b;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            HandlerThread handlerThread2 = this.d;
            if (handlerThread2 != null) {
                handlerThread2.quitSafely();
            }
            HandlerThread handlerThread3 = this.c;
            if (handlerThread3 != null) {
                handlerThread3.quitSafely();
            }
        }
    }

    public abstract boolean p();

    public abstract void q();

    public abstract void r();

    public abstract boolean s(String str);

    public abstract void t(String str);

    public abstract void u(Bundle bundle);

    public abstract void v(Bundle bundle);

    public abstract void w(Bundle bundle);

    public abstract void x(Bundle bundle);

    public abstract void y(boolean z);

    public void z(Bundle bundle, Account account) {
        bw4.f(2, "AgentService", "processBackupResultFromServer bundle = " + bundle.toString());
        if (gq1.d(this, bundle)) {
            String string = bundle.getString("add_metadata_uri");
            if (!TextUtils.isEmpty(string)) {
                A("add", Uri.parse(string), account);
            }
            String string2 = bundle.getString("update_metadata_uri");
            if (!TextUtils.isEmpty(string2)) {
                A(IndexProtocol.METHOD_UPDATE, Uri.parse(string2), account);
            }
            String string3 = bundle.getString("delete_metadata_uri");
            if (!TextUtils.isEmpty(string3)) {
                A(IndexProtocol.METHOD_DELETE, Uri.parse(string3), account);
            }
            String string4 = bundle.getString("syncdelete_metadata_uri");
            if (!TextUtils.isEmpty(string4)) {
                A("syncdelete", Uri.parse(string4), account);
                return;
            }
            return;
        }
        bw4.f(4, "AgentService", "processBackupResultFromServer checkDataMD5 failed");
    }
}
