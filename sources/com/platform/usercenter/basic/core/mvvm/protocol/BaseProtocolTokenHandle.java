package com.platform.usercenter.basic.core.mvvm.protocol;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.aic;
import com.oplus.aiunit.vision.y2h;
import com.oplus.aiunit.vision.zsg;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.core.mvvm.AppExecutors;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.Objects;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.tools.word.WordManager;

/* loaded from: classes4.dex */
public abstract class BaseProtocolTokenHandle<ResultType> implements ProtocolCommand<ResultType> {
    private MutableLiveData<Resource<ResultType>> result = new MutableLiveData<>();
    private final AppExecutors appExecutors = AppExecutors.getInstance();

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$handle$0(Object obj) {
        saveCallResult(obj);
        postValue(Resource.success(obj));
    }

    public /* synthetic */ void lambda$handle$1(CoreResponse coreResponse) {
        if (coreResponse.isSuccess()) {
            ResultType processResponse = processResponse(parseResponse(coreResponse));
            if (!shouldSaveResult() || processResponse == null) {
                setValue(Resource.success(processResponse));
            } else {
                this.appExecutors.diskIO().execute(new aic(5, this, processResponse));
            }
        } else if (coreResponse.getError() != null) {
            setValue(Resource.error(coreResponse.getError().code, coreResponse.getError().message, coreResponse.getData()));
        } else {
            int code = coreResponse.getCode();
            setValue(Resource.error(code, WordManager.getInstance().getString(BaseApp.mContext, code, coreResponse.getMessage()), coreResponse.getData()));
        }
    }

    public /* synthetic */ void lambda$handle$2(String str) {
        createCall(str).observeForever(new y2h(this, 1));
    }

    @UiThread
    private void postValue(Resource<ResultType> resource) {
        if (!Objects.equals(this.result.getValue(), resource)) {
            this.result.postValue(resource);
        }
    }

    private ResultType processResponse(CoreResponse<ResultType> coreResponse) {
        return coreResponse.getData();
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
    public abstract LiveData<CoreResponse<ResultType>> createCall(String str);

    @WorkerThread
    public abstract LiveData<String> getSecondaryToken();

    @Override // com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand
    public void handle() {
        setValue(Resource.loading(null));
        getSecondaryToken().observeForever(new zsg(this, 1));
    }

    public boolean shouldSaveResult() {
        return false;
    }

    public CoreResponse<ResultType> parseResponse(CoreResponse<ResultType> coreResponse) {
        return coreResponse;
    }

    @WorkerThread
    public void saveCallResult(@NonNull ResultType resulttype) {
    }
}
