package com.oplus.gallery.widgetlib.provider;

import android.app.Application;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.os.SystemClock;
import android.provider.Settings;
import androidx.annotation.MainThread;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.a3o;
import com.oplus.aiunit.vision.b9n;
import com.oplus.aiunit.vision.c3o;
import com.oplus.aiunit.vision.d3o;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.e3o;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m3o;
import com.oplus.aiunit.vision.ogl;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.whg;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zr2;
import com.oplus.aiunit.vision.zt4;
import com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.widgetpage.ui.cardwidget.item.WidgetView;
import com.oplus.gallery.widgetpage.ui.cardwidget.item.WidgetView$onResume$1;
import com.oplus.gallery.widgetpage.ui.cardwidget.item.WidgetViewModel;
import com.oplus.gallery.widgetpage.ui.cardwidget.set.WidgetSetViewModel;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GalleryCardWidgetProvider.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 82\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b6\u00107J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0003J\b\u0010\u0007\u001a\u00020\u0005H\u0003J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0007J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0002H\u0017R\u0016\u0010\u001d\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R7\u0010+\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020&0%j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020&`'8BX\u0002¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R \u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00110/8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u0002028BX\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u0006:"}, d2 = {"Lcom/oplus/gallery/widgetlib/provider/GalleryCardWidgetProvider;", "Lcom/oplus/cardwidget/serviceLayer/AppCardWidgetProvider;", "", "widgetCode", "getOldWidgetCode", "", "registerContentChangedListener", "unregisterContentChangedListener", "", "onCreate", "getCardLayoutName", "Landroid/content/Context;", "context", "onResume", "onPause", "subscribed", "unSubscribed", "", "widgetCodes", "onCardsObserve", "Lcom/oplus/aiunit/vision/b9n;", "userOpPermittedEvent", "onUserOpPermitted", "onRenderFail", "Landroid/net/Uri;", "uri", RequestParamConstant.RSP_KEY_MODE, "Landroid/os/ParcelFileDescriptor;", "openFile", "isContentChangedListenerRegistered", "Z", "Lcom/oplus/gallery/widgetpage/ui/cardwidget/set/WidgetSetViewModel;", "widgetSetViewModel$delegate", "Lkotlin/Lazy;", "getWidgetSetViewModel", "()Lcom/oplus/gallery/widgetpage/ui/cardwidget/set/WidgetSetViewModel;", "widgetSetViewModel", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "renderFailRecord$delegate", "getRenderFailRecord", "()Ljava/util/HashMap;", "renderFailRecord", "", "lastResetRetryRecordTime", "J", "Landroidx/lifecycle/Observer;", "observer", "Landroidx/lifecycle/Observer;", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "application", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "widgetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGalleryCardWidgetProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryCardWidgetProvider.kt\ncom/oplus/gallery/widgetlib/provider/GalleryCardWidgetProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,265:1\n1#2:266\n1855#3,2:267\n*S KotlinDebug\n*F\n+ 1 GalleryCardWidgetProvider.kt\ncom/oplus/gallery/widgetlib/provider/GalleryCardWidgetProvider\n*L\n65#1:267,2\n*E\n"})
/* loaded from: classes11.dex */
public final class GalleryCardWidgetProvider extends AppCardWidgetProvider {
    private static final String AUTHORITY = "com.oplus.gallery.widget";
    public static final a Companion = new a();
    private static final int MATCH_APP_CACHE_WIDGET_IMAGE = 1;
    private static final int MATCH_APP_FILES_WIDGET_IMAGE = 2;
    private static final String PATH_WIDGET_IMAGE = "widget_image";
    private static final String PATH_WIDGET_IMAGE_V2 = "widget_image_v2";
    private static final int RENDER_RETRY_COUNT = 3;
    private static final int RETRY_RESET_INTERVAL = 600000;
    private static final String TAG = "GalleryCardWidgetProvider";
    private static final UriMatcher URI_MATCHER;
    private boolean isContentChangedListenerRegistered;
    private final Lazy widgetSetViewModel$delegate = LazyKt.lazy(new j(this));
    private final Lazy renderFailRecord$delegate = LazyKt.lazy(h.INSTANCE);
    private long lastResetRetryRecordTime = SystemClock.uptimeMillis();
    private final Observer<List<String>> observer = new whg(this, 1);

    /* compiled from: GalleryCardWidgetProvider.kt */
    @SourceDebugExtension({"SMAP\nGalleryCardWidgetProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryCardWidgetProvider.kt\ncom/oplus/gallery/widgetlib/provider/GalleryCardWidgetProvider$Companion\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,265:1\n29#2:266\n*S KotlinDebug\n*F\n+ 1 GalleryCardWidgetProvider.kt\ncom/oplus/gallery/widgetlib/provider/GalleryCardWidgetProvider$Companion\n*L\n263#1:266\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a {
    }

    /* compiled from: GalleryCardWidgetProvider.kt */
    @DebugMetadata(c = "com.oplus.gallery.widgetlib.provider.GalleryCardWidgetProvider$onCardsObserve$1", f = "GalleryCardWidgetProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $widgetCodes;
        int label;
        final /* synthetic */ GalleryCardWidgetProvider this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<String> list, GalleryCardWidgetProvider galleryCardWidgetProvider, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$widgetCodes = list;
            this.this$0 = galleryCardWidgetProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$widgetCodes, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$widgetCodes.isEmpty()) {
                    this.this$0.registerContentChangedListener();
                } else {
                    this.this$0.unregisterContentChangedListener();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GalleryCardWidgetProvider.kt */
    @DebugMetadata(c = "com.oplus.gallery.widgetlib.provider.GalleryCardWidgetProvider$onPause$1", f = "GalleryCardWidgetProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $widgetCode;
        int label;
        final /* synthetic */ GalleryCardWidgetProvider this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(GalleryCardWidgetProvider galleryCardWidgetProvider, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = galleryCardWidgetProvider;
            this.$widgetCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$widgetCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WidgetView widgetView;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.getWidgetSetViewModel().onPause();
                m3o m3o = m3o.f7029a;
                String str = this.$widgetCode;
                m3o.getClass();
                Intrinsics.checkNotNullParameter(str, "widgetCode");
                WeakReference<WidgetView> weakReference = m3o.b.get(str);
                if (weakReference != null) {
                    widgetView = weakReference.get();
                } else {
                    widgetView = null;
                }
                if (widgetView != null) {
                    zr2.e(new StringBuilder("onPause: "), widgetView.f15922a, "WidgetView", null);
                    widgetView.b.onPause();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GalleryCardWidgetProvider.kt */
    @DebugMetadata(c = "com.oplus.gallery.widgetlib.provider.GalleryCardWidgetProvider$onRenderFail$1", f = "GalleryCardWidgetProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $widgetCode;
        int label;
        final /* synthetic */ GalleryCardWidgetProvider this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(GalleryCardWidgetProvider galleryCardWidgetProvider, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = galleryCardWidgetProvider;
            this.$widgetCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, this.$widgetCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (SystemClock.uptimeMillis() - this.this$0.lastResetRetryRecordTime > 600000) {
                    this.this$0.getRenderFailRecord().clear();
                    this.this$0.lastResetRetryRecordTime = SystemClock.uptimeMillis();
                    kg8.e(GalleryCardWidgetProvider.TAG, "onRenderFail reset retry records", null);
                }
                Integer num = (Integer) this.this$0.getRenderFailRecord().get(this.$widgetCode);
                if (num == null) {
                    num = Boxing.boxInt(0);
                }
                int intValue = num.intValue();
                if (intValue >= 3) {
                    kg8.o(GalleryCardWidgetProvider.TAG, "onRenderFail retry count limit!", null);
                    return Unit.INSTANCE;
                }
                this.this$0.getRenderFailRecord().put(this.$widgetCode, Boxing.boxInt(intValue + 1));
                m3o m3o = m3o.f7029a;
                Application application = this.this$0.getApplication();
                String str = this.$widgetCode;
                m3o.getClass();
                m3o.a(application, str).b();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GalleryCardWidgetProvider.kt */
    @DebugMetadata(c = "com.oplus.gallery.widgetlib.provider.GalleryCardWidgetProvider$onResume$2$1", f = "GalleryCardWidgetProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WidgetView $it;
        int label;
        final /* synthetic */ GalleryCardWidgetProvider this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(GalleryCardWidgetProvider galleryCardWidgetProvider, WidgetView widgetView, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = galleryCardWidgetProvider;
            this.$it = widgetView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.getWidgetSetViewModel().onResume();
                WidgetView widgetView = this.$it;
                zr2.e(new StringBuilder("onResume: "), widgetView.f15922a, "WidgetView", null);
                WidgetViewModel widgetViewModel = widgetView.b;
                widgetViewModel.c.setValue(null);
                widgetViewModel.e.observeForever(new WidgetView$onResume$1(widgetView));
                widgetViewModel.onResume();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GalleryCardWidgetProvider.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ String $mode;
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Uri uri, String str) {
            super(0);
            this.$uri = uri;
            this.$mode = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "openFile uri = " + this.$uri + " mode = " + this.$mode;
        }
    }

    /* compiled from: GalleryCardWidgetProvider.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ String $mode;
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Uri uri, String str) {
            super(0);
            this.$uri = uri;
            this.$mode = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("openFile uri = ");
            sb.append(this.$uri);
            sb.append(" mode = ");
            return vdo.a(sb, this.$mode, " not match");
        }
    }

    /* compiled from: GalleryCardWidgetProvider.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function0<HashMap<String, Integer>> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, Integer> invoke() {
            return new HashMap<>();
        }
    }

    /* compiled from: GalleryCardWidgetProvider.kt */
    /* loaded from: classes11.dex */
    public static final class j extends Lambda implements Function0<WidgetSetViewModel> {
        final /* synthetic */ GalleryCardWidgetProvider this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(GalleryCardWidgetProvider galleryCardWidgetProvider) {
            super(0);
            this.this$0 = galleryCardWidgetProvider;
        }

        @Override // kotlin.jvm.functions.Function0
        public final WidgetSetViewModel invoke() {
            return new WidgetSetViewModel(this.this$0.getApplication());
        }
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        uriMatcher.addURI(AUTHORITY, "widget_image/*", 1);
        uriMatcher.addURI(AUTHORITY, "widget_image_v2/*", 2);
        URI_MATCHER = uriMatcher;
    }

    /* access modifiers changed from: private */
    public final Application getApplication() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Application");
        return (Application) context;
    }

    private final String getOldWidgetCode(String str) {
        try {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Settings.Secure.getString(context.getContentResolver(), str);
        } catch (SecurityException unused) {
            if3.b("get old widget code fail, widgetCode = ", str, TAG, null);
            return null;
        }
    }

    /* access modifiers changed from: private */
    public final HashMap<String, Integer> getRenderFailRecord() {
        return (HashMap) this.renderFailRecord$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final WidgetSetViewModel getWidgetSetViewModel() {
        return (WidgetSetViewModel) this.widgetSetViewModel$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public static final void observer$lambda$1(GalleryCardWidgetProvider galleryCardWidgetProvider, List list) {
        Intrinsics.checkNotNullParameter(galleryCardWidgetProvider, "this$0");
        Intrinsics.checkNotNullParameter(list, "widgetCodeList");
        kg8.e(TAG, "onChanged: size=" + list.size(), null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m3o m3o = m3o.f7029a;
            Application application = galleryCardWidgetProvider.getApplication();
            m3o.getClass();
            m3o.a(application, (String) it.next()).b();
        }
    }

    /* access modifiers changed from: private */
    @MainThread
    public final void registerContentChangedListener() {
        kg8.e(TAG, "registerContentChangedListener", null);
        if (!this.isContentChangedListenerRegistered) {
            getWidgetSetViewModel().d.observeForever(this.observer);
            WidgetSetViewModel widgetSetViewModel = getWidgetSetViewModel();
            widgetSetViewModel.getClass();
            kg8.e("WidgetSetViewModel", "registerContentChangedListener", null);
            widgetSetViewModel.C().reload();
            widgetSetViewModel.C().registerContentChangedListener(widgetSetViewModel.b);
            this.isContentChangedListenerRegistered = true;
        }
    }

    /* access modifiers changed from: private */
    @MainThread
    public final void unregisterContentChangedListener() {
        kg8.e(TAG, "unregisterContentChangedListener", null);
        if (this.isContentChangedListenerRegistered) {
            getWidgetSetViewModel().d.removeObserver(this.observer);
            WidgetSetViewModel widgetSetViewModel = getWidgetSetViewModel();
            widgetSetViewModel.getClass();
            kg8.e("WidgetSetViewModel", "unregisterContentChangedListener", null);
            widgetSetViewModel.C().unregisterContentChangedListener(widgetSetViewModel.b);
            this.isContentChangedListenerRegistered = false;
        }
    }

    @Override // com.oplus.cardwidget.dataLayer.repo.ICardLayout
    public String getCardLayoutName(String str) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        kg8.e(TAG, "getCardLayoutName widgetCode = " + str, null);
        return "widget_image_2x2.json";
    }

    @Override // com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider, com.oplus.cardwidget.domain.state.ICardState
    public void onCardsObserve(Context context, List<String> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "widgetCodes");
        super.onCardsObserve(context, list);
        kg8.e(TAG, "onCardsObserve widgetCodes = " + list, null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new b(list, this, null), 2, null);
    }

    @Override // com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider, com.oplus.cardwidget.serviceLayer.BaseCardStrategyProvider, com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public boolean onCreate() {
        fh2.b.b(0, this);
        qi8.d("GalleryCardWidgetProvider.onCreate");
        boolean onCreate = super.onCreate();
        qi8.g();
        return onCreate;
    }

    @Override // com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider, com.oplus.cardwidget.domain.state.ICardState
    public void onPause(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        super.onPause(context, str);
        if3.b("onPause widgetCode = ", str, TAG, null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new c(this, str, null), 2, null);
    }

    @Override // com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider, com.oplus.cardwidget.domain.state.ICardState
    public void onRenderFail(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        super.onRenderFail(context, str);
        if3.b("onRenderFail widgetCode = ", str, TAG, null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new d(this, str, null), 2, null);
    }

    @Override // com.oplus.cardwidget.domain.state.ICardState
    public void onResume(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        kg8.e(TAG, "onResume widgetCode = " + str, null);
        m3o m3o = m3o.f7029a;
        Application application = getApplication();
        m3o.getClass();
        WidgetView a2 = m3o.a(application, str);
        if (!(!a2.b.F())) {
            a2 = null;
        }
        if (a2 != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new e(this, a2, null), 2, null);
        }
    }

    @ogl
    public final void onUserOpPermitted(b9n b9n) {
        Intrinsics.checkNotNullParameter(b9n, "userOpPermittedEvent");
        WidgetSetViewModel widgetSetViewModel = getWidgetSetViewModel();
        widgetSetViewModel.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new d3o(widgetSetViewModel, null), 2, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0068  */
    @Override // android.content.ContentProvider
    @android.annotation.SuppressLint({"getLastPathSegmentRisk"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.os.ParcelFileDescriptor openFile(android.net.Uri r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.oplus.gallery.widgetlib.provider.GalleryCardWidgetProvider$f r0 = new com.oplus.gallery.widgetlib.provider.GalleryCardWidgetProvider$f
            r0.<init>(r9, r10)
            java.lang.String r1 = "GalleryCardWidgetProvider"
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            android.content.Context r0 = r8.getContext()
            r3 = 0
            if (r0 != 0) goto L_0x001d
            return r3
        L_0x001d:
            android.content.UriMatcher r4 = com.oplus.gallery.widgetlib.provider.GalleryCardWidgetProvider.URI_MATCHER
            int r4 = r4.match(r9)
            r5 = 1
            java.lang.String r6 = "widget_image"
            java.lang.String r7 = "context"
            if (r4 == r5) goto L_0x0045
            r5 = 2
            if (r4 == r5) goto L_0x002e
            goto L_0x005c
        L_0x002e:
            java.lang.String r4 = r9.getLastPathSegment()
            if (r4 == 0) goto L_0x005c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r7)
            com.oplus.aiunit.vision.tt7 r5 = new com.oplus.aiunit.vision.tt7
            java.io.File r0 = r0.getFilesDir()
            r5.<init>(r0, r6)
            com.oplus.aiunit.vision.tt7 r0 = com.oplus.aiunit.vision.su7.b(r5, r4)
            goto L_0x005d
        L_0x0045:
            java.lang.String r4 = r9.getLastPathSegment()
            if (r4 == 0) goto L_0x005c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r7)
            com.oplus.aiunit.vision.tt7 r5 = new com.oplus.aiunit.vision.tt7
            java.io.File r0 = r0.getCacheDir()
            r5.<init>(r0, r6)
            com.oplus.aiunit.vision.tt7 r0 = com.oplus.aiunit.vision.su7.b(r5, r4)
            goto L_0x005d
        L_0x005c:
            r0 = r3
        L_0x005d:
            if (r0 == 0) goto L_0x0068
            r8 = 268435456(0x10000000, float:2.524355E-29)
            java.io.File r9 = r0.b
            android.os.ParcelFileDescriptor r8 = android.os.ParcelFileDescriptor.open(r9, r8)
            return r8
        L_0x0068:
            com.oplus.gallery.widgetlib.provider.GalleryCardWidgetProvider$g r0 = new com.oplus.gallery.widgetlib.provider.GalleryCardWidgetProvider$g
            r0.<init>(r9, r10)
            r4 = 4
            com.oplus.aiunit.vision.kg8.s(r1, r2, r3, r0, r4)
            android.os.ParcelFileDescriptor r8 = super.openFile(r9, r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.widgetlib.provider.GalleryCardWidgetProvider.openFile(android.net.Uri, java.lang.String):android.os.ParcelFileDescriptor");
    }

    @Override // com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider, com.oplus.cardwidget.domain.state.ICardState
    public void subscribed(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        super.subscribed(context, str);
        if3.b("subscribed widgetCode = ", str, TAG, null);
        String oldWidgetCode = getOldWidgetCode(str);
        y41 y41 = y41.f12395a;
        if (oldWidgetCode != null) {
            m3o m3o = m3o.f7029a;
            Application application = getApplication();
            m3o.getClass();
            WidgetView a2 = m3o.a(application, str);
            WidgetViewModel widgetViewModel = a2.b;
            widgetViewModel.getClass();
            widgetViewModel.h = SystemClock.elapsedRealtime();
            widgetViewModel.g.compareAndSet(false, true);
            WidgetSetViewModel widgetSetViewModel = getWidgetSetViewModel();
            i iVar = new i(str, oldWidgetCode, a2);
            widgetSetViewModel.getClass();
            Intrinsics.checkNotNullParameter(str, "newWidgetCode");
            Intrinsics.checkNotNullParameter(oldWidgetCode, "oldWidgetCode");
            Intrinsics.checkNotNullParameter(iVar, Constants.METHOD_CALLBACK);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41, widgetSetViewModel.getReloadTask(Dispatchers.INSTANCE), null, new e3o(widgetSetViewModel, str, oldWidgetCode, iVar, null), 2, null);
            return;
        }
        WidgetSetViewModel widgetSetViewModel2 = getWidgetSetViewModel();
        widgetSetViewModel2.getClass();
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, widgetSetViewModel2.getReloadTask(Dispatchers.INSTANCE), null, new a3o(widgetSetViewModel2, str, null), 2, null);
    }

    @Override // com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider, com.oplus.cardwidget.domain.state.ICardState
    public void unSubscribed(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        super.unSubscribed(context, str);
        if3.b("unSubscribed widgetCode = ", str, TAG, null);
        WidgetSetViewModel widgetSetViewModel = getWidgetSetViewModel();
        widgetSetViewModel.getClass();
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new c3o(widgetSetViewModel, str, null), 2, null);
    }

    /* compiled from: GalleryCardWidgetProvider.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ String $oldWidgetCode;
        final /* synthetic */ String $widgetCode;
        final /* synthetic */ WidgetView $widgetView;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, String str2, WidgetView widgetView) {
            super(1);
            this.$widgetCode = str;
            this.$oldWidgetCode = str2;
            this.$widgetView = widgetView;
        }

        public final void invoke(boolean z) {
            StringBuilder a2 = ddo.a("subscribed changedResult:", z, ", newWidgetCode = ");
            a2.append(this.$widgetCode);
            a2.append(", oldWidgetCode = ");
            zr2.e(a2, this.$oldWidgetCode, GalleryCardWidgetProvider.TAG, null);
            this.$widgetView.b();
            this.$widgetView.b.g.compareAndSet(true, false);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }
}
