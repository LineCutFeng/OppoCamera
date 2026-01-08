package com.heytap.nearx.cloudconfig.bean;

import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.anotation.Default;
import com.heytap.nearx.cloudconfig.anotation.Key;
import com.heytap.nearx.cloudconfig.anotation.QueryLike;
import com.heytap.nearx.cloudconfig.anotation.QueryMap;
import com.heytap.nearx.cloudconfig.anotation.QueryName;
import com.heytap.nearx.cloudconfig.proxy.ParameterHandler;
import com.heytap.nearx.cloudconfig.util.UtilsKt;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: MethodParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0011\u0012B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b\u0018\u00010\u0007X\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/MethodParams;", "", "moduleId", "", "method", "Ljava/lang/reflect/Method;", "parameterHandlers", "", "Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "(Ljava/lang/String;Ljava/lang/reflect/Method;[Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;)V", "getMethod$com_heytap_nearx_cloudconfig", "()Ljava/lang/reflect/Method;", "getModuleId$com_heytap_nearx_cloudconfig", "()Ljava/lang/String;", "getParameterHandlers$com_heytap_nearx_cloudconfig", "()[Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "[Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "Builder", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class MethodParams {
    public static final Companion Companion = new Companion(null);
    private final Method method;
    private final String moduleId;
    private final ParameterHandler<Object>[] parameterHandlers;

    /* compiled from: MethodParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J\u0014\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0002J5\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00112\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0002\u0010!J;\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00112\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010#\u001a\u00020\tH\u0002¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u001dH\u0002J\u0018\u0010'\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0004¢\u0006\u0004\n\u0002\u0010\nR\u001c\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\bX\u0004¢\u0006\u0004\n\u0002\u0010\fR \u0010\r\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e\u0018\u00010\bX\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\bX\u0004¢\u0006\u0004\n\u0002\u0010\u0012¨\u0006("}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/MethodParams$Builder;", "", "ccfit", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "method", "Ljava/lang/reflect/Method;", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Method;)V", "methodAnnotations", "", "", "[Ljava/lang/annotation/Annotation;", "parameterAnnotationsArray", "[[Ljava/lang/annotation/Annotation;", "parameterHandlers", "Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "[Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "parameterTypes", "Ljava/lang/reflect/Type;", "[Ljava/lang/reflect/Type;", "build", "Lcom/heytap/nearx/cloudconfig/bean/MethodParams;", "checkAnnotationParamenter", "", "p", "", "type", "parseMethodAnnotation", "Lkotlin/Pair;", "", "", "parseParameter", "parameterType", "annotations", "(ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "parseParameterAnnotation", "annotation", "(ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "parseParameterHandlerAnnotation", "nonull", "validateResolvableType", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Builder {
        private final CloudConfigCtrl ccfit;
        private final Method method;
        private final Annotation[] methodAnnotations;
        private final Annotation[][] parameterAnnotationsArray;
        private ParameterHandler<Object>[] parameterHandlers;
        private final Type[] parameterTypes;

        public Builder(CloudConfigCtrl cloudConfigCtrl, Method method) {
            Type[] typeArr;
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "ccfit");
            Intrinsics.checkParameterIsNotNull(method, "method");
            this.ccfit = cloudConfigCtrl;
            this.method = method;
            Annotation[] annotations = method.getAnnotations();
            Intrinsics.checkExpressionValueIsNotNull(annotations, "method.annotations");
            this.methodAnnotations = annotations;
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            Intrinsics.checkExpressionValueIsNotNull(parameterAnnotations, "method.parameterAnnotations");
            this.parameterAnnotationsArray = parameterAnnotations;
            try {
                typeArr = method.getGenericParameterTypes();
                Intrinsics.checkExpressionValueIsNotNull(typeArr, "method.genericParameterTypes");
            } catch (Exception unused) {
                typeArr = new Type[0];
            }
            this.parameterTypes = typeArr;
        }

        private final void checkAnnotationParamenter(int i, Type type) {
            validateResolvableType(i, type);
            Class<?> rawType = UtilsKt.getRawType(type);
            if (Map.class.isAssignableFrom(rawType)) {
                Type supertype = Util.getSupertype(type, rawType, Map.class);
                if (!(supertype instanceof ParameterizedType)) {
                    supertype = null;
                }
                ParameterizedType parameterizedType = (ParameterizedType) supertype;
                if (parameterizedType != null) {
                    Type parameterUpperBound = UtilsKt.getParameterUpperBound(0, parameterizedType);
                    if (!Intrinsics.areEqual(String.class, parameterUpperBound)) {
                        Method method = this.method;
                        throw UtilsKt.parameterError(method, i, "@QueryMap or @QueryLike keys must be of type String: " + parameterUpperBound, new Object[0]);
                    }
                    return;
                }
                throw UtilsKt.parameterError(this.method, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
            }
            throw UtilsKt.parameterError(this.method, i, "@QueryMap or @QueryLike parameter type must be Map.", new Object[0]);
        }

        private final Pair<String, Boolean> parseMethodAnnotation() {
            Annotation[] annotationArr = this.methodAnnotations;
            String str = "";
            boolean z = false;
            int i = -1;
            for (Annotation annotation : annotationArr) {
                if (annotation instanceof Key) {
                    if (!StringsKt.isBlank(str)) {
                        UtilsKt.methodError(this.method, "unsupport duplicate Key annotation", new Object[0]);
                    }
                    Key key = (Key) annotation;
                    str = key.configId();
                    z = key.nonull();
                    i = 0;
                }
            }
            if (StringsKt.isBlank(str)) {
                CloudConfigCtrl cloudConfigCtrl = this.ccfit;
                Class<?> declaringClass = this.method.getDeclaringClass();
                Intrinsics.checkExpressionValueIsNotNull(declaringClass, "method.declaringClass");
                str = cloudConfigCtrl.innerConfigInfo(declaringClass).getFirst();
            }
            if (!StringsKt.isBlank(str)) {
                ConfigTrace trace = this.ccfit.trace(str);
                if (i == -1) {
                    CloudConfigCtrl cloudConfigCtrl2 = this.ccfit;
                    Class<?> declaringClass2 = this.method.getDeclaringClass();
                    Intrinsics.checkExpressionValueIsNotNull(declaringClass2, "method.declaringClass");
                    i = cloudConfigCtrl2.innerConfigInfo(declaringClass2).getSecond().intValue();
                }
                if (trace.getConfigType() == 0) {
                    if (i > 0) {
                        trace.setConfigType(i);
                    } else {
                        trace.setConfigType(1);
                        this.ccfit.getLogger().k("MethodParams", "ConfigType类型未设置!....请检查Type类型参数设置! ", null, new Object[0]);
                    }
                } else if (trace.getConfigType() != i) {
                    this.ccfit.getLogger().k("MethodParams", "@Config注解设置Type与Trace中的type类型不一致.ConfigTrace configType：" + trace.getConfigType() + "  Config configType：" + i, null, new Object[0]);
                }
                return new Pair<>(str, Boolean.valueOf(z));
            }
            throw new IllegalArgumentException("Key method annotation is required.");
        }

        private final ParameterHandler<Object> parseParameter(int i, Type type, Annotation[] annotationArr) {
            boolean z;
            boolean z2 = true;
            if (annotationArr != null) {
                if (annotationArr.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    z2 = false;
                }
            }
            ParameterHandler<Object> parameterHandler = null;
            if (!z2) {
                for (Annotation annotation : annotationArr) {
                    ParameterHandler<Object> parseParameterAnnotation = parseParameterAnnotation(i, type, annotationArr, annotation);
                    if (parseParameterAnnotation != null) {
                        if (parameterHandler == null) {
                            parameterHandler = parseParameterAnnotation;
                        } else {
                            throw UtilsKt.parameterError(this.method, i, "Multiple annotations found, only one allowed.", new Object[0]);
                        }
                    }
                }
            }
            return parameterHandler;
        }

        private final ParameterHandler<Object> parseParameterAnnotation(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof Default) {
                validateResolvableType(i, type);
                return new ParameterHandler.DefaultValue(this.method, i);
            } else if (annotation instanceof QueryName) {
                validateResolvableType(i, type);
                return new ParameterHandler.QueryName(this.method, i, ((QueryName) annotation).fieldName());
            } else if (annotation instanceof QueryMap) {
                checkAnnotationParamenter(i, type);
                return new ParameterHandler.QueryMap(this.method, i);
            } else if (!(annotation instanceof QueryLike)) {
                return this.ccfit.parseParamsHandler$com_heytap_nearx_cloudconfig(this.method, i, type, annotationArr, annotation);
            } else {
                checkAnnotationParamenter(i, type);
                return new ParameterHandler.QueryLike(this.method, i);
            }
        }

        private final void parseParameterHandlerAnnotation(boolean z) {
            boolean z2;
            int length = this.parameterAnnotationsArray.length;
            this.parameterHandlers = new ParameterHandler[length];
            ParameterHandler<Object> parameterHandler = null;
            for (int i = 0; i < length; i++) {
                ParameterHandler<Object>[] parameterHandlerArr = this.parameterHandlers;
                if (parameterHandlerArr != null) {
                    Type[] typeArr = this.parameterTypes;
                    boolean z3 = true;
                    if (typeArr != null) {
                        if (typeArr.length == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            z3 = false;
                        }
                    }
                    if (!z3) {
                        ParameterHandler<Object> parseParameter = parseParameter(i, typeArr[i], this.parameterAnnotationsArray[i]);
                        parameterHandlerArr[i] = parseParameter;
                        if (parseParameter instanceof ParameterHandler.DefaultValue) {
                            if (parameterHandler != null) {
                                UtilsKt.methodError(this.method, "unspport duplicate default annotation", new Object[0]);
                            }
                            parameterHandler = parameterHandlerArr[i];
                        }
                    }
                }
            }
            if (z && parameterHandler == null) {
                UtilsKt.methodError(this.method, "you must annotate at least one param with @Default if you want a default value", new Object[0]);
            }
        }

        private final void validateResolvableType(int i, Type type) {
            if (UtilsKt.hasUnresolvableType(type)) {
                throw UtilsKt.parameterError(this.method, i, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        public final MethodParams build() {
            Pair<String, Boolean> parseMethodAnnotation = parseMethodAnnotation();
            parseParameterHandlerAnnotation(parseMethodAnnotation.component2().booleanValue());
            return new MethodParams(parseMethodAnnotation.component1(), this.method, this.parameterHandlers, null);
        }
    }

    /* compiled from: MethodParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/MethodParams$Companion;", "", "()V", "parseAnnotations", "Lcom/heytap/nearx/cloudconfig/bean/MethodParams;", "ccfit", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "method", "Ljava/lang/reflect/Method;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public final MethodParams parseAnnotations(CloudConfigCtrl cloudConfigCtrl, Method method) {
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "ccfit");
            Intrinsics.checkParameterIsNotNull(method, "method");
            return new Builder(cloudConfigCtrl, method).build();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private MethodParams(String str, Method method, ParameterHandler<Object>[] parameterHandlerArr) {
        this.moduleId = str;
        this.method = method;
        this.parameterHandlers = parameterHandlerArr;
    }

    public final Method getMethod$com_heytap_nearx_cloudconfig() {
        return this.method;
    }

    public final String getModuleId$com_heytap_nearx_cloudconfig() {
        return this.moduleId;
    }

    public final ParameterHandler<Object>[] getParameterHandlers$com_heytap_nearx_cloudconfig() {
        return this.parameterHandlers;
    }

    public /* synthetic */ MethodParams(String str, Method method, ParameterHandler[] parameterHandlerArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, method, parameterHandlerArr);
    }
}
