package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.a7l;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.util.multiprocess.TransBitmapBinder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifSynthesisTipOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.GifSynthesisTipOperation$downloadOrigAndDoAction$1$1$1$1$onFinished$1", f = "GifSynthesisTipOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class a59 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $errCode;
    final /* synthetic */ String $errMsg;
    final /* synthetic */ boolean $success;
    int label;
    final /* synthetic */ c59 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a59(boolean z, c59 c59, int i, String str, Continuation<? super a59> continuation) {
        super(2, continuation);
        this.$success = z;
        this.this$0 = c59;
        this.$errCode = i;
        this.$errMsg = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a59(this.$success, this.this$0, this.$errCode, this.$errMsg, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        BaseFragment baseFragment;
        qlc qlc;
        Uri uri;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$success) {
                c59 c59 = this.this$0;
                WeakReference<BaseFragment> weakReference = c59.i;
                if (weakReference == null || (baseFragment = weakReference.get()) == null) {
                    unit = null;
                } else {
                    Bundle bundle = new Bundle();
                    ArrayList<String> arrayList = new ArrayList<>();
                    ArrayList<fue> arrayList2 = c59.j;
                    Iterator<fue> it = arrayList2.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        fue next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        arrayList.add(next.toString());
                        i = i2;
                    }
                    if (arrayList.size() > 1) {
                        MediaObject f = arrayList2.get(0).f();
                        if (f instanceof qlc) {
                            qlc = (qlc) f;
                        } else {
                            qlc = null;
                        }
                        if (qlc != null) {
                            uri = qlc.e();
                        } else {
                            uri = null;
                        }
                        bundle.putString("editor_image_uri", String.valueOf(uri));
                        ArrayList<String> arrayList3 = c59.k;
                        if (arrayList3.size() > 0) {
                            bundle.putString("editor_image_path", arrayList3.get(0));
                        }
                        bundle.putStringArrayList("path_list", arrayList);
                    } else {
                        bundle.putString("editor_image_uri", c59.p);
                        bundle.putString("editor_image_path", c59.q);
                    }
                    bundle.putInt("invalid_image_count", c59.l);
                    bundle.putBoolean("is_form_cshot", c59.m);
                    bundle.putBoolean("is_from_olive", c59.n);
                    bundle.putString("invoker_token", c59.v);
                    bundle.putBoolean("editor_from_photo", c59.r);
                    bundle.putInt("action_gif_jump_type", c59.x);
                    bundle.putString("action_gif_origin_set_path", c59.w);
                    bundle.putInt("action_gif_best_pic_media_id", c59.y);
                    bundle.putBoolean("action_gif_is_lock_mode", c59.A);
                    bundle.putLong("action_gif_best_cshot_Id", c59.z);
                    bundle.putString("edit_skill", PhotoEditorType.GIF_SYNTHESIS.getTag());
                    bundle.putString("chain_from", c59.B);
                    Rect rect = c59.s;
                    if (rect != null) {
                        bundle.putIntArray("editor_constraint_display_rect", new int[]{rect.left, rect.top, rect.right, rect.bottom});
                    }
                    Rect rect2 = c59.t;
                    if (rect2 != null) {
                        bundle.putIntArray("editor_content_display_rect", new int[]{rect2.left, rect2.top, rect2.right, rect2.bottom});
                    }
                    Drawable drawable = c59.u;
                    if (drawable != null) {
                        Bitmap n = w52.n(drawable, null);
                        Intrinsics.checkNotNull(n);
                        bundle.putBinder("editor_thumbnail", new TransBitmapBinder(n));
                    }
                    new a7l.a((Object) baseFragment, bundle, new pkh("router://picture3d/photoeditor_activity"), Integer.valueOf(c59.o), (Bundle) null, false, false, (Function1) null, (int) Downloads.Impl.STATUS_HTTP_EXCEPTION).a();
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    kg8.o("GifSynthesisTipOperation", "onRun :activity is null", null);
                    gxc.m(c59, "result_error_no_data", null, null, true, 6);
                }
            } else {
                kg8.K("GifSynthesisTipOperation", "downloadOrigAndDoAction, download fail , errCode is " + this.$errCode + ", errMsg is " + this.$errMsg, null);
                gxc.m(this.this$0, "result_failed", null, null, true, 6);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a59) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
