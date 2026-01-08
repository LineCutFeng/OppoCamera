package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.timelinepage.TimelineTabViewModel;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TimelineTabViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.timelinepage.TimelineTabViewModel$saveCurPresentationType$1", f = "TimelineTabViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTimelineTabViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineTabViewModel.kt\ncom/oplus/gallery/timelinepage/TimelineTabViewModel$saveCurPresentationType$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,206:1\n50#2:207\n29#2:208\n81#3:209\n*S KotlinDebug\n*F\n+ 1 TimelineTabViewModel.kt\ncom/oplus/gallery/timelinepage/TimelineTabViewModel$saveCurPresentationType$1\n*L\n133#1:207\n133#1:208\n133#1:209\n*E\n"})
/* loaded from: classes10.dex */
public final class mfm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $type;
    int label;
    final /* synthetic */ TimelineTabViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mfm(TimelineTabViewModel timelineTabViewModel, String str, Continuation<? super mfm> continuation) {
        super(2, continuation);
        this.this$0 = timelineTabViewModel;
        this.$type = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new mfm(this.this$0, this.$type, continuation);
    }

    /* JADX INFO: finally extract failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.this$0.getContext();
            String str = this.$type;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(m7a.class);
            } else {
                autoCloseable = null;
            }
            try {
                m7a m7a = (m7a) autoCloseable;
                Lazy lazy = idm.f5455a;
                Intrinsics.checkNotNullParameter(str, "presentation");
                if (CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH"}).contains(str)) {
                    str = "DAY";
                }
                if (m7a != null) {
                    m7a.d0("default_timeline_day_type", str);
                }
                rcm.k.set(str);
                Unit unit = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(autoCloseable, null);
                return Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((mfm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
