package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveCoverProXDRComponentCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class qwd {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9197a;
    public final Function1<NotificationAction, Unit> b;
    public final Lazy c = LazyKt.lazy(new rwd(this));

    /* compiled from: OliveCoverProXDRComponentCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $function;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Boolean, Unit> function1) {
            super(1);
            this.$function = function1;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "it");
            this.$function.invoke(Boolean.TRUE);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }
    }

    public qwd(Context context, OliveSection.n.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "postNotificationAction");
        this.f9197a = context;
        this.b = aVar;
    }

    public final void a(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "function");
        Bundle bundle = new Bundle();
        List list = (List) this.c.getValue();
        a aVar = new a(function1);
        b bVar = new b(this, function1);
        xfi xfi = xfi.INSTANCE;
        Intrinsics.checkNotNullParameter(list, "interceptors");
        Intrinsics.checkNotNullParameter(aVar, "onSuccessCallback");
        Intrinsics.checkNotNullParameter(bVar, "onFailCallback");
        Intrinsics.checkNotNullParameter(xfi, "onProgressCallback");
        new Bundle();
        Intrinsics.checkNotNullParameter(list, "interceptors");
        Intrinsics.checkNotNullParameter(bundle, "param");
        if (list.size() <= 0) {
            Intrinsics.checkNotNullParameter(bundle, "param");
            aVar.invoke((a) bundle);
            return;
        }
        ((hca) list.get(0)).a(new zfi(list, 1, bundle, aVar, bVar, xfi));
    }

    /* compiled from: OliveCoverProXDRComponentCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $function;
        final /* synthetic */ qwd this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qwd qwd, Function1<? super Boolean, Unit> function1) {
            super(1);
            this.this$0 = qwd;
            this.$function = function1;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "it");
            if (bundle.getBoolean("key_try_again")) {
                this.this$0.a(this.$function);
            } else {
                this.$function.invoke(Boolean.FALSE);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }
    }
}
