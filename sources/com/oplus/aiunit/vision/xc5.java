package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.os.Handler;
import android.os.HandlerThread;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DeleteProtectProcessor.kt */
@SourceDebugExtension({"SMAP\nDeleteProtectProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeleteProtectProcessor.kt\ncom/oplus/gallery/recyclebinpage/deleteprotect/DeleteProtectProcessor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,377:1\n29#2:378\n81#3:379\n1855#4,2:380\n1864#4,3:382\n*S KotlinDebug\n*F\n+ 1 DeleteProtectProcessor.kt\ncom/oplus/gallery/recyclebinpage/deleteprotect/DeleteProtectProcessor\n*L\n183#1:378\n183#1:379\n220#1:380,2\n238#1:382,3\n*E\n"})
/* loaded from: classes10.dex */
public final class xc5 {
    public static boolean c;
    public static boolean d;

    /* renamed from: a  reason: collision with root package name */
    public static final xc5 f12049a = new xc5();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);
    public static final Lazy e = LazyKt.lazy(c.INSTANCE);
    public static final Lazy f = LazyKt.lazy(b.INSTANCE);

    /* compiled from: DeleteProtectProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return OplusEnvironment.g() + "/DCIM/.mediaTrash/";
        }
    }

    /* compiled from: DeleteProtectProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a> {
        public static final b INSTANCE = new b();

        /* compiled from: DeleteProtectProcessor.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Handler {

            /* compiled from: DeleteProtectProcessor.kt */
            /* renamed from: com.oplus.aiunit.vision.xc5$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0551a extends Lambda implements Function0<String> {
                public static final C0551a INSTANCE = new C0551a();

                public C0551a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "handleMessage, the app has been notified in one day, so return";
                }
            }

            /* compiled from: DeleteProtectProcessor.kt */
            /* renamed from: com.oplus.aiunit.vision.xc5$b$a$b  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0552b extends Lambda implements Function0<String> {
                public static final C0552b INSTANCE = new C0552b();

                public C0552b() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "handler, unknow msg, do nothing";
                }
            }

            /* JADX WARNING: Removed duplicated region for block: B:31:0x00cf  */
            /* JADX WARNING: Removed duplicated region for block: B:34:0x00f4  */
            /* JADX WARNING: Removed duplicated region for block: B:36:0x00f7  */
            /* JADX WARNING: Removed duplicated region for block: B:38:0x00fd  */
            @Override // android.os.Handler
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void handleMessage(android.os.Message r13) {
                /*
                // Method dump skipped, instructions count: 427
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xc5.b.a.handleMessage(android.os.Message):void");
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            HandlerThread handlerThread = new HandlerThread("DeleteProtectProcessor");
            handlerThread.start();
            return new a(handlerThread.getLooper());
        }
    }

    /* compiled from: DeleteProtectProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Long> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(fo7.k("debug.delete.protect.time.interval", TextUtil.ONE_DAY));
        }
    }

    public static void a(HashMap hashMap) {
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 4;
        aVar.b = 5;
        aVar.g = "key = ? ";
        aVar.h = new String[]{"delete_protect"};
        aVar.f = new mn8(hashMap, 1);
        Integer a2 = new h6n(aVar).a();
        Intrinsics.checkNotNull(a2);
        if (a2.intValue() <= 0) {
            ContentValues a3 = xn.a("key", "delete_protect");
            a3.put("value", ydb.h(hashMap));
            x2b.a aVar2 = new x2b.a();
            aVar2.f6623a = 4;
            aVar2.b = 5;
            aVar2.f = new pn8(1, a3);
            q15.c(aVar2);
        }
    }
}
