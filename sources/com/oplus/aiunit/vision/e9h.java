package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.oplus.aiunit.vision.yce;
import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.template.ClickTrackTemplate;
import com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PictureTrackHelper.kt */
@SourceDebugExtension({"SMAP\nPictureTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PictureTrackHelper.kt\ncom/oplus/gallery/photo_page/viewmodel/track/producttracker/PictureTrackHelper\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,367:1\n37#2,2:368\n37#2,2:370\n37#2,2:372\n*S KotlinDebug\n*F\n+ 1 PictureTrackHelper.kt\ncom/oplus/gallery/photo_page/viewmodel/track/producttracker/PictureTrackHelper\n*L\n317#1:368,2\n323#1:370,2\n324#1:372,2\n*E\n"})
/* loaded from: classes8.dex */
public final class e9h {

    /* compiled from: PictureTrackHelper.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3590a;

        static {
            int[] iArr = new int[PlayerAdapter.PlayerVendor.values().length];
            try {
                iArr[PlayerAdapter.PlayerVendor.SYSTEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerAdapter.PlayerVendor.TBL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3590a = iArr;
        }
    }

    public static MediaMetadataRetriever a(Context context, lxb lxb) {
        Object obj;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            Result.Companion companion = Result.Companion;
            dnc i = dnc.i();
            yce.a aVar = new yce.a();
            aVar.d = lxb.e();
            ParcelFileDescriptor b = i.b(context, new yce(aVar));
            Unit unit = null;
            if (b != null) {
                mediaMetadataRetriever.setDataSource(b.getFileDescriptor());
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(b, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.o("PictureTrackHelper", "getMediaMetadataRetriever", r3);
        }
        return mediaMetadataRetriever;
    }

    public static String b(MediaMetadataRetriever mediaMetadataRetriever, qlc qlc) {
        Integer num;
        if (TextUtils.equals("video/dolby-vision", qlc.F)) {
            return "4";
        }
        String extractMetadata = mediaMetadataRetriever.extractMetadata(36);
        if (extractMetadata != null) {
            num = Integer.valueOf(Integer.parseInt(extractMetadata));
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 1) {
            return "0";
        }
        if (num != null && num.intValue() == 3) {
            return "1";
        }
        if (num != null && num.intValue() == 6) {
            return "2";
        }
        if (num != null && num.intValue() == 7) {
            return "3";
        }
        return "";
    }

    public static void c(String str, ClickTrackTemplate clickTrackTemplate, Function1 function1, int i) {
        f9h f9h;
        SingleTrackTemplate singleTrackTemplate = clickTrackTemplate;
        if ((i & 2) != 0) {
            singleTrackTemplate = new DcsSingleTrackTemplate();
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        ynm ynm = kom.b;
        if (function1 == null) {
            f9h = f9h.INSTANCE;
        } else {
            f9h = function1;
        }
        ynm.c(ynm, str, "2006007", singleTrackTemplate, false, f9h, 8);
    }
}
