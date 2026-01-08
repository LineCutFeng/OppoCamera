package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.UiThread;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ThumbnailTransitionDrawable.kt */
@SourceDebugExtension({"SMAP\nThumbnailTransitionDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbnailTransitionDrawable.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/thumbnailtransition/ThumbnailTransitionDrawable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1855#2,2:960\n1#3:962\n*S KotlinDebug\n*F\n+ 1 ThumbnailTransitionDrawable.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/thumbnailtransition/ThumbnailTransitionDrawable\n*L\n391#1:960,2\n*E\n"})
/* loaded from: classes9.dex */
public final class o6m extends Drawable {
    public static final /* synthetic */ int o = 0;

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineScope f7908a;
    public final Function1<String, Boolean> b;
    public int c;
    public Function2<? super Drawable, ? super Drawable, Unit> d;
    public boolean e;
    public boolean f;
    public boolean g;
    public String h;
    public b i;
    public b j;
    public ValueAnimator k;
    public Function0<Unit> m;
    public c l = c.TRANSITION_NONE;
    public final Lazy n = LazyKt.lazy(u6m.INSTANCE);

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f7909a;

        public a(boolean z) {
            this.f7909a = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f7909a == ((a) obj).f7909a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f7909a);
        }

        public final String toString() {
            return lg2.c(new StringBuilder("DrawableLoaderOptions(isQuickAlreadyRotated="), this.f7909a, ')');
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final Drawable f7910a;
        public final PhotoItemViewData.ContentQuality b;
        public final PhotoItemViewData c;
        public final long d = System.currentTimeMillis();

        public b(Drawable drawable, PhotoItemViewData.ContentQuality contentQuality, PhotoItemViewData photoItemViewData) {
            Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
            this.f7910a = drawable;
            this.b = contentQuality;
            this.c = photoItemViewData;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f7910a, bVar.f7910a) && this.b == bVar.b && Intrinsics.areEqual(this.c, bVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            Drawable drawable = this.f7910a;
            if (drawable == null) {
                i = 0;
            } else {
                i = drawable.hashCode();
            }
            int i3 = i * 31;
            PhotoItemViewData.ContentQuality contentQuality = this.b;
            if (contentQuality != null) {
                i2 = contentQuality.hashCode();
            }
            return this.c.hashCode() + ((i3 + i2) * 31);
        }

        public final String toString() {
            Integer num;
            Integer num2;
            Integer num3;
            Integer num4;
            StringBuilder sb = new StringBuilder("[ thisHashCode = ");
            sb.append(hashCode());
            sb.append(", id = ");
            PhotoItemViewData photoItemViewData = this.c;
            sb.append(photoItemViewData.c);
            sb.append(", slot = ");
            sb.append(photoItemViewData.b);
            sb.append(", drawableHashCode = ");
            Rect rect = null;
            Drawable drawable = this.f7910a;
            if (drawable != null) {
                num = Integer.valueOf(drawable.hashCode());
            } else {
                num = null;
            }
            sb.append(num);
            sb.append(", contentQuality = ");
            sb.append(this.b);
            sb.append(", rotation=");
            if (drawable != null) {
                num2 = Integer.valueOf(xv5.b(drawable));
            } else {
                num2 = null;
            }
            sb.append(num2);
            sb.append(", intrinsicWidth = ");
            if (drawable != null) {
                num3 = Integer.valueOf(drawable.getIntrinsicWidth());
            } else {
                num3 = null;
            }
            sb.append(num3);
            sb.append(", intrinsicHeight = ");
            if (drawable != null) {
                num4 = Integer.valueOf(drawable.getIntrinsicHeight());
            } else {
                num4 = null;
            }
            sb.append(num4);
            sb.append(", bounds = ");
            if (drawable != null) {
                rect = drawable.getBounds();
            }
            sb.append(rect);
            sb.append(",initTimeMillis = ");
            return tmc.a(sb, this.d, "ms ]");
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes9.dex */
    public static final class c extends Enum<c> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c TRANSITION_NONE = new c("TRANSITION_NONE", 0, 0);
        public static final c TRANSITION_PREPARE_START = new c("TRANSITION_PREPARE_START", 1, 10);
        public static final c TRANSITION_WAIT = new c("TRANSITION_WAIT", 2, 20);
        public static final c TRANSITION_PREPARE_END = new c("TRANSITION_PREPARE_END", 3, 30);
        public static final c TRANSITION_STARTED = new c("TRANSITION_STARTED", 4, 40);
        public static final c TRANSITION_RUNNING = new c("TRANSITION_RUNNING", 5, 50);
        public static final c TRANSITION_END = new c("TRANSITION_END", 6, 60);

        private static final /* synthetic */ c[] $values() {
            return new c[]{TRANSITION_NONE, TRANSITION_PREPARE_START, TRANSITION_WAIT, TRANSITION_PREPARE_END, TRANSITION_STARTED, TRANSITION_RUNNING, TRANSITION_END};
        }

        static {
            c[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private c(String str, int i, int i2) {
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7911a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.TRANSITION_PREPARE_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.TRANSITION_STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.TRANSITION_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7911a = iArr;
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[configureWrapperDrawableBounds] bounds is empty";
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[draw] startDrawableWrapper isReleased. end";
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ c $newState;
        final /* synthetic */ c $oldState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(c cVar, c cVar2) {
            super(0);
            this.$oldState = cVar;
            this.$newState = cVar2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onTransitionStateChanged] oldState = " + this.$oldState + ", newState = " + this.$newState;
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.thumbnailtransition.ThumbnailTransitionDrawable", f = "ThumbnailTransitionDrawable.kt", i = {0, 0, 0}, l = {265}, m = "prepareDrawableWrapper", n = {"this", "viewData", "drawable"}, s = {"L$0", "L$1", "L$2"})
    /* loaded from: classes9.dex */
    public static final class h extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ o6m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(o6m o6m, Continuation<? super h> continuation) {
            super(continuation);
            this.this$0 = o6m;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            o6m o6m = this.this$0;
            int i = o6m.o;
            return o6m.d(null, null, null, this);
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareDrawableWrapper] mediumDrawable is loading , ignore";
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ o6m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(o6m o6m) {
            super(0);
            this.this$0 = o6m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareDrawableWrapper] isNeedLoadMediumDrawable = " + this.this$0.e + " , id = " + this.this$0.h;
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareDrawableWrapper] isNeedUpdateStartWrapper = true";
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareDrawableWrapper] isNeedUpdateEndWrapper = true";
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ o6m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(o6m o6m) {
            super(0);
            this.this$0 = o6m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareDrawableWrapper] \nstartDrawableWrapper = " + this.this$0.i + " ,\nendDrawableWrapper = " + this.this$0.j;
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.thumbnailtransition.ThumbnailTransitionDrawable", f = "ThumbnailTransitionDrawable.kt", i = {1, 1}, l = {Constant.CODE_CONTENT_NOT_SUPPORT, 371}, m = "prepareMediumDrawableWrapperIfNeed", n = {"this", "currentContinuation"}, s = {"L$0", "L$1"})
    /* loaded from: classes9.dex */
    public static final class n extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ o6m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(o6m o6m, Continuation<? super n> continuation) {
            super(continuation);
            this.this$0 = o6m;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            o6m o6m = this.this$0;
            int i = o6m.o;
            return o6m.e(null, null, null, this);
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ o6m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(o6m o6m) {
            super(0);
            this.this$0 = o6m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareDrawableWrapper] isNeedForceMediumQualityThumbnail id = " + this.this$0.h;
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.thumbnailtransition.ThumbnailTransitionDrawable$prepareMediumDrawableWrapperIfNeed$3", f = "ThumbnailTransitionDrawable.kt", i = {}, l = {Constant.CODE_COMPLETE_PRE_COMPLETE_LAYER_NULL}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class p extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Drawable $drawable;
        final /* synthetic */ a $options;
        final /* synthetic */ PhotoItemViewData $viewData;
        int label;
        final /* synthetic */ o6m this$0;

        /* compiled from: ThumbnailTransitionDrawable.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Drawable $mediumDrawable;
            final /* synthetic */ long $startTimeMillis;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Drawable drawable, long j) {
                super(0);
                this.$mediumDrawable = drawable;
                this.$startTimeMillis = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[prepareDrawableWrapper] mediumDrawable is null ");
                sb.append(this.$mediumDrawable == null);
                sb.append(", loadingQuickTimeConsuming = ");
                return lh0.a(System.currentTimeMillis(), this.$startTimeMillis, sb, "ms");
            }
        }

        /* compiled from: ThumbnailTransitionDrawable.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.thumbnailtransition.ThumbnailTransitionDrawable$prepareMediumDrawableWrapperIfNeed$3$2", f = "ThumbnailTransitionDrawable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Drawable $drawable;
            final /* synthetic */ Drawable $mediumDrawable;
            final /* synthetic */ PhotoItemViewData $viewData;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ o6m this$0;

            /* compiled from: ThumbnailTransitionDrawable.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<String> {
                public static final a INSTANCE = new a();

                public a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[prepareDrawableWrapper] endDrawableWrapper is change";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Drawable drawable, o6m o6m, PhotoItemViewData photoItemViewData, Drawable drawable2, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$mediumDrawable = drawable;
                this.this$0 = o6m;
                this.$viewData = photoItemViewData;
                this.$drawable = drawable2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.$mediumDrawable, this.this$0, this.$viewData, this.$drawable, continuation);
                bVar.L$0 = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Unit unit;
                Drawable drawable;
                Drawable drawable2;
                Rect rect;
                Drawable drawable3;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Drawable drawable4 = this.$mediumDrawable;
                    if (drawable4 != null) {
                        o6m o6m = this.this$0;
                        PhotoItemViewData photoItemViewData = this.$viewData;
                        Drawable drawable5 = this.$drawable;
                        b bVar = o6m.j;
                        if (bVar == null || (drawable3 = bVar.f7910a) == null || (rect = drawable3.getBounds()) == null) {
                            rect = null;
                        } else {
                            rect.set(0, 0, drawable5.getIntrinsicWidth(), drawable5.getIntrinsicHeight());
                        }
                        if (rect == null) {
                            rect = o6m.getBounds();
                            Intrinsics.checkNotNullExpressionValue(rect, "getBounds(...)");
                        }
                        drawable4.setBounds(rect);
                        o6m.i = new b(drawable4, PhotoItemViewData.ContentQuality.MEDIUM, photoItemViewData);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        Drawable drawable6 = this.$drawable;
                        o6m o6m2 = this.this$0;
                        b bVar2 = o6m2.j;
                        if (bVar2 != null) {
                            drawable = bVar2.f7910a;
                        } else {
                            drawable = null;
                        }
                        if (!Intrinsics.areEqual(drawable6, drawable)) {
                            kg8.P("ThumbnailTransitionDrawable", null, a.INSTANCE, 2);
                        } else {
                            b bVar3 = o6m2.i;
                            if (bVar3 != null) {
                                drawable2 = bVar3.f7910a;
                            } else {
                                drawable2 = null;
                            }
                            if (drawable2 != null) {
                                drawable2.setCallback(null);
                            }
                            o6m2.i = o6m2.j;
                            o6m2.j = null;
                            o6m2.j();
                        }
                    }
                    o6m o6m3 = this.this$0;
                    int i = o6m.o;
                    o6m3.k();
                    o6m o6m4 = this.this$0;
                    o6m4.g = false;
                    o6m4.b();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(Drawable drawable, PhotoItemViewData photoItemViewData, a aVar, o6m o6m, Continuation<? super p> continuation) {
            super(2, continuation);
            this.$drawable = drawable;
            this.$viewData = photoItemViewData;
            this.$options = aVar;
            this.this$0 = o6m;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p(this.$drawable, this.$viewData, this.$options, this.this$0, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r2v5. Raw type applied. Possible types: T */
        /* JADX WARN: Type inference failed for: r10v4, types: [T, android.graphics.Bitmap] */
        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r2v10, types: [T, android.graphics.Bitmap] */
        /* JADX WARN: Type inference failed for: r10v16 */
        /* JADX WARN: Type inference failed for: r1v9, types: [android.graphics.drawable.Drawable] */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r10v18 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00fc A[Catch: all -> 0x0176, TryCatch #2 {all -> 0x0176, blocks: (B:13:0x0085, B:15:0x0090, B:17:0x0096, B:20:0x009c, B:22:0x00a2, B:24:0x00ac, B:26:0x00b2, B:29:0x00e6, B:30:0x00ea, B:32:0x00f6, B:34:0x00fc, B:37:0x0101, B:38:0x0105, B:45:0x012c, B:46:0x0139, B:49:0x013f, B:50:0x0143, B:40:0x0114, B:42:0x0120, B:43:0x0129), top: B:65:0x0085 }] */
        /* JADX WARNING: Removed duplicated region for block: B:52:0x0171  */
        /* JADX WARNING: Unknown variable types count: 2 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
            // Method dump skipped, instructions count: 430
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o6m.p.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((p) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.thumbnailtransition.ThumbnailTransitionDrawable$prepareMediumDrawableWrapperIfNeed$result$1", f = "ThumbnailTransitionDrawable.kt", i = {}, l = {372}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class q extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        final /* synthetic */ Ref.ObjectRef<Continuation<Object>> $currentContinuation;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ o6m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(Ref.ObjectRef<Continuation<Object>> objectRef, o6m o6m, Continuation<? super q> continuation) {
            super(2, continuation);
            this.$currentContinuation = objectRef;
            this.this$0 = o6m;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.$currentContinuation, this.this$0, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlin.coroutines.SafeContinuation] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L_0x001f
                if (r1 != r2) goto L_0x0017
                java.lang.Object r0 = r4.L$1
                com.oplus.aiunit.vision.o6m r0 = (com.oplus.aiunit.vision.o6m) r0
                java.lang.Object r4 = r4.L$0
                kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
                kotlin.ResultKt.throwOnFailure(r5)
                goto L_0x0056
            L_0x0017:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L_0x001f:
                kotlin.ResultKt.throwOnFailure(r5)
                kotlin.jvm.internal.Ref$ObjectRef<kotlin.coroutines.Continuation<java.lang.Object>> r5 = r4.$currentContinuation
                com.oplus.aiunit.vision.o6m r1 = r4.this$0
                r4.L$0 = r5
                r4.L$1 = r1
                r4.label = r2
                kotlin.coroutines.SafeContinuation r2 = new kotlin.coroutines.SafeContinuation
                kotlin.coroutines.Continuation r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r4)
                r2.<init>(r3)
                r5.element = r2
                int r3 = com.oplus.aiunit.vision.o6m.o
                kotlin.Lazy r1 = r1.n
                java.lang.Object r1 = r1.getValue()
                java.util.concurrent.CopyOnWriteArrayList r1 = (java.util.concurrent.CopyOnWriteArrayList) r1
                T r5 = r5.element
                r1.add(r5)
                java.lang.Object r5 = r2.getOrThrow()
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r5 != r1) goto L_0x0053
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
            L_0x0053:
                if (r5 != r0) goto L_0x0056
                return r0
            L_0x0056:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o6m.q.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((q) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.thumbnailtransition.ThumbnailTransitionDrawable", f = "ThumbnailTransitionDrawable.kt", i = {0, 0}, l = {202}, m = "pushDrawable", n = {"this", "drawable"}, s = {"L$0", "L$1"})
    /* loaded from: classes9.dex */
    public static final class r extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ o6m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(o6m o6m, Continuation<? super r> continuation) {
            super(continuation);
            this.this$0 = o6m;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.f(null, null, null, this);
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ Drawable $drawable;
        final /* synthetic */ PhotoItemViewData $viewData;
        final /* synthetic */ o6m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(o6m o6m, PhotoItemViewData photoItemViewData, Drawable drawable) {
            super(0);
            this.this$0 = o6m;
            this.$viewData = photoItemViewData;
            this.$drawable = drawable;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bitmap bitmap;
            Bitmap bitmap2;
            StringBuilder sb = new StringBuilder("[pushDrawable] this=");
            sb.append(this.this$0);
            sb.append(", id=");
            sb.append(this.$viewData);
            sb.append(", drawable= ");
            sb.append(this.$drawable.hashCode());
            sb.append(", bitmap.width=");
            Drawable drawable = this.$drawable;
            Integer num = null;
            f5m f5m = drawable instanceof f5m ? (f5m) drawable : null;
            sb.append((f5m == null || (bitmap2 = f5m.c) == null) ? null : Integer.valueOf(bitmap2.getWidth()));
            sb.append(", bitmap.height=");
            Drawable drawable2 = this.$drawable;
            f5m f5m2 = drawable2 instanceof f5m ? (f5m) drawable2 : null;
            if (!(f5m2 == null || (bitmap = f5m2.c) == null)) {
                num = Integer.valueOf(bitmap.getHeight());
            }
            sb.append(num);
            sb.append(", rotation=");
            sb.append(xv5.b(this.$drawable));
            sb.append(", quality=");
            sb.append(this.$viewData.a());
            sb.append(", intrinsicWidth=");
            sb.append(this.this$0.getIntrinsicWidth());
            sb.append(", intrinsicHeight=");
            sb.append(this.this$0.getIntrinsicHeight());
            sb.append(", currentTimeMillis =");
            sb.append(System.currentTimeMillis());
            sb.append("ms");
            return sb.toString();
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ o6m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(o6m o6m) {
            super(0);
            this.this$0 = o6m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startTransitionIfNeed] transitionState = " + this.this$0.l + ", transitionState is not TRANSITION_PREPARE_END, return";
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function0<String> {
        final /* synthetic */ c $oldState;
        final /* synthetic */ c $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(c cVar, c cVar2) {
            super(0);
            this.$oldState = cVar;
            this.$state = cVar2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateTransitionStateIfNeed] oldState = " + this.$oldState + ", newState = " + this.$state + ", transitionState update warning, please check your code, may be a bug";
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function0<String> {
        public static final v INSTANCE = new v();

        public v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateTransitionStateToPrepareEndIfNeed] checkTransitionResIsReady is false, return";
        }
    }

    public o6m(PhotoViewModel photoViewModel, vvg.j jVar) {
        Intrinsics.checkNotNullParameter(photoViewModel, "scope");
        Intrinsics.checkNotNullParameter(jVar, "useAnim");
        this.f7908a = photoViewModel;
        this.b = jVar;
    }

    public final void a(Rect rect) {
        Drawable drawable;
        Drawable drawable2 = null;
        if (rect.isEmpty()) {
            kg8.P("ThumbnailTransitionDrawable", null, e.INSTANCE, 2);
            return;
        }
        b bVar = this.i;
        if (bVar != null) {
            drawable = bVar.f7910a;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        b bVar2 = this.j;
        if (bVar2 != null) {
            drawable2 = bVar2.f7910a;
        }
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    public final void b() {
        Lazy lazy = this.n;
        for (Continuation continuation : (CopyOnWriteArrayList) lazy.getValue()) {
            Intrinsics.checkNotNull(continuation);
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m99constructorimpl(Unit.INSTANCE));
        }
        ((CopyOnWriteArrayList) lazy.getValue()).clear();
    }

    public final void c(c cVar, c cVar2) {
        Drawable drawable;
        Unit unit;
        kg8.i("ThumbnailTransitionDrawable", new g(cVar, cVar2), 2);
        int i2 = d.f7911a[cVar2.ordinal()];
        if (i2 != 1) {
            Drawable drawable2 = null;
            if (i2 == 2) {
                Function2<? super Drawable, ? super Drawable, Unit> function2 = this.d;
                if (function2 != null) {
                    b bVar = this.i;
                    if (bVar != null) {
                        drawable = bVar.f7910a;
                    } else {
                        drawable = null;
                    }
                    b bVar2 = this.j;
                    if (bVar2 != null) {
                        drawable2 = bVar2.f7910a;
                    }
                    function2.invoke(drawable, drawable2);
                }
            } else if (i2 == 3) {
                ValueAnimator valueAnimator = this.k;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    valueAnimator.removeAllListeners();
                    valueAnimator.cancel();
                    Unit unit2 = Unit.INSTANCE;
                }
                if (this.l != c.TRANSITION_END) {
                    kg8.i("ThumbnailTransitionDrawable", z6m.INSTANCE, 2);
                } else {
                    b bVar3 = this.j;
                    if (bVar3 != null) {
                        g(false);
                        Drawable drawable3 = bVar3.f7910a;
                        if (drawable3 != null) {
                            drawable3.setAlpha(255);
                        }
                        this.i = bVar3;
                        this.j = null;
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        b bVar4 = this.i;
                        if (bVar4 != null) {
                            drawable2 = bVar4.f7910a;
                        }
                        if (drawable2 != null) {
                            drawable2.setAlpha(255);
                        }
                        g(false);
                    }
                    invalidateSelf();
                }
                Function0<Unit> function0 = this.m;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        } else {
            h();
            kg8.i("ThumbnailTransitionDrawable", new v6m(this), 2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00f4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r8, android.graphics.drawable.Drawable r9, com.oplus.aiunit.vision.o6m.a r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
        // Method dump skipped, instructions count: 274
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o6m.d(com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData, android.graphics.drawable.Drawable, com.oplus.aiunit.vision.o6m$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        boolean z;
        Drawable drawable5;
        boolean z2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        boolean z3 = true;
        if (getCallback() != null) {
            b bVar = this.i;
            if (!(bVar == null || (drawable5 = bVar.f7910a) == null)) {
                if (drawable5.getCallback() == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    drawable5 = null;
                }
                if (drawable5 != null) {
                    drawable5.setCallback(getCallback());
                }
            }
            b bVar2 = this.j;
            if (!(bVar2 == null || (drawable4 = bVar2.f7910a) == null)) {
                if (drawable4.getCallback() == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    drawable4 = null;
                }
                if (drawable4 != null) {
                    drawable4.setCallback(getCallback());
                }
            }
        }
        if (this.l == c.TRANSITION_RUNNING) {
            b bVar3 = this.i;
            if (bVar3 == null || (drawable3 = bVar3.f7910a) == null || !xv5.c(drawable3)) {
                z3 = false;
            }
            if (z3) {
                kg8.P("ThumbnailTransitionDrawable", null, f.INSTANCE, 2);
                j();
            }
            b bVar4 = this.j;
            if (!(bVar4 == null || (drawable2 = bVar4.f7910a) == null)) {
                drawable2.draw(canvas);
            }
        }
        b bVar5 = this.i;
        if (bVar5 != null && (drawable = bVar5.f7910a) != null) {
            drawable.draw(canvas);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00af  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r12, android.graphics.drawable.Drawable r13, com.oplus.aiunit.vision.o6m.a r14, kotlin.coroutines.Continuation<? super java.lang.Boolean> r15) {
        /*
        // Method dump skipped, instructions count: 215
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o6m.e(com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData, android.graphics.drawable.Drawable, com.oplus.aiunit.vision.o6m$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0123 A[RETURN] */
    @androidx.annotation.UiThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r11, android.graphics.drawable.Drawable r12, com.oplus.aiunit.vision.o6m.a r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
        // Method dump skipped, instructions count: 318
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o6m.f(com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData, android.graphics.drawable.Drawable, com.oplus.aiunit.vision.o6m$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void g(boolean z) {
        Drawable drawable;
        b bVar = this.i;
        if (bVar != null && (drawable = bVar.f7910a) != null && (drawable instanceof f5m)) {
            ((f5m) drawable).e = z;
            kg8.e("ThumbnailTransitionDrawable", "[setStartDrawableProtected] isProtected : " + z + ", drawable : " + drawable, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable;
        Drawable drawable2;
        b bVar = this.j;
        if (bVar != null && (drawable2 = bVar.f7910a) != null) {
            return drawable2.getIntrinsicHeight();
        }
        b bVar2 = this.i;
        if (bVar2 == null || (drawable = bVar2.f7910a) == null) {
            return 0;
        }
        return drawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable;
        Drawable drawable2;
        b bVar = this.j;
        if (bVar != null && (drawable2 = bVar.f7910a) != null) {
            return drawable2.getIntrinsicWidth();
        }
        b bVar2 = this.i;
        if (bVar2 == null || (drawable = bVar2.f7910a) == null) {
            return 0;
        }
        return drawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @UiThread
    public final void h() {
        long j2;
        Drawable drawable;
        Drawable drawable2;
        Bitmap a2;
        if (this.l != c.TRANSITION_PREPARE_END) {
            kg8.i("ThumbnailTransitionDrawable", new t(this), 2);
            return;
        }
        i(c.TRANSITION_STARTED);
        boolean z = false;
        ValueAnimator ofInt = ValueAnimator.ofInt(255, 0);
        boolean booleanValue = this.b.invoke(this.h).booleanValue();
        boolean e2 = bq4.e("feature_is_quick_anim_duration_shot", false, 6);
        boolean e3 = bq4.e("anim_quick_short", false, 6);
        if (!booleanValue) {
            j2 = 0;
        } else if (e2) {
            j2 = 100;
        } else if (e3) {
            j2 = 200;
        } else {
            b bVar = this.j;
            if (bVar != null) {
                drawable = bVar.f7910a;
            } else {
                drawable = null;
            }
            if (!(drawable instanceof bt9)) {
                if (!(bVar == null || (drawable2 = bVar.f7910a) == null || (a2 = xv5.a(drawable2)) == null || !a42.i(a2))) {
                    z = true;
                }
                if (!z) {
                    j2 = 400;
                }
            }
            j2 = 800;
        }
        ofInt.setDuration(j2);
        kg8.i("ThumbnailTransitionDrawable", new x6m(this, booleanValue, e2, e3, ofInt), 2);
        ofInt.setInterpolator(new COUIOutEaseInterpolator());
        ofInt.addUpdateListener(new eqb(this, 1));
        ofInt.addListener(new y6m(this));
        ofInt.start();
        this.k = ofInt;
    }

    public final boolean i(c cVar) {
        boolean z;
        c cVar2 = this.l;
        if (cVar2.compareTo(cVar) < 0) {
            this.l = cVar;
        } else {
            kg8.P("ThumbnailTransitionDrawable", null, new u(cVar2, cVar), 2);
        }
        if (cVar2 != this.l) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c(cVar2, cVar);
        }
        return z;
    }

    public final boolean j() {
        return i(c.TRANSITION_END);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x001e  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0045 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k() {
        /*
            r9 = this;
            com.oplus.aiunit.vision.o6m$b r0 = r9.i
            r1 = 0
            if (r0 == 0) goto L_0x0008
            android.graphics.drawable.Drawable r2 = r0.f7910a
            goto L_0x0009
        L_0x0008:
            r2 = r1
        L_0x0009:
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0019
            com.oplus.aiunit.vision.o6m$b r2 = r9.j
            if (r2 == 0) goto L_0x0014
            android.graphics.drawable.Drawable r2 = r2.f7910a
            goto L_0x0015
        L_0x0014:
            r2 = r1
        L_0x0015:
            if (r2 == 0) goto L_0x0019
            r2 = r4
            goto L_0x001a
        L_0x0019:
            r2 = r3
        L_0x001a:
            com.oplus.aiunit.vision.o6m$b r5 = r9.j
            if (r5 == 0) goto L_0x0021
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData$ContentQuality r5 = r5.b
            goto L_0x0022
        L_0x0021:
            r5 = r1
        L_0x0022:
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData$ContentQuality r6 = com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData.ContentQuality.HIGH
            java.lang.String r7 = "ThumbnailTransitionDrawable"
            r8 = 2
            if (r5 == r6) goto L_0x0032
            com.oplus.aiunit.vision.s6m r0 = new com.oplus.aiunit.vision.s6m
            r0.<init>(r9)
            com.oplus.aiunit.vision.kg8.i(r7, r0, r8)
            goto L_0x0040
        L_0x0032:
            if (r0 == 0) goto L_0x0036
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData$ContentQuality r1 = r0.b
        L_0x0036:
            if (r1 != r6) goto L_0x0042
            com.oplus.aiunit.vision.t6m r0 = new com.oplus.aiunit.vision.t6m
            r0.<init>(r9)
            com.oplus.aiunit.vision.kg8.i(r7, r0, r8)
        L_0x0040:
            r0 = r3
            goto L_0x0043
        L_0x0042:
            r0 = r4
        L_0x0043:
            if (r2 == 0) goto L_0x0048
            if (r0 == 0) goto L_0x0048
            goto L_0x0049
        L_0x0048:
            r4 = r3
        L_0x0049:
            if (r4 != 0) goto L_0x0051
            com.oplus.aiunit.vision.o6m$v r9 = com.oplus.aiunit.vision.o6m.v.INSTANCE
            com.oplus.aiunit.vision.kg8.i(r7, r9, r8)
            return r3
        L_0x0051:
            com.oplus.aiunit.vision.o6m$c r0 = com.oplus.aiunit.vision.o6m.c.TRANSITION_PREPARE_END
            boolean r9 = r9.i(r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o6m.k():boolean");
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "bounds");
        a(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        Drawable drawable;
        b bVar = this.j;
        Drawable drawable2 = null;
        if (bVar != null) {
            drawable = bVar.f7910a;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(i2);
        }
        b bVar2 = this.i;
        if (bVar2 != null) {
            drawable2 = bVar2.f7910a;
        }
        if (drawable2 != null) {
            drawable2.setAlpha(i2);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable;
        b bVar = this.i;
        Drawable drawable2 = null;
        if (bVar != null) {
            drawable = bVar.f7910a;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        b bVar2 = this.j;
        if (bVar2 != null) {
            drawable2 = bVar2.f7910a;
        }
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        }
        invalidateSelf();
    }
}
