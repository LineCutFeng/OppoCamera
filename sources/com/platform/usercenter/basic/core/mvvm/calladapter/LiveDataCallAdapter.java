package com.platform.usercenter.basic.core.mvvm.calladapter;

import androidx.lifecycle.LiveData;
import com.oplus.aiunit.vision.ax2;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.xv2;
import com.oplus.aiunit.vision.yv2;
import com.platform.usercenter.basic.core.mvvm.ApiResponse;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class LiveDataCallAdapter<R> implements yv2<R, LiveData<ApiResponse<R>>> {
    private final Type responseType;

    public LiveDataCallAdapter(Type type) {
        this.responseType = type;
    }

    @Override // com.oplus.aiunit.vision.yv2
    public Type responseType() {
        return this.responseType;
    }

    @Override // com.oplus.aiunit.vision.yv2
    public LiveData<ApiResponse<R>> adapt(final xv2<R> xv2) {
        return new LiveData<ApiResponse<R>>() { // from class: com.platform.usercenter.basic.core.mvvm.calladapter.LiveDataCallAdapter.1
            final AtomicBoolean started = new AtomicBoolean(false);

            @Override // androidx.lifecycle.LiveData
            public void onActive() {
                super.onActive();
                if (this.started.compareAndSet(false, true)) {
                    xv2.W7(new ax2<R>() { // from class: com.platform.usercenter.basic.core.mvvm.calladapter.LiveDataCallAdapter.1.1
                        @Override // com.oplus.aiunit.vision.ax2
                        public void onFailure(xv2<R> xv22, Throwable th) {
                            AnonymousClass1.this.postValue(new ApiResponse(xv22, th));
                        }

                        @Override // com.oplus.aiunit.vision.ax2
                        public void onResponse(xv2<R> xv22, nyi<R> nyi) {
                            AnonymousClass1.this.postValue(new ApiResponse(xv22, nyi));
                        }
                    });
                }
            }
        };
    }
}
