package com.oplus.gallery.questionnaire.data.remote;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireResult.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u001a4\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\bø\u0001\u0000\u001a2\u0010\u0007\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u0005H\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\t"}, d2 = {"doFailure", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/gallery/questionnaire/data/remote/QuestionnaireResult;", "failure", "Lkotlin/Function1;", "", "doSuccess", "success", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class QuestionnaireResultKt {
    public static final /* synthetic */ <T> void doFailure(QuestionnaireResult<? extends T> questionnaireResult, Function1<? super Throwable, Unit> function1) {
        Intrinsics.checkNotNullParameter(questionnaireResult, "<this>");
        Intrinsics.checkNotNullParameter(function1, "failure");
        if (questionnaireResult instanceof QuestionnaireResult.Failure) {
            function1.invoke(((QuestionnaireResult.Failure) questionnaireResult).getThrowable());
        }
    }

    public static final /* synthetic */ <T> void doSuccess(QuestionnaireResult<? extends T> questionnaireResult, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(questionnaireResult, "<this>");
        Intrinsics.checkNotNullParameter(function1, "success");
        if (questionnaireResult instanceof QuestionnaireResult.Success) {
            function1.invoke((Object) ((QuestionnaireResult.Success) questionnaireResult).getValue());
        }
    }
}
