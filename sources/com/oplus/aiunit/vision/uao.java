package com.oplus.aiunit.vision;

import com.oplus.cardwidget.util.Logger;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.ClientDI;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class uao extends Lambda implements Function0<Unit> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ byte[] f10728a;
    final /* synthetic */ Function1<ybo, Unit> b;

    /* loaded from: classes7.dex */
    public static final class a implements Lazy<ido> {
        @Override // kotlin.Lazy
        public final ido getValue() {
            return null;
        }

        @Override // kotlin.Lazy
        public final boolean isInitialized() {
            return false;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.ybo, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uao(byte[] bArr, Function1<? super ybo, Unit> function1) {
        super(0);
        this.f10728a = bArr;
        this.b = function1;
    }

    private static final ido a(Lazy<? extends ido> lazy) {
        return (ido) lazy.getValue();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        a();
        return Unit.INSTANCE;
    }

    public final void a() {
        Lazy<?> lazy;
        Map<String, String> map;
        String str;
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ido.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ido.class).getSimpleName()) + "] are not injected");
            lazy = new a();
        } else {
            Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ido.class));
            if (lazy2 != null) {
                lazy = lazy2;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
            }
        }
        ido a2 = a(lazy);
        zao a3 = a2 == null ? null : a2.a(this.f10728a);
        if (a3 != null && a3.b == 2 && (map = a3.c) != null && (str = map.get(Action.LIFE_CIRCLE_KEY)) != null) {
            Function1<ybo, Unit> function1 = this.b;
            String str2 = a3.f12914a;
            ybo ybo = new ybo(str2, str);
            Intrinsics.stringPlus(Thread.currentThread().getName(), "Facade.CardClientFacade");
            System.currentTimeMillis();
            function1.invoke(ybo);
            Logger.INSTANCE.debug("Facade.CardClientFacade", str2, Intrinsics.stringPlus("request action: ", str));
        }
    }
}
