package com.oplus.aiunit.vision;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.e;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.EditingVM$destroySession$1", f = "EditingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nEditingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/EditingVM$destroySession$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,605:1\n1#2:606\n*E\n"})
/* loaded from: classes10.dex */
public final class ga6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EditingVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ga6(EditingVM editingVM, Continuation<? super ga6> continuation) {
        super(2, continuation);
        this.this$0 = editingVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ga6(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EditingVM editingVM = this.this$0;
            e eVar = editingVM.n;
            if (eVar != null) {
                editingVM.b.K(IAvSink.AvSinkType.PREVIEW, eVar);
            }
            a0k a0k = this.this$0.b;
            a0k.g.clear();
            c9a c9a = a0k.b;
            if (c9a != null) {
                Context applicationContext = a0k.f1742a.getApplicationContext();
                AutoCloseable autoCloseable = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(z8a.class);
                }
                z8a z8a = (z8a) autoCloseable;
                if (z8a != null) {
                    z8a.r2(c9a.m());
                }
            }
            cik cik = a0k.f;
            synchronized (cik) {
                if (!Intrinsics.areEqual(cik.b, EGL14.EGL_NO_CONTEXT)) {
                    cik.f2809a.eglDestroyContext(cik.b);
                }
                EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
                Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
                cik.b = eGLContext;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ga6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
