package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photoeditor.track.OLiveEditorTracker;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OLiveEditorTracker.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.track.OLiveEditorTracker$trackOLiveExportPhotoEvent$1", f = "OLiveEditorTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nOLiveEditorTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveEditorTracker.kt\ncom/oplus/gallery/photoeditor/track/OLiveEditorTracker$trackOLiveExportPhotoEvent$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,281:1\n1#2:282\n*E\n"})
/* loaded from: classes10.dex */
public final class epd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ String $imageType;
    final /* synthetic */ int $resultImgType;
    final /* synthetic */ Integer $resultType;
    final /* synthetic */ fgn $videoInfo;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public epd(fgn fgn, Bitmap bitmap, String str, int i, Integer num, Continuation<? super epd> continuation) {
        super(2, continuation);
        this.$videoInfo = fgn;
        this.$bitmap = bitmap;
        this.$imageType = str;
        this.$resultImgType = i;
        this.$resultType = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new epd(this.$videoInfo, this.$bitmap, this.$imageType, this.$resultImgType, this.$resultType, continuation);
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x003d: INVOKE  (r4v6 int A[REMOVE]) = (r3v0 android.graphics.Bitmap) type: VIRTUAL call: android.graphics.Bitmap.getWidth():int), ('*' char), (wrap: int : 0x0047: INVOKE  (r1v14 int A[REMOVE]) = (r3v0 android.graphics.Bitmap) type: VIRTUAL call: android.graphics.Bitmap.getHeight():int)] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ExtraMap extraMap = new ExtraMap();
            fgn fgn = this.$videoInfo;
            String str3 = null;
            if (fgn != null) {
                StringBuilder sb = new StringBuilder();
                Size size = fgn.b;
                sb.append(size.getWidth());
                sb.append('*');
                sb.append(size.getHeight());
                str = sb.toString();
            } else {
                str = null;
            }
            Bitmap bitmap = this.$bitmap;
            if (bitmap != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(bitmap.getWidth());
                sb2.append('*');
                sb2.append(bitmap.getHeight());
                str3 = sb2.toString();
            }
            String str4 = this.$imageType;
            if (str4 != null) {
                extraMap.putString("imageType", str4);
            }
            fgn fgn2 = this.$videoInfo;
            int i = 4;
            if (fgn2 != null) {
                int i2 = fgn2.g;
                if (i2 == 0) {
                    str2 = "sdr";
                } else if (i2 == 1) {
                    str2 = "hdr10";
                } else if (i2 == 2) {
                    str2 = "hlg";
                } else if (i2 == 3) {
                    str2 = "hdr10plus";
                } else if (i2 != 4) {
                    str2 = "unknown";
                } else {
                    str2 = "dolbyVision";
                }
                extraMap.putString("videoType", str2);
            }
            if (str3 != null) {
                extraMap.putString("imageWh", str3);
            }
            if (str != null) {
                extraMap.putString("videoWh", str);
            }
            extraMap.putInt("resultImgType", this.$resultImgType);
            Integer num = this.$resultType;
            if (num != null && num.intValue() == 0) {
                i = 0;
            } else if (num != null && num.intValue() == 1) {
                i = 2;
            } else if (num != null && num.intValue() == 4) {
                i = 3;
            } else if (num == null || num.intValue() != 5) {
                i = 1;
            }
            extraMap.putInt("resultType", i);
            OLiveEditorTracker.a("2006025052", "2006025", new gpd(extraMap), 2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((epd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
