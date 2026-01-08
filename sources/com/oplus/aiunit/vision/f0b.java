package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.h6i;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.R$style;
import com.oplus.gallery.videoeditorpage.widget.ImportStatus;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: ImportVideoDialog.kt */
/* loaded from: classes11.dex */
public final class f0b extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e0b f3909a;

    /* compiled from: ImportVideoDialog.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ e0b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(e0b e0b) {
            super(0);
            this.this$0 = e0b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleMessage] progress is max, needFinished: " + this.this$0.g;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f0b(e0b e0b, Looper looper) {
        super(looper);
        this.f3909a = e0b;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        boolean z;
        h6i.a aVar;
        h6i h6i;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        int i3 = message.what;
        boolean z2 = false;
        if (i3 == 1) {
            e0b e0b = this.f3909a;
            Object obj = message.obj;
            if (obj instanceof Boolean) {
                bool = (Boolean) obj;
            } else {
                bool = null;
            }
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            synchronized (e0b) {
                if (!e0b.d) {
                    kg8.c("ImportVideoDialog", 3, g0b.INSTANCE);
                    return;
                }
                h6i h6i2 = e0b.e;
                if (h6i2 == null) {
                    kg8.c("ImportVideoDialog", 3, h0b.INSTANCE);
                    if (z) {
                        aVar = new h6i.a(R$style.ImportDialogStyle, e0b.f3495a, Integer.valueOf(com.oplus.gallery.basebiz.R$style.picture3d_Theme_Gallery));
                    } else {
                        aVar = new h6i.a(e0b.f3495a, false);
                    }
                    aVar.i(R$string.videoeditor_picker_loading);
                    aVar.e = 100;
                    aVar.e(false);
                    aVar.f(false);
                    aVar.l(aVar.c().getResources().getString(R$string.videoeditor_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.d0b
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            e0b e0b2 = e0b.this;
                            Intrinsics.checkNotNullParameter(e0b2, "this$0");
                            if (!e8k.g()) {
                                e0b2.d = false;
                                xza xza = e0b2.b;
                                if (xza != null) {
                                    xza.a();
                                }
                                e0b2.d();
                            }
                        }
                    });
                    h6i k = aVar.a();
                    k.k();
                    e0b.e = k;
                } else {
                    if (!h6i2.f()) {
                        z2 = true;
                    }
                    if (z2) {
                        kg8.c("ImportVideoDialog", 3, i0b.INSTANCE);
                        h6i h6i3 = e0b.e;
                        if (h6i3 != null) {
                            h6i3.k();
                        }
                    }
                }
                e0b.g(ImportStatus.START);
            }
        } else if (i3 == 2 && (h6i = this.f3909a.e) != null) {
            int coerceIn = RangesKt.coerceIn(message.arg1, 0, 100);
            if (coerceIn >= 100) {
                kg8.c("ImportVideoDialog", 3, new a(this.f3909a));
                e0b e0b2 = this.f3909a;
                if (e0b2.g) {
                    h6i h6i4 = e0b2.e;
                    if (h6i4 != null) {
                        h6i4.b();
                    }
                    xza xza = this.f3909a.b;
                    if (xza != null) {
                        xza.onFinished();
                    }
                    e0b e0b3 = this.f3909a;
                    e0b3.k.post(new c0b(e0b3.c, e0b3));
                    this.f3909a.d();
                    return;
                }
                return;
            }
            e0b e0b4 = this.f3909a;
            int i4 = e0b4.h;
            long j = 50;
            if (i4 < 0 || (i = e0b4.i) < 0 || (i2 = e0b4.j) <= 0) {
                h6i.o(coerceIn);
                j = RangesKt.coerceAtLeast((long) (this.f3909a.f / ((float) (100 - coerceIn))), 50L);
                coerceIn++;
            } else {
                if (x93.a(i4, i2, 100, i) > coerceIn) {
                    coerceIn++;
                }
                h6i.o(coerceIn);
            }
            e0b e0b5 = this.f3909a;
            e0b5.f = RangesKt.coerceAtLeast(e0b5.f - ((float) j), 0.0f);
            this.f3909a.h(coerceIn, j);
        }
    }
}
