package com.oplus.aiunit.vision;

import android.graphics.Color;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.wj4;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BackgroundParser.kt */
@SourceDebugExtension({"SMAP\nBackgroundParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackgroundParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/BackgroundParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,62:1\n1855#2,2:63\n441#3:65\n*S KotlinDebug\n*F\n+ 1 BackgroundParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/BackgroundParser\n*L\n38#1:63,2\n52#1:65\n*E\n"})
/* loaded from: classes8.dex */
public final class uj1 extends il<mj1> {
    public final bo4 c = new bo4("Background", mj1.d);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uj1(c0l c0l) {
        super(c0l);
        Intrinsics.checkNotNullParameter(c0l, "spec");
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final bo4 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final nn4 f() {
        Object obj;
        mj1 mj1 = new mj1();
        for (pan pan : this.c.c) {
            String str = pan.f8408a;
            this.f5536a.e.getClass();
            if (Intrinsics.areEqual(str, MapBundleKey.MapObjKey.OBJ_SRC)) {
                Object obj2 = pan.a().f2198a;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj2;
                try {
                    Result.Companion companion = Result.Companion;
                    Lazy<wj4> lazy = wj4.d;
                    obj = Result.m99constructorimpl(new yj4(wj4.g.d(Color.parseColor(str2))));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                q5n q5n = new q5n(str2);
                boolean r2 = Result.m105isFailureimpl(obj);
                q5n q5n2 = obj;
                if (r2) {
                    q5n2 = q5n;
                }
                b71 b71 = (b71) q5n2;
                Intrinsics.checkNotNullParameter(b71, "<set-?>");
                mj1.b.b(mj1.e[0], b71);
            }
        }
        return mj1;
    }

    @Override // com.oplus.aiunit.vision.il
    public final void i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "value");
    }

    @Override // com.oplus.aiunit.vision.il
    public final void j(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "values");
    }
}
