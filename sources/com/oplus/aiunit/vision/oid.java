package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.oplus.aiunit.vision.u4j;
import com.platform.account.net.app.AppConfig;
import com.platform.account.net.app.AppEnv;
import com.platform.account.net.netrequest.interceptor.CloudLoggingInterceptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* compiled from: NetworkModule.java */
/* loaded from: classes4.dex */
public final class oid {

    /* renamed from: a  reason: collision with root package name */
    public final String f8070a;
    public final LinkedList<Interceptor> b;
    public final q4a c;
    public u4j d;
    public OkHttpClient e;
    public AtomicInteger f = null;
    public final ArrayList g;

    /* compiled from: NetworkModule.java */
    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f8071a;
        public q4a c;
        public final LinkedList<Interceptor> b = new LinkedList<>();
        public final ArrayList d = new ArrayList();

        public a(String str) {
            this.f8071a = str;
        }
    }

    /* compiled from: NetworkModule.java */
    /* loaded from: classes4.dex */
    public interface b {
    }

    public oid(a aVar) {
        this.f8070a = aVar.f8071a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.g = aVar.d;
    }

    public final u4j a() {
        LinkedList<Interceptor> linkedList;
        if (this.d == null) {
            Gson create = new GsonBuilder().create();
            u4j.b bVar = new u4j.b();
            if (create != null) {
                bVar.b(new mg9(create));
                bVar.c(this.f8070a);
                if (this.e == null) {
                    OkHttpClient.Builder builder = new OkHttpClient.Builder();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    builder.connectTimeout(5, timeUnit).readTimeout(30, timeUnit).writeTimeout(30, timeUnit);
                    if (this.f == null) {
                        this.f = new AtomicInteger(0);
                    }
                    ArrayList arrayList = this.g;
                    Iterator it = arrayList.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        linkedList = this.b;
                        if (!hasNext) {
                            break;
                        }
                        ((b) it.next()).getClass();
                        ArrayList arrayList2 = new ArrayList();
                        linkedList.addAll(this.f.getAndAdd(arrayList2.size()), arrayList2);
                    }
                    int andIncrement = this.f.getAndIncrement();
                    q4a q4a = this.c;
                    linkedList.add(andIncrement, new nu9(m21.f7015a, q4a == null ? new yu1() : q4a));
                    linkedList.add(this.f.getAndIncrement(), new wf3());
                    linkedList.add(this.f.getAndIncrement(), new gq3());
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((b) it2.next()).getClass();
                        ArrayList arrayList3 = new ArrayList();
                        linkedList.addAll(this.f.getAndAdd(arrayList3.size()), arrayList3);
                    }
                    int andIncrement2 = this.f.getAndIncrement();
                    CloudLoggingInterceptor cloudLoggingInterceptor = new CloudLoggingInterceptor(new df1());
                    AppConfig appConfig = m21.b;
                    if (appConfig == null || appConfig.getAppEnv() == AppEnv.RELEASE) {
                        cloudLoggingInterceptor.d(CloudLoggingInterceptor.Level.BASIC);
                    } else {
                        cloudLoggingInterceptor.d(CloudLoggingInterceptor.Level.BODY);
                    }
                    linkedList.add(andIncrement2, cloudLoggingInterceptor);
                    linkedList.add(this.f.getAndIncrement(), new koj(q4a));
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        ((b) it3.next()).getClass();
                        ArrayList arrayList4 = new ArrayList();
                        linkedList.addAll(this.f.getAndAdd(arrayList4.size()), arrayList4);
                    }
                    if (!linkedList.isEmpty()) {
                        Iterator<Interceptor> it4 = linkedList.iterator();
                        while (it4.hasNext()) {
                            builder.addInterceptor(it4.next());
                        }
                    }
                    this.e = builder.build();
                }
                bVar.e(this.e);
                this.d = bVar.d();
            } else {
                throw new NullPointerException("gson == null");
            }
        }
        return this.d;
    }
}
