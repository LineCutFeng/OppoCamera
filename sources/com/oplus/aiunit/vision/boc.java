package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.znc;
import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaStoring.kt */
/* loaded from: classes8.dex */
public final class boc extends Lambda implements Function1<String, tt7> {
    final /* synthetic */ znc.a $flowContext;
    final /* synthetic */ znc this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public boc(znc znc, znc.a aVar) {
        super(1);
        this.this$0 = znc;
        this.$flowContext = aVar;
    }

    public final tt7 invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "temporaryFileName");
        File externalCacheDir = this.this$0.f13068a.getExternalCacheDir();
        String str2 = null;
        if (externalCacheDir == null) {
            znc.a aVar = this.$flowContext;
            kg8.o("MediaStoring", "[saveStreamIntoSandbox] No valid cache dir mounted, cannot save media into sandbox", null);
            aVar.f13069a.onError(-2);
            return null;
        } else if (externalCacheDir.exists() || externalCacheDir.mkdirs()) {
            StringBuilder sb = new StringBuilder();
            File externalCacheDir2 = this.this$0.f13068a.getExternalCacheDir();
            if (externalCacheDir2 != null) {
                str2 = externalCacheDir2.getAbsolutePath();
            }
            sb.append(str2);
            return new tt7(vdo.a(sb, tt7.c, str));
        } else {
            kg8.o("MediaStoring", "[saveStreamIntoSandbox] cache file not exist and create cache file fail", null);
            return null;
        }
    }
}
