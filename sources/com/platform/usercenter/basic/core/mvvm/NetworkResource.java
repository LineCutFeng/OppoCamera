package com.platform.usercenter.basic.core.mvvm;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.jzg;
import com.oplus.aiunit.vision.s1c;
import com.platform.usercenter.basic.core.mvvm.ApiResponse;
import com.platform.usercenter.basic.core.mvvm.NetworkResource;

/* loaded from: classes4.dex */
public abstract class NetworkResource<ResultType> {
    private final MediatorLiveData<Resource<ResultType>> result = new MediatorLiveData<>();
    private MutableLiveData<ResultType> resultSource = new MutableLiveData<>();
    private final AppExecutors appExecutors = AppExecutors.getInstance();

    @MainThread
    public NetworkResource() {
        fetchData();
    }

    private void fetchFromNetwork() {
        LiveData<ApiResponse<ResultType>> createCall = createCall();
        this.result.addSource(createCall, new Observer(createCall) { // from class: com.oplus.aiunit.vision.yid
            public final /* synthetic */ LiveData b;

            {
                this.b = r2;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NetworkResource.this.lambda$fetchFromNetwork$3(this.b, (ApiResponse) obj);
            }
        });
    }

    public /* synthetic */ void lambda$fetchFromNetwork$0(Object obj) {
        setValue(Resource.success(obj));
    }

    public /* synthetic */ void lambda$fetchFromNetwork$1(ApiResponse apiResponse, Object obj) {
        setValue(Resource.error(apiResponse.getCode(), apiResponse.getErrorMessage(), obj));
    }

    public /* synthetic */ void lambda$fetchFromNetwork$2(ApiResponse apiResponse) {
        if (apiResponse.isSuccessful()) {
            this.resultSource.setValue(processResponse(apiResponse));
            this.result.addSource(this.resultSource, new jzg(this, 2));
            return;
        }
        this.result.addSource(this.resultSource, new Observer(apiResponse) { // from class: com.oplus.aiunit.vision.xid
            public final /* synthetic */ ApiResponse b;

            {
                this.b = r2;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NetworkResource.this.lambda$fetchFromNetwork$1(this.b, obj);
            }
        });
    }

    public /* synthetic */ void lambda$fetchFromNetwork$3(LiveData liveData, ApiResponse apiResponse) {
        this.result.removeSource(liveData);
        this.appExecutors.mainThread().execute(new s1c(3, this, apiResponse));
    }

    @WorkerThread
    private ResultType processResponse(ApiResponse<ResultType> apiResponse) {
        return apiResponse.getBody();
    }

    @MainThread
    private void setValue(Resource<ResultType> resource) {
        if (!Objects.equals(this.result.getValue(), resource)) {
            this.result.setValue(resource);
        }
    }

    public LiveData<Resource<ResultType>> asLiveData() {
        return this.result;
    }

    @NonNull
    @MainThread
    public abstract LiveData<ApiResponse<ResultType>> createCall();

    public void fetchData() {
        this.result.setValue(Resource.loading(null));
        this.result.removeSource(this.resultSource);
        fetchFromNetwork();
    }
}
