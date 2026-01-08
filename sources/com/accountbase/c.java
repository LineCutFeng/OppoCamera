package com.accountbase;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.platform.usercenter.basic.core.mvvm.AppExecutors;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.Objects;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand;

/* compiled from: SdkBaseProtocolTokenHandleBound.java */
/* loaded from: classes.dex */
public abstract class c<ResultType, RequestType> implements ProtocolCommand<ResultType> {

    /* renamed from: a  reason: collision with root package name */
    private final AppExecutors f409a = AppExecutors.getInstance();
    private final MediatorLiveData<Resource<ResultType>> b = new MediatorLiveData<>();
    private LiveData<ResultType> c;

    /* compiled from: SdkBaseProtocolTokenHandleBound.java */
    /* loaded from: classes.dex */
    public class a implements Observer<ResultType> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LiveData f410a;

        /* compiled from: SdkBaseProtocolTokenHandleBound.java */
        /* renamed from: com.accountbase.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0004a implements Observer<ResultType> {
            public C0004a() {
            }

            @Override // androidx.lifecycle.Observer
            public void onChanged(ResultType resulttype) {
                c.this.a(Resource.error(Integer.parseInt(StatusCodeUtil.SUCCESS_CODE_READ_CACHE), StatusCodeUtil.matchResultMsg(StatusCodeUtil.SUCCESS_CODE_READ_CACHE), resulttype));
            }
        }

        public a(LiveData liveData) {
            this.f410a = liveData;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(ResultType resulttype) {
            c.this.b.removeSource(this.f410a);
            if (c.this.b((c) resulttype)) {
                c.this.a(this.f410a);
                return;
            }
            c.this.c = this.f410a;
            c.this.b.addSource(this.f410a, new C0004a());
        }
    }

    /* compiled from: SdkBaseProtocolTokenHandleBound.java */
    /* loaded from: classes.dex */
    public class b implements Observer<ResultType> {
        public b() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(ResultType resulttype) {
            c.this.a(Resource.loading(resulttype));
        }
    }

    /* compiled from: SdkBaseProtocolTokenHandleBound.java */
    /* renamed from: com.accountbase.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0005c implements Observer<CoreResponse<RequestType>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LiveData f413a;
        final /* synthetic */ LiveData b;

        /* compiled from: SdkBaseProtocolTokenHandleBound.java */
        /* renamed from: com.accountbase.c$c$a */
        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CoreResponse f414a;

            /* compiled from: SdkBaseProtocolTokenHandleBound.java */
            /* renamed from: com.accountbase.c$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public class RunnableC0006a implements Runnable {

                /* compiled from: SdkBaseProtocolTokenHandleBound.java */
                /* renamed from: com.accountbase.c$c$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes.dex */
                public class C0007a implements Observer<ResultType> {
                    public C0007a() {
                    }

                    @Override // androidx.lifecycle.Observer
                    public void onChanged(ResultType resulttype) {
                        c.this.a(Resource.success(resulttype));
                    }
                }

                public RunnableC0006a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    c cVar = c.this;
                    cVar.c = cVar.c();
                    c.this.b.addSource(c.this.c, new C0007a());
                }
            }

            public a(CoreResponse coreResponse) {
                this.f414a = coreResponse;
            }

            /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: com.accountbase.c */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                c cVar = c.this;
                cVar.a((c) cVar.a((CoreResponse<Object>) this.f414a));
                c.this.f409a.mainThread().execute(new RunnableC0006a());
            }
        }

        /* compiled from: SdkBaseProtocolTokenHandleBound.java */
        /* renamed from: com.accountbase.c$c$b */
        /* loaded from: classes.dex */
        public class b implements Observer<ResultType> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CoreResponse f417a;

            public b(CoreResponse coreResponse) {
                this.f417a = coreResponse;
            }

            @Override // androidx.lifecycle.Observer
            public void onChanged(ResultType resulttype) {
                if (this.f417a.getError() != null) {
                    c.this.a(Resource.error(this.f417a.getError().code, this.f417a.getError().message, resulttype));
                } else {
                    c.this.a(Resource.error(this.f417a.getCode(), this.f417a.message, resulttype));
                }
            }
        }

        public C0005c(LiveData liveData, LiveData liveData2) {
            this.f413a = liveData;
            this.b = liveData2;
        }

        /* renamed from: a */
        public void onChanged(CoreResponse<RequestType> coreResponse) {
            c.this.b.removeSource(this.f413a);
            c.this.b.removeSource(this.b);
            if (coreResponse.getData() != null) {
                c.this.f409a.diskIO().execute(new a(coreResponse));
                return;
            }
            c.this.d();
            c.this.c = this.b;
            c.this.b.addSource(c.this.c, new b(coreResponse));
        }
    }

    @NonNull
    @MainThread
    public abstract LiveData<CoreResponse<RequestType>> a(String str);

    @WorkerThread
    public abstract void a(@NonNull RequestType requesttype);

    @Override // com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand
    public LiveData<Resource<ResultType>> asLiveData() {
        return this.b;
    }

    @WorkerThread
    public abstract String b();

    @MainThread
    public abstract boolean b(@Nullable ResultType resulttype);

    @NonNull
    @MainThread
    public abstract LiveData<ResultType> c();

    @Override // com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand
    public void handle() {
        a((Resource) Resource.loading(null));
        a();
    }

    private void a() {
        LiveData<ResultType> liveData = this.c;
        if (liveData != null) {
            this.b.removeSource(liveData);
        }
        LiveData<ResultType> c = c();
        this.b.addSource(c, new a(c));
    }

    /* access modifiers changed from: private */
    @MainThread
    public void a(Resource<ResultType> resource) {
        if (!Objects.equals(this.b.getValue(), resource)) {
            this.b.setValue(resource);
        }
    }

    /* access modifiers changed from: private */
    public void a(LiveData<ResultType> liveData) {
        LiveData<CoreResponse<RequestType>> a2 = a(b());
        this.b.addSource(liveData, new b());
        this.b.addSource(a2, new C0005c(a2, liveData));
    }

    @WorkerThread
    public RequestType a(CoreResponse<RequestType> coreResponse) {
        return coreResponse.getData();
    }

    public void d() {
    }
}
