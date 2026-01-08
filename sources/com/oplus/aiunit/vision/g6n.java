package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.RequiresApi;
import com.oplus.gallery.olive_editor.OLiveEditor;
import com.oplus.gallery.photoeditor.editingvvm.output.task.SaveTaskException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: UpdateOliveDataTask.kt */
/* loaded from: classes10.dex */
public final class g6n extends jv1 {
    public final String b = "UpdateOliveDataTask";

    /* compiled from: UpdateOliveDataTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $resultOliveEnable;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$resultOliveEnable = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "resultOliveEnable=" + this.$resultOliveEnable;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g6n(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    @RequiresApi(34)
    public final void a() {
        m1e m1e;
        String str;
        laj laj = this.f6060a;
        Context context = (Context) laj.a("KEY_CONTEXT", "UpdateOliveDataTask");
        if (context != null && (m1e = (m1e) laj.a("KEY_OLIVE_DATA", "UpdateOliveDataTask")) != null) {
            if (!m1e.c) {
                tt7 tt7 = (tt7) laj.a("KEY_TEMP_FILE", "UpdateOliveDataTask");
                if (tt7 != null) {
                    str = tt7.f();
                } else {
                    str = null;
                }
                if (str == null && (str = (String) laj.a("KEY_FILE_PATH", "UpdateOliveDataTask")) == null) {
                    return;
                }
            } else {
                str = (String) laj.a("KEY_FILE_PATH", "UpdateOliveDataTask");
                if (str == null) {
                    return;
                }
            }
            OLiveEditor create = OLiveEditor.create(context, str);
            if (create != null) {
                kg8.c("UpdateOliveDataTask", 3, new a(create.setOLiveEnable(m1e.f)));
                return;
            }
            throw new SaveTaskException(3, "modify enable but oliveEditor null!");
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
