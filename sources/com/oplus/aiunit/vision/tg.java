package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Size;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AISceneryVM.kt */
@SourceDebugExtension({"SMAP\nAISceneryVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AISceneryVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aiscenery/AISceneryVM$getOriginBitmap$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,243:1\n1#2:244\n*E\n"})
/* loaded from: classes10.dex */
public final class tg extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ Function3<Bitmap, Integer, Integer, Unit> $function;
    final /* synthetic */ pg this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function3<? super android.graphics.Bitmap, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tg(pg pgVar, Function3<? super Bitmap, ? super Integer, ? super Integer, Unit> function3) {
        super(1);
        this.this$0 = pgVar;
        this.$function = function3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke(bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap) {
        int i;
        if (bitmap != null) {
            pg pgVar = this.this$0;
            Function3<Bitmap, Integer, Integer, Unit> function3 = this.$function;
            xpa xpa = pgVar.c;
            Bitmap bitmap2 = null;
            bitmap2 = null;
            mg mgVar = null;
            qlc qlc = xpa != null ? (qlc) han.b(xpa, "InputArgumentsVM/MediaItem") : null;
            if (qlc != null) {
                EditingVM editingVM = pgVar.f9810a;
                a0k a0k = editingVM.b;
                MetadataType metadataType = MetadataType.EXTENDED;
                Object t = a0k.t(metadataType, "scenery.image");
                byte[] bArr = t instanceof byte[] ? (byte[]) t : null;
                boolean z = false;
                Bitmap decodeByteArray = bArr != null ? BitmapFactory.decodeByteArray(bArr, 0, bArr.length) : null;
                if (decodeByteArray == null) {
                    kg8.c("AISceneryVM", 3, rg.INSTANCE);
                } else {
                    Object t2 = editingVM.b.t(metadataType, "scenery.info");
                    byte[] bArr2 = t2 instanceof byte[] ? (byte[]) t2 : null;
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    Uri f = vlc.f(qlc);
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (bArr2 != null) {
                        kg kgVar = new kg();
                        kgVar.setByteBuffer(ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN), 0);
                        mg mgVar2 = new mg(0);
                        mgVar2.f7169a = kgVar.f6291a.c();
                        mgVar2.b = kgVar.d.c();
                        mgVar2.c = kgVar.e.c();
                        mgVar2.d = kgVar.b.c();
                        mgVar2.e = kgVar.c.c();
                        mgVar = mgVar2;
                    } else if (f != null) {
                        kg8.H("AISceneryVM", 3, lg.INSTANCE);
                        rz7 b = b18.b(context, f);
                        mgVar = new mg(0);
                        if (b != null) {
                            mgVar.c = b.d;
                            mgVar.b = b.c;
                            mgVar.f7169a = b.f9701a;
                        }
                    }
                    if (mgVar == null) {
                        bitmap2 = decodeByteArray;
                    } else {
                        long currentTimeMillis = System.currentTimeMillis();
                        int i2 = mgVar.b;
                        if (t0d.m(qlc.H())) {
                            String attribute = new ExifInterface(qlc.w()).getAttribute(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION);
                            i = qlc.K() - (attribute != null ? h21.b(Integer.parseInt(attribute)) : 0);
                        } else {
                            i = qlc.K();
                        }
                        int i3 = i2 + i;
                        if (mgVar.c == 1) {
                            z = true;
                        }
                        bitmap2 = w52.C(w52.H(decodeByteArray, i3, z, new Size(decodeByteArray.getWidth(), decodeByteArray.getHeight())), qlc.K(), true);
                        kg8.c("AISceneryVM", 3, new sg(currentTimeMillis));
                    }
                }
            }
            if (bitmap2 != null) {
                function3.invoke(bitmap2, Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
            } else {
                function3.invoke(bitmap, Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
            }
        }
    }
}
