package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.helper.function.restrict.RestrictWatermarkGuideDialogBuilder;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: RestrictWatermarkPopupHelper.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkPopupHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkPopupHelper.kt\ncom/oplus/gallery/basebiz/helper/restrict/RestrictWatermarkPopupHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,203:1\n29#2:204\n29#2:206\n81#3:205\n81#3:207\n*S KotlinDebug\n*F\n+ 1 RestrictWatermarkPopupHelper.kt\ncom/oplus/gallery/basebiz/helper/restrict/RestrictWatermarkPopupHelper\n*L\n115#1:204\n174#1:206\n115#1:205\n174#1:207\n*E\n"})
/* loaded from: classes8.dex */
public final class b3j {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2207a;
    public final Lazy b = LazyKt.lazy(c3j.INSTANCE);

    /* compiled from: RestrictWatermarkPopupHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f2208a;
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public final int f;

        public a() {
            this(63, null, null, null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f2208a, aVar.f2208a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && this.f == aVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            String str = this.f2208a;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return Integer.hashCode(this.f) + nl.b(this.e, nl.b(this.d, nl.b(this.c, nl.b(this.b, i * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RestrictWatermarkGuidePopData(guidePopId=");
            sb.append(this.f2208a);
            sb.append(", pictureFilepath=");
            sb.append(this.b);
            sb.append(", titleText=");
            sb.append(this.c);
            sb.append(", descriptionText=");
            sb.append(this.d);
            sb.append(", confirmText=");
            sb.append(this.e);
            sb.append(", hasShown=");
            return kj1.a(sb, this.f, ')');
        }

        public a(int i, String str, String str2, String str3, String str4) {
            str = (i & 2) != 0 ? "" : str;
            str2 = (i & 4) != 0 ? "" : str2;
            str3 = (i & 8) != 0 ? "" : str3;
            str4 = (i & 16) != 0 ? "" : str4;
            Intrinsics.checkNotNullParameter(str, "pictureFilepath");
            Intrinsics.checkNotNullParameter(str2, "titleText");
            Intrinsics.checkNotNullParameter(str3, "descriptionText");
            Intrinsics.checkNotNullParameter(str4, "confirmText");
            this.f2208a = null;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = 0;
        }
    }

    /* compiled from: RestrictWatermarkPopupHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkWatermarkPopupIsShow] is not support watermark master";
        }
    }

    /* compiled from: RestrictWatermarkPopupHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.helper.restrict.RestrictWatermarkPopupHelper$checkWatermarkPopupIsShow$2", f = "RestrictWatermarkPopupHelper.kt", i = {0}, l = {100}, m = "invokeSuspend", n = {"data"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nRestrictWatermarkPopupHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkPopupHelper.kt\ncom/oplus/gallery/basebiz/helper/restrict/RestrictWatermarkPopupHelper$checkWatermarkPopupIsShow$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,203:1\n1603#2,9:204\n1855#2:213\n1856#2:215\n1612#2:216\n1#3:214\n1#3:217\n*S KotlinDebug\n*F\n+ 1 RestrictWatermarkPopupHelper.kt\ncom/oplus/gallery/basebiz/helper/restrict/RestrictWatermarkPopupHelper$checkWatermarkPopupIsShow$2\n*L\n64#1:204,9\n64#1:213\n64#1:215\n64#1:216\n64#1:214\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ b3j this$0;

        /* compiled from: RestrictWatermarkPopupHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.ObjectRef<v1j> $data;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.ObjectRef<v1j> objectRef) {
                super(0);
                this.$data = objectRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[guideDialogShow] data: " + this.$data.element.e + ", " + this.$data.element.f + ", " + this.$data.element.c + ", " + this.$data.element.g;
            }
        }

        /* compiled from: RestrictWatermarkPopupHelper.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ v1j $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(v1j v1j) {
                super(0);
                this.$it = v1j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "pop imagePath is not exist: " + this.$it.c;
            }
        }

        /* compiled from: RestrictWatermarkPopupHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.basebiz.helper.restrict.RestrictWatermarkPopupHelper$checkWatermarkPopupIsShow$2$3$2", f = "RestrictWatermarkPopupHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.b3j$c$c  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0103c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ a $showData;
            int label;
            final /* synthetic */ b3j this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0103c(b3j b3j, a aVar, Continuation<? super C0103c> continuation) {
                super(2, continuation);
                this.this$0 = b3j;
                this.$showData = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0103c(this.this$0, this.$showData, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    b3j b3j = this.this$0;
                    a aVar = this.$showData;
                    b3j.getClass();
                    AlertDialog show = new RestrictWatermarkGuideDialogBuilder(b3j.f2207a, aVar).show();
                    if (show != null) {
                        show.setOnDismissListener(new a3j(b3j));
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0103c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: RestrictWatermarkPopupHelper.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[checkWatermarkPopupIsShow] data: is null ");
                Handler handler = CTAHelper.f13463a;
                sb.append(CTAHelper.h());
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(b3j b3j, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = b3j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:89:0x0061 */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0061 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r0v3. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r2v6. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r9v1. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r10v1. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r11v0. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r2v12. Raw type applied. Possible types: T */
        /* JADX WARN: Type inference failed for: r2v18, types: [T] */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r2v31 */
        /* JADX WARNING: Unknown variable types count: 2 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
            // Method dump skipped, instructions count: 444
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b3j.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b3j(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        this.f2207a = fragmentActivity;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable, java.util.List] */
    public static final List a(b3j b3j) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        b3j.getClass();
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(ika.class);
        } else {
            autoCloseable = th;
        }
        ika ika = (ika) autoCloseable;
        if (ika == null) {
            return th;
        }
        try {
            return ika.e2();
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(ika, th);
            }
        }
    }

    public final void b() {
        if (!((Boolean) this.b.getValue()).booleanValue()) {
            kg8.c("RestrictWatermarkPopupHelper", 3, b.INSTANCE);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new c(this, null), 2, null);
        }
    }
}
