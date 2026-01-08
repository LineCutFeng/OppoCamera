package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineDebugger$dumpReceiver$2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ThumbLineDebugger.kt */
@SourceDebugExtension({"SMAP\nThumbLineDebugger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineDebugger.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineDebugger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
/* loaded from: classes9.dex */
public final class ThumbLineDebugger {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14514a = LazyKt.lazy(new Function0<ThumbLineDebugger$dumpReceiver$2.AnonymousClass1>(this) { // from class: com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineDebugger$dumpReceiver$2
        final /* synthetic */ ThumbLineDebugger this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            final ThumbLineDebugger thumbLineDebugger = this.this$0;
            return new BroadcastReceiver() { // from class: com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineDebugger$dumpReceiver$2.1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    thumbLineDebugger.getClass();
                }
            };
        }
    });
}
