package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.decoder.Image;
import com.oplus.gallery.pictureeditorpage.app.watermark.OperationType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WatermarkOperationRecord.kt */
/* loaded from: classes10.dex */
public final class ewn {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3876a;
    public Bitmap c;
    public final ex7 d;
    public final ArrayList b = new ArrayList();
    public final ArrayList<tyn> e = new ArrayList<>();
    public int f = -1;

    /* compiled from: WatermarkOperationRecord.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void onUpdate();
    }

    /* compiled from: WatermarkOperationRecord.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkOperationRecord$saveBitmap$1", f = "WatermarkOperationRecord.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWatermarkOperationRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkOperationRecord.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkOperationRecord$saveBitmap$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,285:1\n17#2,6:286\n*S KotlinDebug\n*F\n+ 1 WatermarkOperationRecord.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkOperationRecord$saveBitmap$1\n*L\n220#1:286,6\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ String $filePath;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.$filePath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$bitmap, this.$filePath, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Bitmap bitmap = this.$bitmap;
                String str = this.$filePath;
                try {
                    Result.Companion companion = Result.Companion;
                    long currentTimeMillis = System.currentTimeMillis();
                    Image.saveBitmapAsBmp(bitmap, str);
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    kg8.e("WatermarkOperationRecord", "[saveBitmap] cost time:" + currentTimeMillis2 + " ms", null);
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r5 = Result.m102exceptionOrNullimpl(obj2);
                if (r5 != null) {
                    kg8.o("WatermarkOperationRecord", "[saveBitmap] save fail", r5);
                }
                Result.m105isFailureimpl(obj2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ewn(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3876a = z;
        this.d = new ex7(context, String.valueOf(hashCode()), "watermark_");
    }

    public final tyn a() {
        int i = this.f;
        if (i >= 0) {
            ArrayList<tyn> arrayList = this.e;
            if (i < arrayList.size()) {
                return arrayList.get(this.f);
            }
        }
        kg8.K("WatermarkOperationRecord", "can't get currentEntry because [currentEntry] ptr is invalid", null);
        return null;
    }

    public final synchronized void b(OperationType operationType, jsn jsn, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(operationType, "operationCode");
        while (this.f < this.e.size() - 1) {
            CollectionsKt.removeLast(this.e);
            this.d.c();
        }
        j5m d = d(bitmap);
        this.e.add(new tyn(d, jsn, operationType));
        this.f = this.e.size() - 1;
        kg8.e("WatermarkOperationRecord", "[pushOperation] current index is " + this.f + ", thumbnail info:" + d, null);
    }

    public final synchronized void c(OperationType operationType, jsn jsn, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(operationType, "operationCode");
        if (this.e.size() == 0) {
            j5m d = d(bitmap);
            this.e.add(new tyn(d, jsn, operationType));
            this.f = this.e.size() - 1;
            kg8.e("WatermarkOperationRecord", "[pushOriginalOperation] current index is " + this.f + ", thumbnail info:" + d, null);
        } else {
            kg8.K("WatermarkOperationRecord", "[pushOriginalOperation] push fail because size is not 0", null);
        }
    }

    public final j5m d(Bitmap bitmap) {
        boolean z;
        e(bitmap);
        if (bitmap == null) {
            return null;
        }
        ex7 ex7 = this.d;
        ex7.getClass();
        if (!pv7.r(new tt7(ex7.f3881a))) {
            kg8.K("WatermarkOperationRecord", "[saveBitmap] can't save bitmap because can't create directory", null);
            return null;
        }
        String d = ex7.d();
        if (d == null || d.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.K("WatermarkOperationRecord", "[saveBitmap] can't save bitmap because filepath is null or empty", null);
            return null;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(bitmap, d, null), 2, null);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        ColorSpace colorSpace = bitmap.getColorSpace();
        Intrinsics.checkNotNull(d);
        return new j5m(width, height, colorSpace, d);
    }

    public final void e(Bitmap bitmap) {
        Bitmap bitmap2;
        if (!Intrinsics.areEqual(this.c, bitmap) && (bitmap2 = this.c) != null) {
            bitmap2.recycle();
        }
        this.c = bitmap;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((a) it.next()).onUpdate();
        }
    }

    public final void f() {
        j5m j5m;
        kg8.e("WatermarkOperationRecord", "[updateCurrentBitmap] current ptr is " + this.f, null);
        tyn a2 = a();
        if (a2 != null && (j5m = a2.f10584a) != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new fwn(this, j5m, null), 2, null);
        }
    }
}
