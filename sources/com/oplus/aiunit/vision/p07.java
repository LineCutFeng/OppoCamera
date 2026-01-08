package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.aiunit.eraser.client.PaintingCallback;
import com.oplus.aiunit.eraser.data.InpaintingResult;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EliminateCompleteClient.kt */
@SourceDebugExtension({"SMAP\nEliminateCompleteClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateCompleteClient.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/EliminateCompleteClient$complete$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n1#2:208\n*E\n"})
/* loaded from: classes10.dex */
public final class p07 implements PaintingCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f8296a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ in4 c;
    public final /* synthetic */ q07 d;
    public final /* synthetic */ long e;

    public p07(Bitmap bitmap, boolean z, fac fac, q07 q07, long j) {
        this.f8296a = bitmap;
        this.b = z;
        this.c = fac;
        this.d = q07;
        this.e = j;
    }

    @Override // com.oplus.aiunit.eraser.client.PaintingCallback
    public final void onComplete(int i, InpaintingResult inpaintingResult) {
        qlc qlc;
        qlc qlc2;
        Bitmap img;
        ColorSpace colorSpace = this.f8296a.getColorSpace();
        if (!(colorSpace == null || inpaintingResult == null || (img = inpaintingResult.getImg()) == null)) {
            img.setColorSpace(colorSpace);
        }
        in4 in4 = this.c;
        boolean z = this.b;
        if (z && i == 1) {
            in4.onComplete(i, inpaintingResult);
        } else if (!z) {
            in4.onComplete(i, inpaintingResult);
        } else {
            kg8.e("EliminateCompleteClient", "[onComplete] ignore this result:" + inpaintingResult + ", stage:" + i, null);
        }
        this.d.getClass();
        if (inpaintingResult != null) {
            String str = "";
            if (inpaintingResult.getSpecificCode() > 0) {
                int ordinal = EditExceptionType.CLOUD_EXCEPTION.ordinal();
                int specificCode = inpaintingResult.getSpecificCode();
                String msg = inpaintingResult.getMsg();
                if (!(y37.c == -1 || (qlc2 = y37.f12385a) == null)) {
                    if (msg != null) {
                        str = msg;
                    }
                    sh6.a(ordinal, specificCode, str, R$id.strategy_ai_eliminate, qlc2);
                }
            } else if (inpaintingResult.getCode() > 0) {
                int ordinal2 = EditExceptionType.AIUNIT_EXCEPTION.ordinal();
                int code = inpaintingResult.getCode();
                String msg2 = inpaintingResult.getMsg();
                if (!(y37.c == -1 || (qlc = y37.f12385a) == null)) {
                    if (msg2 != null) {
                        str = msg2;
                    }
                    sh6.a(ordinal2, code, str, R$id.strategy_ai_eliminate, qlc);
                }
            }
        }
        StringBuilder sb = new StringBuilder("[onComplete] cost time:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - this.e);
        sb.append("ms, stage:");
        sb.append(i);
        sb.append(", result:");
        sb.append(inpaintingResult);
        kg8.e("EliminateCompleteClient", sb.toString(), null);
    }

    @Override // com.oplus.aiunit.eraser.client.PaintingCallback
    public final void onProgress(int i) {
        this.c.onProgress(i);
    }
}
