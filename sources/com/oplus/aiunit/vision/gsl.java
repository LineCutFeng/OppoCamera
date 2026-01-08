package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Handler;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TableMonitor.kt */
/* loaded from: classes9.dex */
public final class gsl extends dn9 {
    public final /* synthetic */ mrl b;

    /* compiled from: TableMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ mrl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mrl mrl) {
            super(0);
            this.this$0 = mrl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.k() + ".diffParseHandler.sendEmptyMessage";
        }
    }

    /* compiled from: TableMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ mrl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(mrl mrl) {
            super(0);
            this.this$0 = mrl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            ((Handler) this.this$0.f.getValue()).removeMessages(0);
            return Boolean.valueOf(((Handler) this.this$0.f.getValue()).sendEmptyMessage(0));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gsl(Handler handler, mrl mrl) {
        super(handler);
        this.b = mrl;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        mrl mrl = this.b;
        qi8.c(new a(mrl), new b(mrl));
    }
}
