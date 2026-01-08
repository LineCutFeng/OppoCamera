package com.platform.usercenter.basic.core.mvvm.protocol;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.qng;
import com.oplus.aiunit.vision.v9;
import com.oplus.aiunit.vision.yv6;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.core.mvvm.AppExecutors;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.Objects;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.tools.word.WordManager;

/* loaded from: classes4.dex */
public abstract class BaseProtocolTokenHandleParse<ResultType, ParseResultType> implements ProtocolCommand<ParseResultType> {
    private MutableLiveData<Resource<ParseResultType>> result = new MutableLiveData<>();
    private final AppExecutors appExecutors = AppExecutors.getInstance();

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$handle$0(Object obj, Object obj2) {
        saveCallResult(obj);
        postValue(Resource.success(obj2));
    }

    public /* synthetic */ void lambda$handle$1(CoreResponse coreResponse) {
        if (coreResponse.isSuccess()) {
            ResultType processResponse = processResponse(parseResponse(coreResponse));
            ParseResultType parseCoreResponse = parseCoreResponse(processResponse);
            if (!shouldSaveResult() || processResponse == null) {
                setValue(Resource.success(parseCoreResponse));
            } else {
                this.appExecutors.diskIO().execute(new v9(1, this, processResponse, parseCoreResponse));
            }
        } else {
            ParseResultType parseCoreResponse2 = parseCoreResponse(processResponse(coreResponse));
            if (coreResponse.getError() != null) {
                setValue(Resource.error(coreResponse.getError().code, coreResponse.getError().message, parseCoreResponse2));
                return;
            }
            setValue(Resource.error(coreResponse.getCode(), WordManager.getInstance().getString(BaseApp.mContext, coreResponse.getCode(), coreResponse.getMessage()), parseCoreResponse2));
        }
    }

    public /* synthetic */ void lambda$handle$2(String str) {
        createCall(str).observeForever(new yv6(this, 1));
    }

    @UiThread
    private void postValue(Resource<ParseResultType> resource) {
        if (!Objects.equals(this.result.getValue(), resource)) {
            this.result.postValue(resource);
        }
    }

    private ResultType processResponse(CoreResponse<ResultType> coreResponse) {
        return coreResponse.getData();
    }

    @MainThread
    private void setValue(Resource<ParseResultType> resource) {
        if (!Objects.equals(this.result.getValue(), resource)) {
            this.result.setValue(resource);
        }
    }

    @Override // com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand
    public LiveData<Resource<ParseResultType>> asLiveData() {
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
        getSecondaryToken().observeForever(new qng(this, 2));
    }

    public abstract ParseResultType parseCoreResponse(ResultType resulttype);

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
