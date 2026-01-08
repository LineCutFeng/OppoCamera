package com.oplus.cardwidget.domain.pack;

import android.os.Bundle;
import com.oplus.aiunit.vision.aco;
import com.oplus.aiunit.vision.dco;
import com.oplus.aiunit.vision.q25;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.zm7;
import com.oplus.cardwidget.util.Logger;
import com.oplus.channel.client.utils.ClientDI;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\"\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H&J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001a²\u0006\u000e\u0010\u0019\u001a\u0004\u0018\u00010\u00118\nX\u0002"}, d2 = {"Lcom/oplus/cardwidget/domain/pack/BaseDataPack;", "", "", "dslData", "Lcom/oplus/aiunit/vision/q25;", "onPrepare", "", "widgetCode", "coder", "", "forceUpdate", "Landroid/os/Bundle;", "createPatch", "onProcess", "onPack", "", "getCardVersion", "Lcom/oplus/cardwidget/domain/pack/process/IDataCompress;", "dataCompress", "Lcom/oplus/cardwidget/domain/pack/process/IDataCompress;", "getDataCompress", "()Lcom/oplus/cardwidget/domain/pack/process/IDataCompress;", "<init>", "()V", "Companion", "instance", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes7.dex */
public abstract class BaseDataPack {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_DATA_COMPRESS = "compress";
    public static final String KEY_DATA_VERSION = "version";
    public static final String KEY_DSL_DATA = "data";
    public static final String KEY_DSL_NAME = "name";
    public static final String KEY_EXTRA_MSG = "extraMsg";
    public static final String KEY_FORCE_CHANGE_UI = "forceChange";
    public static final String KEY_LAYOUT_NAME = "layoutName";
    public static final String TAG = "Update.BaseDataPack";
    private final aco dataCompress = (aco) dco.a(TAG, a.f13249a);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/cardwidget/domain/pack/BaseDataPack$Companion;", "", "()V", "KEY_DATA_COMPRESS", "", "KEY_DATA_VERSION", "KEY_DSL_DATA", "KEY_DSL_NAME", "KEY_EXTRA_MSG", "KEY_FORCE_CHANGE_UI", "KEY_LAYOUT_NAME", "TAG", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<aco> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f13249a = new a();

        /* renamed from: com.oplus.cardwidget.domain.pack.BaseDataPack$a$a  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0618a implements Lazy<aco> {
            @Override // kotlin.Lazy
            public final aco getValue() {
                return null;
            }

            @Override // kotlin.Lazy
            public final boolean isInitialized() {
                return false;
            }
        }

        public a() {
            super(0);
        }

        /* renamed from: a */
        public final aco invoke() {
            Lazy<?> lazy;
            ClientDI clientDI = ClientDI.INSTANCE;
            if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(aco.class)) == null) {
                clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(aco.class).getSimpleName()) + "] are not injected");
                lazy = new C0618a();
            } else {
                Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(aco.class));
                if (lazy2 != null) {
                    lazy = lazy2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
                }
            }
            return a(lazy);
        }

        private static final aco a(Lazy<? extends aco> lazy) {
            return (aco) lazy.getValue();
        }
    }

    private final Bundle createPatch(String str, q25 q25, boolean z) {
        Pair<String, Integer> pair;
        byte[] a2 = q25.a();
        Logger logger = Logger.INSTANCE;
        StringBuilder b = zm7.b(str, " createPatch begin...newData size=");
        b.append(a2.length);
        logger.i(TAG, b.toString());
        aco aco = this.dataCompress;
        if (aco == null) {
            pair = null;
        } else {
            pair = aco.a(new String(a2, Charsets.UTF_8));
        }
        if (pair == null) {
            pair = new Pair<>("", 0);
        }
        Bundle a3 = yn.a("widget_code", str);
        a3.putString("data", pair.getFirst());
        a3.putInt(KEY_DATA_COMPRESS, pair.getSecond().intValue());
        a3.putBoolean(KEY_FORCE_CHANGE_UI, z);
        a3.putLong("version", getCardVersion());
        logger.debug(TAG, str, Intrinsics.stringPlus("layout data.first encompress size is ", Integer.valueOf(pair.getFirst().length())));
        return a3;
    }

    private final q25 onPrepare(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        Logger.INSTANCE.i(TAG, Intrinsics.stringPlus("onPrepare dslData size=", Integer.valueOf(bArr.length)));
        return new q25(bArr);
    }

    public long getCardVersion() {
        return 0;
    }

    public final aco getDataCompress() {
        return this.dataCompress;
    }

    public abstract boolean onPack(q25 q25);

    public Bundle onProcess(String str, byte[] bArr, boolean z) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(bArr, "dslData");
        Logger logger = Logger.INSTANCE;
        logger.debug(TAG, str, Intrinsics.stringPlus("onProcess begin... forceUpdate: ", Boolean.valueOf(z)));
        q25 onPrepare = onPrepare(bArr);
        if (onPrepare == null) {
            logger.error(TAG, str, "onProcess coder is null");
            return null;
        } else if (!onPack(onPrepare)) {
            return null;
        } else {
            logger.debug(TAG, str, "onProcess, onPack return true");
            return createPatch(str, onPrepare, z);
        }
    }
}
