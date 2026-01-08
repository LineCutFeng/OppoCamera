package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SpStorage.kt */
/* loaded from: classes9.dex */
public final class m2l extends Lambda implements Function1<SharedPreferences.Editor, Unit> {
    final /* synthetic */ rq4 $configNode;
    final /* synthetic */ Object $value;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m2l(Object obj, rq4 rq4) {
        super(1);
        this.$value = obj;
        this.$configNode = rq4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SharedPreferences.Editor editor) {
        invoke(editor);
        return Unit.INSTANCE;
    }

    public final void invoke(SharedPreferences.Editor editor) {
        Intrinsics.checkNotNullParameter(editor, "$this$commitPref");
        Object obj = this.$value;
        if (obj instanceof Integer) {
            editor.putInt(this.$configNode.f, ((Number) obj).intValue());
        } else if (obj instanceof Boolean) {
            editor.putBoolean(this.$configNode.f, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            editor.putFloat(this.$configNode.f, ((Number) obj).floatValue());
        } else if (obj instanceof Long) {
            editor.putLong(this.$configNode.f, ((Number) obj).longValue());
        } else if (obj instanceof String) {
            editor.putString(this.$configNode.f, (String) obj);
        }
    }
}
