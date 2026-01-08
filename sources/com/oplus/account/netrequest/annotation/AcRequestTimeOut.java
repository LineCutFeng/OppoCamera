package com.oplus.account.netrequest.annotation;

import androidx.annotation.Keep;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Keep
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes6.dex */
public @interface AcRequestTimeOut {
    int connectTimeOut() default 10000;

    int readTimeOut() default 10000;

    int writeTimeOut() default 10000;
}
