package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.basebiz.task.a;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumThumbDispatcher.kt */
@SourceDebugExtension({"SMAP\nAlbumThumbDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumThumbDispatcher.kt\ncom/oplus/gallery/business_lib/viewmodel/loader/AlbumThumbDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
/* loaded from: classes8.dex */
public final class vm0 extends v4m<ax1> {
    public final Context m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vm0(Context context, iwh iwh, w4m w4m, String str) {
        super(str, w4m, iwh);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iwh, "session");
        Intrinsics.checkNotNullParameter(w4m, "taskManager");
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.m = context;
    }

    public final hw5 j(Drawable drawable, StyleData styleData) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        return new hw5(this.m, drawable, styleData);
    }

    public final ax1 k(qlc qlc, StyleData styleData) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        return new a(this.m, qlc, styleData);
    }

    public final a l(qlc qlc, StyleData styleData) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        return new a(this.m, qlc, styleData);
    }

    /* renamed from: m */
    public final void g(ax1 ax1) {
        Intrinsics.checkNotNullParameter(ax1, "task");
        this.i.i(ax1.d, new wd8(ax1) { // from class: com.oplus.aiunit.vision.um0
            public final /* synthetic */ ax1 b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.wd8
            public final void a(Future future) {
                vm0 vm0 = vm0.this;
                Intrinsics.checkNotNullParameter(vm0, "this$0");
                ax1 ax12 = this.b;
                Intrinsics.checkNotNullParameter(ax12, "$task");
                Intrinsics.checkNotNullParameter(future, "future");
                vm0.e(0);
                qtl qtl = vm0.b;
                if (!qtl.isEmpty()) {
                    qtl = null;
                }
                if (qtl != null) {
                    qtl.e();
                }
                Drawable drawable = (Drawable) future.get();
                if (drawable != null) {
                    ax12.h(drawable);
                }
            }
        });
    }
}
