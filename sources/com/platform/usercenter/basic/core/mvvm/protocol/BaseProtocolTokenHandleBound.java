package com.platform.usercenter.basic.core.mvvm.protocol;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.jao;
import com.oplus.aiunit.vision.ls6;
import com.oplus.aiunit.vision.mv3;
import com.oplus.aiunit.vision.ns6;
import com.oplus.aiunit.vision.xv6;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.core.mvvm.AppExecutors;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.Objects;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleBound;
import com.platform.usercenter.tools.word.WordManager;

/* loaded from: classes4.dex */
public abstract class BaseProtocolTokenHandleBound<ResultType, RequestType> implements ProtocolCommand<ResultType> {
    private LiveData<ResultType> resultSource;
    private final MediatorLiveData<Resource<ResultType>> result = new MediatorLiveData<>();
    private final AppExecutors appExecutors = AppExecutors.getInstance();

    private void fetchData() {
        this.result.setValue(Resource.start(null));
        LiveData<ResultType> liveData = this.resultSource;
        if (liveData != null) {
            this.result.removeSource(liveData);
        }
        LiveData<ResultType> loadFromDb = loadFromDb();
        this.result.addSource(loadFromDb, new Observer(loadFromDb) { // from class: com.oplus.aiunit.vision.pt1
            public final /* synthetic */ LiveData b;

            {
                this.b = r2;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaseProtocolTokenHandleBound.this.lambda$fetchData$1(this.b, obj);
            }
        });
    }

    private void fetchFromNetwork(LiveData<ResultType> liveData) {
        getSecondaryToken().observeForever(new Observer(liveData) { // from class: com.oplus.aiunit.vision.rt1
            public final /* synthetic */ LiveData b;

            {
                this.b = r2;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaseProtocolTokenHandleBound.this.lambda$fetchFromNetwork$8(this.b, (String) obj);
            }
        });
    }

    public /* synthetic */ void lambda$fetchData$0(Object obj) {
        setValue(Resource.success(obj));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$fetchData$1(LiveData liveData, Object obj) {
        this.result.removeSource(liveData);
        if (shouldFetch(obj)) {
            fetchFromNetwork(liveData);
            return;
        }
        this.resultSource = liveData;
        this.result.addSource(liveData, new ns6(this, 1));
    }

    public /* synthetic */ void lambda$fetchFromNetwork$2(Object obj) {
        setValue(Resource.loading(obj));
    }

    public /* synthetic */ void lambda$fetchFromNetwork$3(Object obj) {
        setValue(Resource.success(obj));
    }

    public /* synthetic */ void lambda$fetchFromNetwork$4() {
        LiveData<ResultType> loadFromDb = loadFromDb();
        this.resultSource = loadFromDb;
        this.result.addSource(loadFromDb, new xv6(this, 1));
    }

    public /* synthetic */ void lambda$fetchFromNetwork$5(CoreResponse coreResponse) {
        saveCallResult(processResponse(coreResponse));
        this.appExecutors.mainThread().execute(new mv3(this, 8));
    }

    public /* synthetic */ void lambda$fetchFromNetwork$6(CoreResponse coreResponse, Object obj) {
        if (coreResponse.getError() != null) {
            setValue(Resource.error(coreResponse.getError().code, coreResponse.getError().message, null));
            return;
        }
        setValue(Resource.error(coreResponse.getCode(), WordManager.getInstance().getString(BaseApp.mContext, coreResponse.getCode(), coreResponse.getMessage()), null));
    }

    public /* synthetic */ void lambda$fetchFromNetwork$7(LiveData liveData, LiveData liveData2, CoreResponse coreResponse) {
        this.result.removeSource(liveData);
        this.result.removeSource(liveData2);
        if (coreResponse.getData() != null) {
            this.appExecutors.diskIO().execute(new jao(3, this, coreResponse));
            return;
        }
        onFetchFailed();
        this.resultSource = liveData2;
        this.result.addSource(liveData2, new Observer(coreResponse) { // from class: com.oplus.aiunit.vision.st1
            public final /* synthetic */ CoreResponse b;

            {
                this.b = r2;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaseProtocolTokenHandleBound.this.lambda$fetchFromNetwork$6(this.b, obj);
            }
        });
    }

    public /* synthetic */ void lambda$fetchFromNetwork$8(LiveData liveData, String str) {
        LiveData<CoreResponse<RequestType>> createCall = createCall(str);
        this.result.addSource(liveData, new ls6(this, 1));
        this.result.addSource(createCall, new Observer(createCall, liveData) { // from class: com.oplus.aiunit.vision.qt1
            public final /* synthetic */ LiveData b;
            public final /* synthetic */ LiveData c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaseProtocolTokenHandleBound.this.lambda$fetchFromNetwork$7(this.b, this.c, (CoreResponse) obj);
            }
        });
    }

    @MainThread
    private void setValue(Resource<ResultType> resource) {
        if (!Objects.equals(this.result.getValue(), resource)) {
            this.result.setValue(resource);
        }
    }

    @Override // com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand
    public LiveData<Resource<ResultType>> asLiveData() {
        return this.result;
    }

    @NonNull
    @MainThread
    public abstract LiveData<CoreResponse<RequestType>> createCall(String str);

    @WorkerThread
    public abstract LiveData<String> getSecondaryToken();

    @Override // com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand
    public void handle() {
        fetchData();
    }

    @NonNull
    @MainThread
    public abstract LiveData<ResultType> loadFromDb();

    @WorkerThread
    public RequestType processResponse(CoreResponse<RequestType> coreResponse) {
        return coreResponse.getData();
    }

    @WorkerThread
    public abstract void saveCallResult(@NonNull RequestType requesttype);

    @MainThread
    public abstract boolean shouldFetch(@Nullable ResultType resulttype);

    public void onFetchFailed() {
    }
}
