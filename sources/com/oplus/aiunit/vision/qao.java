package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.oplus.cardwidget.serviceLayer.BaseInterfaceLayerProvider;
import com.oplus.cardwidget.util.Logger;
import com.oplus.channel.client.utils.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes7.dex */
public final class qao implements oco<ybo> {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f8894a = LazyKt.lazy(a.f8895a);
    public final LinkedHashMap b = new LinkedHashMap();

    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<ExecutorService> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f8895a = new a();

        public a() {
            super(0);
        }

        /* renamed from: a */
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    }

    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ qao f8896a;
        final /* synthetic */ String b;
        final /* synthetic */ Function1<byte[], Unit> c;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super byte[], kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qao qao, String str, Function1<? super byte[], Unit> function1) {
            super(0);
            this.f8896a = qao;
            this.b = str;
            this.c = function1;
        }

        public final void a() {
            this.f8896a.b.put(this.b, this.c);
            Logger.INSTANCE.d("Facade.CardClientFacade", Intrinsics.stringPlus("--observe : widgetCode : ", this.b));
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Bundle f8897a;
        final /* synthetic */ qao b;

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

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Bundle bundle, qao qao) {
            super(0);
            this.f8897a = bundle;
            this.b = qao;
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

        /* JADX WARNING: Removed duplicated region for block: B:17:0x007c  */
        /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a() {
            /*
                r6 = this;
                android.os.Bundle r0 = r6.f8897a
                java.lang.String r1 = "widget_code"
                java.lang.String r0 = r0.getString(r1)
                java.lang.String r1 = "Facade.CardClientFacade"
                if (r0 != 0) goto L_0x000d
                goto L_0x006f
            L_0x000d:
                com.oplus.aiunit.vision.qao r2 = r6.b
                android.os.Bundle r6 = r6.f8897a
                java.util.LinkedHashMap r2 = r2.b
                java.lang.Object r2 = r2.get(r0)
                kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
                com.oplus.cardwidget.util.Logger r3 = com.oplus.cardwidget.util.Logger.INSTANCE
                java.lang.String r4 = "post result to service"
                r3.debug(r1, r0, r4)
                if (r2 != 0) goto L_0x0023
                goto L_0x006f
            L_0x0023:
                com.oplus.channel.client.utils.ClientDI r0 = com.oplus.channel.client.utils.ClientDI.INSTANCE
                java.util.concurrent.ConcurrentHashMap r3 = r0.getSingleInstanceMap()
                java.lang.Class<com.oplus.aiunit.vision.ido> r4 = com.oplus.aiunit.vision.ido.class
                kotlin.reflect.KClass r5 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r4)
                java.lang.Object r3 = r3.get(r5)
                if (r3 != 0) goto L_0x0059
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r5 = "the class of ["
                r3.<init>(r5)
                kotlin.reflect.KClass r4 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r4)
                java.lang.String r4 = r4.getSimpleName()
                r3.append(r4)
                java.lang.String r4 = "] are not injected"
                r3.append(r4)
                java.lang.String r3 = r3.toString()
                r0.onError(r3)
                com.oplus.aiunit.vision.qao$c$a r0 = new com.oplus.aiunit.vision.qao$c$a
                r0.<init>()
                goto L_0x0069
            L_0x0059:
                java.util.concurrent.ConcurrentHashMap r0 = r0.getSingleInstanceMap()
                kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r4)
                java.lang.Object r0 = r0.get(r3)
                if (r0 == 0) goto L_0x0084
                kotlin.Lazy r0 = (kotlin.Lazy) r0
            L_0x0069:
                com.oplus.aiunit.vision.ido r0 = a(r0)
                if (r0 != 0) goto L_0x0071
            L_0x006f:
                r6 = 0
                goto L_0x007a
            L_0x0071:
                byte[] r6 = r0.a(r6)
                r2.invoke(r6)
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
            L_0x007a:
                if (r6 != 0) goto L_0x0083
                com.oplus.cardwidget.util.Logger r6 = com.oplus.cardwidget.util.Logger.INSTANCE
                java.lang.String r0 = "widgetCode is null when post data"
                r6.e(r1, r0)
            L_0x0083:
                return
            L_0x0084:
                java.lang.NullPointerException r6 = new java.lang.NullPointerException
                java.lang.String r0 = "null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>"
                r6.<init>(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qao.c.a():void");
        }
    }

    /* loaded from: classes7.dex */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8898a;
        final /* synthetic */ qao b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, qao qao) {
            super(0);
            this.f8898a = str;
            this.b = qao;
        }

        public final void a() {
            Logger.INSTANCE.d("Facade.CardClientFacade", Intrinsics.stringPlus("--unObserve : widgetCode : ", this.f8898a));
            this.b.b.remove(this.f8898a);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.zco
    public final void a(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "data");
        e(new c(bundle, this));
    }

    @Override // com.oplus.aiunit.vision.oco
    public final void b(String str, Function1<? super byte[], Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        e(new b(this, str, function1));
    }

    @Override // com.oplus.aiunit.vision.oco
    public final void c(List list, BaseInterfaceLayerProvider.f fVar) {
        Intrinsics.checkNotNullParameter(list, "observeIds");
        Intrinsics.checkNotNullParameter(fVar, NotificationCompat.CATEGORY_CALL);
        e(new tao(list, fVar));
    }

    @Override // com.oplus.aiunit.vision.oco
    public final void d(byte[] bArr, BaseInterfaceLayerProvider.g gVar) {
        Intrinsics.checkNotNullParameter(bArr, "reqData");
        Intrinsics.checkNotNullParameter(gVar, NotificationCompat.CATEGORY_CALL);
        e(new uao(bArr, gVar));
    }

    public final void e(Function0<Unit> function0) {
        ((ExecutorService) this.f8894a.getValue()).submit(new am2(function0, 3));
    }

    @Override // com.oplus.aiunit.vision.oco
    public final void unObserve(String str) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        e(new d(str, this));
    }
}
