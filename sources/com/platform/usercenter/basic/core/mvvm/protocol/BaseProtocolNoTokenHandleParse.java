package com.platform.usercenter.basic.core.mvvm.protocol;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.core.mvvm.AppExecutors;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.Objects;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolNoTokenHandleParse;
import com.platform.usercenter.tools.word.WordManager;

/* loaded from: classes4.dex */
public abstract class BaseProtocolNoTokenHandleParse<ResultType, ParseResultType> implements ProtocolCommand<ResultType> {
    private MutableLiveData<Resource<ResultType>> result = new MutableLiveData<>();
    private final AppExecutors appExecutors = AppExecutors.getInstance();

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$handle$0(Object obj, Object obj2) {
        if (obj != 0) {
            saveCallResult(obj);
        }
        postValue(Resource.success(obj2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$handle$1(CoreResponse coreResponse) {
        if (coreResponse.isSuccess()) {
            ResultType processResponse = processResponse(parseResponse(coreResponse));
            ParseResultType parseCoreResponse = parseCoreResponse(processResponse);
            if (!shouldSaveResult() || processResponse == null) {
                setValue(Resource.success(processResponse));
            } else {
                this.appExecutors.diskIO().execute(new Runnable(parseCoreResponse, processResponse) { // from class: com.oplus.aiunit.vision.nt1
                    public final /* synthetic */ Object b;
                    public final /* synthetic */ Object c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseProtocolNoTokenHandleParse.a(BaseProtocolNoTokenHandleParse.this, this.b, this.c);
                    }
                });
            }
        } else if (coreResponse.getError() != null) {
            setValue(Resource.error(coreResponse.getError().code, coreResponse.getError().message, coreResponse.getData()));
        } else {
            int code = coreResponse.getCode();
            setValue(Resource.error(code, WordManager.getInstance().getString(BaseApp.mContext, code, coreResponse.getMessage()), coreResponse.getData()));
        }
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
    public abstract LiveData<CoreResponse<ResultType>> createCall();

    @Override // com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand
    public void handle() {
        setValue(Resource.loading(null));
        createCall().observeForever(new Observer() { // from class: com.oplus.aiunit.vision.ot1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaseProtocolNoTokenHandleParse.b(BaseProtocolNoTokenHandleParse.this, (CoreResponse) obj);
            }
        });
    }

    public abstract ParseResultType parseCoreResponse(ResultType resulttype);

    public boolean shouldSaveResult() {
        return false;
    }

    public CoreResponse<ResultType> parseResponse(CoreResponse<ResultType> coreResponse) {
        return coreResponse;
    }

    @WorkerThread
    public void saveCallResult(@NonNull ParseResultType parseresulttype) {
    }
}
