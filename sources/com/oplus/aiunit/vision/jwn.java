package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser;
import com.oplus.gallery.openabilitypage.watermark.WatermarkDefinition$MediaType;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.logging.Logger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkOperator.kt */
@SourceDebugExtension({"SMAP\nWatermarkOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/WatermarkOperator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
/* loaded from: classes9.dex */
public final class jwn {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f6078a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: WatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<HashMap<WatermarkDefinition$MediaType, gqa>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<WatermarkDefinition$MediaType, gqa> invoke() {
            HashMap<WatermarkDefinition$MediaType, gqa> hashMap = new HashMap<>();
            hashMap.put(WatermarkDefinition$MediaType.IMAGE, new m9h());
            hashMap.put(WatermarkDefinition$MediaType.OLIVE, new com.oplus.gallery.openabilitypage.watermark.operator.a());
            return hashMap;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    public static WatermarkDefinition$MediaType a(Uri uri) {
        boolean z;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        String type = context.getContentResolver().getType(uri);
        if (t0d.n(type)) {
            return WatermarkDefinition$MediaType.VIDEO;
        }
        if (!t0d.j(type)) {
            return WatermarkDefinition$MediaType.UNKNOWN;
        }
        String a2 = WaterMarkUriParser.a(new WaterMarkUriParser(), uri);
        if (a2 == null) {
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = th;
            }
            ParcelFileDescriptor d = oc7.d(context2, uri, "r", "WatermarkOperator");
            try {
                if (d == null) {
                    kg8.s("WatermarkOperator", 3, th, iwn.INSTANCE, 4);
                    z = false;
                } else {
                    FileInputStream fileInputStream = new FileInputStream(d.getFileDescriptor());
                    byte[] readBytes = ByteStreamsKt.readBytes(fileInputStream);
                    CloseableKt.closeFinally(fileInputStream, th);
                    Intrinsics.checkNotNullParameter(readBytes, "fileBytes");
                    qh2 qh2 = new qh2(readBytes);
                    Intrinsics.checkNotNullParameter(qh2, "decodeSource");
                    wcb wcb = new wcb(qh2, true);
                    Logger.getLogger("OLIVE.OLiveDecodeImpl").info("OLIVE.OLiveDecodeImpl, [OLiveDecodeImpl] object create v1.1.8.");
                    z = wcb.b();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    CloseableKt.closeFinally(d, th);
                }
            }
        } else {
            Intrinsics.checkNotNullParameter(a2, "filePath");
            tv7 tv7 = new tv7(a2);
            Intrinsics.checkNotNullParameter(tv7, "decodeSource");
            wcb wcb2 = new wcb(tv7, true);
            Logger.getLogger("OLIVE.OLiveDecodeImpl").info("OLIVE.OLiveDecodeImpl, [OLiveDecodeImpl] object create v1.1.8.");
            z = wcb2.b();
        }
        if (z) {
            return WatermarkDefinition$MediaType.OLIVE;
        }
        return WatermarkDefinition$MediaType.IMAGE;
    }
}
