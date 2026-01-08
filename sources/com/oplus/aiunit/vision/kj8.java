package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.core.app.NotificationCompat;
import androidx.core.util.Pools;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.kj8;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryLayoutInflater.kt */
/* loaded from: classes9.dex */
public final class kj8 {

    /* renamed from: a  reason: collision with root package name */
    public final a f6344a;
    public final c c = c.c;
    public final Handler b = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.oplus.aiunit.vision.jj8
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            kj8 kj8 = kj8.this;
            Intrinsics.checkNotNullParameter(kj8, "this$0");
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            Object obj = message.obj;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.foundation.uikit.app.GalleryLayoutInflater.InflateRequest");
            kj8.b bVar = (kj8.b) obj;
            View view = bVar.d;
            if (view == null) {
                view = kj8.f6344a.inflate(bVar.c, bVar.b, false);
            }
            kj8.d dVar = bVar.e;
            if (dVar != null) {
                Intrinsics.checkNotNull(view);
                dVar.onInflateFinished(view, bVar.c, bVar.b);
            }
            kj8.c cVar = kj8.c;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(bVar, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
            bVar.e = null;
            bVar.f6346a = null;
            bVar.b = null;
            bVar.c = 0;
            bVar.d = null;
            cVar.f6347a.release(bVar);
            return true;
        }
    });

    /* compiled from: GalleryLayoutInflater.kt */
    /* loaded from: classes9.dex */
    public static final class a extends LayoutInflater {

        /* renamed from: a  reason: collision with root package name */
        public static final String[] f6345a = {"android.widget.", "android.webkit.", "android.app."};

        public a(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public final LayoutInflater cloneInContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "newContext");
            return new a(context);
        }

        @Override // android.view.LayoutInflater
        public final View onCreateView(String str, AttributeSet attributeSet) {
            View createView;
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(attributeSet, "attrs");
            String[] strArr = f6345a;
            for (int i = 0; i < 3; i++) {
                try {
                    createView = createView(str, strArr[i], attributeSet);
                } catch (ClassNotFoundException unused) {
                }
                if (createView != null) {
                    return createView;
                }
            }
            View onCreateView = super.onCreateView(str, attributeSet);
            Intrinsics.checkNotNullExpressionValue(onCreateView, "onCreateView(...)");
            return onCreateView;
        }
    }

    /* compiled from: GalleryLayoutInflater.kt */
    /* loaded from: classes9.dex */
    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public kj8 f6346a;
        public ViewGroup b;
        public int c;
        public View d;
        public d e;

        /* compiled from: GalleryLayoutInflater.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar) {
                super(0);
                this.this$0 = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "InflateRequest:run: success" + this.this$0.d;
            }
        }

        /* compiled from: GalleryLayoutInflater.kt */
        /* renamed from: com.oplus.aiunit.vision.kj8$b$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0293b extends Lambda implements Function0<String> {
            final /* synthetic */ Throwable $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0293b(Throwable th) {
                super(0);
                this.$it = th;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Failed to inflate resource in the background! Retrying on the UI thread = " + this.$it;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            View view;
            a aVar;
            Handler handler = null;
            try {
                Result.Companion companion = Result.Companion;
                kj8 kj8 = this.f6346a;
                if (kj8 == null || (aVar = kj8.f6344a) == null) {
                    view = null;
                } else {
                    view = aVar.inflate(this.c, this.b, false);
                }
                this.d = view;
                kg8.c("GalleryLayoutInflater", 3, new a(this));
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                kg8.H("GalleryLayoutInflater", 3, new C0293b(r4));
            }
            kj8 kj82 = this.f6346a;
            if (kj82 != null) {
                handler = kj82.b;
            }
            Message.obtain(handler, 0, this).sendToTarget();
        }
    }

    /* compiled from: GalleryLayoutInflater.kt */
    /* loaded from: classes9.dex */
    public static final class c extends HandlerThread {
        public static final c c;

        /* renamed from: a  reason: collision with root package name */
        public final Pools.SynchronizedPool<b> f6347a = new Pools.SynchronizedPool<>(10);
        public Handler b;

        static {
            c cVar = new c();
            c = cVar;
            cVar.start();
        }

        public c() {
            super("InflateThread");
        }
    }

    /* compiled from: GalleryLayoutInflater.kt */
    /* loaded from: classes9.dex */
    public interface d {
        void onInflateFinished(View view, @LayoutRes int i, ViewGroup viewGroup);
    }

    public kj8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6344a = new a(context);
    }

    public final void a(@LayoutRes int i, ViewGroup viewGroup, boolean z, d dVar) {
        Intrinsics.checkNotNullParameter(dVar, Constants.METHOD_CALLBACK);
        if (z) {
            View inflate = this.f6344a.inflate(i, viewGroup, false);
            if (inflate != null) {
                dVar.onInflateFinished(inflate, i, viewGroup);
                return;
            }
            return;
        }
        c cVar = this.c;
        b acquire = cVar.f6347a.acquire();
        if (acquire == null) {
            acquire = new b();
        }
        acquire.f6346a = this;
        acquire.c = i;
        acquire.b = viewGroup;
        acquire.e = dVar;
        Intrinsics.checkNotNullParameter(acquire, SearchProtocol.ARG_REQUEST);
        if (cVar.b == null) {
            cVar.b = new Handler(cVar.getLooper());
        }
        Handler handler = cVar.b;
        if (handler != null) {
            handler.post(acquire);
        }
    }
}
