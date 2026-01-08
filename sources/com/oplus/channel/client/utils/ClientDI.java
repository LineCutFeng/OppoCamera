package com.oplus.channel.client.utils;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.channel.client.data.Action;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0011\u001a\u00020\u0012JK\u0010\u0013\u001a\u00020\u0012\"\u0006\b\u0000\u0010\u0014\u0018\u000125\b\b\u0010\u0015\u001a/\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00140\u0006j\b\u0012\u0004\u0012\u0002H\u0014`\u000bH\bø\u0001\u0000J,\u0010\u0016\u001a\u0004\u0018\u0001H\u0014\"\u0006\b\u0000\u0010\u0014\u0018\u00012\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0017\"\u00020\u0001H\b¢\u0006\u0002\u0010\u0018J\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00140\u000f\"\u0006\b\u0000\u0010\u0014\u0018\u0001H\bJ\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cJ$\u0010\u001d\u001a\u00020\u0012\"\u0006\b\u0000\u0010\u0014\u0018\u00012\u000e\b\b\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001eH\bø\u0001\u0000J\u0011\u0010\u001f\u001a\u00020\u0012\"\u0006\b\u0000\u0010\u0014\u0018\u0001H\bJ\u0011\u0010 \u001a\u00020\u0012\"\u0006\b\u0000\u0010\u0014\u0018\u0001H\bJ(\u0010!\u001a\u0002H\u0014\"\u0006\b\u0000\u0010\u0014\u0018\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\"\u001a\u00020#H\b¢\u0006\u0002\u0010$RH\u0010\u0003\u001a9\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012+\u0012)\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0002\b\u00030\u0006j\u0006\u0012\u0002\b\u0003`\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR%\u0010\u000e\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r\u0002\u0007\n\u0005\b20\u0001¨\u0006%"}, d2 = {"Lcom/oplus/channel/client/utils/ClientDI;", "", "()V", "factoryInstanceMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlin/reflect/KClass;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", Constants.MessagerConstants.ARGS_KEY, "Lcom/oplus/channel/client/utils/Factory;", "getFactoryInstanceMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "singleInstanceMap", "Lkotlin/Lazy;", "getSingleInstanceMap", Action.LIFE_CIRCLE_VALUE_DESTROY, "", "factory", ExifInterface.GPS_DIRECTION_TRUE, "provider", "injectFactory", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "injectSingle", "onError", "message", "", "single", "Lkotlin/Function0;", "unLoadFactory", "unLoadSingle", "params", "index", "", "(Ljava/util/List;I)Ljava/lang/Object;", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class ClientDI {
    public static final ClientDI INSTANCE = new ClientDI();
    private static final ConcurrentHashMap<KClass<?>, Lazy<?>> singleInstanceMap = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<KClass<?>, Function1<List<? extends Object>, ?>> factoryInstanceMap = new ConcurrentHashMap<>();

    private ClientDI() {
    }

    public final void destroy() {
        factoryInstanceMap.clear();
        singleInstanceMap.clear();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<? extends java.lang.Object>, ? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T> void factory(Function1<? super List<? extends Object>, ? extends T> function1) {
        Intrinsics.checkNotNullParameter(function1, "provider");
        ConcurrentHashMap<KClass<?>, Function1<List<? extends Object>, ?>> factoryInstanceMap2 = getFactoryInstanceMap();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        if (factoryInstanceMap2.get(Reflection.getOrCreateKotlinClass(Object.class)) != null) {
            StringBuilder sb = new StringBuilder("Factory of the same class [");
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            sb.append((Object) Reflection.getOrCreateKotlinClass(Object.class).getSimpleName());
            sb.append("] type are injected");
            onError(sb.toString());
            return;
        }
        ConcurrentHashMap<KClass<?>, Function1<List<? extends Object>, ?>> factoryInstanceMap3 = getFactoryInstanceMap();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        factoryInstanceMap3.put(Reflection.getOrCreateKotlinClass(Object.class), function1);
    }

    public final ConcurrentHashMap<KClass<?>, Function1<List<? extends Object>, ?>> getFactoryInstanceMap() {
        return factoryInstanceMap;
    }

    public final ConcurrentHashMap<KClass<?>, Lazy<?>> getSingleInstanceMap() {
        return singleInstanceMap;
    }

    public final /* synthetic */ <T> T injectFactory(Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
        ConcurrentHashMap<KClass<?>, Function1<List<? extends Object>, ?>> factoryInstanceMap2 = getFactoryInstanceMap();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        Function1<List<? extends Object>, ?> function1 = factoryInstanceMap2.get(Reflection.getOrCreateKotlinClass(Object.class));
        if (function1 == null) {
            StringBuilder sb = new StringBuilder("the factory of [");
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            sb.append((Object) Reflection.getOrCreateKotlinClass(Object.class).getSimpleName());
            sb.append("] are not injected");
            onError(sb.toString());
            return null;
        }
        T t = (T) function1.invoke(CollectionsKt.listOf(objArr));
        Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
        return t;
    }

    public final /* synthetic */ <T> Lazy<T> injectSingle() {
        ConcurrentHashMap<KClass<?>, Lazy<?>> singleInstanceMap2 = getSingleInstanceMap();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        if (singleInstanceMap2.get(Reflection.getOrCreateKotlinClass(Object.class)) == null) {
            StringBuilder sb = new StringBuilder("the class of [");
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            sb.append((Object) Reflection.getOrCreateKotlinClass(Object.class).getSimpleName());
            sb.append("] are not injected");
            onError(sb.toString());
            Intrinsics.needClassReification();
            return new Lazy<T>() { // from class: com.oplus.channel.client.utils.ClientDI$injectSingle$1
                @Override // kotlin.Lazy
                public T getValue() {
                    return null;
                }

                @Override // kotlin.Lazy
                public boolean isInitialized() {
                    return false;
                }
            };
        }
        ConcurrentHashMap<KClass<?>, Lazy<?>> singleInstanceMap3 = getSingleInstanceMap();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        Lazy<?> lazy = singleInstanceMap3.get(Reflection.getOrCreateKotlinClass(Object.class));
        if (lazy != null) {
            return (Lazy<T>) lazy;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
    }

    public final void onError(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        if (!UtilsKt.isAppDebugChannelClient()) {
            LogUtil.e("ClientDI", Intrinsics.stringPlus("onError, ", str));
            return;
        }
        throw new IllegalStateException(str);
    }

    public final /* synthetic */ <T> T params(List<? extends Object> list, int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        T t = (T) list.get(i);
        Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
        return t;
    }

    public final /* synthetic */ <T> void single(Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter(function0, "provider");
        ConcurrentHashMap<KClass<?>, Lazy<?>> singleInstanceMap2 = getSingleInstanceMap();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        if (singleInstanceMap2.get(Reflection.getOrCreateKotlinClass(Object.class)) != null) {
            StringBuilder sb = new StringBuilder("Object of the same class [");
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            sb.append((Object) Reflection.getOrCreateKotlinClass(Object.class).getSimpleName());
            sb.append("] type are injected");
            onError(sb.toString());
            return;
        }
        ConcurrentHashMap<KClass<?>, Lazy<?>> singleInstanceMap3 = getSingleInstanceMap();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        KClass<?> orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.needClassReification();
        singleInstanceMap3.put(orCreateKotlinClass, LazyKt.lazy(new Function0<T>(function0) { // from class: com.oplus.channel.client.utils.ClientDI$single$1
            final /* synthetic */ Function0<T> $provider;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function0<? extends T> */
            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$provider = r1;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final T invoke() {
                return this.$provider.invoke();
            }
        }));
    }

    public final /* synthetic */ <T> void unLoadFactory() {
        ConcurrentHashMap<KClass<?>, Function1<List<? extends Object>, ?>> factoryInstanceMap2 = getFactoryInstanceMap();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        factoryInstanceMap2.remove(Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final /* synthetic */ <T> void unLoadSingle() {
        ConcurrentHashMap<KClass<?>, Lazy<?>> singleInstanceMap2 = getSingleInstanceMap();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        singleInstanceMap2.remove(Reflection.getOrCreateKotlinClass(Object.class));
    }
}
