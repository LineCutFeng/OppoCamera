package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuGooglePassScanActionRule.kt */
/* loaded from: classes8.dex */
public final class rag extends Lambda implements Function1<c89, Unit> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ sag this$0;

    /* compiled from: PhotoMenuGooglePassScanActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ c89 $googlePassScanInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(c89 c89) {
            super(0);
            this.$googlePassScanInfo = c89;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[execute] detect:" + this.$googlePassScanInfo;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rag(sag sag, qlc qlc, Function0<Unit> function0) {
        super(1);
        this.this$0 = sag;
        this.$mediaItem = qlc;
        this.$onDone = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(c89 c89) {
        invoke(c89);
        return Unit.INSTANCE;
    }

    public final void invoke(c89 c89) {
        kg8.c("PhotoMenuGooglePassScanActionRule", 3, new a(c89));
        if (c89 != null) {
            int i = 1;
            PendingIntent pendingIntent = c89.f2681a;
            if (pendingIntent != null) {
                sag sag = this.this$0;
                qlc qlc = this.$mediaItem;
                Bundle bundle = sag.j;
                if ((bundle != null ? bundle.getInt("add_to_google_wallet_click_source", 1) : 1) != 2) {
                    kg8.H("PhotoMenuGooglePassScanActionRule", 3, uag.INSTANCE);
                } else {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(sag.c), Dispatchers.getIO(), null, new vag(sag, qlc, c89, null), 2, null);
                }
                this.this$0.getClass();
                if (pendingIntent == null) {
                    kg8.H("PhotoMenuGooglePassScanActionRule", 3, nag.INSTANCE);
                } else {
                    try {
                        kve.a(pendingIntent);
                    } catch (PendingIntent.CanceledException e) {
                        kg8.s("PhotoMenuGooglePassScanActionRule", 3, null, new mag(e), 4);
                    }
                }
                sag sag2 = this.this$0;
                Bundle bundle2 = sag2.j;
                if (bundle2 != null) {
                    i = bundle2.getInt("add_to_google_wallet_click_source", 1);
                }
                String str = i == 2 ? "36" : "37";
                kg8.c("PhotoMenuGooglePassScanActionRule", 3, new tag(str));
                j3g.p(sag2, str, null, null, 6);
            }
        }
        this.$onDone.invoke();
    }
}
