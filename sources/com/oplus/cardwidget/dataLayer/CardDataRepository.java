package com.oplus.cardwidget.dataLayer;

import android.content.Context;
import com.oplus.aiunit.vision.dco;
import com.oplus.aiunit.vision.k03;
import com.oplus.aiunit.vision.nao;
import com.oplus.aiunit.vision.ubo;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.yco;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.zm7;
import com.oplus.cardwidget.dataLayer.cache.CardParamCache;
import com.oplus.cardwidget.dataLayer.repo.ICardLayout;
import com.oplus.cardwidget.domain.pack.BaseDataPack;
import com.oplus.cardwidget.file.util.FileSourceHelperKt;
import com.oplus.cardwidget.interfaceLayer.DataConvertHelperKt;
import com.oplus.cardwidget.util.Logger;
import com.oplus.channel.client.utils.ClientDI;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0016J#\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0010\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u001aJ(\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0002J\u001d\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\fH\u0000¢\u0006\u0002\b!J\u001f\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\b$J\u0015\u0010%\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0004H\u0000¢\u0006\u0002\b&J\u001f\u0010'\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0002\b)J\u001d\u0010*\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0000¢\u0006\u0002\b+R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000bX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0004¢\u0006\u0002\n\u0000¨\u0006,²\u0006\f\u0010-\u001a\u0004\u0018\u00010\tX\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010\u000eX\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010/X\u0002"}, d2 = {"Lcom/oplus/cardwidget/dataLayer/CardDataRepository;", "", "()V", "TAG", "", "TAG_LAYOUT_DATA", "TAG_LAYOUT_NAME", "TAG_UPDATE_TIME", "layoutDataSource", "Lcom/oplus/cardwidget/dataLayer/cache/BaseCardSource;", "layoutNameHolder", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/oplus/cardwidget/dataLayer/repo/ICardLayout;", "paramCache", "Lcom/oplus/cardwidget/dataLayer/cache/BaseKeyValueCache;", "getLayNameActive", "widgetCode", "getLayoutData", "", "getLayoutName", "getLayoutName$com_oplus_card_widget_cardwidget", "getLayoutUpdateTime", "getLayoutUpdateTime$com_oplus_card_widget_cardwidget", "getWidgetCardLayoutData", "Lkotlin/Pair;", "", "getWidgetCardLayoutData$com_oplus_card_widget_cardwidget", "onGetPairError", BaseDataPack.KEY_LAYOUT_NAME, "registerLayoutHolder", "", "key", "holder", "registerLayoutHolder$com_oplus_card_widget_cardwidget", "setLayoutUpdateTime", "time", "setLayoutUpdateTime$com_oplus_card_widget_cardwidget", "unregisterLayoutHolder", "unregisterLayoutHolder$com_oplus_card_widget_cardwidget", "updateLayoutData", "layoutData", "updateLayoutData$com_oplus_card_widget_cardwidget", "updateLayoutName", "updateLayoutName$com_oplus_card_widget_cardwidget", "com.oplus.card.widget.cardwidget", "instance", "context", "Landroid/content/Context;"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class CardDataRepository {
    private static final String TAG_LAYOUT_DATA = "layoutData:";
    private static final String TAG_LAYOUT_NAME = "layoutName:";
    private static final String TAG_UPDATE_TIME = "updateTime:";
    public static final CardDataRepository INSTANCE = new CardDataRepository();
    private static final ConcurrentHashMap<String, ICardLayout> layoutNameHolder = new ConcurrentHashMap<>();
    private static final String TAG = "CardDataRepository";
    private static final nao layoutDataSource = (nao) dco.a(TAG, b.f13245a);
    private static final ubo paramCache = (ubo) dco.a(TAG, c.f13246a);

    /* loaded from: classes7.dex */
    public static final class a implements Lazy<Context> {
        @Override // kotlin.Lazy
        public final Context getValue() {
            return null;
        }

        @Override // kotlin.Lazy
        public final boolean isInitialized() {
            return false;
        }
    }

    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<nao> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f13245a = new b();

        /* loaded from: classes7.dex */
        public static final class a implements Lazy<nao> {
            @Override // kotlin.Lazy
            public final nao getValue() {
                return null;
            }

            @Override // kotlin.Lazy
            public final boolean isInitialized() {
                return false;
            }
        }

        public b() {
            super(0);
        }

        /* renamed from: a */
        public final nao invoke() {
            Lazy<?> lazy;
            ClientDI clientDI = ClientDI.INSTANCE;
            if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(nao.class)) == null) {
                clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(nao.class).getSimpleName()) + "] are not injected");
                lazy = new a();
            } else {
                Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(nao.class));
                if (lazy2 != null) {
                    lazy = lazy2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
                }
            }
            return a(lazy) == null ? new yco() : a(lazy);
        }

        private static final nao a(Lazy<? extends nao> lazy) {
            return (nao) lazy.getValue();
        }
    }

    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<ubo> {

        /* renamed from: a  reason: collision with root package name */
        public static final c f13246a = new c();

        /* loaded from: classes7.dex */
        public static final class a implements Lazy<ubo> {
            @Override // kotlin.Lazy
            public final ubo getValue() {
                return null;
            }

            @Override // kotlin.Lazy
            public final boolean isInitialized() {
                return false;
            }
        }

        public c() {
            super(0);
        }

        /* renamed from: a */
        public final ubo invoke() {
            Lazy<?> lazy;
            ClientDI clientDI = ClientDI.INSTANCE;
            if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ubo.class)) == null) {
                clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ubo.class).getSimpleName()) + "] are not injected");
                lazy = new a();
            } else {
                Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ubo.class));
                if (lazy2 != null) {
                    lazy = lazy2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
                }
            }
            return a(lazy) == null ? new CardParamCache() : a(lazy);
        }

        private static final ubo a(Lazy<? extends ubo> lazy) {
            return (ubo) lazy.getValue();
        }
    }

    private CardDataRepository() {
    }

    private final String getLayNameActive(String str) {
        Logger.INSTANCE.d(TAG, Intrinsics.stringPlus("get layout name active widgetCode:", str));
        ICardLayout iCardLayout = layoutNameHolder.get(str);
        if (iCardLayout == null) {
            return null;
        }
        return iCardLayout.getCardLayoutName(str);
    }

    private final byte[] getLayoutData(String str) {
        Logger logger = Logger.INSTANCE;
        StringBuilder a2 = yxh.a("getLayoutData key:", str, ".layoutDataSource=");
        nao nao = layoutDataSource;
        a2.append(nao);
        logger.d(TAG, a2.toString());
        if (nao == null) {
            return null;
        }
        return nao.get(Intrinsics.stringPlus(TAG_LAYOUT_DATA, str));
    }

    /* renamed from: getWidgetCardLayoutData$lambda-5  reason: not valid java name */
    private static final Context m61getWidgetCardLayoutData$lambda5(Lazy<? extends Context> lazy) {
        return (Context) lazy.getValue();
    }

    private final Pair<byte[], Boolean> onGetPairError(String str, String str2) {
        Logger logger = Logger.INSTANCE;
        logger.e(TAG, "card layout is invalid widgetCode: " + str + ", layoutName: " + ((Object) str2));
        return new Pair<>(null, Boolean.FALSE);
    }

    public final String getLayoutName$com_oplus_card_widget_cardwidget(String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        ubo ubo = paramCache;
        if (ubo == null || (str2 = ubo.get(Intrinsics.stringPlus(TAG_LAYOUT_NAME, str))) == null || !DataConvertHelperKt.isEffectLayoutName(str2)) {
            Logger.INSTANCE.debug(TAG, str, Intrinsics.stringPlus("getLayoutName: return null.paramCache=", ubo));
            return null;
        }
        Logger.INSTANCE.d(TAG, k03.b("getLayoutName key:", str, " layoutName: ", str2));
        return str2;
    }

    public final String getLayoutUpdateTime$com_oplus_card_widget_cardwidget(String str) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Logger logger = Logger.INSTANCE;
        StringBuilder a2 = yxh.a("getLayoutUpdateTime key:", str, ",paramCache=");
        ubo ubo = paramCache;
        a2.append(ubo);
        logger.d(TAG, a2.toString());
        if (ubo == null) {
            return null;
        }
        return ubo.get(Intrinsics.stringPlus(TAG_UPDATE_TIME, str));
    }

    public final Pair<byte[], Boolean> getWidgetCardLayoutData$com_oplus_card_widget_cardwidget(String str) {
        Unit unit;
        Lazy<?> lazy;
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        byte[] layoutData = getLayoutData(str);
        boolean z = true;
        if (layoutData == null) {
            unit = null;
        } else {
            Logger logger = Logger.INSTANCE;
            StringBuilder b2 = zm7.b(str, " getWidgetCardLayoutData size=");
            b2.append(layoutData.length);
            logger.i(TAG, b2.toString());
            String checkIsEffectJsonData = DataConvertHelperKt.checkIsEffectJsonData(layoutData);
            if (checkIsEffectJsonData == null) {
                logger.d(TAG, Intrinsics.stringPlus("current layout data is invalid: ", layoutData));
                unit = Unit.INSTANCE;
            } else {
                CardDataRepository cardDataRepository = INSTANCE;
                if (cardDataRepository.getLayoutUpdateTime$com_oplus_card_widget_cardwidget(str) == null) {
                    cardDataRepository.setLayoutUpdateTime$com_oplus_card_widget_cardwidget(str, String.valueOf(System.currentTimeMillis()));
                } else {
                    z = false;
                }
                logger.debug(TAG, str, "getWidgetCardLayoutData data size:" + checkIsEffectJsonData.length() + ", forceUpdate: " + z);
                return new Pair<>(layoutData, Boolean.valueOf(z));
            }
        }
        if (unit == null) {
            Logger.INSTANCE.d(TAG, "get local layoutData is null");
        }
        String layoutName$com_oplus_card_widget_cardwidget = getLayoutName$com_oplus_card_widget_cardwidget(str);
        if (layoutName$com_oplus_card_widget_cardwidget == null) {
            layoutName$com_oplus_card_widget_cardwidget = getLayNameActive(str);
        }
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(Context.class).getSimpleName()) + "] are not injected");
            lazy = new a();
        } else {
            Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class));
            if (lazy2 != null) {
                lazy = lazy2;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
            }
        }
        Context r4 = m61getWidgetCardLayoutData$lambda5(lazy);
        if (r4 == null) {
            return onGetPairError(str, layoutName$com_oplus_card_widget_cardwidget);
        }
        if (layoutName$com_oplus_card_widget_cardwidget == null) {
            return INSTANCE.onGetPairError(str, layoutName$com_oplus_card_widget_cardwidget);
        }
        byte[] loadFromAsset = FileSourceHelperKt.loadFromAsset(layoutName$com_oplus_card_widget_cardwidget, r4);
        if (loadFromAsset == null) {
            return INSTANCE.onGetPairError(str, layoutName$com_oplus_card_widget_cardwidget);
        }
        String checkIsEffectJsonData2 = DataConvertHelperKt.checkIsEffectJsonData(loadFromAsset);
        if (checkIsEffectJsonData2 == null) {
            return INSTANCE.onGetPairError(str, layoutName$com_oplus_card_widget_cardwidget);
        }
        Logger.INSTANCE.debug(TAG, str, "getCardLayoutInfo: create data size is:" + checkIsEffectJsonData2.length() + " layoutName is: " + ((Object) layoutName$com_oplus_card_widget_cardwidget));
        CardDataRepository cardDataRepository2 = INSTANCE;
        if (cardDataRepository2.getLayoutUpdateTime$com_oplus_card_widget_cardwidget(str) != null) {
            z = false;
        }
        cardDataRepository2.setLayoutUpdateTime$com_oplus_card_widget_cardwidget(str, String.valueOf(System.currentTimeMillis()));
        cardDataRepository2.updateLayoutName$com_oplus_card_widget_cardwidget(str, layoutName$com_oplus_card_widget_cardwidget);
        cardDataRepository2.updateLayoutData$com_oplus_card_widget_cardwidget(str, loadFromAsset);
        return new Pair<>(loadFromAsset, Boolean.valueOf(z));
    }

    public final void registerLayoutHolder$com_oplus_card_widget_cardwidget(String str, ICardLayout iCardLayout) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(iCardLayout, "holder");
        Logger logger = Logger.INSTANCE;
        logger.d(TAG, "registerLayoutHolder key:" + str + " holder is " + iCardLayout);
        layoutNameHolder.put(str, iCardLayout);
    }

    public final void setLayoutUpdateTime$com_oplus_card_widget_cardwidget(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = new StringBuilder("setLayoutUpdateTime key:");
        sb.append(str);
        sb.append(" time is:");
        sb.append((Object) str2);
        sb.append(".paramCache=");
        ubo ubo = paramCache;
        sb.append(ubo);
        logger.d(TAG, sb.toString());
        if (ubo != null) {
            ubo.update(Intrinsics.stringPlus(TAG_UPDATE_TIME, str), str2);
        }
    }

    public final void unregisterLayoutHolder$com_oplus_card_widget_cardwidget(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Logger.INSTANCE.d(TAG, Intrinsics.stringPlus("unregisterLayoutHolder key:", str));
        layoutNameHolder.remove(str);
    }

    public final void updateLayoutData$com_oplus_card_widget_cardwidget(String str, byte[] bArr) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Logger logger = Logger.INSTANCE;
        StringBuilder a2 = yxh.a("updateLayoutData key:", str, " layoutDataSize:");
        if (bArr == null) {
            num = null;
        } else {
            num = Integer.valueOf(bArr.length);
        }
        a2.append(num);
        a2.append(".layoutDataSource=");
        nao nao = layoutDataSource;
        a2.append(nao);
        logger.d(TAG, a2.toString());
        if (nao != null) {
            nao.update(Intrinsics.stringPlus(TAG_LAYOUT_DATA, str), bArr);
        }
    }

    public final void updateLayoutName$com_oplus_card_widget_cardwidget(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(str2, BaseDataPack.KEY_LAYOUT_NAME);
        Logger logger = Logger.INSTANCE;
        StringBuilder a2 = xdo.a("updateLayoutName key:", str, " $ name:", str2, ".paramCache=");
        ubo ubo = paramCache;
        a2.append(ubo);
        logger.d(TAG, a2.toString());
        if (ubo != null) {
            ubo.update(Intrinsics.stringPlus(TAG_LAYOUT_NAME, str), str2);
        }
    }
}
