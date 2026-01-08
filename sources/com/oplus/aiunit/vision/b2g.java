package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSSaveResultCode;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import com.oplus.gallery.standard_lib.file.UriType;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoLnSViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$prepareDragAndDrop$2", f = "PhotoLnSViewModel.kt", i = {0}, l = {850, 852}, m = "invokeSuspend", n = {"selectedResultItems"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class b2g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Matrix $imageMatrix;
    final /* synthetic */ Function1<av5, Unit> $onFinished;
    final /* synthetic */ List<Integer> $selectedSubIndexes;
    final /* synthetic */ PointF $touchPointF;
    final /* synthetic */ isb $viewFrameExtractor;
    Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.av5, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b2g(b bVar, List<Integer> list, isb isb, Matrix matrix, PointF pointF, Function1<? super av5, Unit> function1, Continuation<? super b2g> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$selectedSubIndexes = list;
        this.$viewFrameExtractor = isb;
        this.$imageMatrix = matrix;
        this.$touchPointF = pointF;
        this.$onFinished = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b2g(this.this$0, this.$selectedSubIndexes, this.$viewFrameExtractor, this.$imageMatrix, this.$touchPointF, this.$onFinished, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<prb> list;
        List<prb> n;
        Object o;
        opb opb;
        ppb ppb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            tkb value = this.this$0.n.getValue();
            if (value == null || (opb = value.c) == null || (ppb = opb.b) == null) {
                list = null;
            } else {
                list = ppb.f8597a;
            }
            b bVar = this.this$0;
            List<Integer> list2 = this.$selectedSubIndexes;
            bVar.getClass();
            n = b.n(list, list2);
            b bVar2 = this.this$0;
            this.L$0 = n;
            this.label = 1;
            o = bVar2.o(n, this);
            if (o == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            n = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            o = obj;
        } else if (i == 2) {
            Bitmap bitmap = (Bitmap) this.L$0;
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Bitmap bitmap2 = (Bitmap) o;
        if (bitmap2 != null) {
            b bVar3 = this.this$0;
            isb isb = this.$viewFrameExtractor;
            List<Integer> list3 = this.$selectedSubIndexes;
            Matrix matrix = this.$imageMatrix;
            PointF pointF = this.$touchPointF;
            Function1<av5, Unit> function1 = this.$onFinished;
            UriType uriType = UriType.CONTENT_URI;
            a aVar = new a(bVar3, n, matrix, pointF, bitmap2, function1);
            this.L$0 = bitmap2;
            this.label = 2;
            if (b.w(bVar3, isb, b.D.getValue(), list3, uriType, true, aVar, this, 4) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b2g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: PhotoLnSViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoLnSViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoLnSViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/PhotoLnSViewModel$prepareDragAndDrop$2$1$1\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,1574:1\n337#2:1575\n344#2,3:1576\n*S KotlinDebug\n*F\n+ 1 PhotoLnSViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/PhotoLnSViewModel$prepareDragAndDrop$2$1$1\n*L\n880#1:1575\n884#1:1576,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<Bitmap, rrb, Unit> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Matrix $imageMatrix;
        final /* synthetic */ Function1<av5, Unit> $onFinished;
        final /* synthetic */ List<prb> $selectedResultItems;
        final /* synthetic */ PointF $touchPointF;
        final /* synthetic */ b this$0;

        /* compiled from: PhotoLnSViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.b2g$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0102a extends Lambda implements Function0<String> {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ RectF $itemsRectF;
            final /* synthetic */ float $startScale;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0102a(float f, RectF rectF, Bitmap bitmap) {
                super(0);
                this.$startScale = f;
                this.$itemsRectF = rectF;
                this.$bitmap = bitmap;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[prepareDragAndDrop],startScale=");
                sb.append(this.$startScale);
                sb.append(", itemsRectF.w=");
                sb.append(this.$itemsRectF.width());
                sb.append(", itemsRectF.h=");
                sb.append(this.$itemsRectF.height());
                sb.append(", bmp.w=");
                mqa.a(this.$bitmap, sb, ", bmp.h=");
                sb.append(this.$bitmap.getHeight());
                return sb.toString();
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.av5, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, List<prb> list, Matrix matrix, PointF pointF, Bitmap bitmap, Function1<? super av5, Unit> function1) {
            super(2);
            this.this$0 = bVar;
            this.$selectedResultItems = list;
            this.$imageMatrix = matrix;
            this.$touchPointF = pointF;
            this.$bitmap = bitmap;
            this.$onFinished = function1;
        }

        public final void invoke(Bitmap bitmap, rrb rrb) {
            PointF pointF;
            Intrinsics.checkNotNullParameter(rrb, "result");
            if (rrb.b == null) {
                kg8.l("PhotoLnSViewModel", 3, "[prepareDragAndDrop], save file uri is null!", null);
                return;
            }
            LnSSaveResultCode lnSSaveResultCode = LnSSaveResultCode.ASYNC_SAVE_RETURN;
            LnSSaveResultCode lnSSaveResultCode2 = rrb.f9591a;
            if (lnSSaveResultCode2 != lnSSaveResultCode) {
                kg8.l("PhotoLnSViewModel", 3, "[prepareDragAndDrop], saveResultCode not ASYNC_SAVE_RETURN :" + lnSSaveResultCode2, null);
                return;
            }
            b bVar = this.this$0;
            List<prb> list = this.$selectedResultItems;
            Matrix matrix = this.$imageMatrix;
            bVar.getClass();
            Rect j = b.j(list, matrix);
            RectF rectF = new RectF();
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.1f, 1.1f, (((float) j.width()) * 0.5f) + ((float) j.left), (((float) j.height()) * 0.5f) + ((float) j.top));
            matrix2.mapRect(rectF, new RectF(j));
            b bVar2 = this.this$0;
            PointF pointF2 = this.$touchPointF;
            Rect rect = new Rect();
            rectF.roundOut(rect);
            bVar2.getClass();
            osb x = b.x(rect, pointF2);
            if (x != null) {
                pointF = new PointF(x.f8203a, x.b);
            } else {
                pointF = new PointF(0.5f, 0.5f);
            }
            float max = Float.max(rectF.width(), rectF.height());
            float min = Math.min(rectF.width() / ((float) this.$bitmap.getWidth()), rectF.height() / ((float) this.$bitmap.getHeight()));
            kg8.c("PhotoLnSViewModel", 3, new C0102a(min, rectF, this.$bitmap));
            Bitmap bitmap2 = this.$bitmap;
            PointF pointF3 = this.$touchPointF;
            this.$onFinished.invoke(new av5(bitmap2, min, max, rectF, pointF, pointF3, pointF3, rrb.b));
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rrb rrb) {
            invoke(bitmap, rrb);
            return Unit.INSTANCE;
        }
    }
}
