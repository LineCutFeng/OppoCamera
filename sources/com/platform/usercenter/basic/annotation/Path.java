package com.platform.usercenter.basic.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Inherited
@Keep
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes4.dex */
public @interface Path {
    String path();
}
