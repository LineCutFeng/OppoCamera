package com.platform.usercenter.basic.core.mvvm.calladapter;

import androidx.lifecycle.LiveData;
import com.oplus.aiunit.vision.u4j;
import com.oplus.aiunit.vision.yv2;
import com.platform.usercenter.basic.core.mvvm.ApiResponse;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes4.dex */
public class LiveDataCallAdapterFactory extends yv2.a {
    private LiveDataCallAdapterFactory() {
    }

    public static LiveDataCallAdapterFactory create() {
        return new LiveDataCallAdapterFactory();
    }

    @Override // com.oplus.aiunit.vision.yv2.a
    public yv2<?, ?> get(Type type, Annotation[] annotationArr, u4j u4j) {
        if (yv2.a.getRawType(type) != LiveData.class) {
            return null;
        }
        Type parameterUpperBound = yv2.a.getParameterUpperBound(0, (ParameterizedType) type);
        if (yv2.a.getRawType(parameterUpperBound) != ApiResponse.class) {
            throw new IllegalArgumentException("type must be a resource");
        } else if (parameterUpperBound instanceof ParameterizedType) {
            return new LiveDataCallAdapter(yv2.a.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound));
        } else {
            throw new IllegalArgumentException("resource must be parameterized");
        }
    }
}
