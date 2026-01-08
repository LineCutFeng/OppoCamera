package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.c4a;
import com.oplus.aiunit.vision.z8a;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.a;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FilterVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.filter.FilterVM$loadThumbnails$1", f = "FilterVM.kt", i = {}, l = {784}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFilterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterVM$loadThumbnails$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1379:1\n1#2:1380\n*E\n"})
/* loaded from: classes10.dex */
public final class n18 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ yah $texture;
    int label;
    final /* synthetic */ g18 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n18(g18 g18, yah yah, Continuation<? super n18> continuation) {
        super(2, continuation);
        this.this$0 = g18;
        this.$texture = yah;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n18(this.this$0, this.$texture, continuation);
    }

    /* JADX INFO: finally extract failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        int i;
        float f;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            g18 g18 = this.this$0;
            yah yah = this.$texture;
            this.label = 1;
            Lazy<Boolean> lazy = g18.S;
            g18.getClass();
            float f2 = (float) yah.k;
            float f3 = 1.0f;
            if (f2 > 256.0f) {
                f = 256.0f / f2;
            } else {
                f = 1.0f;
            }
            float f4 = (float) yah.j;
            if (f4 > 256.0f) {
                f3 = 256.0f / f4;
            }
            obj2 = loa.a(yah, Math.min(f, f3), false, true, new FunctionReferenceImpl(g18.f9810a) { // from class: com.oplus.aiunit.vision.r18
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Function0<? extends Bitmap> function0, Continuation<? super Bitmap> continuation) {
                    return invoke((Function0<Bitmap>) function0, continuation);
                }

                public final Object invoke(Function0<Bitmap> function0, Continuation<? super Bitmap> continuation) {
                    return ((EditingVM) this.receiver).y(function0, continuation);
                }
            }, this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Bitmap bitmap = (Bitmap) obj2;
        if (bitmap == null) {
            return Unit.INSTANCE;
        }
        g18 g182 = this.this$0;
        Lazy<Boolean> lazy2 = g18.S;
        Context applicationContext = g182.d.getApplicationContext();
        c9a c9a = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(z8a.class);
        } else {
            autoCloseable = null;
        }
        z8a z8a = (z8a) autoCloseable;
        if (z8a != null) {
            try {
                c9a a2 = z8a.a.a(z8a, new vm1(), null, l18.INSTANCE, 5);
                AutoCloseableKt.closeFinally(z8a, null);
                c9a = a2;
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        }
        g182.t = c9a;
        g18 g183 = this.this$0;
        c9a c9a2 = g183.t;
        if (c9a2 != null) {
            g183.u = c9a2.a().n("FilterThumbnailTrack", IAvTrack.AvTrackType.VIDEO);
            int i3 = g183.D;
            Bitmap t = w52.t(bitmap, i3, true);
            if (t != null) {
                Intrinsics.checkNotNull(t);
                bitmap = t;
            }
            sg1 a3 = c9a2.a().a(bitmap);
            c4a.a.a(c9a2.n0());
            bh1 a4 = c9a2.a();
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = Math.max(g183.r() - 1, 0);
            ArrayList arrayList = g183.q;
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = -1;
            Ref.IntRef intRef3 = new Ref.IntRef();
            intRef3.element = intRef.element;
            Ref.IntRef intRef4 = new Ref.IntRef();
            intRef4.element = intRef.element;
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            booleanRef2.element = true;
            kg8.c("FilterVM", 3, new h18(i));
            a aVar = new a(i3, i3, new i18(intRef2, g183, intRef, booleanRef2, intRef3, intRef4, i, a4, booleanRef));
            g183.E = aVar;
            Boxing.boxInt(c9a2.X().f12982a.a(IAvSink.AvSinkType.BITMAP, aVar, false));
            IAvTrack iAvTrack = g183.u;
            if (iAvTrack != null) {
                g183.v = c9a2.a().c(iAvTrack, a3, fhm.d, "");
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n18) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
