package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Rect;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoFaceUtils.kt */
@SourceDebugExtension({"SMAP\nGroupPhotoFaceUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoFaceUtils.kt\ncom/oplus/gallery/framework/abilities/groupphoto/utils/GroupPhotoFaceUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,87:1\n1855#2,2:88\n*S KotlinDebug\n*F\n+ 1 GroupPhotoFaceUtils.kt\ncom/oplus/gallery/framework/abilities/groupphoto/utils/GroupPhotoFaceUtils\n*L\n56#1:88,2\n*E\n"})
/* loaded from: classes9.dex */
public final class qb9 {

    /* compiled from: GroupPhotoFaceUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<pasteBestFace> current not exist best face! return origin bitmap";
        }
    }

    /* compiled from: GroupPhotoFaceUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<pasteBestFace> paste face cost time = ");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, " ms.");
        }
    }

    @JvmStatic
    public static final void a(Bitmap bitmap, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(bitmap, "outImage");
        Intrinsics.checkNotNullParameter(bitmap2, "inOriginBmp");
        mk4.f7211a.getClass();
        if (!mk4.e) {
            w52.I(bitmap, ColorSpace.get(ColorSpace.Named.SRGB), "adjustOutImageColorSpace");
        } else {
            w52.I(bitmap, bitmap2.getColorSpace(), "adjustOutImageColorSpace");
        }
    }

    @JvmStatic
    public static final Bitmap b(Bitmap bitmap, uu8 uu8) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(bitmap, "baseBitmap");
        Intrinsics.checkNotNullParameter(uu8, "bestFaceList");
        long currentTimeMillis = System.currentTimeMillis();
        List<GroupPhotoBestFace> list = uu8.f10985a;
        if (list.isEmpty()) {
            kg8.P("GroupPhotoFaceUtils", null, a.INSTANCE, 2);
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        w52.I(createBitmap, bitmap.getColorSpace(), "pasteFace");
        Intrinsics.checkNotNullExpressionValue(createBitmap, "apply(...)");
        Canvas canvas = new Canvas(createBitmap);
        canvas.save();
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        for (GroupPhotoBestFace groupPhotoBestFace : list) {
            Bitmap dstImg = groupPhotoBestFace.getDstImg();
            if (dstImg != null) {
                Rect rect = groupPhotoBestFace.getRect();
                if (rect != null) {
                    f = (float) rect.left;
                } else {
                    f = 0.0f;
                }
                Rect rect2 = groupPhotoBestFace.getRect();
                if (rect2 != null) {
                    f2 = (float) rect2.top;
                } else {
                    f2 = 0.0f;
                }
                canvas.drawBitmap(dstImg, f, f2, (Paint) null);
            }
        }
        canvas.restore();
        kg8.i("GroupPhotoFaceUtils", new b(currentTimeMillis), 2);
        return createBitmap;
    }
}
