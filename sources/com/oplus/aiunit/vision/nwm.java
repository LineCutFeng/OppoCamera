package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.gallery.framework.datatmp.R$dimen;
import java.io.File;
import java.io.FileOutputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelCoverBlurredHelper.kt */
@SourceDebugExtension({"SMAP\nTravelCoverBlurredHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelCoverBlurredHelper.kt\ncom/oplus/gallery/business_lib/model/data/travel/utils/TravelCoverBlurredHelper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,134:1\n215#2,2:135\n*S KotlinDebug\n*F\n+ 1 TravelCoverBlurredHelper.kt\ncom/oplus/gallery/business_lib/model/data/travel/utils/TravelCoverBlurredHelper\n*L\n55#1:135,2\n*E\n"})
/* loaded from: classes8.dex */
public final class nwm {

    /* renamed from: a  reason: collision with root package name */
    public static final nwm f7818a = new nwm();

    /* compiled from: TravelCoverBlurredHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$result = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "doCoverBackgroundBlurred, result:" + this.$result;
        }
    }

    public static boolean a(Context context, String str, String str2, int i) {
        Object obj;
        FileOutputStream fileOutputStream;
        Bitmap decodeFile = BitmapFactory.decodeFile(str2);
        if (decodeFile != null) {
            Bitmap D = w52.D(i, i, decodeFile);
            Intrinsics.checkNotNullExpressionValue(D, "scaleBitmap(...)");
            mr7.a(22, D);
            File file = new File(context.getFilesDir(), "travel");
            if (file.exists() || file.mkdirs()) {
                String a2 = eq.a(str, ".jpg");
                File file2 = new File(file, eq.a(a2, ".tmp"));
                try {
                    Result.Companion companion = Result.Companion;
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (!D.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                    kg8.s("TravelCoverBlurredHelper", 3, null, new pwm(str), 4);
                    file2.delete();
                    CloseableKt.closeFinally(fileOutputStream, null);
                } else {
                    fileOutputStream.flush();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    if (!file2.renameTo(new File(file, a2))) {
                        kg8.s("TravelCoverBlurredHelper", 3, null, new qwm(str), 4);
                        file2.delete();
                    } else {
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
                        if (r8 != null) {
                            kg8.s("TravelCoverBlurredHelper", 3, null, new rwm(r8), 4);
                        }
                        kg8.c("TravelCoverBlurredHelper", 3, new swm(str));
                        return true;
                    }
                }
            } else {
                kg8.s("TravelCoverBlurredHelper", 3, null, owm.INSTANCE, 4);
            }
        }
        return false;
    }

    public static void b(Context context, LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(linkedHashMap, "filePathMap");
        long currentTimeMillis = System.currentTimeMillis();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.travel_album_cover_item_length);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getValue();
            f7818a.getClass();
            if (a(context, (String) entry.getKey(), str, dimensionPixelSize)) {
                mxm.f7372a.getClass();
                mxm.k(str);
            }
        }
        kg8.c("TravelCoverBlurredHelper", 3, new mwm(linkedHashMap, currentTimeMillis));
    }

    public static boolean c(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "travelId");
        Intrinsics.checkNotNullParameter(str2, "filePath");
        boolean a2 = a(context, str, str2, context.getResources().getDimensionPixelSize(R$dimen.travel_album_cover_item_length));
        if (a2) {
            mxm.f7372a.getClass();
            mxm.k(str2);
        }
        kg8.c("TravelCoverBlurredHelper", 3, new a(a2));
        return a2;
    }
}
