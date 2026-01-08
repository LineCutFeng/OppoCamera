package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformCacheTool.kt */
/* loaded from: classes9.dex */
public final class mpm extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<String> $tempFileInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mpm(Context context, List<String> list) {
        super(1);
        this.$context = context;
        this.$tempFileInfo = list;
    }

    public final void invoke(boolean z) {
        if (z) {
            kg8.e("TransformCacheTool", "deleteHdrTransformTempFile found and delete success", null);
            r8j.l(this.$context, null, "key_olive_hdr_transform_temp_save_name_pref", null);
            r8j.l(this.$context, null, "key_olive_hdr_transform_temp_save_dir_pref", null);
            r8j.l(this.$context, null, "key_olive_hdr_transform_temp_save_uri_pref", null);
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
