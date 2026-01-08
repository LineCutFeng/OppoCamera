package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Intent;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;

/* compiled from: CameraViewAction.kt */
/* loaded from: classes8.dex */
public final class zx2 extends Lambda implements Function0<Result<? extends Unit>> {
    final /* synthetic */ Intent $intent;
    final /* synthetic */ ay2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zx2(ay2 ay2, Intent intent) {
        super(0);
        this.this$0 = ay2;
        this.$intent = intent;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Result<? extends Unit> invoke() {
        return Result.m98boximpl(m60invoked1pmJ48());
    }

    /* renamed from: invoke-d1pmJ48  reason: not valid java name */
    public final Object m60invoked1pmJ48() {
        Object obj;
        ay2 ay2 = this.this$0;
        Intent intent = this.$intent;
        try {
            Result.Companion companion = Result.Companion;
            String g = p7b.g(intent, "media_item_info");
            if (g != null) {
                Intrinsics.checkNotNull(g);
                JSONArray jSONArray = new JSONArray(g);
                ay2.getClass();
                ArrayList g2 = fln.g(jSONArray);
                int size = g2.size();
                for (int i = 0; i < size; i++) {
                    yq7.d((ContentValues) g2.get(i));
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.l("CameraViewAction", 3, "[insertMediaInfoFromCameraIfNeeded] error:", r0);
        }
        return obj;
    }
}
