package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoBoxCachingManager.kt */
@SourceDebugExtension({"SMAP\nCoBoxCachingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxCachingManager.kt\ncom/oplus/gallery/cobox/systemdependencies/cache/CoBoxCachingManager\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,91:1\n13309#2,2:92\n*S KotlinDebug\n*F\n+ 1 CoBoxCachingManager.kt\ncom/oplus/gallery/cobox/systemdependencies/cache/CoBoxCachingManager\n*L\n80#1:92,2\n*E\n"})
/* loaded from: classes8.dex */
public final class xx3 extends b16 {
    public final ly3 b;
    public final String c = "caching";
    public vv2 d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xx3(ly3 ly3) {
        super(ly3.b());
        Intrinsics.checkNotNullParameter(ly3, "coboxContext");
        this.b = ly3;
    }

    public static void V0(File file) {
        Intrinsics.checkNotNullParameter(file, MapBundleKey.MapObjKey.OBJ_DIR);
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            for (File file2 : listFiles) {
                Intrinsics.checkNotNull(file2);
                V0(file2);
            }
            file.delete();
        }
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.c;
    }
}
