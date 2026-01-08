package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.yy4;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: TimelineDebug.kt */
@DebugMetadata(c = "com.oplus.gallery.timelinepage.debug.TimelineDebug$showCropRect$1", f = "TimelineDebug.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_SPLICE_INFO}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTimelineDebug.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineDebug.kt\ncom/oplus/gallery/timelinepage/debug/TimelineDebug$showCropRect$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,323:1\n135#2,9:324\n215#2:333\n216#2:335\n144#2:336\n1#3:334\n1864#4,3:337\n1855#4,2:342\n29#5:340\n81#6:341\n*S KotlinDebug\n*F\n+ 1 TimelineDebug.kt\ncom/oplus/gallery/timelinepage/debug/TimelineDebug$showCropRect$1\n*L\n108#1:324,9\n108#1:333\n108#1:335\n108#1:336\n108#1:334\n113#1:337,3\n128#1:342,2\n124#1:340\n124#1:341\n*E\n"})
/* loaded from: classes10.dex */
public final class fbm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ vam $data;
    final /* synthetic */ t5o $session;
    final /* synthetic */ TimelineView $timelineView;
    int label;

    /* compiled from: TimelineDebug.kt */
    @DebugMetadata(c = "com.oplus.gallery.timelinepage.debug.TimelineDebug$showCropRect$1$4", f = "TimelineDebug.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTimelineDebug.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineDebug.kt\ncom/oplus/gallery/timelinepage/debug/TimelineDebug$showCropRect$1$4\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,323:1\n177#2,2:324\n*S KotlinDebug\n*F\n+ 1 TimelineDebug.kt\ncom/oplus/gallery/timelinepage/debug/TimelineDebug$showCropRect$1$4\n*L\n138#1:324,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ TimelineView $timelineView;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TimelineView timelineView, Bitmap bitmap, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$timelineView = timelineView;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$timelineView, this.$bitmap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.$timelineView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                er4.a aVar = new er4.a(context);
                ImageView imageView = new ImageView(this.$timelineView.getContext());
                imageView.setImageBitmap(this.$bitmap);
                imageView.setPadding(40, 40, 40, 40);
                aVar.q(imageView);
                aVar.e(true);
                aVar.a().k();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fbm(vam vam, t5o t5o, TimelineView timelineView, Continuation<? super fbm> continuation) {
        super(2, continuation);
        this.$data = vam;
        this.$session = t5o;
        this.$timelineView = timelineView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fbm(this.$data, this.$session, this.$timelineView, continuation);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        dsa dsa;
        Bitmap bitmap;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaObject f = fue.b(this.$data.getId()).f();
            Intrinsics.checkNotNull(f, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
            qlc qlc = (qlc) f;
            int i2 = 0;
            ecb b = kxa.b(this.$session, qlc, new rxi(m6m.b(), 0, 0, null, null, null, 62), 0);
            if (b == null || (dsa = (dsa) b.e(gcb.f4527a)) == null || (bitmap = dsa.f) == null) {
                return Unit.INSTANCE;
            }
            Canvas canvas = new Canvas(bitmap);
            LinkedHashMap a2 = yy4.a.a(qlc.o());
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : a2.entrySet()) {
                Rect b2 = ((wy4) entry.getValue()).b(bitmap.getWidth(), bitmap.getHeight(), 0);
                if (b2 != null) {
                    arrayList.add(b2);
                }
            }
            float width = ((float) bitmap.getWidth()) / ((float) bitmap.getHeight());
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Rect rect = (Rect) next;
                ebm.a().setColor(ebm.b[i2].intValue());
                ebm.a().setStrokeWidth(5.0f);
                canvas.drawRect(rect, ebm.a());
                boolean z = booleanRef.element;
                CropRatio.Companion.getClass();
                booleanRef.element = z | CropRatio.b.c(width, ((float) rect.width()) / ((float) rect.height()));
                i2 = i3;
            }
            if (booleanRef.element) {
                ebm.a().setColor(ViewCompat.MEASURED_STATE_MASK);
                canvas.drawText("反比例裁剪", ((float) bitmap.getWidth()) / 2.0f, ((float) bitmap.getHeight()) / 2.0f, ebm.a());
            }
            Context context = this.$timelineView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Context applicationContext = context.getApplicationContext();
            th = 0;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(faa.class);
            } else {
                autoCloseable = th;
            }
            faa faa = (faa) autoCloseable;
            if (faa != null) {
                try {
                    faa = faa.D6();
                    List<Rect> list = faa.G7(bitmap).f8137a;
                    if (list != null) {
                        for (Rect rect2 : list) {
                            ebm.a().setColor(-1);
                            ebm.a().setStrokeWidth(3.0f);
                            canvas.drawRect(rect2, ebm.a());
                        }
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            MainCoroutineDispatcher i4 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.$timelineView, bitmap, th);
            this.label = 1;
            if (BuildersKt.withContext(i4, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fbm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
