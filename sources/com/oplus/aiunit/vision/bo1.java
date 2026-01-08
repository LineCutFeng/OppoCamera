package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.HandlerThread;
import android.view.View;
import android.widget.TextView;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.business_lib.timeline.view.a;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NoLineClickSpan.kt */
@SourceDebugExtension({"SMAP\nNoLineClickSpan.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoLineClickSpan.kt\ncom/oplus/gallery/standard_lib/ui/view/NoLineClickSpanKt$setNoLineClickableSpan$1$1\n+ 2 BaseCloudSyncTipsContainer.kt\ncom/oplus/gallery/business_lib/timeline/view/BaseCloudSyncTipsContainer\n*L\n1#1,137:1\n150#2,2:138\n*E\n"})
/* loaded from: classes8.dex */
public final class bo1 extends xjd {
    public final /* synthetic */ TextView b;
    public final /* synthetic */ SyncStateInfo.b c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bo1(ColorStateList colorStateList, TextView textView, SyncStateInfo.b bVar) {
        super(colorStateList);
        this.b = textView;
        this.c = bVar;
        Intrinsics.checkNotNull(colorStateList);
    }

    @Override // com.oplus.aiunit.vision.xjd, android.text.style.ClickableSpan
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Lazy<HandlerThread> lazy = a.f;
        Context context = this.b.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        a.d.a(this.c, context);
    }
}
