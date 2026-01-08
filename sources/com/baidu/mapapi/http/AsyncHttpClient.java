package com.baidu.mapapi.http;

import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class AsyncHttpClient {

    /* renamed from: a  reason: collision with root package name */
    private int f594a = 10000;
    private int b = 10000;
    private ExecutorService c = Executors.newCachedThreadPool();

    /* loaded from: classes.dex */
    public class a extends b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ HttpClient.ProtoResultCallback f595a;
        final /* synthetic */ String b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(HttpClient.ProtoResultCallback protoResultCallback, String str) {
            super(null);
            this.f595a = protoResultCallback;
            this.b = str;
        }

        @Override // com.baidu.mapapi.http.AsyncHttpClient.b
        public void a() {
            HttpClient httpClient = new HttpClient("GET", this.f595a);
            httpClient.setMaxTimeOut(AsyncHttpClient.this.f594a);
            httpClient.setReadTimeOut(AsyncHttpClient.this.b);
            httpClient.request(this.b);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b implements Runnable {
        private b() {
        }

        public abstract void a();

        @Override // java.lang.Runnable
        public void run() {
            a();
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public void get(String str, HttpClient.ProtoResultCallback protoResultCallback) {
        if (str != null) {
            this.c.submit(new a(protoResultCallback, str));
            return;
        }
        throw new IllegalArgumentException("URI cannot be null");
    }

    public boolean isAuthorized() {
        int permissionCheck = PermissionCheck.permissionCheck();
        if (permissionCheck == 0 || permissionCheck == 602 || permissionCheck == 601) {
            return true;
        }
        return false;
    }
}
