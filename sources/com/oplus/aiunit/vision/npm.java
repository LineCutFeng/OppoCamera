package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.aiunit.vision.rc5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformCacheTool.kt */
/* loaded from: classes9.dex */
public final class npm {
    @JvmStatic
    public static final void a(Context context, List<String> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "tempFileInfo");
        if (list.size() < 3) {
            kg8.K("TransformCacheTool", "deleteHdrTransformTempFile, tempfileinfo is invalid. ", null);
        } else {
            b(context, list, new a(context, list));
        }
    }

    @JvmStatic
    public static final void b(Context context, List<String> list, Function1<? super Boolean, Unit> function1) {
        Uri uri = null;
        if (list.size() < 3) {
            kg8.K("TransformCacheTool", "deleteTransformTempFile, tempfileinfo is invalid. ", null);
            return;
        }
        String str = list.get(0);
        String str2 = list.get(1);
        String str3 = list.get(2);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                tt7 tt7 = new tt7(str2, str);
                rc5.a aVar = new rc5.a();
                aVar.f9367a = tt7;
                if (!TextUtils.isEmpty(str3)) {
                    uri = Uri.parse(str3);
                }
                aVar.c = uri;
                aVar.b = Boolean.FALSE;
                function1.invoke(Boolean.valueOf(ut7.j().d(context, new rc5(aVar))));
            } catch (Exception e) {
                kg8.K("TransformCacheTool", "deleteTransformTempFile, e: ", e);
            }
        }
    }

    @JvmStatic
    public static final ArrayList c(Context context) {
        Intrinsics.checkNotNull(context);
        String g = r8j.g(context, null, "key_hdr_transform_temp_save_name_pref", null);
        String g2 = r8j.g(context, null, "key_hdr_transform_temp_save_dir_pref", null);
        String g3 = r8j.g(context, null, "key_hdr_transform_temp_save_uri_pref", null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(g);
        arrayList.add(g2);
        arrayList.add(g3);
        return arrayList;
    }

    /* compiled from: TransformCacheTool.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ List<String> $tempFileInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, List<String> list) {
            super(1);
            this.$context = context;
            this.$tempFileInfo = list;
        }

        public final void invoke(boolean z) {
            if (z) {
                kg8.e("TransformCacheTool", "deleteHdrTransformTempFile found and delete success", null);
                r8j.l(this.$context, null, "key_hdr_transform_temp_save_name_pref", null);
                r8j.l(this.$context, null, "key_hdr_transform_temp_save_dir_pref", null);
                r8j.l(this.$context, null, "key_hdr_transform_temp_save_uri_pref", null);
                return;
            }
            kg8.G(3, "TransformCacheTool", "deleteHdrTransformTempFile, delete temporary file failed. tempFileInfo = " + this.$tempFileInfo);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }
}
