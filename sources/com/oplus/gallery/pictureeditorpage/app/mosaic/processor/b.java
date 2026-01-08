package com.oplus.gallery.pictureeditorpage.app.mosaic.processor;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ag1;
import com.oplus.aiunit.vision.fg1;
import com.oplus.aiunit.vision.jci;
import com.oplus.aiunit.vision.qok;
import com.oplus.aiunit.vision.rtl;
import com.oplus.channel.client.utils.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AutoMosaicProcessor.kt */
@SourceDebugExtension({"SMAP\nAutoMosaicProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoMosaicProcessor.kt\ncom/oplus/gallery/pictureeditorpage/app/mosaic/processor/AutoMosaicProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
/* loaded from: classes10.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final rtl f15305a;
    public final qok b;
    public final a c;
    public ag1 d;
    public jci.a e;
    public volatile boolean f;
    public final fg1 g = new fg1(this);

    public b(Context context, Bitmap bitmap, qok qok, rtl rtl) {
        Intrinsics.checkNotNullParameter(bitmap, "originBitmap");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtl, "loader");
        Intrinsics.checkNotNullParameter(qok, Constants.METHOD_CALLBACK);
        this.f15305a = rtl;
        this.b = qok;
        this.c = new a(context, bitmap);
    }
}
