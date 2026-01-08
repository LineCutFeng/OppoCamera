package com.oplus.channel.client;

import android.content.Context;
import com.oplus.aiunit.vision.cc3;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.ClientDI;
import com.oplus.channel.client.utils.LogUtil;
import com.oplus.channel.client.utils.NamedThreadFactory;
import com.oplus.channel.client.utils.WorkHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$J\u001e\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020)J\u0016\u0010*\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\bJ\u0010\u0010+\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8FX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006,²\u0006\f\u0010#\u001a\u0004\u0018\u00010$X\u0002"}, d2 = {"Lcom/oplus/channel/client/ClientChannel;", "", "()V", "COUNTDOWN_TIME", "", "DEFAULT_THREAD_NUM", "", "TAG", "", "batchClientProxy", "Lcom/oplus/channel/client/IBatchClientProxy;", "getBatchClientProxy", "()Lcom/oplus/channel/client/IBatchClientProxy;", "batchClientProxy$delegate", "Lkotlin/Lazy;", "clientList", "", "Lcom/oplus/channel/client/ClientProxy;", "getClientList", "()Ljava/util/List;", "countDownLatch", "Ljava/util/concurrent/CountDownLatch;", "isInitialed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "userContext", "Lcom/oplus/channel/client/IClientUserContext;", "getUserContext$client_release", "()Lcom/oplus/channel/client/IClientUserContext;", "setUserContext$client_release", "(Lcom/oplus/channel/client/IClientUserContext;)V", Action.LIFE_CIRCLE_VALUE_DESTROY, "", "initClientChannel", "context", "Landroid/content/Context;", "executorService", "Ljava/util/concurrent/ExecutorService;", "initClientImpl", "serverAuthority", "clientName", "client", "Lcom/oplus/channel/client/IClient;", "releaseClientImpl", "setUserContext", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class ClientChannel {
    private static final long COUNTDOWN_TIME;
    private static final int DEFAULT_THREAD_NUM;
    private static final String TAG;
    private static volatile IClientUserContext userContext;
    public static final ClientChannel INSTANCE = new ClientChannel();
    private static final CountDownLatch countDownLatch = new CountDownLatch(1);
    private static final AtomicBoolean isInitialed = new AtomicBoolean(false);
    private static final List<ClientProxy> clientList = new ArrayList();
    private static final Lazy batchClientProxy$delegate = LazyKt.lazy(ClientChannel$batchClientProxy$2.f13263a);

    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Context> {

        /* renamed from: a */
        final /* synthetic */ Context f13261a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.f13261a = context;
        }

        /* renamed from: a */
        public final Context invoke() {
            return this.f13261a;
        }
    }

    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<ExecutorService> {

        /* renamed from: a */
        final /* synthetic */ ExecutorService f13262a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ExecutorService executorService) {
            super(0);
            this.f13262a = executorService;
        }

        /* renamed from: a */
        public final ExecutorService invoke() {
            return this.f13262a;
        }
    }

    private ClientChannel() {
    }

    /* renamed from: destroy$lambda-7 */
    private static final ExecutorService m69destroy$lambda7(Lazy<? extends ExecutorService> lazy) {
        return (ExecutorService) lazy.getValue();
    }

    public static /* synthetic */ void initClientChannel$default(ClientChannel clientChannel, Context context, ExecutorService executorService, int i, Object obj) {
        if ((i & 2) != 0) {
            executorService = Executors.newFixedThreadPool(1, new NamedThreadFactory(TAG));
            Intrinsics.checkNotNullExpressionValue(executorService, "newFixedThreadPool(\n    …eadFactory(TAG)\n        )");
        }
        clientChannel.initClientChannel(context, executorService);
    }

    /* renamed from: initClientChannel$lambda-0 */
    public static final void m70initClientChannel$lambda0(Context context) {
        Intrinsics.checkNotNullParameter(context, "$context");
        LogUtil.registerDebugContentObserver(context);
    }

    public final void destroy() {
        Lazy<?> lazy;
        LogUtil.i(TAG, Action.LIFE_CIRCLE_VALUE_DESTROY);
        if (isInitialed.compareAndSet(true, false)) {
            WorkHandler.Companion.getInstance().quitSafely();
            synchronized (clientList) {
                for (ClientProxy clientProxy : INSTANCE.getClientList()) {
                    clientProxy.destroy();
                }
                INSTANCE.getClientList().clear();
            }
            ClientDI clientDI = ClientDI.INSTANCE;
            if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) == null) {
                clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] are not injected");
                lazy = new Lazy<ExecutorService>() { // from class: com.oplus.channel.client.ClientChannel$destroy$$inlined$injectSingle$1
                    @Override // kotlin.Lazy
                    public ExecutorService getValue() {
                        return null;
                    }

                    @Override // kotlin.Lazy
                    public boolean isInitialized() {
                        return false;
                    }
                };
            } else {
                Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class));
                if (lazy2 != null) {
                    lazy = lazy2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
                }
            }
            ExecutorService r0 = m69destroy$lambda7(lazy);
            if (r0 != null) {
                r0.shutdown();
            }
            clientDI.destroy();
        }
    }

    public final IBatchClientProxy getBatchClientProxy() {
        return (IBatchClientProxy) batchClientProxy$delegate.getValue();
    }

    public final List<ClientProxy> getClientList() {
        return clientList;
    }

    public final IClientUserContext getUserContext$client_release() {
        return userContext;
    }

    public final void initClientChannel(Context context, ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        LogUtil.i(TAG, "initClientChannel by Context");
        if (isInitialed.compareAndSet(false, true)) {
            ClientDI clientDI = ClientDI.INSTANCE;
            a aVar = new a(context);
            if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class)) != null) {
                clientDI.onError("Object of the same class [" + ((Object) Reflection.getOrCreateKotlinClass(Context.class).getSimpleName()) + "] type are injected");
            } else {
                clientDI.getSingleInstanceMap().put(Reflection.getOrCreateKotlinClass(Context.class), LazyKt.lazy(new Function0<Context>(aVar) { // from class: com.oplus.channel.client.ClientChannel$initClientChannel$$inlined$single$1
                    final /* synthetic */ Function0 $provider;

                    {
                        this.$provider = r1;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function0
                    public final Context invoke() {
                        return this.$provider.invoke();
                    }
                }));
            }
            b bVar = new b(executorService);
            if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) != null) {
                clientDI.onError("Object of the same class [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] type are injected");
            } else {
                clientDI.getSingleInstanceMap().put(Reflection.getOrCreateKotlinClass(ExecutorService.class), LazyKt.lazy(new Function0<ExecutorService>(bVar) { // from class: com.oplus.channel.client.ClientChannel$initClientChannel$$inlined$single$2
                    final /* synthetic */ Function0 $provider;

                    {
                        this.$provider = r1;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.concurrent.ExecutorService] */
                    @Override // kotlin.jvm.functions.Function0
                    public final ExecutorService invoke() {
                        return this.$provider.invoke();
                    }
                }));
            }
            executorService.submit(new cc3(context, 0));
            countDownLatch.countDown();
            return;
        }
        LogUtil.i(TAG, "initClientChannel, other thread is executing this method.");
    }

    public final void initClientImpl(String str, String str2, IClient iClient) {
        Intrinsics.checkNotNullParameter(str, "serverAuthority");
        Intrinsics.checkNotNullParameter(str2, "clientName");
        Intrinsics.checkNotNullParameter(iClient, "client");
        countDownLatch.await(COUNTDOWN_TIME, TimeUnit.MILLISECONDS);
        synchronized (clientList) {
            LogUtil.i(TAG, "initClientImpl serverAuthority = [" + str + "], clientName = [" + str2 + "], client = [" + iClient + ']');
            INSTANCE.getClientList().add(new ClientProxy(str, str2, iClient));
        }
    }

    public final void releaseClientImpl(String str, String str2) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "serverAuthority");
        Intrinsics.checkNotNullParameter(str2, "clientName");
        synchronized (clientList) {
            LogUtil.i(TAG, "releaseClientImpl serverAuthority = " + str + " clientName = " + str2);
            Iterator<T> it = INSTANCE.getClientList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                ClientProxy clientProxy = (ClientProxy) obj;
                if (!Intrinsics.areEqual(clientProxy.getServerAuthority(), str) || !Intrinsics.areEqual(clientProxy.getClientName(), str2)) {
                    z = false;
                    continue;
                } else {
                    z = true;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            ClientProxy clientProxy2 = (ClientProxy) obj;
            if (clientProxy2 != null) {
                clientProxy2.destroy();
            }
            if (clientProxy2 != null) {
                INSTANCE.getClientList().remove(clientProxy2);
            }
        }
    }

    public final void setUserContext(IClientUserContext iClientUserContext) {
        userContext = iClientUserContext;
        LogUtil.i(TAG, Intrinsics.stringPlus("setUserContext.userContext=", iClientUserContext));
    }

    public final void setUserContext$client_release(IClientUserContext iClientUserContext) {
        userContext = iClientUserContext;
    }
}
