package com.oplus.gallery.questionnaire.data.entity;

import com.oplus.aiunit.vision.lg2;
import kotlin.Metadata;

/* compiled from: SubmitResult.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/SubmitResult;", "", "success", "", "(Z)V", "getSuccess", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SubmitResult {
    private final boolean success;

    public SubmitResult(boolean z) {
        this.success = z;
    }

    public static /* synthetic */ SubmitResult copy$default(SubmitResult submitResult, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = submitResult.success;
        }
        return submitResult.copy(z);
    }

    public final boolean component1() {
        return this.success;
    }

    public final SubmitResult copy(boolean z) {
        return new SubmitResult(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof SubmitResult) && this.success == ((SubmitResult) obj).success) {
            return true;
        }
        return false;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return Boolean.hashCode(this.success);
    }

    public String toString() {
        return lg2.c(new StringBuilder("SubmitResult(success="), this.success, ')');
    }
}
