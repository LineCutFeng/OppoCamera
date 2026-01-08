package com.oplus.cardwidget.domain.action;

import android.content.Context;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.ebo;
import com.oplus.aiunit.vision.k03;
import com.oplus.aiunit.vision.nco;
import com.oplus.aiunit.vision.oao;
import com.oplus.aiunit.vision.xdo;
import com.oplus.cardwidget.dataLayer.CardDataRepository;
import com.oplus.cardwidget.domain.command.data.CardUpdateCommand;
import com.oplus.cardwidget.domain.command.data.UpdateLayoutCommand;
import com.oplus.cardwidget.domain.pack.BaseDataPack;
import com.oplus.cardwidget.util.Logger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J \u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0004J\u001e\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004J\u0016\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004J\u001e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/oplus/cardwidget/domain/action/CardWidgetAction;", "", "()V", "TAG", "", "handleUpdateLayout", "Lcom/oplus/cardwidget/domain/command/data/UpdateLayoutCommand;", "widgetCode", BaseDataPack.KEY_LAYOUT_NAME, "layoutData", "", "postUpdateCommand", "Lcom/oplus/cardwidget/domain/command/data/CardUpdateCommand;", "context", "Landroid/content/Context;", "data", "Lcom/oplus/cardwidget/domain/pack/BaseDataPack;", "", "switchLayoutCommand", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class CardWidgetAction {
    public static final CardWidgetAction INSTANCE = new CardWidgetAction();
    private static final String TAG = "CardWidgetAction";

    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UpdateLayoutCommand f13247a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(UpdateLayoutCommand updateLayoutCommand) {
            super(0);
            this.f13247a = updateLayoutCommand;
        }

        public final void a() {
            UpdateLayoutCommand updateLayoutCommand = this.f13247a;
            Intrinsics.checkNotNullParameter(updateLayoutCommand, "command");
            Logger logger = Logger.INSTANCE;
            logger.i("Update.SwitchLayoutCommandHandler", updateLayoutCommand.getWidgetCode() + " handle command is: " + updateLayoutCommand);
            CardDataRepository cardDataRepository = CardDataRepository.INSTANCE;
            cardDataRepository.setLayoutUpdateTime$com_oplus_card_widget_cardwidget(updateLayoutCommand.getWidgetCode(), null);
            cardDataRepository.updateLayoutData$com_oplus_card_widget_cardwidget(updateLayoutCommand.getWidgetCode(), updateLayoutCommand.getLayoutData());
            cardDataRepository.updateLayoutName$com_oplus_card_widget_cardwidget(updateLayoutCommand.getWidgetCode(), updateLayoutCommand.getLayoutName());
            updateLayoutCommand.setConsumeTime(System.currentTimeMillis());
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CardUpdateCommand f13248a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CardUpdateCommand cardUpdateCommand) {
            super(0);
            this.f13248a = cardUpdateCommand;
        }

        public final void a() {
            Integer num;
            CardUpdateCommand cardUpdateCommand = this.f13248a;
            Intrinsics.checkNotNullParameter(cardUpdateCommand, "command");
            Logger logger = Logger.INSTANCE;
            logger.i("Update.CardUpdateCommandHandler", cardUpdateCommand.getWidgetCode() + " handle command: " + cardUpdateCommand);
            CardDataRepository cardDataRepository = CardDataRepository.INSTANCE;
            Pair<byte[], Boolean> widgetCardLayoutData$com_oplus_card_widget_cardwidget = cardDataRepository.getWidgetCardLayoutData$com_oplus_card_widget_cardwidget(cardUpdateCommand.getWidgetCode());
            StringBuilder sb = new StringBuilder();
            sb.append(cardUpdateCommand.getWidgetCode());
            sb.append(" handle command data size=");
            byte[] first = widgetCardLayoutData$com_oplus_card_widget_cardwidget.getFirst();
            Unit unit = null;
            if (first == null) {
                num = null;
            } else {
                num = Integer.valueOf(first.length);
            }
            sb.append(num);
            logger.i("Update.CardUpdateCommandHandler", sb.toString());
            if (widgetCardLayoutData$com_oplus_card_widget_cardwidget.getFirst() == null) {
                logger.e("Update.CardUpdateCommandHandler", "command handle interrupt");
                return;
            }
            BaseDataPack data = cardUpdateCommand.getData();
            String widgetCode = cardUpdateCommand.getWidgetCode();
            byte[] first2 = widgetCardLayoutData$com_oplus_card_widget_cardwidget.getFirst();
            Intrinsics.checkNotNull(first2);
            Bundle onProcess = data.onProcess(widgetCode, first2, widgetCardLayoutData$com_oplus_card_widget_cardwidget.getSecond().booleanValue());
            if (onProcess != null) {
                onProcess.putString(BaseDataPack.KEY_LAYOUT_NAME, cardDataRepository.getLayoutName$com_oplus_card_widget_cardwidget(cardUpdateCommand.getWidgetCode()));
                cardUpdateCommand.setConsumeTime(System.currentTimeMillis());
                String widgetCode2 = cardUpdateCommand.getWidgetCode();
                Lazy lazy = LazyKt.lazy(oao.a.f7963a);
                nco nco = new nco(widgetCode2, onProcess);
                Intrinsics.stringPlus(Thread.currentThread().getName(), "Update.CardUpdateCommandHandler");
                Intrinsics.checkNotNullParameter(nco, NotificationCompat.CATEGORY_EVENT);
                logger.i("Update.CardUpdateEventAggregate", "CardEvent process event=" + nco + ",eventStore=null");
                ((bbo) lazy.getValue()).getClass();
                bbo.a(nco);
                System.currentTimeMillis();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                logger.i("Update.CardUpdateCommandHandler", "command is not be consumed");
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    private CardWidgetAction() {
    }

    private final UpdateLayoutCommand handleUpdateLayout(String str, String str2, byte[] bArr) {
        Integer num;
        UpdateLayoutCommand updateLayoutCommand = new UpdateLayoutCommand(str, str2, bArr);
        Logger logger = Logger.INSTANCE;
        StringBuilder a2 = xdo.a("switchLayoutCommand widgetCode:", str, " layoutName:", str2, " layoutData size=");
        if (bArr == null) {
            num = null;
        } else {
            num = Integer.valueOf(bArr.length);
        }
        a2.append(num);
        logger.i(TAG, a2.toString());
        updateLayoutCommand.setSource(Thread.currentThread().getName());
        ConcurrentHashMap<String, ExecutorService> concurrentHashMap = ebo.f3627a;
        ebo.a(str, new a(updateLayoutCommand));
        return updateLayoutCommand;
    }

    public static /* synthetic */ UpdateLayoutCommand handleUpdateLayout$default(CardWidgetAction cardWidgetAction, String str, String str2, byte[] bArr, int i, Object obj) {
        if ((i & 4) != 0) {
            bArr = null;
        }
        return cardWidgetAction.handleUpdateLayout(str, str2, bArr);
    }

    public final CardUpdateCommand postUpdateCommand(Context context, BaseDataPack baseDataPack, String str) {
        Intrinsics.checkNotNullParameter(baseDataPack, "data");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        CardUpdateCommand cardUpdateCommand = new CardUpdateCommand(str, baseDataPack);
        Logger logger = Logger.INSTANCE;
        logger.i(TAG, "postUpdateCommand widgetCode: " + str + " data is " + baseDataPack);
        cardUpdateCommand.setSource(Thread.currentThread().getName());
        ConcurrentHashMap<String, ExecutorService> concurrentHashMap = ebo.f3627a;
        ebo.a(str, new b(cardUpdateCommand));
        return cardUpdateCommand;
    }

    public final UpdateLayoutCommand switchLayoutCommand(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(str2, BaseDataPack.KEY_LAYOUT_NAME);
        Logger.INSTANCE.i(TAG, k03.b("switchLayoutCommand widgetCode=", str, ",layoutName=", str2));
        return handleUpdateLayout$default(this, str, str2, null, 4, null);
    }

    public final void postUpdateCommand(BaseDataPack baseDataPack, String str, String str2) {
        Intrinsics.checkNotNullParameter(baseDataPack, "data");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(str2, BaseDataPack.KEY_LAYOUT_NAME);
        Logger logger = Logger.INSTANCE;
        StringBuilder a2 = xdo.a("postUpdateCommand widgetCode=", str, ",layoutName=", str2, ",data=");
        a2.append(baseDataPack);
        logger.i(TAG, a2.toString());
        switchLayoutCommand(str, str2);
        postUpdateCommand((Context) null, baseDataPack, str);
    }

    public final UpdateLayoutCommand switchLayoutCommand(String str, String str2, byte[] bArr) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(str2, BaseDataPack.KEY_LAYOUT_NAME);
        Intrinsics.checkNotNullParameter(bArr, "layoutData");
        return handleUpdateLayout(str, str2, bArr);
    }
}
