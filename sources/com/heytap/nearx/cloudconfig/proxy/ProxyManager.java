package com.heytap.nearx.cloudconfig.proxy;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.Env;
import com.heytap.nearx.cloudconfig.anotation.AnnotationParser;
import com.heytap.nearx.cloudconfig.api.ConfigParser;
import com.heytap.nearx.cloudconfig.api.FileService;
import com.heytap.nearx.cloudconfig.api.IConfigParserRegister;
import com.heytap.nearx.cloudconfig.impl.FileServiceImpl;
import com.heytap.nearx.cloudconfig.util.UtilsKt;
import com.oplus.aiunit.vision.j0c;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProxyManager.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b>\u0010?J\u0014\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J9\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u0019\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u001a\u0010\u0017\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\b0\u0016\"\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ$\u0010\u001b\u001a\u00020\u00182\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fJ \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u001c2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016JI\u0010&\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010%\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00162\u0006\u0010$\u001a\u00020\"¢\u0006\u0004\b&\u0010'J\u000e\u0010*\u001a\u00020\u00182\u0006\u0010)\u001a\u00020(J\u0006\u0010+\u001a\u00020\u0018R&\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00050,8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020(008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R$\u00103\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0004\u0012\u00020\u00010,8\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u0010/R0\u00104\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u001c0,8\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u0010/R\u001b\u0010:\u001a\u0002058@X\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010<\u001a\u00020;8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/heytap/nearx/cloudconfig/proxy/ProxyManager;", "Lcom/heytap/nearx/cloudconfig/api/ConfigParser;", "Lcom/heytap/nearx/cloudconfig/api/IConfigParserRegister;", "Ljava/lang/reflect/Method;", "method", "Lcom/heytap/nearx/cloudconfig/proxy/ServiceMethod;", "loadServiceMethod", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", NotificationCompat.CATEGORY_SERVICE, "", "configId", "", "configType", "newProxy$com_heytap_nearx_cloudconfig", "(Ljava/lang/Class;Ljava/lang/String;I)Ljava/lang/Object;", "newProxy", "configParser", "Lcom/heytap/nearx/cloudconfig/Env;", "apiEnv", "Lcom/oplus/aiunit/vision/j0c;", "logger", "", "clazz", "", "registerConfigParser", "(Lcom/heytap/nearx/cloudconfig/api/ConfigParser;Lcom/heytap/nearx/cloudconfig/Env;Lcom/oplus/aiunit/vision/j0c;[Ljava/lang/Class;)V", "registerConfigInfo", "Lkotlin/Pair;", "configInfo", "H", "p", "Ljava/lang/reflect/Type;", "type", "", "annotations", "annotation", "Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "parseParamsHandler", "(Ljava/lang/reflect/Method;ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "Lcom/heytap/nearx/cloudconfig/anotation/AnnotationParser;", "annotationParser", "registerAnnotationParser", IndexProtocol.METHOD_CLEAR, "Ljava/util/concurrent/ConcurrentHashMap;", "", "serviceMethodCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "parameterAnnotationHandlers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "configParserMap", "configServiceCache", "Lcom/heytap/nearx/cloudconfig/impl/FileServiceImpl;", "fileService$delegate", "Lkotlin/Lazy;", "getFileService$com_heytap_nearx_cloudconfig", "()Lcom/heytap/nearx/cloudconfig/impl/FileServiceImpl;", "fileService", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class ProxyManager implements ConfigParser, IConfigParserRegister {
    private final CloudConfigCtrl cloudConfigCtrl;
    private final ConcurrentHashMap<Method, ServiceMethod<Object>> serviceMethodCache = new ConcurrentHashMap<>();
    private final CopyOnWriteArrayList<AnnotationParser> parameterAnnotationHandlers = new CopyOnWriteArrayList<>();
    private final ConcurrentHashMap<Class<?>, ConfigParser> configParserMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Class<?>, Pair<String, Integer>> configServiceCache = new ConcurrentHashMap<>();
    private final Lazy fileService$delegate = LazyKt.lazy(new Function0<FileServiceImpl>(this) { // from class: com.heytap.nearx.cloudconfig.proxy.ProxyManager$fileService$2
        final /* synthetic */ ProxyManager this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final FileServiceImpl invoke() {
            return new FileServiceImpl(this.this$0.cloudConfigCtrl, this.this$0.cloudConfigCtrl.getLogger());
        }
    });

    public ProxyManager(CloudConfigCtrl cloudConfigCtrl) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
        this.cloudConfigCtrl = cloudConfigCtrl;
    }

    /* access modifiers changed from: private */
    public final synchronized ServiceMethod<?> loadServiceMethod(Method method) {
        ServiceMethod<?> serviceMethod;
        serviceMethod = this.serviceMethodCache.get(method);
        if (serviceMethod == null) {
            serviceMethod = ServiceMethod.Companion.parseAnnotations(this.cloudConfigCtrl, method);
            this.serviceMethodCache.put(method, serviceMethod);
        }
        return serviceMethod;
    }

    public static /* synthetic */ Object newProxy$com_heytap_nearx_cloudconfig$default(ProxyManager proxyManager, Class cls, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            i = 1;
        }
        return proxyManager.newProxy$com_heytap_nearx_cloudconfig(cls, str, i);
    }

    public static /* synthetic */ void registerConfigInfo$default(ProxyManager proxyManager, Class cls, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        proxyManager.registerConfigInfo(cls, str, i);
    }

    public final void clear() {
        this.serviceMethodCache.clear();
        this.parameterAnnotationHandlers.clear();
        this.configParserMap.clear();
    }

    @Override // com.heytap.nearx.cloudconfig.api.ConfigParser
    public Pair<String, Integer> configInfo(Class<?> cls) {
        Intrinsics.checkParameterIsNotNull(cls, NotificationCompat.CATEGORY_SERVICE);
        if (this.configServiceCache.containsKey(cls)) {
            Pair<String, Integer> pair = this.configServiceCache.get(cls);
            if (pair == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(pair, "configServiceCache[service]!!");
            return pair;
        }
        ConfigParser configParser = this.configParserMap.get(cls);
        if (configParser == null) {
            configParser = ConfigParser.Companion.getDEFAULT();
        }
        Pair<String, Integer> configInfo = configParser.configInfo(cls);
        this.configServiceCache.put(cls, configInfo);
        return configInfo;
    }

    public final FileServiceImpl getFileService$com_heytap_nearx_cloudconfig() {
        return (FileServiceImpl) this.fileService$delegate.getValue();
    }

    public final <T> T newProxy$com_heytap_nearx_cloudconfig(Class<T> cls, String str, int i) {
        Intrinsics.checkParameterIsNotNull(cls, NotificationCompat.CATEGORY_SERVICE);
        UtilsKt.validateServiceInterface(cls);
        if (FileService.class.isAssignableFrom(cls)) {
            return (T) getFileService$com_heytap_nearx_cloudconfig();
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler(this, str) { // from class: com.heytap.nearx.cloudconfig.proxy.ProxyManager$newProxy$1
            final /* synthetic */ String $configId;
            private final Object[] emptyArgs = new Object[0];
            final /* synthetic */ ProxyManager this$0;

            {
                this.this$0 = r1;
                this.$configId = r2;
            }

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                Intrinsics.checkParameterIsNotNull(obj, "proxy");
                Intrinsics.checkParameterIsNotNull(method, "method");
                if (Intrinsics.areEqual(method.getDeclaringClass(), Object.class)) {
                    if (objArr == null) {
                        Intrinsics.throwNpe();
                    }
                    return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
                }
                ServiceMethod serviceMethod = this.this$0.loadServiceMethod(method);
                String str2 = this.$configId;
                if (objArr != null || (objArr = this.emptyArgs) != null) {
                    return serviceMethod.invoke$com_heytap_nearx_cloudconfig(str2, objArr);
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.Any>");
            }
        });
    }

    public final <H> ParameterHandler<H> parseParamsHandler(Method method, int i, Type type, Annotation[] annotationArr, Annotation annotation) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(annotationArr, "annotations");
        Intrinsics.checkParameterIsNotNull(annotation, "annotation");
        Iterator<T> it = this.parameterAnnotationHandlers.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AnnotationParser) obj).isSupport(annotation)) {
                break;
            }
        }
        AnnotationParser annotationParser = (AnnotationParser) obj;
        if (annotationParser != null) {
            return annotationParser.parseParamAnnotationHandler(this.cloudConfigCtrl, method, i, type, annotationArr, annotation);
        }
        return null;
    }

    public final void registerAnnotationParser(AnnotationParser annotationParser) {
        Intrinsics.checkParameterIsNotNull(annotationParser, "annotationParser");
        if (!this.parameterAnnotationHandlers.contains(annotationParser)) {
            this.parameterAnnotationHandlers.add(annotationParser);
        }
    }

    public final void registerConfigInfo(Class<?> cls, String str, int i) {
        Intrinsics.checkParameterIsNotNull(cls, NotificationCompat.CATEGORY_SERVICE);
        Intrinsics.checkParameterIsNotNull(str, "configId");
        if (!this.configServiceCache.containsKey(cls)) {
            this.configServiceCache.put(cls, new Pair<>(str, Integer.valueOf(i)));
            return;
        }
        j0c logger = this.cloudConfigCtrl.getLogger();
        logger.k("ProxyManager", "you have already registered " + cls + ", " + this.configServiceCache.get(cls), null, new Object[0]);
    }

    @Override // com.heytap.nearx.cloudconfig.api.IConfigParserRegister
    public void registerConfigParser(ConfigParser configParser, Env env, j0c j0c, Class<?>... clsArr) {
        ConfigParser configParser2;
        boolean z;
        Intrinsics.checkParameterIsNotNull(env, "apiEnv");
        Intrinsics.checkParameterIsNotNull(j0c, "logger");
        Intrinsics.checkParameterIsNotNull(clsArr, "clazz");
        if (configParser != null) {
            for (Class<?> cls : clsArr) {
                String first = configParser.configInfo(cls).getFirst();
                if (first == null || first.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    UtilsKt.configError("custom configParser " + cls.getName() + " configCode must not be null or empty !!!", env, j0c);
                }
            }
        }
        ArrayList<Class<?>> arrayList = new ArrayList();
        for (Class<?> cls2 : clsArr) {
            if (!this.configParserMap.containsKey(cls2)) {
                arrayList.add(cls2);
            }
        }
        for (Class<?> cls3 : arrayList) {
            ConcurrentHashMap<Class<?>, ConfigParser> concurrentHashMap = this.configParserMap;
            if (configParser != null) {
                configParser2 = configParser;
            } else {
                configParser2 = ConfigParser.Companion.getDEFAULT();
            }
            concurrentHashMap.put(cls3, configParser2);
        }
    }
}
