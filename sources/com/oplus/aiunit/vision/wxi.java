package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: ResourceLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.controler.ResourceLoader$load$1", f = "ResourceLoader.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nResourceLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceLoader.kt\ncom/oplus/gallery/videoeditorpage/video/controler/ResourceLoader$load$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n29#2:222\n81#3:223\n1#4:224\n*S KotlinDebug\n*F\n+ 1 ResourceLoader.kt\ncom/oplus/gallery/videoeditorpage/video/controler/ResourceLoader$load$1\n*L\n86#1:222\n86#1:223\n*E\n"})
/* loaded from: classes11.dex */
public final class wxi extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ch6 $editorEngine;
    int label;
    final /* synthetic */ yxi this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wxi(yxi yxi, ch6 ch6, Continuation<? super wxi> continuation) {
        super(2, continuation);
        this.this$0 = yxi;
        this.$editorEngine = ch6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wxi(this.this$0, this.$editorEngine, continuation);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        th = 0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (System.currentTimeMillis() - bq4.g("resource_load_last_time", 0) < TextUtil.ONE_DAY) {
                return Unit.INSTANCE;
            }
            if (!NetworkMonitor.d || !vid.d()) {
                z = false;
            } else {
                z = true;
            }
            this.this$0.b.init(this.$editorEngine);
            yxi yxi = this.this$0;
            List flatten = CollectionsKt.flatten(CollectionsKt.toList(yxi.c.values()));
            this.label = 1;
            Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new xxi(flatten, z, yxi, th), this);
            if (withContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                withContext = Unit.INSTANCE;
            }
            if (withContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Context applicationContext = this.this$0.f12760a.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(yla.class);
        } else {
            autoCloseable = th;
        }
        yla yla = (yla) autoCloseable;
        if (yla != null) {
            try {
                yla.d3();
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wxi) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
