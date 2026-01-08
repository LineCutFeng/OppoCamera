package com.heytap.nearx.cloudconfig;

import android.content.Context;
import com.heytap.nearx.cloudconfig.api.IHardcodeSources;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudConfigCtrl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"com/heytap/nearx/cloudconfig/CloudConfigCtrl$Builder$build$3$1", "Lcom/heytap/nearx/cloudconfig/api/IHardcodeSources;", "sourceBytes", "", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class CloudConfigCtrl$Builder$build$$inlined$map$lambda$1 implements IHardcodeSources {
    final /* synthetic */ String $asset;
    final /* synthetic */ Context $context$inlined;

    public CloudConfigCtrl$Builder$build$$inlined$map$lambda$1(String str, Context context) {
        this.$asset = str;
        this.$context$inlined = context;
    }

    @Override // com.heytap.nearx.cloudconfig.api.IHardcodeSources
    public byte[] sourceBytes() {
        Context applicationContext = this.$context$inlined.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "context.applicationContext");
        InputStream open = applicationContext.getAssets().open(this.$asset);
        Intrinsics.checkExpressionValueIsNotNull(open, "it");
        byte[] readBytes = ByteStreamsKt.readBytes(open);
        open.close();
        return readBytes;
    }
}
