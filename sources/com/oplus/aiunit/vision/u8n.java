package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.fr4;
import com.oplus.aiunit.vision.p8n;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiFlowInterceptors.kt */
/* loaded from: classes8.dex */
public abstract class u8n extends fr4 {
    public final Context b;
    public final a c;

    /* compiled from: UiFlowInterceptors.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* compiled from: UiFlowInterceptors.kt */
        /* renamed from: com.oplus.aiunit.vision.u8n$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0478a extends a {

            /* renamed from: a  reason: collision with root package name */
            public final int f10701a;
            public final int b;
            public final int c;

            public C0478a(int i, int i2, int i3) {
                this.f10701a = i;
                this.b = i2;
                this.c = i3;
            }
        }

        /* compiled from: UiFlowInterceptors.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {

            /* renamed from: a  reason: collision with root package name */
            public final int f10702a;

            public b(int i) {
                this.f10702a = i;
            }
        }

        /* compiled from: UiFlowInterceptors.kt */
        /* loaded from: classes8.dex */
        public static final class c extends a {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u8n(Context context, a aVar, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "userAgreementParams");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = context;
        this.c = aVar;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        p8n.a aVar2;
        p8n.a aVar3;
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        boolean z = !bq4.e("is_agree_user_agreement", false, 4);
        a aVar4 = this.c;
        p8n.a aVar5 = null;
        if (aVar4 instanceof a.c) {
            if (z) {
                ((a.c) aVar4).getClass();
                aVar2 = new p8n.a.C0384a(0);
            } else {
                ((a.c) aVar4).getClass();
                aVar2 = new p8n.a.b(0);
            }
        } else if (aVar4 instanceof a.C0478a) {
            a.C0478a aVar6 = (a.C0478a) aVar4;
            p8n.a.c cVar = new p8n.a.c(aVar6.f10701a);
            if (z) {
                aVar3 = new p8n.a.b(aVar6.c);
            } else {
                aVar3 = new p8n.a.C0384a(aVar6.b);
            }
            aVar5 = aVar3;
            aVar2 = cVar;
        } else if (aVar4 instanceof a.b) {
            aVar2 = new p8n.a.b(((a.b) aVar4).f10702a);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return new p8n(aVar2, aVar5, aVar);
    }
}
