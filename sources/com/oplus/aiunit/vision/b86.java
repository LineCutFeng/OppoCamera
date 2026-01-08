package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import androidx.core.os.BundleKt;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.y11;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.business_lib.videoedit.EditVideoData;
import com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditVideoOperation.kt */
/* loaded from: classes8.dex */
public final class b86 extends Lambda implements Function1<Intent, Unit> {
    final /* synthetic */ qlc $item;
    final /* synthetic */ e86 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b86(e86 e86, qlc qlc) {
        super(1);
        this.this$0 = e86;
        this.$item = qlc;
    }

    public final void invoke(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        e86 e86 = this.this$0;
        qlc qlc = this.$item;
        e86.getClass();
        Context context = zt4.f13129a;
        String str = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        intent.setPackage(context.getPackageName());
        intent.setAction((String) y11.a.u.getValue());
        Uri uri = e86.l;
        if (uri == null) {
            Intrinsics.throwUninitializedPropertyAccessException(RequestParamConstant.PARAM_KEY_VIDEO_URI);
            uri = null;
        }
        intent.setDataAndType(uri, VideoUtils.VIDEO_UNSPECIFIED);
        int i = qlc.G() == 3 ? 0 : 1;
        Size h = qxi.h(qlc.K(), qlc.R(), qlc.y());
        kg8.b("EditVideoOperation", 3, "updateIntent rotate:" + qlc.K() + ",width:" + qlc.R() + ",height:" + qlc.y() + ",size:" + h);
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("is_from_editor_sdk", Boolean.TRUE);
        pairArr[1] = TuplesKt.to("is_multiple_edit_type", Boolean.FALSE);
        Uri uri2 = e86.l;
        if (uri2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(RequestParamConstant.PARAM_KEY_VIDEO_URI);
            uri2 = null;
        }
        String uri3 = uri2.toString();
        Intrinsics.checkNotNullExpressionValue(uri3, "toString(...)");
        int s = qlc.s();
        int width = h.getWidth();
        int height = h.getHeight();
        int d = vlc.d(qlc);
        long x = qlc.x();
        lxb A = vlc.A(qlc);
        pairArr[2] = TuplesKt.to("edit_video_data", new EditVideoData(uri3, s, width, height, d, i, x, A != null ? A.F : null, qlc.K(), qlc.H()));
        String str2 = e86.j;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invoker");
            str2 = null;
        }
        pairArr[3] = TuplesKt.to("invoker", str2);
        String str3 = e86.k;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invokerToken");
        } else {
            str = str3;
        }
        pairArr[4] = TuplesKt.to("invoker_token", str);
        pairArr[5] = TuplesKt.to("chain_from", e86.m);
        pairArr[6] = TuplesKt.to("media_model_type", e86.n);
        pairArr[7] = TuplesKt.to("media_item_path", e86.p);
        pairArr[8] = TuplesKt.to("start_time_millis", Long.valueOf(e86.s));
        Bundle bundleOf = BundleKt.bundleOf(pairArr);
        Integer num = e86.o;
        if (num != null) {
            bundleOf.putInt("init_screen_orientation", num.intValue());
        }
        ITransitionBoundsProvider iTransitionBoundsProvider = e86.r;
        if (iTransitionBoundsProvider != null) {
            bundleOf.putParcelable("photo_position_for_editor", iTransitionBoundsProvider);
        }
        intent.putExtras(bundleOf);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }
}
