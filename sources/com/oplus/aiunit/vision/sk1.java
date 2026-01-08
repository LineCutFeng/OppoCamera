package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.view.Window;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: BaseActivity.kt */
@SourceDebugExtension({"SMAP\nBaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/BaseActivity$checkWideGamutColor$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,886:1\n29#2:887\n81#3:888\n*S KotlinDebug\n*F\n+ 1 BaseActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/BaseActivity$checkWideGamutColor$1\n*L\n293#1:887\n293#1:888\n*E\n"})
/* loaded from: classes8.dex */
public final class sk1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BaseActivity this$0;

    /* compiled from: BaseActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.uikit.activity.BaseActivity$checkWideGamutColor$1$1$1$1", f = "BaseActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: BaseActivity.kt */
        /* renamed from: com.oplus.aiunit.vision.sk1$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0455a extends Lambda implements Function0<String> {
            public static final C0455a INSTANCE = new C0455a();

            public C0455a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkWideGamutColor] already delete cache files!";
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                bl5.b(context);
                kg8.H("BaseActivity", 3, C0455a.INSTANCE);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkWideGamutColor] color management not supported";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sk1(BaseActivity baseActivity) {
        super(0);
        this.this$0 = baseActivity;
    }

    /* JADX INFO: finally extract failed */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Application application = this.this$0.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        Context applicationContext = application.getApplicationContext();
        Unit unit = null;
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        c7a c7a = (c7a) (galleryApplication != null ? galleryApplication.a(c7a.class) : null);
        if (c7a != null) {
            BaseActivity baseActivity = this.this$0;
            try {
                synchronized (c7a.class) {
                    Window window = baseActivity.getWindow();
                    Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                    if (Intrinsics.areEqual(c7a.B1(window), Boolean.TRUE)) {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new a(null), 3, null);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
                AutoCloseableKt.closeFinally(c7a, null);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(c7a, th);
                    throw th2;
                }
            }
        }
        if (unit == null) {
            kg8.H("BaseActivity", 3, b.INSTANCE);
        }
    }
}
