package com.heytap.cloudkit.libcommon.netrequest.annotation;

import androidx.annotation.Keep;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.TYPE})
@Keep
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes6.dex */
public @interface CloudRetry {
    int maxRetryCount() default 1;

    long retryInterval() default 3000;

    String[] retryTypes();
}
