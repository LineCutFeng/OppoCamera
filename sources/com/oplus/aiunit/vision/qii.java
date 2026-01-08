package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.phoneclonepage.br.iosgallery.RecoveryIOSGalleryDataHelper;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecoveryIOSGalleryDataHelper.kt */
/* loaded from: classes9.dex */
public final class qii extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ File f9006a;

    /* compiled from: RecoveryIOSGalleryDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Message $msg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Message message) {
            super(0);
            this.$msg = message;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "handleMessage, caller = " + this.$msg.obj;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qii(Looper looper, File file) {
        super(looper);
        this.f9006a = file;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        if (message.what == 1) {
            kg8.c("RecoveryIOSGalleryDataHelper", 3, new a(message));
            RecoveryIOSGalleryDataHelper.f14308a.e(this.f9006a);
        }
    }
}
