package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.baidu.platform.comapi.map.MapController;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageRequester.kt */
@Deprecated(message = "过时了，后续不对业务开放，仅服务内部使用，待改造", replaceWith = @ReplaceWith(expression = "使用资源加载能力 IResourcingAbility 替代", imports = {}))
/* loaded from: classes8.dex */
public final class kxa implements s7a {
    public static wn9 a() {
        boolean z = false;
        boolean e = bq4.e("feature_is_support_dolby_video_hardware_decoder", false, 6);
        boolean e2 = bq4.e("is_support_dolby_gpu_decode", false, 6);
        boolean e3 = bq4.e("feature_is_p010_model_platform", false, 6);
        if (e && e2 && e3) {
            z = true;
        }
        return new wn9(e, e2, z);
    }

    @JvmStatic
    public static final ecb b(t5o t5o, qlc qlc, rxi rxi, int i) {
        Intrinsics.checkNotNullParameter(t5o, "session");
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        Intrinsics.checkNotNullParameter(rxi, "options");
        Context context = null;
        if (qlc instanceof uvb) {
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            zvb zvb = new zvb(context, t5o, rxi, (uvb) qlc);
            zvb.f = i;
            return zvb;
        } else if (qlc instanceof lxb) {
            Context context3 = zt4.f13129a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            uxb uxb = new uxb(context3, t5o, rxi, (lxb) qlc, a());
            uxb.f = i;
            return uxb;
        } else if (qlc instanceof pad) {
            return new oad(rxi, (pad) qlc);
        } else {
            if (qlc instanceof i7n) {
                Context context4 = zt4.f13129a;
                if (context4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context4 = null;
                }
                i7n i7n = (i7n) qlc;
                fue fue = i7n.b;
                Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
                Uri uri = i7n.W;
                Intrinsics.checkNotNullExpressionValue(uri, "getContentUri(...)");
                i7n.l0();
                String str = i7n.o;
                Intrinsics.checkNotNullExpressionValue(str, "getMimeType(...)");
                return new n7n(context4, t5o, fue, uri, rxi, str, (cy1) qlc);
            } else if (qlc instanceof x7n) {
                Context context5 = zt4.f13129a;
                if (context5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context5 = null;
                }
                x7n x7n = (x7n) qlc;
                fue fue2 = x7n.b;
                Intrinsics.checkNotNullExpressionValue(fue2, "getPath(...)");
                Uri uri2 = x7n.W;
                Intrinsics.checkNotNullExpressionValue(uri2, "getContentUri(...)");
                String str2 = x7n.o;
                Intrinsics.checkNotNullExpressionValue(str2, "getMimeType(...)");
                return new z7n(context5, t5o, fue2, uri2, rxi, str2, (cy1) qlc);
            } else if (qlc instanceof co7) {
                Context context6 = zt4.f13129a;
                if (context6 != null) {
                    context = context6;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new dn7(context, t5o, rxi, (co7) qlc);
            } else if (qlc instanceof nik) {
                Context context7 = zt4.f13129a;
                if (context7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context7 = null;
                }
                return new pik(context7, t5o, rxi, (nik) qlc, a());
            } else if (qlc instanceof djk) {
                return new ejk(rxi, (djk) qlc);
            } else {
                if (Intrinsics.areEqual(qlc, qlc.U)) {
                    return new q67();
                }
                return null;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (!cursor.moveToNext()) {
                return (ContentValues[]) arrayList.toArray(new ContentValues[0]);
            }
            ContentValues contentValues = new ContentValues();
            for (int i = 0; i < cursor.getColumnCount(); i++) {
                contentValues.put(cursor.getColumnName(i), cursor.getString(i));
            }
            arrayList.add(contentValues);
        }
    }
}
