package com.heytap.nearx.cloudconfig.impl;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.nearx.cloudconfig.AreaHostServiceKt;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.annotation.CountryCode;
import com.heytap.nearx.cloudconfig.anotation.AnnotationParser;
import com.heytap.nearx.cloudconfig.proxy.ParameterHandler;
import com.heytap.nearx.cloudconfig.util.UtilsKt;
import com.oplus.aiunit.vision.j0c;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CountryCodeHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0017*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0017B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/CountryCodeHandler;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "cloudConfigCtrl", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "method", "Ljava/lang/reflect/Method;", "p", "", "methodName", "", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Method;ILjava/lang/String;)V", AreaHostServiceKt.COUNTRY_CODE, "getCountryCode", "()Ljava/lang/String;", "countryCode$delegate", "Lkotlin/Lazy;", "apply", "", "params", "Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", "value", "(Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;Ljava/lang/Object;)V", "Companion", "cloudconfig-area_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class CountryCodeHandler<T> extends ParameterHandler<T> {
    public static final Companion Companion = new Companion(null);
    private static final AnnotationParser DEFAULT_PARSER = new AnnotationParser() { // from class: com.heytap.nearx.cloudconfig.impl.CountryCodeHandler$Companion$DEFAULT_PARSER$1
        @Override // com.heytap.nearx.cloudconfig.anotation.AnnotationParser
        public boolean isSupport(Annotation annotation) {
            Intrinsics.checkParameterIsNotNull(annotation, "annotation");
            return annotation instanceof CountryCode;
        }

        @Override // com.heytap.nearx.cloudconfig.anotation.AnnotationParser
        public <T> ParameterHandler<T> parseParamAnnotationHandler(CloudConfigCtrl cloudConfigCtrl, Method method, int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
            Intrinsics.checkParameterIsNotNull(method, "method");
            Intrinsics.checkParameterIsNotNull(type, "type");
            Intrinsics.checkParameterIsNotNull(annotationArr, "annotations");
            Intrinsics.checkParameterIsNotNull(annotation, "annotation");
            if (UtilsKt.hasUnresolvableType(type)) {
                throw UtilsKt.parameterError(method, i, "Parameter type must not include a type variable or wildcard: %s", type);
            } else if (annotation instanceof CountryCode) {
                return new CountryCodeHandler(cloudConfigCtrl, method, i, ((CountryCode) annotation).fieldName());
            } else {
                throw UtilsKt.parameterError(method, i, "Parameter <areaHost> must not be null or empty", type);
            }
        }
    };
    public static Object countryCode;
    private final CloudConfigCtrl cloudConfigCtrl;
    private final Lazy countryCode$delegate = LazyKt.lazy(new Function0<String>(this) { // from class: com.heytap.nearx.cloudconfig.impl.CountryCodeHandler$countryCode$2
        final /* synthetic */ CountryCodeHandler this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String regionCode = this.this$0.cloudConfigCtrl.regionCode();
            return regionCode.length() == 0 ? CountryCodeHandler.Companion.getCountryCode(this.this$0.cloudConfigCtrl.getContext(), this.this$0.cloudConfigCtrl.getLogger()) : regionCode;
        }
    });
    private final Method method;
    private final String methodName;
    private final int p;

    /* compiled from: CountryCodeHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007R\"\u0010\b\u001a\u00020\u00018\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\u0007\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/CountryCodeHandler$Companion;", "", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/j0c;", "logger", "", "getCountryCode", AreaHostServiceKt.COUNTRY_CODE, "Ljava/lang/Object;", "()Ljava/lang/Object;", "setCountryCode", "(Ljava/lang/Object;)V", "Lcom/heytap/nearx/cloudconfig/anotation/AnnotationParser;", "DEFAULT_PARSER", "Lcom/heytap/nearx/cloudconfig/anotation/AnnotationParser;", "getDEFAULT_PARSER", "()Lcom/heytap/nearx/cloudconfig/anotation/AnnotationParser;", "<init>", "()V", "cloudconfig-area_release"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ String getCountryCode$default(Companion companion, Context context, j0c j0c, int i, Object obj) {
            if ((i & 2) != 0) {
                j0c = null;
            }
            return companion.getCountryCode(context, j0c);
        }

        public final Object getCountryCode() {
            Object obj = CountryCodeHandler.countryCode;
            if (obj == null) {
                Intrinsics.throwUninitializedPropertyAccessException(AreaHostServiceKt.COUNTRY_CODE);
            }
            return obj;
        }

        public final AnnotationParser getDEFAULT_PARSER() {
            return CountryCodeHandler.DEFAULT_PARSER;
        }

        public final void setCountryCode(Object obj) {
            Intrinsics.checkParameterIsNotNull(obj, "<set-?>");
            CountryCodeHandler.countryCode = obj;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(26:2|(4:106|3|(1:5)(1:6)|(2:(1:9)|10))|(2:108|17)|(22:22|(2:(1:26)|27)|100|34|(1:36)(1:37)|(2:(1:40)|41)|102|48|(13:53|(2:(1:57)|58)|104|65|(8:70|(2:(1:74)|75)|110|82|(3:87|(2:(1:91)|92)|99)|88|(0)|99)|71|(0)|110|82|(4:84|87|(0)|99)|88|(0)|99)|54|(0)|104|65|(9:67|70|(0)|110|82|(0)|88|(0)|99)|71|(0)|110|82|(0)|88|(0)|99)|23|(0)|100|34|(0)(0)|(0)|102|48|(14:50|53|(0)|104|65|(0)|71|(0)|110|82|(0)|88|(0)|99)|54|(0)|104|65|(0)|71|(0)|110|82|(0)|88|(0)|99) */
        /* JADX WARNING: Can't wrap try/catch for region: R(30:2|106|3|(1:5)(1:6)|(2:(1:9)|10)|108|17|(22:22|(2:(1:26)|27)|100|34|(1:36)(1:37)|(2:(1:40)|41)|102|48|(13:53|(2:(1:57)|58)|104|65|(8:70|(2:(1:74)|75)|110|82|(3:87|(2:(1:91)|92)|99)|88|(0)|99)|71|(0)|110|82|(4:84|87|(0)|99)|88|(0)|99)|54|(0)|104|65|(9:67|70|(0)|110|82|(0)|88|(0)|99)|71|(0)|110|82|(0)|88|(0)|99)|23|(0)|100|34|(0)(0)|(0)|102|48|(14:50|53|(0)|104|65|(0)|71|(0)|110|82|(0)|88|(0)|99)|54|(0)|104|65|(0)|71|(0)|110|82|(0)|88|(0)|99) */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x00bf, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c0, code lost:
            if (r18 != null) goto L_0x00c2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x00c2, code lost:
            r3 = r0.getMessage();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c6, code lost:
            if (r3 == null) goto L_0x00c9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c9, code lost:
            r3 = r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x00ca, code lost:
            com.oplus.aiunit.vision.j0c.d(r18, com.heytap.nearx.cloudconfig.DynamicAreaHost.TAG, r3, r0, 8);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:59:0x00fe, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:60:0x00ff, code lost:
            if (r18 != null) goto L_0x0101;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:61:0x0101, code lost:
            r3 = r0.getMessage();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:62:0x0105, code lost:
            if (r3 == null) goto L_0x0108;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:63:0x0108, code lost:
            r3 = r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:64:0x0109, code lost:
            com.oplus.aiunit.vision.j0c.d(r18, com.heytap.nearx.cloudconfig.DynamicAreaHost.TAG, r3, r0, 8);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x0139, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:77:0x013a, code lost:
            if (r18 != null) goto L_0x013c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:78:0x013c, code lost:
            r3 = r0.getMessage();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:79:0x0140, code lost:
            if (r3 != null) goto L_0x0142;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:80:0x0142, code lost:
            r6 = r3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:81:0x0143, code lost:
            com.oplus.aiunit.vision.j0c.d(r18, com.heytap.nearx.cloudconfig.DynamicAreaHost.TAG, r6, r0, 8);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:93:0x0185, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:94:0x0186, code lost:
            if (r18 != null) goto L_0x0188;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:95:0x0188, code lost:
            r3 = r0.getMessage();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:96:0x018c, code lost:
            if (r3 == null) goto L_0x018f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:97:0x018f, code lost:
            r3 = "getSettingRegionError";
         */
        /* JADX WARNING: Code restructure failed: missing block: B:98:0x0191, code lost:
            com.oplus.aiunit.vision.j0c.d(r18, com.heytap.nearx.cloudconfig.DynamicAreaHost.TAG, r3, r0, 8);
         */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0071  */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x00a3  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00a5  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00a8  */
        /* JADX WARNING: Removed duplicated region for block: B:56:0x00e7  */
        /* JADX WARNING: Removed duplicated region for block: B:67:0x0116 A[Catch: Exception -> 0x0139, TryCatch #2 {Exception -> 0x0139, blocks: (B:65:0x010c, B:67:0x0116, B:74:0x0124), top: B:104:0x010c }] */
        /* JADX WARNING: Removed duplicated region for block: B:73:0x0122  */
        /* JADX WARNING: Removed duplicated region for block: B:84:0x0160 A[Catch: Exception -> 0x0185, TryCatch #5 {Exception -> 0x0185, blocks: (B:82:0x0146, B:84:0x0160, B:91:0x016e), top: B:110:0x0146 }] */
        /* JADX WARNING: Removed duplicated region for block: B:90:0x016c  */
        @kotlin.jvm.JvmStatic
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String getCountryCode(android.content.Context r17, com.oplus.aiunit.vision.j0c r18) {
            /*
            // Method dump skipped, instructions count: 405
            */
            throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.impl.CountryCodeHandler.Companion.getCountryCode(android.content.Context, com.oplus.aiunit.vision.j0c):java.lang.String");
        }
    }

    public CountryCodeHandler(CloudConfigCtrl cloudConfigCtrl, Method method, int i, String str) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(str, "methodName");
        this.cloudConfigCtrl = cloudConfigCtrl;
        this.method = method;
        this.p = i;
        this.methodName = str;
    }

    private final String getCountryCode() {
        return (String) this.countryCode$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0059  */
    @Override // com.heytap.nearx.cloudconfig.proxy.ParameterHandler
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void apply(com.heytap.nearx.cloudconfig.bean.EntityQueryParams r3, T r4) {
        /*
            r2 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0)
            if (r4 == 0) goto L_0x001c
            java.lang.String r0 = r4.toString()
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0013
            r0 = 1
            goto L_0x0014
        L_0x0013:
            r0 = 0
        L_0x0014:
            if (r0 == 0) goto L_0x0017
            goto L_0x001c
        L_0x0017:
            java.lang.String r4 = r4.toString()
            goto L_0x0020
        L_0x001c:
            java.lang.String r4 = r2.getCountryCode()
        L_0x0020:
            if (r4 == 0) goto L_0x0059
            java.lang.String r4 = r4.toUpperCase()
            java.lang.String r0 = "(this as java.lang.String).toUpperCase()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r0)
            java.lang.String r0 = "OC"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L_0x0035
            java.lang.String r4 = "CN"
        L_0x0035:
            java.util.Map r0 = r3.getQueryLike()
            java.lang.String r2 = r2.methodName
            kotlin.Pair r2 = kotlin.TuplesKt.to(r2, r4)
            java.lang.Object r1 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r0.put(r1, r2)
            java.lang.String r2 = "countryCode"
            r3.extParam(r2, r4)
            java.lang.String r2 = "areaHost"
            java.lang.String r4 = r3.getConfigCode()
            r3.extParam(r2, r4)
            return
        L_0x0059:
            kotlin.TypeCastException r2 = new kotlin.TypeCastException
            java.lang.String r3 = "null cannot be cast to non-null type java.lang.String"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.impl.CountryCodeHandler.apply(com.heytap.nearx.cloudconfig.bean.EntityQueryParams, java.lang.Object):void");
    }

    @JvmStatic
    public static final String getCountryCode(Context context, j0c j0c) {
        return Companion.getCountryCode(context, j0c);
    }
}
