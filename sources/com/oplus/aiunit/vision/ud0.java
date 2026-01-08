package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.mga;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheTaskDispatcher.kt */
/* loaded from: classes9.dex */
public final class ud0<T extends mga> extends eo<T> {
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: AlbumCacheTaskDispatcher.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0 {
        final /* synthetic */ ud0<T> this$0;

        /* compiled from: AlbumCacheTaskDispatcher.kt */
        /* renamed from: com.oplus.aiunit.vision.ud0$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class HandlerC0482a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ud0<T> f10758a;

            /* compiled from: AlbumCacheTaskDispatcher.kt */
            /* renamed from: com.oplus.aiunit.vision.ud0$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0483a extends Lambda implements Function0<String> {
                final /* synthetic */ Message $msg;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0483a(Message message) {
                    super(0);
                    this.$msg = message;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "handleMessage: what=" + this.$msg.what;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public HandlerC0482a(ud0<T> ud0, Looper looper) {
                super(looper);
                this.f10758a = ud0;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                if (message.what == 10000) {
                    ud0<T> ud0 = this.f10758a;
                    mga c = ud0.c();
                    if (c != null) {
                        c.run();
                    }
                    ud0.a("next");
                    return;
                }
                kg8.i("AlbumCacheTaskDispatcher", new C0483a(message), 2);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ud0<T> ud0) {
            super(0);
            this.this$0 = ud0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerC0482a invoke() {
            return new HandlerC0482a(this.this$0, ((HandlerThread) dm0.f3326a.getValue()).getLooper());
        }
    }

    /* compiled from: AlbumCacheTaskDispatcher.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $from;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.$from = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "runIfNeed: no task! from=" + this.$from;
        }
    }

    public ud0() {
        super(new ige());
    }

    public final void a(String str) {
        if (e()) {
            kg8.i("AlbumCacheTaskDispatcher", new b(str), 2);
        } else {
            ((Handler) this.b.getValue()).sendEmptyMessage(10000);
        }
    }
}
