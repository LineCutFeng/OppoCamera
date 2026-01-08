package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.CancelOperation;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.FinishOperation;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.IntentType;
import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExitRuleImpl.kt */
/* loaded from: classes10.dex */
public final class je7 implements w9a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5862a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final String e;
    public final String f;
    public final String g;
    public final boolean h;
    public final boolean i;

    public je7(boolean z, boolean z2, String str, boolean z3, String str2, String str3, String str4, boolean z4, boolean z5) {
        this.f5862a = z;
        this.b = z2;
        this.c = str;
        this.d = z3;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = z4;
        this.i = z5;
    }

    @Override // com.oplus.aiunit.vision.w9a
    public final CancelOperation a(f.h0 h0Var) {
        Intrinsics.checkNotNullParameter(h0Var, "checkIfNeedFinish");
        if ((this.d || this.i) && h0Var.invoke().booleanValue()) {
            return CancelOperation.FINISH;
        }
        return CancelOperation.CANCEL;
    }

    @Override // com.oplus.aiunit.vision.w9a
    public final void b(IntentType intentType, Intent intent) {
        boolean z;
        Intrinsics.checkNotNullParameter(intentType, "intentType");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        IntentType intentType2 = IntentType.FOR_RESULT;
        String str = this.f;
        if (intentType == intentType2) {
            String str2 = this.e;
            if (str2 != null) {
                intent.putExtra("invoker", str2);
            }
            if (str != null) {
                intent.putExtra("edit_skill", str);
            }
            String str3 = this.g;
            if (str3 != null) {
                intent.putExtra("chain_from", str3);
                return;
            }
            return;
        }
        if (intentType == IntentType.FOR_LAUNCH_PHOTO_PAGE) {
            if (!PhotoEditorType.isAiIDPhotoEditor(str) || this.b) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                kg8.e("InputArgumentsVM", "fillIntentForType: FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS|FLAG_ACTIVITY_NEW_TASK", null);
                intent.addFlags(276824064);
                intent.putExtra("media-from", "from_ai_id_photo");
                return;
            }
        }
        if (intentType == IntentType.FOR_LAUNCH_SHARE) {
            intent.putExtra("isInternalSdcard", this.h);
            intent.putExtra("shareSource", "edit_camera");
        }
    }

    @Override // com.oplus.aiunit.vision.w9a
    public final FinishOperation c() {
        if (this.f5862a) {
            return FinishOperation.TO_SHARE;
        }
        if (this.b && !l22.d(this.c)) {
            return FinishOperation.FINISH;
        }
        if (this.d || this.i) {
            return FinishOperation.FINISH;
        }
        return FinishOperation.TO_PHOTO_PAGE;
    }
}
