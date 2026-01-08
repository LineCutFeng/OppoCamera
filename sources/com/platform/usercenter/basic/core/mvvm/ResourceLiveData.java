package com.platform.usercenter.basic.core.mvvm;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import com.oplus.aiunit.vision.bjg;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class ResourceLiveData<ReturnType> extends LiveData<Resource<ReturnType>> {
    private final LiveData<Resource<ReturnType>> mCall;
    private final ProtocolHelper mHelper;
    private boolean mIsCancel;
    private final String mKey;
    private final AtomicBoolean started = new AtomicBoolean(false);

    public ResourceLiveData(ProtocolHelper protocolHelper, String str, LiveData<Resource<ReturnType>> liveData) {
        this.mHelper = protocolHelper;
        this.mKey = str;
        this.mCall = liveData;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onActive$0(Resource resource) {
        if (this.mIsCancel) {
            setValue(Resource.cancel(null));
            this.mHelper.remove(this.mKey);
            return;
        }
        if (Resource.isSuccessed(resource.status) || Resource.isError(resource.status)) {
            this.mHelper.remove(this.mKey);
        }
        setValue(resource);
    }

    public void cancel() {
        this.mIsCancel = true;
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        super.onActive();
        if (this.started.compareAndSet(false, true)) {
            this.mCall.observeForever(new bjg(this, 2));
        }
    }

    @Override // androidx.lifecycle.LiveData
    @Nullable
    public Resource<ReturnType> getValue() {
        return (Resource) super.getValue();
    }
}
