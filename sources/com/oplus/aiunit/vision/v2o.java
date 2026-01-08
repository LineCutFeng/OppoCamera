package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.s2o;
import java.util.List;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WidgetImageFileLoader.kt */
@SourceDebugExtension({"SMAP\nWidgetImageFileLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetImageFileLoader.kt\ncom/oplus/gallery/widgetpage/image/WidgetImageFileLoader$loadImageWhenNoCache$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,302:1\n1855#2,2:303\n*S KotlinDebug\n*F\n+ 1 WidgetImageFileLoader.kt\ncom/oplus/gallery/widgetpage/image/WidgetImageFileLoader$loadImageWhenNoCache$4\n*L\n146#1:303,2\n*E\n"})
/* loaded from: classes11.dex */
public final class v2o implements wd8<Uri> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f11079a;

    public v2o(String str) {
        this.f11079a = str;
    }

    @Override // com.oplus.aiunit.vision.wd8
    public final void a(Future<Uri> future) {
        Unit unit;
        Intrinsics.checkNotNullParameter(future, "future");
        Uri uri = (Uri) d65.b(future);
        String str = this.f11079a;
        if (uri != null) {
            List<s2o.a> remove = s2o.b.remove(str);
            if (remove != null) {
                Intrinsics.checkNotNull(remove);
                for (s2o.a aVar : remove) {
                    aVar.a(uri);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        kg8.G(3, "WidgetImageFileLoader", "<loadImageWhenNoCache> uri is null, need remove callback!");
        s2o.b.remove(str);
    }
}
