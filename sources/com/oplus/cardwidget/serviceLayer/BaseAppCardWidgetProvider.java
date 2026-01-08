package com.oplus.cardwidget.serviceLayer;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.CallSuper;
import com.oplus.aiunit.vision.abo;
import com.oplus.aiunit.vision.dco;
import com.oplus.aiunit.vision.ido;
import com.oplus.cardwidget.domain.IExecuteResult;
import com.oplus.cardwidget.domain.action.CardWidgetAction;
import com.oplus.cardwidget.domain.state.ICardState;
import com.oplus.cardwidget.util.CardDataTranslaterKt;
import com.oplus.cardwidget.util.Logger;
import com.oplus.channel.client.ClientChannel;
import com.oplus.channel.client.utils.ClientDI;
import com.oplus.channel.client.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\b&\u0018\u0000 )2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001)B\u0005¢\u0006\u0002\u0010\u0005J=\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bH\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\nH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0018\u0010 \u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\nH\u0017J\u0018\u0010!\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\nH\u0016J\u0016\u0010\"\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$J\u0010\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\fH\u0016J3\u0010'\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\f2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bH\u0016J\u0010\u0010(\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\nH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R`\u0010\b\u001aT\u0012\u0004\u0012\u00020\n\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b0\tj)\u0012\u0004\u0012\u00020\n\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b`\u0011X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000¨\u0006*²\u0006\f\u0010+\u001a\u0004\u0018\u00010,X\u0002²\u0006\f\u0010+\u001a\u0004\u0018\u00010,X\u0002"}, d2 = {"Lcom/oplus/cardwidget/serviceLayer/BaseAppCardWidgetProvider;", "Lcom/oplus/cardwidget/serviceLayer/BaseInterfaceLayerProvider;", "Lcom/oplus/channel/client/IClient;", "Lcom/oplus/cardwidget/domain/state/ICardState;", "Lcom/oplus/cardwidget/domain/IExecuteResult;", "()V", "actionInvoker", "Lcom/oplus/cardwidget/domain/IActionInvoker;", "channelMap", "Ljava/util/HashMap;", "", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "observeData", "", "Lkotlin/collections/HashMap;", TriggerEvent.NOTIFICATION_TAG, "observe", "observeResStr", "params", Constants.METHOD_CALLBACK, "onCallback", "bundle", "Landroid/os/Bundle;", "onCardCreate", "context", "Landroid/content/Context;", "widgetCode", "onCreate", "", "onDestroy", "onPause", "onReceive", "data", "Landroid/content/Intent;", SearchProtocol.ARG_REQUEST, "requestData", "requestOnce", "unObserve", "Companion", "com.oplus.card.widget.cardwidget", "dataHandle", "Lcom/oplus/cardwidget/interfaceLayer/IDataHandle;"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public abstract class BaseAppCardWidgetProvider extends BaseInterfaceLayerProvider implements ICardState, IExecuteResult {
    public static final a Companion = new a();
    public static final String SERVICE_AUTHORITY = "com.oplus.cardservice.repository.provider.CardServiceServerProvider";
    private abo actionInvoker;
    private final HashMap<String, Function1<byte[], Unit>> channelMap = new HashMap<>();
    private final String tag;

    /* loaded from: classes7.dex */
    public static final class a {
    }

    /* loaded from: classes7.dex */
    public static final class b implements Lazy<ido> {
        @Override // kotlin.Lazy
        public final ido getValue() {
            return null;
        }

        @Override // kotlin.Lazy
        public final boolean isInitialized() {
            return false;
        }
    }

    /* loaded from: classes7.dex */
    public static final class c implements Lazy<ido> {
        @Override // kotlin.Lazy
        public final ido getValue() {
            return null;
        }

        @Override // kotlin.Lazy
        public final boolean isInitialized() {
            return false;
        }
    }

    public BaseAppCardWidgetProvider() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "this@BaseAppCardWidgetPr…ider.javaClass.simpleName");
        this.tag = simpleName;
    }

    /* renamed from: onCallback$lambda-5$lambda-2  reason: not valid java name */
    private static final ido m64onCallback$lambda5$lambda2(Lazy<? extends ido> lazy) {
        return (ido) lazy.getValue();
    }

    /* renamed from: request$lambda-6  reason: not valid java name */
    private static final ido m65request$lambda6(Lazy<? extends ido> lazy) {
        return (ido) lazy.getValue();
    }

    @Override // com.oplus.cardwidget.serviceLayer.BaseInterfaceLayerProvider, com.oplus.channel.client.IClient
    public void observe(String str, byte[] bArr, Function1<? super byte[], Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "observeResStr");
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        String widgetIdByObserver = CardDataTranslaterKt.getWidgetIdByObserver(str);
        if (widgetIdByObserver != null) {
            this.channelMap.put(widgetIdByObserver, function1);
        }
        Logger logger = Logger.INSTANCE;
        String str2 = this.tag;
        logger.d(str2, "--observe : " + str + " widgetCode : " + ((Object) widgetIdByObserver));
    }

    @Override // com.oplus.cardwidget.domain.IExecuteResult
    public void onCallback(Bundle bundle) {
        Lazy<?> lazy;
        Unit unit;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("widget_code");
        Function1<byte[], Unit> function1 = this.channelMap.get(string);
        Logger logger = Logger.INSTANCE;
        String str = this.tag;
        logger.d(str, "post result to service clientCallback is: " + function1 + " widgetCode:" + ((Object) string));
        if (function1 != null) {
            ClientDI clientDI = ClientDI.INSTANCE;
            if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ido.class)) == null) {
                clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ido.class).getSimpleName()) + "] are not injected");
                lazy = new b();
            } else {
                Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ido.class));
                if (lazy2 != null) {
                    lazy = lazy2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
                }
            }
            ido r0 = m64onCallback$lambda5$lambda2(lazy);
            if (r0 == null) {
                unit = null;
            } else {
                function1.invoke(r0.a(bundle));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                logger.e(this.tag, "onCallback get null IDataHandle impl!");
            }
        }
    }

    @Override // com.oplus.cardwidget.domain.state.ICardState
    public void onCardCreate(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Logger.INSTANCE.d(this.tag, Intrinsics.stringPlus("onCreate widgetCode is ", str));
        CardWidgetAction.INSTANCE.switchLayoutCommand(str, getCardLayoutName(str));
    }

    @Override // com.oplus.cardwidget.serviceLayer.BaseCardStrategyProvider, com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public boolean onCreate() {
        String str;
        String canonicalName = getClass().getCanonicalName();
        Context context = getContext();
        Unit unit = null;
        abo abo = null;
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
                str = SERVICE_AUTHORITY;
            }
            clientChannel.initClientImpl(str, canonicalName, this);
            Logger.INSTANCE.d(this.tag, "provider create and initial ClientChannel");
            ClientDI clientDI = ClientDI.INSTANCE;
            Object[] objArr = new Object[0];
            Function1<List<? extends Object>, ?> function1 = clientDI.getFactoryInstanceMap().get(Reflection.getOrCreateKotlinClass(abo.class));
            if (function1 == null) {
                clientDI.onError("the factory of [" + ((Object) Reflection.getOrCreateKotlinClass(abo.class).getSimpleName()) + "] are not injected");
            } else {
                Object invoke = function1.invoke(CollectionsKt.listOf(objArr));
                if (invoke != null) {
                    abo = (abo) invoke;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.oplus.cardwidget.domain.IActionInvoker");
                }
            }
            this.actionInvoker = abo;
            unit = Unit.INSTANCE;
        }
        if (unit != null) {
            return true;
        }
        Logger.INSTANCE.e(this.tag, "context is not allow not!");
        return false;
    }

    @Override // com.oplus.cardwidget.domain.state.ICardState
    @CallSuper
    public void onDestroy(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Logger.INSTANCE.d(this.tag, "onDestroy");
    }

    @Override // com.oplus.cardwidget.domain.state.ICardState
    public void onPause(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Logger.INSTANCE.d(this.tag, "onPause");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onReceive(android.content.Context r3, android.content.Intent r4) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r3 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            java.lang.String r3 = r4.getAction()
            java.lang.String r0 = "com.oplus.card.update.request"
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r3 == 0) goto L_0x0054
            com.oplus.aiunit.vision.abo r3 = r2.actionInvoker
            if (r3 != 0) goto L_0x001b
            goto L_0x0020
        L_0x001b:
            java.lang.String r3 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
        L_0x0020:
            java.lang.String r3 = "widget_code"
            java.lang.String r3 = r4.getStringExtra(r3)
            if (r3 != 0) goto L_0x0029
            goto L_0x003a
        L_0x0029:
            com.oplus.cardwidget.util.Logger r4 = com.oplus.cardwidget.util.Logger.INSTANCE
            java.lang.String r0 = r2.tag
            java.lang.String r1 = "onReceive action of widget code is: "
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.stringPlus(r1, r3)
            r4.d(r0, r1)
            com.oplus.aiunit.vision.abo r4 = r2.actionInvoker
            if (r4 != 0) goto L_0x003c
        L_0x003a:
            r3 = 0
            goto L_0x0049
        L_0x003c:
            java.lang.String r0 = "widgetCode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r3 = r4.a()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
        L_0x0049:
            if (r3 != 0) goto L_0x0054
            com.oplus.cardwidget.util.Logger r3 = com.oplus.cardwidget.util.Logger.INSTANCE
            java.lang.String r2 = r2.tag
            java.lang.String r4 = "WIDGET_ID_KEY is not allow null"
            r3.e(r2, r4)
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cardwidget.serviceLayer.BaseAppCardWidgetProvider.onReceive(android.content.Context, android.content.Intent):void");
    }

    @Override // com.oplus.cardwidget.domain.state.ICardState
    public void onRenderFail(Context context, String str) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.cardwidget.serviceLayer.BaseInterfaceLayerProvider, com.oplus.channel.client.IClient
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void request(byte[] r5) {
        /*
            r4 = this;
            java.lang.String r0 = "requestData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.oplus.channel.client.utils.ClientDI r0 = com.oplus.channel.client.utils.ClientDI.INSTANCE
            java.util.concurrent.ConcurrentHashMap r1 = r0.getSingleInstanceMap()
            java.lang.Class<com.oplus.aiunit.vision.ido> r2 = com.oplus.aiunit.vision.ido.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            java.lang.Object r1 = r1.get(r3)
            if (r1 != 0) goto L_0x003b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "the class of ["
            r1.<init>(r3)
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            java.lang.String r2 = r2.getSimpleName()
            r1.append(r2)
            java.lang.String r2 = "] are not injected"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.onError(r1)
            com.oplus.cardwidget.serviceLayer.BaseAppCardWidgetProvider$c r0 = new com.oplus.cardwidget.serviceLayer.BaseAppCardWidgetProvider$c
            r0.<init>()
            goto L_0x004b
        L_0x003b:
            java.util.concurrent.ConcurrentHashMap r0 = r0.getSingleInstanceMap()
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L_0x008f
            kotlin.Lazy r0 = (kotlin.Lazy) r0
        L_0x004b:
            com.oplus.aiunit.vision.ido r0 = m65request$lambda6(r0)
            if (r0 != 0) goto L_0x0052
            goto L_0x0079
        L_0x0052:
            com.oplus.aiunit.vision.zao r5 = r0.a(r5)
            com.oplus.cardwidget.util.Logger r0 = com.oplus.cardwidget.util.Logger.INSTANCE
            java.lang.String r1 = r4.tag
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "request widgetCode: "
            r2.<init>(r3)
            java.lang.String r3 = r5.f12914a
            r2.append(r3)
            java.lang.String r3 = ", action = "
            r2.append(r3)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            r0.d(r1, r5)
            com.oplus.aiunit.vision.abo r5 = r4.actionInvoker
            if (r5 != 0) goto L_0x007b
        L_0x0079:
            r5 = 0
            goto L_0x0083
        L_0x007b:
            boolean r5 = r5.a()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
        L_0x0083:
            if (r5 != 0) goto L_0x008e
            com.oplus.cardwidget.util.Logger r5 = com.oplus.cardwidget.util.Logger.INSTANCE
            java.lang.String r4 = r4.tag
            java.lang.String r0 = "request get null IDataHandle impl!"
            r5.e(r4, r0)
        L_0x008e:
            return
        L_0x008f:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cardwidget.serviceLayer.BaseAppCardWidgetProvider.request(byte[]):void");
    }

    @Override // com.oplus.cardwidget.serviceLayer.BaseInterfaceLayerProvider, com.oplus.channel.client.IClient
    public void requestOnce(byte[] bArr, Function1<? super byte[], Unit> function1) {
        Intrinsics.checkNotNullParameter(bArr, "requestData");
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Logger.INSTANCE.d(this.tag, "requestOnce");
    }

    @Override // com.oplus.cardwidget.serviceLayer.BaseInterfaceLayerProvider, com.oplus.channel.client.IClient
    public void unObserve(String str) {
        Intrinsics.checkNotNullParameter(str, "observeResStr");
        String widgetIdByObserver = CardDataTranslaterKt.getWidgetIdByObserver(str);
        Logger logger = Logger.INSTANCE;
        String str2 = this.tag;
        logger.d(str2, "--unObserve : " + str + " widgetCode : " + ((Object) widgetIdByObserver));
        if (widgetIdByObserver != null) {
            this.channelMap.remove(widgetIdByObserver);
        }
    }
}
