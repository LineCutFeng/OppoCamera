package com.platform.usercenter.basic.core.mvvm;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.platform.usercenter.basic.core.mvvm.ApiResponse;
import com.platform.usercenter.basic.core.mvvm.BaseApiResponse;

/* loaded from: classes4.dex */
public abstract class BaseApiResponse<ResultType> {
    private MutableLiveData<CoreResponse<ResultType>> resultSource = new MutableLiveData<>();

    @MainThread
    public BaseApiResponse() {
        createCall().observeForever(new Observer() { // from class: com.oplus.aiunit.vision.en1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaseApiResponse.this.lambda$new$0((ApiResponse) obj);
            }
        });
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ApiResponse apiResponse) {
        int i;
        String str;
        CoreResponse<ResultType> coreResponse = (CoreResponse) apiResponse.getBody();
        boolean z = false;
        if (coreResponse == null) {
            int code = apiResponse.getCode();
            str = apiResponse.getErrorMessage();
            i = code;
        } else if (coreResponse.isSuccess()) {
            setValue(coreResponse);
            i = -1000;
            str = "";
            z = true;
        } else if (coreResponse.getError() != null) {
            i = coreResponse.getError().code;
            str = coreResponse.getError().message;
        } else {
            i = coreResponse.code;
            str = coreResponse.message;
        }
        if (!z) {
            setValue(CoreResponse.error(i, str));
        }
    }

    @MainThread
    private void setValue(CoreResponse<ResultType> coreResponse) {
        if (!Objects.equals(this.resultSource.getValue(), coreResponse)) {
            this.resultSource.setValue(coreResponse);
        }
    }

    public LiveData<CoreResponse<ResultType>> asLiveData() {
        return this.resultSource;
    }

    @NonNull
    @MainThread
    public abstract LiveData<ApiResponse<CoreResponse<ResultType>>> createCall();
}
