package com.oplus.gallery.foundation.ui.notification;

import android.app.Activity;
import android.graphics.RectF;
import androidx.annotation.StyleRes;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.mu7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationAction.kt */
/* loaded from: classes9.dex */
public abstract class NotificationAction {

    /* compiled from: NotificationAction.kt */
    /* loaded from: classes9.dex */
    public static class ToastAction extends NotificationAction {

        /* renamed from: a  reason: collision with root package name */
        public final Integer f14004a;
        public final Duration b;
        public final String c;

        /* compiled from: NotificationAction.kt */
        /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/foundation/ui/notification/NotificationAction$ToastAction$Duration;", "", "(Ljava/lang/String;I)V", "SHORT", "LONG", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes9.dex */
        public static final class Duration extends Enum<Duration> {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Duration[] $VALUES;
            public static final Duration SHORT = new Duration("SHORT", 0);
            public static final Duration LONG = new Duration("LONG", 1);

            private static final /* synthetic */ Duration[] $values() {
                return new Duration[]{SHORT, LONG};
            }

            static {
                Duration[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private Duration(String str, int i) {
            }

            public static EnumEntries<Duration> getEntries() {
                return $ENTRIES;
            }

            public static Duration valueOf(String str) {
                return (Duration) Enum.valueOf(Duration.class, str);
            }

            public static Duration[] values() {
                return (Duration[]) $VALUES.clone();
            }
        }

        public ToastAction() {
            this(null, null, null, 7);
        }

        public ToastAction(Integer num, Duration duration, String str, int i) {
            num = (i & 1) != 0 ? null : num;
            duration = (i & 2) != 0 ? Duration.SHORT : duration;
            str = (i & 4) != 0 ? null : str;
            Intrinsics.checkNotNullParameter(duration, "duration");
            this.f14004a = num;
            this.b = duration;
            this.c = str;
        }
    }

    /* compiled from: NotificationAction.kt */
    /* loaded from: classes9.dex */
    public static abstract class a extends NotificationAction {

        /* renamed from: a  reason: collision with root package name */
        public final Integer f14005a;
        public final Integer b;
        public final Integer c;
        public final boolean d;
        public final boolean e;

        /* compiled from: NotificationAction.kt */
        /* renamed from: com.oplus.gallery.foundation.ui.notification.NotificationAction$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static class C0771a {
        }

        public a(Integer num, Integer num2, Integer num3, boolean z, boolean z2, int i) {
            num = (i & 1) != 0 ? null : num;
            num2 = (i & 2) != 0 ? null : num2;
            num3 = (i & 4) != 0 ? null : num3;
            z = (i & 8) != 0 ? false : z;
            z2 = (i & 16) != 0 ? true : z2;
            this.f14005a = num;
            this.b = num2;
            this.c = num3;
            this.d = z;
            this.e = z2;
        }

        public C0771a a() {
            return null;
        }
    }

    /* compiled from: NotificationAction.kt */
    /* loaded from: classes9.dex */
    public static final class c extends a {
        public final Long f;
        public final Long g;
        public final Integer h;
        public final Integer i;
        public final e j;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Integer num, Integer num2, Long l, Long l2, Integer num3, Integer num4, com.oplus.gallery.photoeditor.editingvvm.ailogo.b bVar) {
            super(null, num, num2, true, false, 16);
            Intrinsics.checkNotNullParameter(bVar, "confirmCallback");
            this.f = l;
            this.g = l2;
            this.h = num3;
            this.i = num4;
            this.j = bVar;
        }
    }

    /* compiled from: NotificationAction.kt */
    /* loaded from: classes9.dex */
    public static final class d extends NotificationAction {

        /* renamed from: a  reason: collision with root package name */
        public final String f14006a;

        public d(String str) {
            Intrinsics.checkNotNullParameter(str, "textString");
            this.f14006a = str;
        }

        public final String toString() {
            return "NotificationDownloadFailAction";
        }
    }

    /* compiled from: NotificationAction.kt */
    /* loaded from: classes9.dex */
    public interface e {
        void a();

        void b();

        void c();

        void d(Activity activity);

        void onDismiss();
    }

    /* compiled from: NotificationAction.kt */
    /* loaded from: classes9.dex */
    public static class f extends a {
        public final Integer f;
        public final boolean g;
        public final long h;
        public final long i;
        public final RectF j;
        public final Function0<Unit> k;
        public final Integer l;
        public final e m;
        public final boolean n;

        public f() {
            throw null;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public f(java.lang.Integer r17, boolean r18, boolean r19, long r20, long r22, android.graphics.RectF r24, kotlin.jvm.functions.Function0 r25, com.oplus.aiunit.vision.nc4 r26, boolean r27, int r28) {
            /*
                r16 = this;
                r0 = r16
                r1 = r28
                r2 = r1 & 1
                r3 = 0
                if (r2 == 0) goto L_0x000b
                r2 = r3
                goto L_0x000d
            L_0x000b:
                r2 = r17
            L_0x000d:
                r4 = r1 & 2
                r5 = 0
                r6 = 1
                if (r4 == 0) goto L_0x0015
                r4 = r6
                goto L_0x0016
            L_0x0015:
                r4 = r5
            L_0x0016:
                r7 = r1 & 4
                if (r7 == 0) goto L_0x001b
                goto L_0x001d
            L_0x001b:
                r5 = r18
            L_0x001d:
                r7 = r1 & 32
                r8 = 0
                if (r7 == 0) goto L_0x0025
                r10 = r8
                goto L_0x0027
            L_0x0025:
                r10 = r20
            L_0x0027:
                r7 = r1 & 64
                if (r7 == 0) goto L_0x002c
                goto L_0x002e
            L_0x002c:
                r8 = r22
            L_0x002e:
                r7 = r1 & 128(0x80, float:1.8E-43)
                if (r7 == 0) goto L_0x0034
                r7 = r3
                goto L_0x0036
            L_0x0034:
                r7 = r24
            L_0x0036:
                r12 = r1 & 256(0x100, float:3.59E-43)
                if (r12 == 0) goto L_0x003c
                r12 = r3
                goto L_0x003e
            L_0x003c:
                r12 = r25
            L_0x003e:
                r13 = r1 & 1024(0x400, float:1.435E-42)
                if (r13 == 0) goto L_0x0044
                r13 = r3
                goto L_0x0046
            L_0x0044:
                r13 = r26
            L_0x0046:
                r1 = r1 & 2048(0x800, float:2.87E-42)
                if (r1 == 0) goto L_0x004b
                goto L_0x004d
            L_0x004b:
                r6 = r27
            L_0x004d:
                r1 = 0
                r14 = 0
                r15 = 5
                r20 = r16
                r21 = r1
                r22 = r2
                r23 = r14
                r24 = r5
                r25 = r4
                r26 = r15
                r20.<init>(r21, r22, r23, r24, r25, r26)
                r0.f = r3
                r1 = r19
                r0.g = r1
                r0.h = r10
                r0.i = r8
                r0.j = r7
                r0.k = r12
                r0.l = r3
                r0.m = r13
                r0.n = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.ui.notification.NotificationAction.f.<init>(java.lang.Integer, boolean, boolean, long, long, android.graphics.RectF, kotlin.jvm.functions.Function0, com.oplus.aiunit.vision.nc4, boolean, int):void");
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LoadingDialogAction(isShowing=");
            sb.append(this.g);
            sb.append(", delayTime=");
            sb.append(this.h);
            sb.append(", stayTime=");
            return mu7.a(sb, this.i, ')');
        }
    }

    /* compiled from: NotificationAction.kt */
    /* loaded from: classes9.dex */
    public static final class g extends a {
        public final String f;
        public final boolean g;
        public final int h;
        public final Integer i;
        public final Integer j;
        public final e k;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public g(java.lang.Integer r14, java.lang.String r15, boolean r16, int r17, java.lang.Integer r18, java.lang.Integer r19, com.oplus.gallery.foundation.ui.notification.NotificationAction.e r20, int r21) {
            /*
                r13 = this;
                r7 = r13
                r0 = r21 & 1
                r1 = 0
                if (r0 == 0) goto L_0x0008
                r2 = r1
                goto L_0x0009
            L_0x0008:
                r2 = r14
            L_0x0009:
                r0 = r21 & 2
                if (r0 == 0) goto L_0x000f
                r8 = r1
                goto L_0x0010
            L_0x000f:
                r8 = r15
            L_0x0010:
                r0 = r21 & 8
                if (r0 == 0) goto L_0x0017
                r0 = 0
                r9 = r0
                goto L_0x0019
            L_0x0017:
                r9 = r17
            L_0x0019:
                r0 = r21 & 16
                if (r0 == 0) goto L_0x001f
                r10 = r1
                goto L_0x0021
            L_0x001f:
                r10 = r18
            L_0x0021:
                r0 = r21 & 32
                if (r0 == 0) goto L_0x0027
                r11 = r1
                goto L_0x0029
            L_0x0027:
                r11 = r19
            L_0x0029:
                r0 = r21 & 64
                if (r0 == 0) goto L_0x002f
                r12 = r1
                goto L_0x0031
            L_0x002f:
                r12 = r20
            L_0x0031:
                r1 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 29
                r0 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r7.f = r8
                r0 = r16
                r7.g = r0
                r7.h = r9
                r7.i = r10
                r7.j = r11
                r7.k = r12
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.ui.notification.NotificationAction.g.<init>(java.lang.Integer, java.lang.String, boolean, int, java.lang.Integer, java.lang.Integer, com.oplus.gallery.foundation.ui.notification.NotificationAction$e, int):void");
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ProgressDialogAction(isShowing=");
            sb.append(this.g);
            sb.append(", progress=");
            return kj1.a(sb, this.h, ')');
        }
    }

    /* compiled from: NotificationAction.kt */
    /* loaded from: classes9.dex */
    public static class b extends a {
        public final Integer f;
        public final Integer g;
        public final Integer h;
        public final Integer i;
        public final e j;
        public String k;
        public String l;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public b(java.lang.String r14, java.lang.String r15, java.lang.Integer r16, java.lang.Integer r17, com.oplus.gallery.foundation.ui.notification.NotificationAction.e r18, int r19) {
            /*
                r13 = this;
                r10 = r13
                r1 = 0
                r2 = 0
                r0 = r19 & 4
                r3 = 0
                if (r0 == 0) goto L_0x000a
                r11 = r3
                goto L_0x000b
            L_0x000a:
                r11 = r14
            L_0x000b:
                r0 = r19 & 8
                if (r0 == 0) goto L_0x0011
                r12 = r3
                goto L_0x0012
            L_0x0011:
                r12 = r15
            L_0x0012:
                r5 = 0
                r0 = r19 & 32
                if (r0 == 0) goto L_0x0019
                r6 = r3
                goto L_0x001b
            L_0x0019:
                r6 = r16
            L_0x001b:
                r0 = r19 & 64
                if (r0 == 0) goto L_0x0021
                r7 = r3
                goto L_0x0023
            L_0x0021:
                r7 = r17
            L_0x0023:
                r8 = 0
                java.lang.String r0 = "confirmCallback"
                r9 = r18
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                r3 = 0
                r4 = 0
                r0 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                r10.k = r11
                r10.l = r12
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.ui.notification.NotificationAction.b.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, com.oplus.gallery.foundation.ui.notification.NotificationAction$e, int):void");
        }

        public /* synthetic */ b(Integer num, Integer num2, Integer num3, Integer num4, boolean z, Integer num5, Integer num6, Integer num7, e eVar, int i) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : num5, (i & 64) != 0 ? null : num6, (i & 128) != 0 ? null : num7, eVar);
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(@StyleRes Integer num, @StyleRes Integer num2, Integer num3, Integer num4, boolean z, Integer num5, Integer num6, Integer num7, e eVar) {
            super(num, num3, num4, z, false, 16);
            Intrinsics.checkNotNullParameter(eVar, "confirmCallback");
            this.f = num2;
            this.g = num5;
            this.h = num6;
            this.i = num7;
            this.j = eVar;
        }
    }
}
