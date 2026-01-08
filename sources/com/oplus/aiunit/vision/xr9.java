package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: HdrImageScene.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.scene.HdrImageScene$initialize$1", f = "HdrImageScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class xr9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $data;
    int label;
    final /* synthetic */ zr9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xr9(Bundle bundle, zr9 zr9, Continuation<? super xr9> continuation) {
        super(2, continuation);
        this.$data = bundle;
        this.this$0 = zr9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xr9(this.$data, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Drawable drawable;
        up9 up9;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Uri parse = Uri.parse(this.$data.getString("editor_image_uri"));
            zr9 zr9 = this.this$0;
            Intrinsics.checkNotNull(parse);
            zr9.getClass();
            Intrinsics.checkNotNullParameter(parse, "editImageUri");
            fue c = j45.c(parse, null);
            if (c == null) {
                kg8.o("HdrImageScene", "[initBrightenParamsFromUri] load failed , path is null", null);
            } else {
                qlc i = fwb.i(c, false, false);
                if (i == null) {
                    kg8.o("HdrImageScene", "[initBrightenParamsFromUri] load failed , mediaItem is null ", null);
                } else if (!zr9.m(i)) {
                    kg8.K("HdrImageScene", "[initBrightenParamsFromUri] not support hdr edit ", null);
                } else {
                    zr9.d = i;
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
                    dka dka = (dka) ((GalleryApplication) applicationContext).a(dka.class);
                    if (dka == null) {
                        kg8.o("HdrImageScene", "[initBrightenParamsFromMediaItem] load failed , resourcingAbility is null", null);
                    } else {
                        try {
                            sxi a2 = txi.a(i);
                            if (a2 == null) {
                                kg8.H("HdrImageScene", 3, new wr9(i));
                            } else {
                                pxa F7 = dka.F7(a2, new rxi(0, 0, 0, null, null, null, 63), up9.class);
                                if (F7 != null) {
                                    drawable = (Drawable) F7.f8733a;
                                } else {
                                    drawable = null;
                                }
                                if (drawable instanceof up9) {
                                    up9 = (up9) drawable;
                                } else {
                                    up9 = null;
                                }
                                zr9.c = new gr9(up9);
                                yfa.b(dka);
                                int K = i.K();
                                zr9.e = K;
                                gr9 gr9 = zr9.c;
                                if (gr9 != null) {
                                    gr9.f = K;
                                }
                                StringBuilder sb = new StringBuilder("[initBrightenParamsFromMediaItem] mediaItem : ");
                                sb.append(i);
                                sb.append(" , initialHdrEntry = ");
                                sb.append(zr9.c);
                                sb.append(" , rotation : ");
                                d3c.a(sb, zr9.e, "HdrImageScene", null);
                            }
                        } finally {
                            yfa.b(dka);
                        }
                    }
                }
            }
            this.this$0.l();
            this.this$0.n();
            this.this$0.start();
            this.this$0.f = null;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xr9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
