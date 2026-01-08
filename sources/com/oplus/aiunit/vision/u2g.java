package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;

/* compiled from: PhotoLoadUtil.kt */
@SourceDebugExtension({"SMAP\nPhotoLoadUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoLoadUtil.kt\ncom/oplus/gallery/pictureeditorpage/util/PhotoLoadUtil$loadBitmapFromUriBySink$2$2$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,338:1\n29#2:339\n81#3:340\n*S KotlinDebug\n*F\n+ 1 PhotoLoadUtil.kt\ncom/oplus/gallery/pictureeditorpage/util/PhotoLoadUtil$loadBitmapFromUriBySink$2$2$1\n*L\n326#1:339\n326#1:340\n*E\n"})
/* loaded from: classes10.dex */
public final class u2g extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ CancellableContinuation<Bitmap> $coroutine;
    final /* synthetic */ Ref.ObjectRef<c9a> $session;
    final /* synthetic */ Ref.ObjectRef<IAvSink> $sink;
    final /* synthetic */ c9a $this_apply;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super android.graphics.Bitmap> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u2g(CancellableContinuation<? super Bitmap> cancellableContinuation, Ref.ObjectRef<IAvSink> objectRef, Ref.ObjectRef<c9a> objectRef2, c9a c9a, Context context) {
        super(4);
        this.$coroutine = cancellableContinuation;
        this.$sink = objectRef;
        this.$session = objectRef2;
        this.$this_apply = c9a;
        this.$context = context;
    }

    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        qi8.d("PhotoLoadUtils.loadBitmapFromUriBySink end");
        this.$coroutine.resumeWith(Result.m99constructorimpl(bitmap));
        IAvSink iAvSink = this.$sink.element;
        if (iAvSink != null) {
            this.$this_apply.X().f12982a.d(IAvSink.AvSinkType.BITMAP, iAvSink);
        }
        c9a c9a = this.$session.element;
        if (c9a != null) {
            Integer valueOf = Integer.valueOf(c9a.m());
            Context context = this.$context;
            int intValue = valueOf.intValue();
            if (context != null) {
                Context applicationContext = context.getApplicationContext();
                AutoCloseable autoCloseable = null;
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(z8a.class);
                }
                z8a z8a = (z8a) autoCloseable;
                if (z8a != null) {
                    z8a.r2(intValue);
                }
            }
        }
        qi8.g();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
        invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }
}
