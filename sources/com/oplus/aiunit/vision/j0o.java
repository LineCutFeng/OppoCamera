package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.c0o;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatermarkTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermark.track.WatermarkTrackHelper$trackPrivacyWatermarkData$1$1", f = "WatermarkTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nWatermarkTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkTrackHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/track/WatermarkTrackHelper$trackPrivacyWatermarkData$1$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,344:1\n29#2:345\n81#3:346\n*S KotlinDebug\n*F\n+ 1 WatermarkTrackHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/track/WatermarkTrackHelper$trackPrivacyWatermarkData$1$1\n*L\n214#1:345\n214#1:346\n*E\n"})
/* loaded from: classes10.dex */
public final class j0o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $editType;
    final /* synthetic */ String $filePath;
    final /* synthetic */ c4i $params;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j0o(c4i c4i, String str, int i, Continuation<? super j0o> continuation) {
        super(2, continuation);
        this.$params = c4i;
        this.$filePath = str;
        this.$editType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j0o(this.$params, this.$filePath, this.$editType, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        String str;
        boolean z;
        String str2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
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
                autoCloseable = galleryApplication.a(aqa.class);
            } else {
                autoCloseable = th;
            }
            aqa aqa = (aqa) autoCloseable;
            if (!(aqa == null || (r14 = aqa.u3()) == null)) {
                c4i c4i = this.$params;
                String str3 = this.$filePath;
                int i = this.$editType;
                try {
                    int i2 = c0o.a.b[c4i.f2642a.ordinal()];
                    int i3 = 1;
                    if (i2 == 1) {
                        str = "register";
                    } else if (i2 == 2) {
                        str = "apply_certificate";
                    } else if (i2 == 3) {
                        str = "custom";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = th;
                    }
                    Intrinsics.checkNotNullParameter(str3, "filePath");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    ArrayList e = cjj.e(str3);
                    if (e == null || !(!e.isEmpty())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        String string = context2.getString(R$string.base_join_symbol);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        str2 = CollectionsKt___CollectionsKt.joinToString$default(e, string, null, null, 0, null, null, 62, null);
                    } else {
                        str2 = "";
                    }
                    if (i != 0) {
                        i3 = 0;
                    }
                    ynm.c(kom.b, "2006025012", "2006025", null, false, new l0o(str, str2, i3), 12);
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
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((j0o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
