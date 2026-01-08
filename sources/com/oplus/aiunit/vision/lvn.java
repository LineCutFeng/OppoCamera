package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.aiunit.vision.syn;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyleKt;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatermarkMasterVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$onCameraPreviewSizeChange$1$1", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class lvn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppUiResponder.b $appUiConfig;
    int label;
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lvn(g gVar, AppUiResponder.b bVar, Continuation<? super lvn> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$appUiConfig = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lvn(this.this$0, this.$appUiConfig, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppUiResponder.ScreenMode screenMode;
        int i;
        WatermarkMasterStyle q;
        WatermarkMasterStyle q2;
        WatermarkMasterStyle watermarkMasterStyle;
        String str;
        WatermarkMasterStyle q3;
        AppUiResponder.c<AppUiResponder.ScreenMode> cVar;
        pon pon;
        AppUiResponder.ScreenMode screenMode2;
        boolean z;
        int i2;
        AppUiResponder.c<AppUiResponder.ScreenMode> cVar2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            g gVar = this.this$0;
            boolean z2 = true;
            String str2 = null;
            if (gVar.G == null) {
                AppUiResponder.b bVar = this.$appUiConfig;
                if (gVar.e0()) {
                    if (bVar == null || (cVar2 = bVar.g) == null) {
                        screenMode2 = null;
                    } else {
                        screenMode2 = cVar2.f14056a;
                    }
                    if (screenMode2 == AppUiResponder.ScreenMode.LARGE) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i2 = R$drawable.watermark_camera_personalized_preview;
                    } else {
                        i2 = R$drawable.watermark_camera_setting_preview;
                    }
                    Application application = gVar.d;
                    Bitmap decodeResource = BitmapFactory.decodeResource(application.getResources(), i2);
                    Intrinsics.checkNotNull(decodeResource);
                    pon = new pon(application, decodeResource, new tun(gVar));
                } else {
                    pon = null;
                }
                gVar.G = pon;
            }
            AppUiResponder.b bVar2 = this.$appUiConfig;
            if (bVar2 == null || (cVar = bVar2.g) == null) {
                screenMode = null;
            } else {
                screenMode = cVar.f14056a;
            }
            if (screenMode != AppUiResponder.ScreenMode.LARGE) {
                z2 = false;
            }
            if (z2) {
                i = R$drawable.watermark_camera_personalized_preview;
            } else {
                i = R$drawable.watermark_camera_setting_preview;
            }
            Bitmap decodeResource2 = BitmapFactory.decodeResource(this.this$0.d.getResources(), i);
            pon pon2 = this.this$0.G;
            if (pon2 != null) {
                Intrinsics.checkNotNull(decodeResource2);
                Intrinsics.checkNotNullParameter(decodeResource2, "bitmap");
                pon2.f8592a = decodeResource2;
            }
            if (bi8.e()) {
                kg8.b("WatermarkMasterVM", 3, "MasterStyleDebug:[onCameraPreviewSizeChange] currentStyleId:" + this.this$0.H);
                StringBuilder sb = new StringBuilder("MasterStyleDebug:[onCameraPreviewSizeChange] currentStyleData:");
                iqa iqa = this.this$0.P;
                if (iqa == null || (q3 = iqa.q()) == null) {
                    str = null;
                } else {
                    str = WatermarkMasterStyleKt.toJsonString(q3);
                }
                t58.c(sb, str, "WatermarkMasterVM", 3);
            }
            g gVar2 = this.this$0;
            jsn v0 = gVar2.v0(gVar2.P);
            if (bi8.e()) {
                StringBuilder sb2 = new StringBuilder("MasterStyleDebug:[onCameraPreviewSizeChange] cameraWatermarkInfo:");
                v90 v90 = v0.k;
                if (!(v90 == null || (watermarkMasterStyle = v90.d) == null)) {
                    str2 = WatermarkMasterStyleKt.toJsonString(watermarkMasterStyle);
                }
                t58.c(sb2, str2, "WatermarkMasterVM", 3);
            }
            iqa iqa2 = this.this$0.P;
            if (!(iqa2 == null || (q2 = iqa2.q()) == null)) {
                q2.getFrameSize();
            }
            iqa iqa3 = this.this$0.P;
            if (!(iqa3 == null || (q = iqa3.q()) == null)) {
                Boxing.boxInt(q.getBaseImageSize());
            }
            g gVar3 = this.this$0;
            pon pon3 = gVar3.G;
            if (pon3 != null) {
                cwc<Bitmap> cwc = syn.n;
                pon3.b(syn.a.a(v0, gVar3.w, false));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((lvn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
