package com.oplus.aiunit.vision;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.authorizing.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GalleryNotificationActions.kt */
/* loaded from: classes8.dex */
public final class p8n extends NotificationAction.b {
    public final a m;
    public final a n;

    /* compiled from: GalleryNotificationActions.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f8386a;

        /* compiled from: GalleryNotificationActions.kt */
        /* renamed from: com.oplus.aiunit.vision.p8n$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0384a extends a {
        }

        /* compiled from: GalleryNotificationActions.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {
        }

        /* compiled from: GalleryNotificationActions.kt */
        /* loaded from: classes8.dex */
        public static final class c extends a {
        }

        public a(int i) {
            this.f8386a = i;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p8n(a aVar, a aVar2, fr4.a aVar3) {
        super(null, null, null, null, false, Integer.valueOf(R$string.authorizing_option_agree_and_use), Integer.valueOf(R$string.authorizing_option_disagree), null, aVar3, VibrateUtils.TYPE_STEPABLE_EDGE);
        Intrinsics.checkNotNullParameter(aVar, "contentSpan");
        Intrinsics.checkNotNullParameter(aVar3, "confirmCallback");
        this.m = aVar;
        this.n = aVar2;
    }
}
