package com.oplus.gallery.foundation.uikit.broadcast.bus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.foundation.uikit.broadcast.bus.HomeRecentListener$receiver$2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Dispatchers;

/* compiled from: HomeRecentListener.kt */
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String[] f14052a;
    public final Function1<String, Unit> b;
    public final Lazy c = LazyKt.lazy(new Function0<HomeRecentListener$receiver$2.AnonymousClass1>() { // from class: com.oplus.gallery.foundation.uikit.broadcast.bus.HomeRecentListener$receiver$2
        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            final a aVar = a.this;
            return new BroadcastReceiver() { // from class: com.oplus.gallery.foundation.uikit.broadcast.bus.HomeRecentListener$receiver$2.1

                /* compiled from: HomeRecentListener.kt */
                /* renamed from: com.oplus.gallery.foundation.uikit.broadcast.bus.HomeRecentListener$receiver$2$1$a */
                /* loaded from: classes9.dex */
                public static final class a extends Lambda implements Function0<String> {
                    final /* synthetic */ String $reason;
                    final /* synthetic */ a this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public a(String str, a aVar) {
                        super(0);
                        this.$reason = str;
                        this.this$0 = aVar;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "onReceive:reason = " + this.$reason + " ,support reasons = " + this.this$0.f14052a;
                    }
                }

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    String str;
                    if (intent != null) {
                        str = intent.getStringExtra("reason");
                    } else {
                        str = null;
                    }
                    a aVar2 = aVar;
                    kg8.i("HomeRecentListener", new a(str, aVar2), 2);
                    if (str != null && ArraysKt.contains(aVar2.f14052a, str)) {
                        aVar2.b.invoke(str);
                    }
                }
            };
        }
    });

    /* compiled from: HomeRecentListener.kt */
    /* renamed from: com.oplus.gallery.foundation.uikit.broadcast.bus.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0775a extends Lambda implements Function0<String> {
        public static final C0775a INSTANCE = new C0775a();

        public C0775a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "register:";
        }
    }

    /* compiled from: HomeRecentListener.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ a this$0;

        /* compiled from: HomeRecentListener.kt */
        /* renamed from: com.oplus.gallery.foundation.uikit.broadcast.bus.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0776a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0776a(Context context, a aVar) {
                super(0);
                this.$context = context;
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                nf2 nf2 = nf2.f7573a;
                IntentFilter intentFilter = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");
                nf2.getClass();
                nf2.e(this.$context, (HomeRecentListener$receiver$2.AnonymousClass1) this.this$0.c.getValue(), intentFilter);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, a aVar) {
            super(0);
            this.$context = context;
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            qi8.b("HomeRecentListener - register", new C0776a(this.$context, this.this$0));
        }
    }

    /* compiled from: HomeRecentListener.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ a this$0;

        /* compiled from: HomeRecentListener.kt */
        /* renamed from: com.oplus.gallery.foundation.uikit.broadcast.bus.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0777a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0777a(Context context, a aVar) {
                super(0);
                this.$context = context;
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                nf2.f7573a.getClass();
                nf2.i(this.$context, (HomeRecentListener$receiver$2.AnonymousClass1) this.this$0.c.getValue());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, a aVar) {
            super(0);
            this.$context = context;
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            qi8.b("HomeRecentListener - unregister", new C0777a(this.$context, this.this$0));
        }
    }

    public a(Function1 function1, String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "reasons");
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.f14052a = strArr;
        this.b = function1;
    }

    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.i("HomeRecentListener", C0775a.INSTANCE, 2);
        fw4.g(tfj.h(Dispatchers.INSTANCE), new b(context, this), 1);
    }

    public final void b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.e("HomeRecentListener", "unRegister: ", null);
        fw4.g(tfj.h(Dispatchers.INSTANCE), new c(context, this), 1);
    }
}
