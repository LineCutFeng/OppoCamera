package com.oplus.aiunit.vision;

import android.app.Activity;
import android.graphics.Bitmap;
import android.support.v4.media.session.PlaybackStateCompat;
import com.oplus.gallery.business_lib.supertext.a;
import com.oplus.gallery.business_lib.supertext.convert.DocumentType;
import com.oplus.gallery.business_lib.supertext.convert.SuperTextDocConvertor;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextAbility.kt */
/* loaded from: classes8.dex */
public final class ygl extends Lambda implements Function0<Unit> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ eq5 $docConvertListener;
    final /* synthetic */ String $imageFilePath;
    final /* synthetic */ DocumentType $type;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ygl(a aVar, Activity activity, Bitmap bitmap, DocumentType documentType, String str, eq5 eq5) {
        super(0);
        this.this$0 = aVar;
        this.$activity = activity;
        this.$bitmap = bitmap;
        this.$type = documentType;
        this.$imageFilePath = str;
        this.$docConvertListener = eq5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        String str;
        Object obj;
        whl whl = this.this$0.e;
        if (whl == null) {
            return null;
        }
        Activity activity = this.$activity;
        Bitmap bitmap = this.$bitmap;
        DocumentType documentType = this.$type;
        String str2 = this.$imageFilePath;
        eq5 eq5 = this.$docConvertListener;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(documentType, "type");
        Intrinsics.checkNotNullParameter(str2, "imageFilePath");
        SuperTextDocConvertor superTextDocConvertor = whl.f11701a;
        superTextDocConvertor.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(documentType, "type");
        Intrinsics.checkNotNullParameter(str2, "imageFilePath");
        if (bitmap == null) {
            if (eq5 != null) {
                eq5.onError("convertDocument, bitmap can not be null");
            }
            kg8.K("SuperTextDocConvertor", "convertDocument, bitmap can not be null", null);
        } else {
            int i = SuperTextDocConvertor.a.f13604a[documentType.ordinal()];
            if (i == 1) {
                str = "docx";
            } else if (i == 2) {
                str = "pptx";
            } else if (i == 3) {
                str = "xlsx";
            } else {
                throw new NoWhenBranchMatchedException();
            }
            if (bitmap.getWidth() > 1080 || bitmap.getHeight() > 1920) {
                bitmap = w52.F(bitmap, VideoUtils.VIDEO_RESOLUTION_1080, VideoUtils.VIDEO_RESOLUTION_1920);
            }
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            byte[] d = w52.d(bitmap, compressFormat, w52.e(bitmap, compressFormat, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED, 2));
            try {
                Result.Companion companion = Result.Companion;
                Intrinsics.checkNotNull(d);
                superTextDocConvertor.a(d, documentType, str2, str, eq5);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.K("SuperTextDocConvertor", "convertDocument error", r0);
                if (eq5 != null) {
                    eq5.onError("convert fail");
                }
            }
        }
        return Unit.INSTANCE;
    }
}
