package com.oplus.cardwidget.serviceLayer;

import android.content.Context;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.dco;
import com.oplus.aiunit.vision.dm2;
import com.oplus.aiunit.vision.fq1;
import com.oplus.aiunit.vision.oco;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.wbo;
import com.oplus.aiunit.vision.ybo;
import com.oplus.aiunit.vision.zbo;
import com.oplus.cardwidget.dataLayer.repo.ICardLayout;
import com.oplus.cardwidget.interfaceLayer.DataConvertHelperKt;
import com.oplus.cardwidget.util.Logger;
import com.oplus.channel.client.ClientChannel;
import com.oplus.channel.client.ClientProxy;
import com.oplus.channel.client.IClient;
import com.oplus.channel.client.utils.ClientDI;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 A2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001AB\u0005¢\u0006\u0002\u0010\u0004J&\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020(H\u0002J\b\u0010*\u001a\u00020(H\u0002J=\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&2!\u0010-\u001a\u001d\u0012\u0013\u0012\u00110&¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020(0.H\u0016J\u0016\u00102\u001a\u00020(2\f\u00103\u001a\b\u0012\u0004\u0012\u00020 04H\u0016J\r\u00105\u001a\u00020(H\u0000¢\u0006\u0002\b6J=\u00107\u001a\u00020(2\u0006\u0010,\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&2!\u0010-\u001a\u001d\u0012\u0013\u0012\u00110&¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020(0.H\u0016J\u0010\u00108\u001a\u00020(2\u0006\u00109\u001a\u00020&H\u0016J3\u0010:\u001a\u00020(2\u0006\u00109\u001a\u00020&2!\u0010-\u001a\u001d\u0012\u0013\u0012\u00110&¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020(0.H\u0016J\u0010\u0010;\u001a\u00020(2\u0006\u0010,\u001a\u00020 H\u0016J.\u0010<\u001a\u00020(\"\u0004\b\u0000\u0010=*\u0002H=2\u0017\u0010>\u001a\u0013\u0012\u0004\u0012\u0002H=\u0012\u0004\u0012\u00020(0.¢\u0006\u0002\b?¢\u0006\u0002\u0010@R#\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R#\u0010\u0018\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0019\u0010\tR\u000e\u0010\u001b\u001a\u00020\u001cXD¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/oplus/cardwidget/serviceLayer/BaseInterfaceLayerProvider;", "Lcom/oplus/cardwidget/serviceLayer/BaseCardStrategyProvider;", "Lcom/oplus/channel/client/IClient;", "Lcom/oplus/cardwidget/dataLayer/repo/ICardLayout;", "()V", "cardDataTask", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getCardDataTask", "()Ljava/util/concurrent/ExecutorService;", "cardDataTask$delegate", "Lkotlin/Lazy;", "clientFacade", "Lcom/oplus/cardwidget/interfaceLayer/IClientFacade;", "Lcom/oplus/cardwidget/domain/event/data/CardStateEvent;", "eventAggregate", "Lcom/oplus/cardwidget/domain/aggregate/CardStateEventAggregate;", "getEventAggregate", "()Lcom/oplus/cardwidget/domain/aggregate/CardStateEventAggregate;", "eventAggregate$delegate", "hasInit", "Ljava/util/concurrent/atomic/AtomicBoolean;", "latch", "Ljava/util/concurrent/CountDownLatch;", "mainCardTask", "getMainCardTask", "mainCardTask$delegate", "maxWaitTime", "", NotificationCompat.CATEGORY_CALL, "Landroid/os/Bundle;", "method", "", BusinessConstants.PARAM_ARG, "extras", "getRequestActionIdentify", "Lcom/oplus/channel/client/ClientProxy$ActionIdentify;", "params", "", "initialCardSubscriber", "", "initialClientChannel", "initialFacade", "observe", "observeResStr", Constants.METHOD_CALLBACK, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "observeData", "observes", "ids", "", "onInitial", "onInitial$com_oplus_card_widget_cardwidget", "replaceObserve", SearchProtocol.ARG_REQUEST, "requestData", "requestOnce", "unObserve", "runOnCardThread", ExifInterface.GPS_DIRECTION_TRUE, "run", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Companion", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public abstract class BaseInterfaceLayerProvider extends BaseCardStrategyProvider implements IClient, ICardLayout {
    public static final a Companion = new a();
    private static final String SERVICE_AUTHORITY;
    private static final String TAG;
    private oco<ybo> clientFacade;
    private final long maxWaitTime = 1;
    private final Lazy eventAggregate$delegate = LazyKt.lazy(c.f13252a);
    private final Lazy mainCardTask$delegate = LazyKt.lazy(e.f13254a);
    private final Lazy cardDataTask$delegate = LazyKt.lazy(b.f13251a);
    private AtomicBoolean hasInit = new AtomicBoolean(false);
    private CountDownLatch latch = new CountDownLatch(1);

    /* loaded from: classes7.dex */
    public static final class a {
    }

    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<ExecutorService> {

        /* renamed from: a */
        public static final b f13251a = new b();

        public b() {
            super(0);
        }

        /* renamed from: a */
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    }

    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<wbo> {

        /* renamed from: a */
        public static final c f13252a = new c();

        public c() {
            super(0);
        }

        /* renamed from: a */
        public final wbo invoke() {
            return new wbo();
        }
    }

    /* loaded from: classes7.dex */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: a */
        final /* synthetic */ BaseInterfaceLayerProvider f13253a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseInterfaceLayerProvider baseInterfaceLayerProvider) {
            super(0);
            this.f13253a = baseInterfaceLayerProvider;
        }

        /* renamed from: a */
        public final Unit invoke() {
            oco oco = this.f13253a.clientFacade;
            if (oco == null) {
                return null;
            }
            Intrinsics.checkNotNullParameter(oco, "iClient");
            new bbo();
            zbo zbo = new zbo();
            Intrinsics.checkNotNullParameter(oco, "iClient");
            Logger.INSTANCE.d("Update.CardUpdateProcessor", Intrinsics.stringPlus("listener state callback: ", oco));
            zbo.f12927a.add(oco);
            bbo.b(zbo);
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes7.dex */
    public static final class e extends Lambda implements Function0<ExecutorService> {

        /* renamed from: a */
        public static final e f13254a = new e();

        public e() {
            super(0);
        }

        /* renamed from: a */
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    }

    /* loaded from: classes7.dex */
    public static final class f extends Lambda implements Function1<ybo, Unit> {

        /* renamed from: a */
        final /* synthetic */ BaseInterfaceLayerProvider f13255a;

        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function1<BaseInterfaceLayerProvider, Unit> {

            /* renamed from: a */
            final /* synthetic */ ybo f13256a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ybo ybo) {
                super(1);
                this.f13256a = ybo;
            }

            public final void a(BaseInterfaceLayerProvider baseInterfaceLayerProvider) {
                Intrinsics.checkNotNullParameter(baseInterfaceLayerProvider, "$this$runOnCardThread");
                wbo eventAggregate = baseInterfaceLayerProvider.getEventAggregate();
                if (eventAggregate != null) {
                    eventAggregate.a(this.f13256a);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseInterfaceLayerProvider baseInterfaceLayerProvider) {
                a(baseInterfaceLayerProvider);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BaseInterfaceLayerProvider baseInterfaceLayerProvider) {
            super(1);
            this.f13255a = baseInterfaceLayerProvider;
        }

        public final void a(ybo ybo) {
            Intrinsics.checkNotNullParameter(ybo, "it");
            BaseInterfaceLayerProvider baseInterfaceLayerProvider = this.f13255a;
            baseInterfaceLayerProvider.runOnCardThread(baseInterfaceLayerProvider, new a(ybo));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ybo ybo) {
            a(ybo);
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes7.dex */
    public static final class g extends Lambda implements Function1<ybo, Unit> {

        /* renamed from: a */
        final /* synthetic */ BaseInterfaceLayerProvider f13257a;

        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function1<BaseInterfaceLayerProvider, Unit> {

            /* renamed from: a */
            final /* synthetic */ ybo f13258a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ybo ybo) {
                super(1);
                this.f13258a = ybo;
            }

            public final void a(BaseInterfaceLayerProvider baseInterfaceLayerProvider) {
                Intrinsics.checkNotNullParameter(baseInterfaceLayerProvider, "$this$runOnCardThread");
                baseInterfaceLayerProvider.getEventAggregate().a(this.f13258a);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseInterfaceLayerProvider baseInterfaceLayerProvider) {
                a(baseInterfaceLayerProvider);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(BaseInterfaceLayerProvider baseInterfaceLayerProvider) {
            super(1);
            this.f13257a = baseInterfaceLayerProvider;
        }

        public final void a(ybo ybo) {
            Intrinsics.checkNotNullParameter(ybo, "it");
            Logger.INSTANCE.d(BaseInterfaceLayerProvider.TAG, "request: post data");
            BaseInterfaceLayerProvider baseInterfaceLayerProvider = this.f13257a;
            baseInterfaceLayerProvider.runOnCardThread(baseInterfaceLayerProvider, new a(ybo));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ybo ybo) {
            a(ybo);
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes7.dex */
    public static final class h extends Lambda implements Function0<Unit> {

        /* renamed from: a */
        final /* synthetic */ Function1 f13259a;
        final /* synthetic */ Object b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function1 function1, Object obj) {
            super(0);
            this.f13259a = function1;
            this.b = obj;
        }

        public final void a() {
            this.f13259a.invoke(this.b);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    private final ExecutorService getCardDataTask() {
        return (ExecutorService) this.cardDataTask$delegate.getValue();
    }

    public final wbo getEventAggregate() {
        return (wbo) this.eventAggregate$delegate.getValue();
    }

    private final ExecutorService getMainCardTask() {
        return (ExecutorService) this.mainCardTask$delegate.getValue();
    }

    private final void initialCardSubscriber() {
        getCardDataTask().submit(new dm2(this, 1));
    }

    /* renamed from: initialCardSubscriber$lambda-0 */
    public static final void m66initialCardSubscriber$lambda0(BaseInterfaceLayerProvider baseInterfaceLayerProvider) {
        Intrinsics.checkNotNullParameter(baseInterfaceLayerProvider, "this$0");
        dco.a(TAG, new d(baseInterfaceLayerProvider));
    }

    private final void initialClientChannel() {
        String str;
        String canonicalName = getClass().getCanonicalName();
        Context context = getContext();
        if (context != null) {
            ClientChannel clientChannel = ClientChannel.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "it.applicationContext");
            ClientChannel.initClientChannel$default(clientChannel, applicationContext, null, 2, null);
            boolean c2 = dco.c(context);
            Intrinsics.checkNotNullExpressionValue(canonicalName, "clientName");
            if (c2) {
                str = "com.oplus.pantanal.ums.cardservice.provider.CardServiceServerProvider";
            } else {
                str = "com.oplus.cardservice.repository.provider.CardServiceServerProvider";
            }
            clientChannel.initClientImpl(str, canonicalName, this);
            Logger.INSTANCE.i(TAG, Intrinsics.stringPlus("provider create and initial ClientChannel: ", canonicalName));
        }
    }

    private final void initialFacade() {
        oco<ybo> oco;
        ClientDI clientDI = ClientDI.INSTANCE;
        Object[] objArr = new Object[0];
        Function1<List<? extends Object>, ?> function1 = clientDI.getFactoryInstanceMap().get(Reflection.getOrCreateKotlinClass(oco.class));
        if (function1 == null) {
            clientDI.onError("the factory of [" + ((Object) Reflection.getOrCreateKotlinClass(oco.class).getSimpleName()) + "] are not injected");
            oco = null;
        } else {
            Object invoke = function1.invoke(CollectionsKt.listOf(objArr));
            if (invoke != null) {
                oco = (oco) invoke;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.oplus.cardwidget.interfaceLayer.IClientFacade<com.oplus.cardwidget.domain.event.data.CardStateEvent>");
            }
        }
        this.clientFacade = oco;
        Logger.INSTANCE.d(TAG, Intrinsics.stringPlus("initialFacade clientFacade=", oco));
    }

    /* renamed from: runOnCardThread$lambda-6 */
    public static final void m67runOnCardThread$lambda6(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$run");
        dco.a(TAG, new h(function1, obj));
    }

    @Override // com.oplus.cardwidget.serviceLayer.BaseCardStrategyProvider, com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "method");
        if (!this.hasInit.get()) {
            Logger logger = Logger.INSTANCE;
            logger.d(TAG, "call await start");
            this.latch.await(this.maxWaitTime, TimeUnit.SECONDS);
            logger.d(TAG, "call await end");
        }
        return super.call(str, str2, bundle);
    }

    @Override // com.oplus.channel.client.IClient
    public ClientProxy.ActionIdentify getRequestActionIdentify(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "params");
        try {
            return DataConvertHelperKt.genRequestActionIdentify(bArr);
        } catch (Throwable th) {
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                Logger.INSTANCE.e(TAG, Intrinsics.stringPlus("getRequestActionIdentify has error=", c2.getMessage()));
            }
            return new ClientProxy.ActionIdentify("", "", "", "");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x005a  */
    @Override // com.oplus.channel.client.IClient
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void observe(java.lang.String r5, byte[] r6, kotlin.jvm.functions.Function1<? super byte[], kotlin.Unit> r7) {
        /*
            r4 = this;
            java.lang.String r6 = "observeResStr"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r6)
            java.lang.String r6 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r6)
            java.lang.String r6 = com.oplus.cardwidget.util.CardDataTranslaterKt.getWidgetIdByObserver(r5)
            if (r6 != 0) goto L_0x0011
            goto L_0x0051
        L_0x0011:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ExecutorService> r0 = com.oplus.aiunit.vision.ebo.f3627a
            java.util.concurrent.ExecutorService r0 = r4.getCardDataTask()
            java.lang.String r1 = "cardDataTask"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r1 = "widgetCode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.String r1 = "task"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.oplus.cardwidget.util.Logger r1 = com.oplus.cardwidget.util.Logger.INSTANCE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "registerDataTask widgetCode:"
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r3 = " task:"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "ExecutorTask"
            r1.d(r3, r2)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ExecutorService> r1 = com.oplus.aiunit.vision.ebo.f3627a
            r1.put(r6, r0)
            com.oplus.cardwidget.dataLayer.CardDataRepository r0 = com.oplus.cardwidget.dataLayer.CardDataRepository.INSTANCE
            r0.registerLayoutHolder$com_oplus_card_widget_cardwidget(r6, r4)
            com.oplus.aiunit.vision.oco<com.oplus.aiunit.vision.ybo> r4 = r4.clientFacade
            if (r4 != 0) goto L_0x0053
        L_0x0051:
            r4 = 0
            goto L_0x0058
        L_0x0053:
            r4.b(r6, r7)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L_0x0058:
            if (r4 != 0) goto L_0x0067
            com.oplus.cardwidget.util.Logger r4 = com.oplus.cardwidget.util.Logger.INSTANCE
            java.lang.String r6 = "observe widgetCode is error.observeResStr="
            java.lang.String r5 = kotlin.jvm.internal.Intrinsics.stringPlus(r6, r5)
            java.lang.String r6 = "BaseInterfaceLayerProvider"
            r4.e(r6, r5)
        L_0x0067:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cardwidget.serviceLayer.BaseInterfaceLayerProvider.observe(java.lang.String, byte[], kotlin.jvm.functions.Function1):void");
    }

    @Override // com.oplus.channel.client.IClient
    public void observes(HashMap<String, byte[]> hashMap) {
        IClient.DefaultImpls.observes(this, hashMap);
    }

    public final void onInitial$com_oplus_card_widget_cardwidget() {
        Logger logger = Logger.INSTANCE;
        logger.i(TAG, "on interface layer initial start");
        initialFacade();
        initialClientChannel();
        initialCardSubscriber();
        this.latch.countDown();
        this.hasInit.set(true);
        logger.i(TAG, "on interface layer initial end");
    }

    @Override // com.oplus.channel.client.IClient
    public void replaceObserve(String str, byte[] bArr, Function1<? super byte[], Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "observeResStr");
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        IClient.DefaultImpls.replaceObserve(this, str, bArr, function1);
        Logger.INSTANCE.d(TAG, "replaceObserve will be not processed.");
    }

    @Override // com.oplus.channel.client.IClient
    public void request(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "requestData");
        oco<ybo> oco = this.clientFacade;
        if (oco != null) {
            oco.d(bArr, new g(this));
        }
    }

    @Override // com.oplus.channel.client.IClient
    public void requestOnce(byte[] bArr, Function1<? super byte[], Unit> function1) {
        Intrinsics.checkNotNullParameter(bArr, "requestData");
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Logger.INSTANCE.d(TAG, "requestOnce do nothing ");
    }

    public final <T> void runOnCardThread(T t, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "run");
        Logger.INSTANCE.d(TAG, Intrinsics.stringPlus("runOnCardThread:", t));
        getMainCardTask().submit(new fq1(0, function1, t));
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002a  */
    @Override // com.oplus.channel.client.IClient
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void unObserve(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "observeResStr"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = com.oplus.cardwidget.util.CardDataTranslaterKt.getWidgetIdByObserver(r3)
            if (r0 != 0) goto L_0x000c
            goto L_0x0021
        L_0x000c:
            com.oplus.cardwidget.dataLayer.CardDataRepository r1 = com.oplus.cardwidget.dataLayer.CardDataRepository.INSTANCE
            r1.unregisterLayoutHolder$com_oplus_card_widget_cardwidget(r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ExecutorService> r1 = com.oplus.aiunit.vision.ebo.f3627a
            java.lang.String r1 = "widgetCode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ExecutorService> r1 = com.oplus.aiunit.vision.ebo.f3627a
            r1.remove(r0)
            com.oplus.aiunit.vision.oco<com.oplus.aiunit.vision.ybo> r2 = r2.clientFacade
            if (r2 != 0) goto L_0x0023
        L_0x0021:
            r2 = 0
            goto L_0x0028
        L_0x0023:
            r2.unObserve(r0)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L_0x0028:
            if (r2 != 0) goto L_0x0037
            com.oplus.cardwidget.util.Logger r2 = com.oplus.cardwidget.util.Logger.INSTANCE
            java.lang.String r0 = "unObserve widgetCode is error.observeResStr="
            java.lang.String r3 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r3)
            java.lang.String r0 = "BaseInterfaceLayerProvider"
            r2.e(r0, r3)
        L_0x0037:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cardwidget.serviceLayer.BaseInterfaceLayerProvider.unObserve(java.lang.String):void");
    }

    @Override // com.oplus.channel.client.IClient
    public void observes(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "ids");
        Logger.INSTANCE.i(TAG, Intrinsics.stringPlus("observes ids=", list));
        oco<ybo> oco = this.clientFacade;
        if (oco != null) {
            oco.c(list, new f(this));
        }
    }
}
