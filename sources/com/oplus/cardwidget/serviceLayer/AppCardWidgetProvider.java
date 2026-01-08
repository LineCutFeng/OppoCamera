package com.oplus.cardwidget.serviceLayer;

import android.content.Context;
import android.content.pm.ProviderInfo;
import androidx.annotation.CallSuper;
import com.oplus.aiunit.vision.bm2;
import com.oplus.aiunit.vision.dbo;
import com.oplus.aiunit.vision.dco;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.z11;
import com.oplus.cardwidget.domain.action.CardWidgetAction;
import com.oplus.cardwidget.domain.state.ICardState;
import com.oplus.cardwidget.util.Logger;
import com.oplus.channel.client.utils.UtilsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\b&\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\b\u0010\u000f\u001a\u00020\tH\u0017J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0017J\u001e\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H\u0017J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0017J\u0018\u0010\u0019\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0017J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\u0018\u0010\u001b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\u0018\u0010\u001c\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/oplus/cardwidget/serviceLayer/AppCardWidgetProvider;", "Lcom/oplus/cardwidget/serviceLayer/BaseInterfaceLayerProvider;", "Lcom/oplus/cardwidget/domain/state/ICardState;", "()V", "cardShowedList", "", "", "initErrorMsg", "attachInfo", "", "context", "Landroid/content/Context;", "info", "Landroid/content/pm/ProviderInfo;", "getShowedCardList", "initCardWidget", "isLazyInit", "", "onCardCreate", "widgetCode", "onCardsObserve", "widgetCodes", "", "onCreate", "onDestroy", "onPause", "onRenderFail", "subscribed", "unSubscribed", "Companion", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public abstract class AppCardWidgetProvider extends BaseInterfaceLayerProvider implements ICardState {
    public static final a Companion = new a();
    private static final String TAG;
    private final List<String> cardShowedList = new ArrayList();
    private String initErrorMsg;

    /* loaded from: classes7.dex */
    public static final class a {
    }

    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function1<AppCardWidgetProvider, Unit> {

        /* renamed from: a */
        public static final b f13250a = new b();

        public b() {
            super(1);
        }

        public final void a(AppCardWidgetProvider appCardWidgetProvider) {
            Intrinsics.checkNotNullParameter(appCardWidgetProvider, "$this$runOnCardThread");
            Intrinsics.checkNotNullParameter(appCardWidgetProvider, "state");
            dbo dbo = new dbo();
            Intrinsics.checkNotNullParameter(appCardWidgetProvider, "state");
            Logger.INSTANCE.d("State.CardStateProcessor", Intrinsics.stringPlus("listener state callback: ", appCardWidgetProvider));
            dbo.f3187a.add(appCardWidgetProvider);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppCardWidgetProvider appCardWidgetProvider) {
            a(appCardWidgetProvider);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: attachInfo$lambda-1 */
    public static final void m62attachInfo$lambda1(Context context) {
        if (context != null) {
            Logger.registerDebugSwitchObserver(context);
            UtilsKt.syncIsDebugChannelClient(context);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0019, code lost:
        if (com.oplus.cardwidget.compatibility.AssistantScreenSelector.INSTANCE.isSupportCardWidget(r0) == true) goto L_0x001d;
     */
    /* renamed from: onCreate$lambda-3 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void m63onCreate$lambda3(com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider r2) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = r2.isLazyInit()
            if (r0 != 0) goto L_0x0022
            android.content.Context r0 = r2.getContext()
            if (r0 != 0) goto L_0x0012
            goto L_0x001c
        L_0x0012:
            com.oplus.cardwidget.compatibility.AssistantScreenSelector r1 = com.oplus.cardwidget.compatibility.AssistantScreenSelector.INSTANCE
            boolean r0 = r1.isSupportCardWidget(r0)
            r1 = 1
            if (r0 != r1) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r1 = 0
        L_0x001d:
            if (r1 == 0) goto L_0x0022
            r2.initCardWidget()
        L_0x0022:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider.m63onCreate$lambda3(com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider):void");
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        z11 z11 = new z11(context, 0);
        Lazy lazy = dco.f3199a;
        Intrinsics.checkNotNullParameter(z11, "task");
        ((ExecutorService) dco.f3199a.getValue()).execute(z11);
        super.attachInfo(context, providerInfo);
    }

    public final List<String> getShowedCardList() {
        List<String> list;
        synchronized (this.cardShowedList) {
            Logger.INSTANCE.i(TAG, Intrinsics.stringPlus("getShowedCardList:", this.cardShowedList));
            list = this.cardShowedList;
        }
        return list;
    }

    @CallSuper
    public void initCardWidget() {
        Object obj;
        Logger.INSTANCE.i(TAG, "initCardWidget start");
        try {
            com.oplus.cardwidget.a.a.f13235a.a();
            runOnCardThread(this, b.f13250a);
            onInitial$com_oplus_card_widget_cardwidget();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            this.initErrorMsg = r0.getMessage();
            Logger.INSTANCE.e(TAG, Intrinsics.stringPlus("initCardWidget error：", r0.getMessage()));
        }
        Logger.INSTANCE.i(TAG, "initCardWidget end");
    }

    public boolean isLazyInit() {
        return false;
    }

    @Override // com.oplus.cardwidget.domain.state.ICardState
    @CallSuper
    public void onCardCreate(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Logger logger = Logger.INSTANCE;
        StringBuilder a2 = yxh.a("onCardCreate widgetCode:", str, ".initErrorMsg=");
        a2.append((Object) this.initErrorMsg);
        logger.i(TAG, a2.toString());
        CardWidgetAction.INSTANCE.switchLayoutCommand(str, getCardLayoutName(str));
    }

    @Override // com.oplus.cardwidget.domain.state.ICardState
    @CallSuper
    public void onCardsObserve(Context context, List<String> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "widgetCodes");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = new StringBuilder("onCardObserve widgetCodes size=");
        nd5.a(list, sb, ".initErrorMsg=");
        sb.append((Object) this.initErrorMsg);
        logger.i(TAG, sb.toString());
        synchronized (this.cardShowedList) {
            this.cardShowedList.clear();
            this.cardShowedList.addAll(list);
        }
    }

    @Override // com.oplus.cardwidget.serviceLayer.BaseCardStrategyProvider, com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public boolean onCreate() {
        Logger.INSTANCE.d(TAG, Intrinsics.stringPlus("onCreate lazyInitial=", Boolean.valueOf(isLazyInit())));
        bm2 bm2 = new bm2(this, 1);
        Lazy lazy = dco.f3199a;
        Intrinsics.checkNotNullParameter(bm2, "task");
        ((ExecutorService) dco.f3199a.getValue()).execute(bm2);
        return super.onCreate();
    }

    @Override // com.oplus.cardwidget.domain.state.ICardState
    @CallSuper
    public void onDestroy(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Logger.INSTANCE.i(TAG, Intrinsics.stringPlus("onDestroy widgetCode:", str));
    }

    @Override // com.oplus.cardwidget.domain.state.ICardState
    @CallSuper
    public void onPause(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Logger logger = Logger.INSTANCE;
        StringBuilder a2 = yxh.a("onPause widgetCode:", str, ".initErrorMsg=");
        a2.append((Object) this.initErrorMsg);
        logger.i(TAG, a2.toString());
    }

    @Override // com.oplus.cardwidget.domain.state.ICardState
    public void onRenderFail(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Logger.INSTANCE.i(TAG, Intrinsics.stringPlus("onRenderFail widgetCode:", str));
    }

    @Override // com.oplus.cardwidget.domain.state.ICardState
    public void subscribed(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Logger.INSTANCE.i(TAG, Intrinsics.stringPlus("subscribed widgetCode:", str));
    }

    @Override // com.oplus.cardwidget.domain.state.ICardState
    public void unSubscribed(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Logger.INSTANCE.i(TAG, Intrinsics.stringPlus("unSubscribed widgetCode:", str));
    }
}
